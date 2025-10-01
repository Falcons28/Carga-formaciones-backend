package com.dn.formaciones.commons;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.Tuple;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;
import java.util.List;
import java.util.StringJoiner;

public abstract class APaginationUtils implements IPaginationUtils {

    @Autowired
    private EntityManager entityManager;

    @Override
    public PaginationModel setPaginationModelFilterSort(List<PropertyColumnMapper> mapFieldColumnTable,
            PaginationModel paginationModel) {

        paginationModel.getFilters().forEach(filter -> {

            mapFieldColumnTable.stream()
                    .filter(map -> map.getPropertyDto().equals(filter.getField()))
                    .findFirst()
                    .ifPresent(map -> {
                        filter.setColumnTable(
                                map.getColumnName() != null ? map.getColumnName() : filter.getColumnTable());
                        filter.setOperator(
                                map.getOperatorCustom() != null ? map.getOperatorCustom() : filter.getOperator());
                        filter.setType(map.getTypeClass() != null ? map.getTypeClass() : filter.getType());
                    });

        });

        paginationModel.getSorts().forEach(sort -> {

            mapFieldColumnTable.stream()
                    .filter(map -> map.getPropertyDto().equals(sort.getColName()))
                    .findFirst()
                    .ifPresent(map -> {
                        sort.setColumnTable(map.getColumnName() != null ? map.getColumnName() : sort.getColName());
                        sort.setType(map.getTypeClass() != null ? map.getTypeClass() : sort.getType());
                    });

        });

        return paginationModel;
    }

    @Override
    public Query setPaginationParamsFilter(Query query, List<FilterModel> filters) {
        if (filters != null && !filters.isEmpty()) {
            for (FilterModel filter : filters) {

                switch (filter.getType().toLowerCase()) {
                    case "long":
                        query.setParameter(filter.getField(), Long.parseLong(filter.getValue().toString()));
                        break;
                    case "integer":
                        // Handle Integer type
                        query.setParameter(filter.getField(), Integer.parseInt(filter.getValue().toString()));

                        break;
                    case "decimal":
                        // Handle Decimal type
                        query.setParameter(filter.getField(), Double.parseDouble(filter.getValue().toString()));
                        break;
                    case "date":

                        // Handle Date type
                        LocalDateTime dateValue = LocalDateTime.parse(filter.getValue().toString() + "T00:00:00");
                        query.setParameter(filter.getField(), dateValue);
                        break;
                    case "string":
                        // Handle String type
                        if (filter.getOperator().equalsIgnoreCase("LIKE")) {
                            query.setParameter(filter.getField(),
                                    "%" + filter.getValue().toString().toLowerCase() + "%");
                        } else {
                            query.setParameter(filter.getField(), filter.getValue().toString().toLowerCase());
                        }

                        break;

                    default:
                        query.setParameter(filter.getField(), filter.getValue().toString());
                        break;
                }

            }
        }

        return query;
    }

    @Override
    public String setPaginationStringFilter(List<FilterModel> filters) {
        StringJoiner joiner = new StringJoiner(" AND ", " WHERE ", "");

        if (filters != null && !filters.isEmpty()) {
            for (FilterModel filter : filters) {
                if (filter.getType().toLowerCase().equals("string")) {
                    joiner.add("lower(" + filter.getColumnTable() + ") " + filter.getOperator() + " :"
                            + filter.getField());
                } else {
                    joiner.add(filter.getColumnTable() + " " + filter.getOperator() + " :" + filter.getField());
                }
            }
        }
        return joiner.toString();
    }

    @SuppressWarnings("unchecked")
    @Override
    public TupleCount getTupleCount(List<PropertyColumnMapper> propertyColumnMappers,
            String stringQuery,
            String stringqueryCount,
            PaginationModel paginationModel) {

        PaginationModel paginationModelUpdate = this.setPaginationModelFilterSort(propertyColumnMappers,
                paginationModel);
        String stringQueryFilter = this.setPaginationStringFilter(paginationModelUpdate.getFilters());

        if (stringQueryFilter.length() > 7) {
            stringQuery = stringQuery + stringQueryFilter;
            stringqueryCount = stringqueryCount + stringQueryFilter;
        }

        var pageNumber = paginationModelUpdate.getPageNumber();
        var rowsPerPage = paginationModelUpdate.getRowsPerPage();

        String stringSort = this.setPaginationStringSort(paginationModelUpdate.getSorts());

        if (stringSort.length() > 10) {
            stringQuery += stringSort;
        }

        // stringQuery += " ORDER BY p.id_party_type DESC LIMIT " + rowsPerPage + "
        // OFFSET " + (pageNumber * rowsPerPage);
        stringQuery += " limit " + rowsPerPage + " OFFSET " + (pageNumber * rowsPerPage);

        Query querySelect = entityManager.createNativeQuery(stringQuery, Tuple.class);
        Query queryCount = entityManager.createNativeQuery(stringqueryCount);

        querySelect = this.setPaginationParamsFilter(querySelect, paginationModelUpdate.getFilters());
        queryCount = this.setPaginationParamsFilter(queryCount, paginationModelUpdate.getFilters());

        List<Tuple> resultSet = querySelect.getResultList();
        Long total = (Long) queryCount.getSingleResult();

        return new TupleCount(resultSet, total);
    }

    @Override
    public String setPaginationStringSort(List<SortModel> sortModels) {
        if (sortModels != null && !sortModels.isEmpty()) {
            StringJoiner joiner = new StringJoiner(", ", " ORDER BY ", "");
            for (SortModel sort : sortModels) {
                if (sort.getType().toLowerCase().equals("string")) {
                    joiner.add("lower(" + sort.getColumnTable() + ")  " + sort.getDirection());
                } else if (sort.getType().toLowerCase().equals("date")) {
                    joiner.add("cast(" + sort.getColumnTable() + " as timestamp)  " + sort.getDirection());
                } else if (sort.getType().toLowerCase().equals("integer")
                        || sort.getType().toLowerCase().equals("long")) {
                    joiner.add(sort.getColumnTable() + "  " + sort.getDirection());
                } else {
                    // Default case for other types
                    joiner.add("lower(" + sort.getColumnTable() + ")  " + sort.getDirection());
                }
            }
            return joiner.toString();
        }
        return "";
    }
}
