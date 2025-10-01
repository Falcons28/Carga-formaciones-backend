package com.dn.formaciones.commons;

import jakarta.persistence.Query;

import java.util.List;

public interface IPaginationUtils {

    /**
     * Este metodo sirve para actualizar el filtro de la paginación
     * con los mapeos de campos a columnas proporcionados.
     * Updates the pagination model with the provided field-column mappings.
     *
     * @param mapFieldColumnTable List of PropertyColumnMapper objects that map
     *                            fields to columns.
     * @param paginationModel     The PaginationModel to be updated.
     * @return Updated PaginationModel with filters set according to the mappings.
     */
    PaginationModel setPaginationModelFilterSort(List<PropertyColumnMapper> mapFieldColumnTable,
            PaginationModel paginationModel);

    /**
     * Generates a pagination string query based on the provided filters.
     *
     * @param filters List of FilterModel objects representing the filters to be
     *                applied.
     * @return A string representing the pagination query with filters applied.
     */
    String setPaginationStringFilter(List<FilterModel> filters);

    /**
     * Generates a pagination string query based on the provided sort models.
     *
     * @param sortModels List of SortModel objects representing the sorting
     *                   criteria.
     * @return A string representing the pagination query with sorting applied.
     */
    String setPaginationStringSort(List<SortModel> sortModels);

    /**
     * Applies the filters to the provided query.
     *
     * @param query   The Query object to which the filters will be applied.
     * @param filters List of FilterModel objects representing the filters to be
     *                applied.
     * @return The Query object with the filters applied.
     */
    Query setPaginationParamsFilter(Query query, List<FilterModel> filters);

    /**
     * Generates a string query for pagination.
     *
     * @return A string representing the base query for pagination.
     */
    TupleCount getTupleCount(List<PropertyColumnMapper> propertyColumnMappers, String stringQuery,
            String stringqueryCount, PaginationModel paginationModel);;

}
