package jpql.basic;


import jakarta.persistence.*;
import jpql.Member;

import java.util.List;

public class BasicTest1 {

    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("hello");
        EntityManager em = emf.createEntityManager();

        EntityTransaction tx = em.getTransaction();
        tx.begin();

        try {

            Member member = new Member();
            member.setUsername("testMember");
            member.setAge(1);
            em.persist(member);

            TypedQuery<Member> query1 = em.createQuery("select m from Member m", Member.class);
            Query query2 = em.createQuery("select m from Member m where m.age = :age");
            Query query3 = em.createQuery("select m.username, m.age from Member m");

            List<Member> resultList = query1.getResultList();
            Member singleResult = query1.getSingleResult();

            query2.setParameter("age", 1);
            Member singleResult2 = (Member) query2.getSingleResult();
            System.out.println("singleResult2 = " + singleResult2.getUsername());

            tx.commit();
        } catch (Exception e) {
            tx.rollback();
        } finally {
            em.close();
        }

        emf.close();
    }
}
