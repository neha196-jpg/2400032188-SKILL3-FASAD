package com.hibernate.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.hibernate.entity.Product;
import com.hibernate.util.HibernateUtil;

public class HQLQueries {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        // 1️⃣ Sorting by Price Ascending
        System.out.println("Products sorted by price ASC");
        List<Product> list1 = session.createQuery(
                "from Product order by price asc", Product.class).list();

        list1.forEach(p -> System.out.println(p.getName() + " " + p.getPrice()));



        // 2️⃣ Sorting by Price Descending
        System.out.println("\nProducts sorted by price DESC");

        List<Product> list2 = session.createQuery(
                "from Product order by price desc", Product.class).list();

        list2.forEach(p -> System.out.println(p.getName() + " " + p.getPrice()));



        // 3️⃣ Sort by Quantity Highest First
        System.out.println("\nProducts sorted by quantity");

        List<Product> list3 = session.createQuery(
                "from Product order by quantity desc", Product.class).list();

        list3.forEach(p -> System.out.println(p.getName() + " Qty:" + p.getQuantity()));



        // 4️⃣ Pagination First 3 Products
        System.out.println("\nFirst 3 Products");

        Query<Product> query = session.createQuery("from Product", Product.class);
        query.setFirstResult(0);
        query.setMaxResults(3);

        List<Product> page1 = query.list();
        page1.forEach(p -> System.out.println(p.getName()));



        // 5️⃣ Pagination Next 3 Products
        System.out.println("\nNext 3 Products");

        query.setFirstResult(3);
        query.setMaxResults(3);

        List<Product> page2 = query.list();
        page2.forEach(p -> System.out.println(p.getName()));



        // 6️⃣ Count Total Products
        Long count = (Long) session.createQuery(
                "select count(*) from Product").uniqueResult();

        System.out.println("\nTotal Products = " + count);



        // 7️⃣ Count Products where quantity > 0
        Long countAvailable = (Long) session.createQuery(
                "select count(*) from Product where quantity > 0").uniqueResult();

        System.out.println("Available Products = " + countAvailable);



        // 8️⃣ Min and Max Price
        Object[] minmax = (Object[]) session.createQuery(
                "select min(price), max(price) from Product").uniqueResult();

        System.out.println("Min Price = " + minmax[0]);
        System.out.println("Max Price = " + minmax[1]);



        // 9️⃣ Group By Description
        System.out.println("\nGroup by Description");

        List<Object[]> group = session.createQuery(
                "select description, count(*) from Product group by description")
                .list();

        for (Object[] row : group) {
            System.out.println(row[0] + " : " + row[1]);
        }



        // 🔟 Price Range Filter
        System.out.println("\nProducts between 1000 and 20000");

        List<Product> range = session.createQuery(
                "from Product where price between 1000 and 20000",
                Product.class).list();

        range.forEach(p -> System.out.println(p.getName() + " " + p.getPrice()));



        // LIKE Queries

        // Names starting with M
        System.out.println("\nNames starting with M");

        List<Product> like1 = session.createQuery(
                "from Product where name like 'M%'", Product.class).list();

        like1.forEach(p -> System.out.println(p.getName()));



        // Names ending with e
        System.out.println("\nNames ending with e");

        List<Product> like2 = session.createQuery(
                "from Product where name like '%e'", Product.class).list();

        like2.forEach(p -> System.out.println(p.getName()));



        // Names containing 'top'
        System.out.println("\nNames containing 'top'");

        List<Product> like3 = session.createQuery(
                "from Product where name like '%top%'", Product.class).list();

        like3.forEach(p -> System.out.println(p.getName()));



        // Exact length 5
        System.out.println("\nNames with length 5");

        List<Product> like4 = session.createQuery(
                "from Product where length(name)=5", Product.class).list();

        like4.forEach(p -> System.out.println(p.getName()));



        session.close();
    }
}