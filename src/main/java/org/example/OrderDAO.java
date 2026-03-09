package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.example.Order;
import org.example.util.JPAUtil;

public class OrderDAO {

    public void updateOrder(Order order) {

        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        tx.begin();
        em.merge(order);
        tx.commit();

        em.close();
    }

    public Order getOrderById(int id) {

        EntityManager em = JPAUtil.getEntityManager();

        Order order = em.find(Order.class, id);

        em.close();

        return order;
    }
}