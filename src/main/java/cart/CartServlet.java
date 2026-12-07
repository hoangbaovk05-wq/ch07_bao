package cart;

import data.ProductIO;
import model.Cart;
import model.LineItem;
import model.Product;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {
    private static final int MAX_QUANTITY = 99;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        String action = request.getParameter("action");
        HttpSession session = request.getSession();
        String page;
        if ("shop".equals(action)) {
            request.setAttribute("products", ProductIO.getProducts(productFile()));
            page = "/WEB-INF/index.jsp";
        } else {
            synchronized (session) {
                Cart cart = (Cart) session.getAttribute("cart");
                request.setAttribute("cart", cart == null ? new Cart() : cart.snapshot());
                if (!"checkout".equals(action)) {
                    request.setAttribute("error", session.getAttribute("cartError"));
                    session.removeAttribute("cartError");
                }
            }
            page = "checkout".equals(action) ? "/WEB-INF/checkout.jsp" : "/WEB-INF/cart.jsp";
        }
        response.setHeader("Cache-Control", "no-store");
        request.getRequestDispatcher(page).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) {
        HttpSession session = request.getSession();
        synchronized (session) {
            Cart cart = (Cart) session.getAttribute("cart");
            if (cart == null) {
                cart = new Cart();
                session.setAttribute("cart", cart);
            }
            session.setAttribute("cartError", updateCart(request, cart));
        }
        response.setStatus(HttpServletResponse.SC_SEE_OTHER);
        response.setHeader("Location", request.getContextPath() + "/cart");
    }

    private String updateCart(HttpServletRequest request, Cart cart) {
        Product product = ProductIO.getProduct(request.getParameter("productCode"), productFile());
        if (product == null) {
            return "Unknown CD.";
        }

        String action = request.getParameter("action");
        int quantity;
        if ("add".equals(action)) {
            quantity = cart.getQuantity(product.getCode()) + 1;
            if (quantity > MAX_QUANTITY) {
                return "This CD already has the maximum quantity of 99.";
            }
        } else if ("update".equals(action)) {
            String input = request.getParameter("quantity");
            if (input == null || !input.matches("0*[0-9]{1,2}")) {
                return "Enter a whole number from 0 to 99.";
            }
            quantity = Integer.parseInt(input);
        } else if ("remove".equals(action)) {
            quantity = 0;
        } else {
            return "Unknown cart action.";
        }

        LineItem item = new LineItem(product, quantity);
        if (quantity == 0) {
            cart.removeItem(item);
        } else {
            cart.addItem(item);
        }
        return null;
    }

    private String productFile() {
        return getServletContext().getRealPath("/WEB-INF/products.txt");
    }
}
