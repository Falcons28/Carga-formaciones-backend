package com.dn.formaciones.commons;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

/**
 * Utility class for handling projections in specifications.
 * This class provides methods to execute queries with dynamic projections.
 * Ejemplo de uso:
 * 
 * String selectClause = "new com.think.mcsv_party.dto.PartyWithTypeDto(p.id,
 * pt.partyTypeDescription, u.username)";
 * String joinClause = "JOIN p.partyType pt JOIN p.user u";
 * Map<String, Object> filters = new HashMap<>();
 * filters.put("pt.partyTypeDescription", "Cliente");
 * filters.put("u.username", "carlos");
 *
 * Pageable pageable = PageRequest.of(0, 10);
 *
 * Page<PartyWithTypeDto> page =
 * specificationProjectionUtil.findAllWithProjection(
 * PartyEntity.class,
 * selectClause,
 * joinClause,
 * filters,
 * pageable,
 * PartyWithTypeDto.class
 * );
 */

/*
 * 
 * Ejemplo de filtros:
 * Map<String, Object> filtersMap = new HashMap<>();
 * filtersMap.put("idPartyType", Map.of("maperWith", "p.idPartyType","operator",
 * ""));
 * filtersMap.put("partyDescription", Map.of("maperWith",
 * "p.party_description","operator", "LIKE"));
 * filtersMap.put("createdAt", Map.of("maperWith", "p.createdAt","operator",
 * ">="));
 */

@Component
public class SpecificationProjectionUtil<T> {

    @PersistenceContext
    private EntityManager entityManager;

    @SuppressWarnings("unchecked")
    public <R> PageImpl<R> findAllWithProjection(
            Class<T> entityClass,
            String selectClause, // Ejemplo: "new com.think.mcsv_party.dto.PartyWithTypeDto(p.id,
                                 // pt.partyTypeDescription, u.username)"
            String joinClause, // Ejemplo: "JOIN p.partyType pt JOIN p.user u"
            Map<String, Object> filters, // Ejemplo: Map con los filtros dinámicos
            Map<String, Object> filtersMap,
            Map<String, Object> sorts,
            Pageable pageable,
            Class<R> resultClass) {
        StringBuilder whereClause = new StringBuilder();
        StringBuilder orderByClause = new StringBuilder();

        if (filters != null && !filters.isEmpty()) {
            whereClause.append("WHERE ");
            int i = 0;

            // filtersMap.put("idPartyType", Map.of("maperWith", "p.idPartyType","operator",
            // ""));

            for (String key : filters.keySet()) {
                if (i > 0)
                    whereClause.append(" AND ");

                // el key buscar en filtersMap si existe, si existe usar el columnName, si no
                // existe usar el key
                boolean keyMap = filtersMap.containsKey(key);
                String keyColumn = key;
                String operator = "=";
                String instanceOf = "String";
                if (keyMap) {

                    Map<String, Object> filterData = (Map<String, Object>) filtersMap.get(key);
                    keyColumn = filterData.get("columnName").toString();
                    operator = filterData.get("operator").toString().toLowerCase();
                    instanceOf = filterData.get("instanceof") != null ? filterData.get("instanceof").toString()
                            : "String";

                    switch (operator) {

                        case "=":
                            if (instanceOf.toLowerCase().equals("string")) {
                                whereClause.append("lower(" + keyColumn + ")").append(" ").append(operator).append(" :")
                                        .append(key.replace(".", "_"));
                            } else {
                                whereClause.append(keyColumn).append(" ").append(operator).append(" :")
                                        .append(key.replace(".", "_"));
                            }
                            break;

                        case "like":
                            whereClause.append("lower(" + keyColumn + ")").append(" ").append(operator).append(" :")
                                    .append(key.replace(".", "_"));
                            break;

                        default:
                            whereClause.append(keyColumn).append(" ").append(operator).append(" :")
                                    .append(key.replace(".", "_"));
                            break;
                    }

                }

                i++;
            }
        }

        if (sorts != null) {
            int i = 0;
            String direction = "ASC"; // Default direction
            for (var map : sorts.entrySet()) {
                String key = map.getKey();

                boolean keyMap = filtersMap.containsKey(key);
                if (keyMap) {
                    if (i == 0)
                        orderByClause.append("ORDER BY ");

                    if (i > 0)
                        orderByClause.append(", ");

                    Map<String, Object> sortData = (Map<String, Object>) filtersMap.get(key);
                    String columnName = sortData.get("columnName").toString();
                    direction = map.getValue().toString().toUpperCase();
                    orderByClause.append(columnName).append(" ").append(direction);
                }

                i++;
            }

        }

        String jpql = "SELECT " + selectClause + " FROM " + entityClass.getSimpleName() + " p "
                + (joinClause != null ? joinClause + " " : "")
                + (whereClause != null ? whereClause + " " : "")
                + (orderByClause != null ? orderByClause + " " : "");

        TypedQuery<R> query = entityManager.createQuery(jpql, resultClass);
        if (filters != null) {
            for (Map.Entry<String, Object> entry : filters.entrySet()) {

                // el key buscar en filtersMap si existe, si existe usar el columnName, si no
                // existe usar el key
                String key = entry.getKey();
                boolean keyMap = filtersMap.containsKey(key);

                if (keyMap) {
                    Map<String, Object> filterData = (Map<String, Object>) filtersMap.get(key);
                    String operator = filterData.get("operator").toString().toLowerCase();
                    switch (operator) {
                        case "=":
                            if (entry.getValue() instanceof String) {
                                query.setParameter(entry.getKey().replace(".", "_"),
                                        entry.getValue().toString().toLowerCase());
                            } else {
                                query.setParameter(entry.getKey().replace(".", "_"), entry.getValue());
                            }
                            break;
                        case "like":
                            query.setParameter(entry.getKey().replace(".", "_"),
                                    "%" + entry.getValue().toString().toLowerCase() + "%");
                            break;
                        case "date":
                            query.setParameter(entry.getKey().replace(".", "_"), entry.getValue());
                            break;
                        default:
                            break;
                    }
                } else {
                    query.setParameter(entry.getKey().replace(".", "_"), entry.getValue());

                }

            }
        }

        // query = entityManager.createQuery(jpql, resultClass);
        query.setFirstResult((int) pageable.getOffset());
        query.setMaxResults(pageable.getPageSize());

        List<R> resultList = query.getResultList();

        // Conteo total
        String countJpql = "SELECT COUNT(p) FROM " + entityClass.getSimpleName() + " p "
                + (joinClause != null ? joinClause + " " : "")
                + whereClause;
        TypedQuery<Long> countQuery = entityManager.createQuery(countJpql, Long.class);
        if (filters != null) {

            for (Map.Entry<String, Object> entry : filters.entrySet()) {

                countQuery.setParameter(entry.getKey().replace(".", "_"), entry.getValue());
            }
        }
        Long total = countQuery.getSingleResult();

        return new PageImpl<>(resultList, pageable, total);
    }

}
