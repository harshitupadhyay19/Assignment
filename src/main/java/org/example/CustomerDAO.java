package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.example.Customer;
import org.example.util.JPAUtil;

import java.util.List;

public class CustomerDAO {

    public void insertCustomer(Customer customer) {

        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        tx.begin();
        em.persist(customer);
        tx.commit();

        em.close();
    }

    public void updateCustomer(Customer customer) {

        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        tx.begin();
        em.merge(customer);
        tx.commit();

        em.close();
    }

    public void deleteCustomer(int id) {

        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        tx.begin();

        Customer c = em.find(Customer.class, id);
        if (c != null) {
            em.remove(c);
        }

        tx.commit();
        em.close();
    }

    public Customer getCustomerById(int id) {

        EntityManager em = JPAUtil.getEntityManager();
        Customer c = em.find(Customer.class, id);
        em.close();

        return c;
    }

    public List<Customer> getAllCustomers() {

        EntityManager em = JPAUtil.getEntityManager();

        List<Customer> list =
                em.createQuery("SELECT c FROM Customer c", Customer.class)
                        .getResultList();

        em.close();
        return list;
    }
    //ques4
    public Customer getCustomerByEmail(String email) {

        EntityManager em = JPAUtil.getEntityManager();

        Customer c = em.createQuery(
                        "SELECT c FROM Customer c WHERE c.email = :email",
                        Customer.class)
                .setParameter("email", email)
                .getResultList()
                .stream()
                .findFirst()
                .orElse(null);

        em.close();

        return c;
    }

}