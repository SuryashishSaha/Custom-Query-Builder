Query q4 = new QueryBuilder()
                .select("u.name", "SUM(o.amount)")
                .from("users u")
                .leftJoin("orders o", "u.id = o.user_id")
                .groupBy("u.name")
                .orderBy("u.name")
                .build();

- Output :  SELECT u.name, SUM(o.amount)
            FROM users u
            LEFT JOIN orders o ON u.id = o.user_id
            GROUP BY u.name
            ORDER BY u.name
