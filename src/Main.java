//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Query q4 = new QueryBuilder()
                .from("users u")
                .leftJoin("orders o", "u.id = o.user_id")
                .groupBy("u.name")
                .orderBy("u.name")
                .select("u.name", "SUM(o.amount)")
                .build();

        System.out.println(q4);
            }
}

