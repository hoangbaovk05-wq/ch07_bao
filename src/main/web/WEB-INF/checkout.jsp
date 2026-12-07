<%@ include file="header.jspf" %>
<h1>Checkout</h1>
<c:choose>
    <c:when test="${empty cart.items}"><p>Your cart is empty.</p></c:when>
    <c:otherwise>
        <p>Checkout preview. No order or payment is submitted.</p>
        <div class="panel">
            <table>
                <thead><tr><th scope="col">CD</th><th scope="col">Quantity</th><th scope="col">Price</th><th scope="col">Amount</th></tr></thead>
                <tbody>
                <c:forEach var="item" items="${cart.items}">
                    <tr>
                        <th scope="row"><c:out value="${item.product.description}" /></th>
                        <td>${item.quantity}</td>
                        <td class="money">${item.product.priceCurrencyFormat}</td>
                        <td class="money">${item.totalCurrencyFormat}</td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
            <p class="total">Total <strong>${cart.totalCurrencyFormat}</strong></p>
        </div>
    </c:otherwise>
</c:choose>
<nav class="actions"><a class="button secondary" href="${shop}">Continue Shopping</a></nav>
<%@ include file="footer.jspf" %>
