import java.util.*;
import java.util.stream.Collectors;

// Custom Exception
class QueryValidationException extends RuntimeException {
    public QueryValidationException(String message) {
        super(message);
    }
}

// Immutable Query Class
final class Query {
    private final List<String> select;
    private final String from;
    private final List<Join> joins;
    private final List<String> where;
    private final List<String> groupBy;
    private final List<String> orderBy;

    public Query(QueryBuilder builder) {
        this.select = List.copyOf(builder.select);
        this.from = builder.from;
        this.joins = List.copyOf(builder.joins);
        this.where = List.copyOf(builder.where);
        this.groupBy = List.copyOf(builder.groupBy);
        this.orderBy = List.copyOf(builder.orderBy);

        validate();
    }

    private void validate() {
        if (select.isEmpty()) {
            throw new QueryValidationException("SELECT clause is required");
        }

        if (from == null || from.isEmpty()) {
            throw new QueryValidationException("FROM clause is required");
        }

        for (String col : orderBy) {
            if (!select.contains(col) && !groupBy.contains(col)) {
                throw new QueryValidationException(
                        "ORDER BY column '" + col + "' must be in SELECT or GROUP BY"
                );
            }
        }
    }

    @Override
    public String toString() {
        StringBuilder query = new StringBuilder();

        query.append("SELECT ").append(String.join(", ", select));
        query.append(" FROM ").append(from);

        for (Join j : joins) {
            query.append(" ")
                    .append(j.type)
                    .append(" JOIN ")
                    .append(j.table)
                    .append(" ON ")
                    .append(j.condition);
        }

        if (!where.isEmpty()) {
            query.append(" WHERE ").append(String.join(" AND ", where));
        }

        if (!groupBy.isEmpty()) {
            query.append(" GROUP BY ").append(String.join(", ", groupBy));
        }

        if (!orderBy.isEmpty()) {
            query.append(" ORDER BY ").append(String.join(", ", orderBy));
        }

        return query.toString();
    }

    // Inner Join Class
    static class Join {
        final String type;
        final String table;
        final String condition;

        Join(String type, String table, String condition) {
            this.type = type;
            this.table = table;
            this.condition = condition;
        }
    }

}