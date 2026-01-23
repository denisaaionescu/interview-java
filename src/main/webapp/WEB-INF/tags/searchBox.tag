<%@ attribute name="placeholder" required="false" %>
<%@ attribute name="searchValue" required="false" %>

<script src="${pageContext.request.contextPath}/scripts/searchBox.js"></script>

<div class="search-box">
    <img src="${pageContext.request.contextPath}/assets/search.png" alt="" class="search-icon">
    <input
            type="text"
            name="searchValue"
            value="${searchValue}"
            id="search-input"
            class="search-input"
            placeholder="${not empty placeholder ? placeholder : 'Search...'}"
            autocomplete="off"
    >
</div>