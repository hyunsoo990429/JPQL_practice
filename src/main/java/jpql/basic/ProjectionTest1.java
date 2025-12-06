package jpql.basic;

import jakarta.persistence.*;
import jpql.Member;

import java.util.List;

public class ProjectionTest1 {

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

            em.flush();
            em.clear();

            List<Member> result = em.createQuery("select m from Member m", Member.class)
                    .getResultList();

            Member findMember = result.get(0);
            findMember.setAge(20);

            List resultList = em.createQuery("select m.username, m.age from Member m")
                    .getResultList();

//            List<Object[]> resultList = em.createQuery("select m.username, m.age from Member m")
//                    .getResultList();

            Object o = resultList.get(0);
            Object[] results = (Object[]) o;
            System.out.println("results[0] = " + results[0]);
            System.out.println("results[1] = " + results[1]);

            tx.commit();
        } catch (Exception e) {
            tx.rollback();
        } finally {
            em.close();
        }

        emf.close();
    }
}
