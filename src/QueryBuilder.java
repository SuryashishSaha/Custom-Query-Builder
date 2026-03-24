import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class QueryBuilder {

    List<String> select = new ArrayList<>();
    String from;
    List<Query.Join> joins = new ArrayList<>();
    List<String> where = new ArrayList<>();
    List<String> groupBy = new ArrayList<>();
    List<String> orderBy = new ArrayList<>();

    private QueryBuilder copy() {
        QueryBuilder qb = new QueryBuilder();
        qb.select = new ArrayList<>(this.select);
        qb.from = this.from;
        qb.joins = new ArrayList<>(this.joins);
        qb.where = new ArrayList<>(this.where);
        qb.groupBy = new ArrayList<>(this.groupBy);
        qb.orderBy = new ArrayList<>(this.orderBy);
        return qb;
    }

    // SELECT
    public QueryBuilder select(String... columns) {
        QueryBuilder qb = copy();
        qb.select.addAll(Arrays.asList(columns));
        return qb;
    }

    // FROM
    public QueryBuilder from(String table) {
        QueryBuilder qb = copy();
        qb.from = table;
        return qb;
    }

    // WHERE
    public QueryBuilder where(String condition) {
        QueryBuilder qb = copy();
        qb.where.add(condition);
        return qb;
    }

    // JOIN
    public QueryBuilder join(String table, String condition) {
        return join(table, condition, "INNER");
    }

    public QueryBuilder join(String table, String condition, String type) {
        QueryBuilder qb = copy();
        qb.joins.add(new Query.Join(type.toUpperCase(), table, condition));
        return qb;
    }

    public QueryBuilder leftJoin(String table, String condition) {
        return join(table, condition, "LEFT");
    }

    // GROUP BY
    public QueryBuilder groupBy(String... columns) {
        QueryBuilder qb = copy();
        qb.groupBy.addAll(Arrays.asList(columns));
        return qb;
    }

    // ORDER BY
    public QueryBuilder orderBy(String... columns) {
        QueryBuilder qb = copy();
        qb.orderBy.addAll(Arrays.asList(columns));
        return qb;
    }

    // BUILD
    public Query build() {
        return new Query(this);
    }
}