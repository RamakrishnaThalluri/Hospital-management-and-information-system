<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Inventory Management"/>
<c:set var="pageSubtitle" value="Track medicine and medical supply stock"/>
<c:set var="currentPage" value="inventory"/>
<%@ include file="layout/header.jspf" %>

<c:if test="${not empty error}"><div class="alert alert-error">${error}</div></c:if>

<div class="panel">
    <h3>Add Inventory Item</h3>
    <form action="${pageContext.request.contextPath}/inventory" method="post" class="form-grid">
        <input type="hidden" name="action" value="add">
        <div><label>Item Name</label><input name="itemName" required></div>
        <div><label>Category</label><input name="category" required></div>
        <div><label>Quantity</label><input type="number" name="quantity" required></div>
        <div><label>Unit Price</label><input type="number" step="0.01" name="unitPrice" required></div>
        <div><label>Supplier</label><input name="supplier"></div>
        <div><label>Expiry Date</label><input type="date" name="expiryDate"></div>
        <div><label>Reorder Level</label><input type="number" name="reorderLevel" value="10" required></div>
        <button type="submit">Add Item</button>
    </form>
</div>

<div class="panel">
    <h3>Inventory Stock Table</h3>
    <div class="table-wrap">
        <table>
            <thead>
            <tr>
                <th>Code</th><th>Name</th><th>Category</th><th>Qty</th><th>Unit Price</th><th>Supplier</th><th>Expiry</th><th>Reorder</th><th>Actions</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="i" items="${items}">
                <tr>
                    <td>${i.itemCode}</td>
                    <td>${i.itemName}</td>
                    <td>${i.category}</td>
                    <td>${i.quantity}</td>
                    <td>${i.unitPrice}</td>
                    <td>${i.supplier}</td>
                    <td>${i.expiryDate}</td>
                    <td>${i.reorderLevel}</td>
                    <td>
                        <div class="actions">
                            <form class="inline-form" action="${pageContext.request.contextPath}/inventory" method="post">
                                <input type="hidden" name="action" value="stock">
                                <input type="hidden" name="id" value="${i.id}">
                                <input type="number" name="quantity" value="${i.quantity}" min="0" required>
                                <button class="btn btn-warning" type="submit">Update Qty</button>
                            </form>
                            <form action="${pageContext.request.contextPath}/inventory" method="post">
                                <input type="hidden" name="action" value="delete">
                                <input type="hidden" name="id" value="${i.id}">
                                <button class="btn btn-danger" type="submit" onclick="return confirmDelete('Delete this item?')">Delete</button>
                            </form>
                        </div>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>
</div>

<%@ include file="layout/footer.jspf" %>
