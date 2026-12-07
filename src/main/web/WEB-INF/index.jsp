<%@ include file="header.jspf" %>
<h1>CD List</h1>
<div class="panel">
    <table>
        <thead><tr><th scope="col">Description</th><th scope="col" class="money">Price</th><th scope="col" aria-label="Action"></th></tr></thead>
        <tbody>
        <c:forEach var="item" items="${products}">
            <tr>
                <th scope="row"><c:out value="${item.description}" /></th>
                <td class="money">${item.priceCurrencyFormat}</td>
                <td><form action="${cartUrl}" method="post">
                    <input type="hidden" name="action" value="add">
                    <input type="hidden" name="productCode" value="${item.code}">
                    <button type="submit">Add To Cart</button>
                </form></td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>
<c:if test="${not empty sessionScope.cart.items}">
    <p><a href="${cartUrl}">View Cart</a></p>
</c:if>
<%@ include file="footer.jspf" %>
