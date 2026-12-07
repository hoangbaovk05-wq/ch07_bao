<%@ include file="header.jspf" %>
<h1>Your cart</h1>
<c:if test="${not empty error}"><p class="notice" role="alert"><c:out value="${error}" /></p></c:if>
<c:choose>
    <c:when test="${empty cart.items}"><p>Your cart is empty.</p></c:when>
    <c:otherwise>
        <div class="panel">
            <table>
                <thead><tr><th scope="col">CD</th><th scope="col">Quantity</th><th scope="col">Price</th><th scope="col">Amount</th></tr></thead>
                <tbody>
                <c:forEach var="item" items="${cart.items}">
                    <tr>
                        <th scope="row"><c:out value="${item.product.description}" /></th>
                        <td>
                            <div class="actions">
                                <form action="${cartUrl}" method="post">
                                    <input type="hidden" name="action" value="update">
                    <input type="hidden" name="productCode" value="${item.product.code}">
                                    <input type="number" name="quantity" min="0" max="99" step="1" value="${item.quantity}"
                                           aria-label="Quantity for ${item.product.code}" required>
                                    <button type="submit">Update</button>
                                </form>
                                <form action="${cartUrl}" method="post">
                                    <input type="hidden" name="action" value="remove">
                    <input type="hidden" name="productCode" value="${item.product.code}">
                                    <button type="submit" class="secondary">Remove Item</button>
                                </form>
                            </div>
                        </td>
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
<nav class="actions">
    <a class="button secondary" href="${shop}">Continue Shopping</a>
    <c:if test="${not empty cart.items}"><a class="button" href="${checkoutUrl}">Checkout</a></c:if>
</nav>
<%@ include file="footer.jspf" %>
