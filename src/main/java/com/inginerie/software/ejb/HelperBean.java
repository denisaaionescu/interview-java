package com.inginerie.software.ejb;

import jakarta.ejb.Stateless;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

@Stateless
public class HelperBean {

    private static final Logger LOG = Logger.getLogger(HelperBean.class.getName());

    /**
     * Filters a generic list of objects by searching for a specific string across multiple fields.
     * <p>
     * This utility uses Java Reflection to dynamically access field values at runtime.
     * The search is case-insensitive and performs a partial match (contains).
     * </p>
     *
     * @param <T>         The type of objects in the list.
     * @param fullList    The original list of objects to be filtered.
     * @param fieldNames  A list of field names (attributes) to be scanned for the search value.
     * @param searchValue The string to search for within the specified fields.
     * @return            A new list containing objects that have at least one field matching the search criteria.
     */
    public <T> List<T> getFilteredList(List<T> fullList, List<String> fieldNames, String searchValue) {
        LOG.info("Filtering list with search value: " + searchValue);

        List<T> filteredList = new ArrayList<>();

        if (searchValue == null || searchValue.isEmpty()) {
            return fullList;
        }

        String search = searchValue.toLowerCase();

        for (T obj: fullList) {
            for (String fieldName : fieldNames) {
//            reflection to get field value
                try {
                    Field field = obj.getClass().getDeclaredField(fieldName);
                    field.setAccessible(true);
                    Object value = field.get(obj);
                    if (value != null && value.toString().toLowerCase().contains(search)) {
                        filteredList.add(obj);
                        break;
                    }
                }
                catch (NoSuchFieldException | SecurityException | IllegalArgumentException | IllegalAccessException ex) {
                    LOG.severe("Error accessing field " + fieldNames + ": " + ex.getMessage());
                }
            }
        }
        return filteredList;
    }

    /**
     * Extracts a specific subset (page) of data from a complete list based on pagination parameters.
     * <p>
     * This method calculates the starting and ending indices using a 1-based page index.
     * It includes safety checks to prevent IndexOutOfBoundsException by returning an
     * empty list if the requested page is beyond the list size, and by capping the
     * end index at the list's maximum size.
     * </p>
     *
     * @param fullList     The complete list of objects to be paginated.
     * @param currentPage  The 1-based index of the page to retrieve (e.g., 1, 2, 3).
     * @param itemsPerPage The number of items to be displayed per page.
     * @return             A sublist representing the requested page, or an empty list if the page is out of range.
     */
    public <T> List<T> getPaginatedList(List<T> fullList, int currentPage, int itemsPerPage) {
        LOG.info("Paginating list for page " + currentPage + " with " + itemsPerPage + " items per page.");

        if (currentPage < 1) {
            currentPage = 1;
        }

        int fromIndex = (currentPage - 1) * itemsPerPage;
        if (fromIndex >= fullList.size()) {
            return new ArrayList<>();
        }

        int toIndex = Math.min(fromIndex + itemsPerPage, fullList.size());
        return fullList.subList(fromIndex, toIndex);
    }

    public int calculateTotalPages(int totalItems, int itemsPerPage) {
        if (itemsPerPage <= 0) {
            throw new IllegalArgumentException("Items per page must be greater than zero.");
        }
        return Math.max(1, (int) Math.ceil((double) totalItems / itemsPerPage));
    }
}
