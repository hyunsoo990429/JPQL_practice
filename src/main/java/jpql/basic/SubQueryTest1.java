package jpql.basic;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jpql.Member;
import jpql.Team;

import java.util.List;

public class SubQueryTest1 {

    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("hello");
        EntityManager em = emf.createEntityManager();

        EntityTransaction tx = em.getTransaction();
        tx.begin();

        try {

            Team team = new Team();
            team.setName("testTeam");
            em.persist(team);

            for (int i = 0; i < 100; i++) {
                Member member = new Member();
                member.setUsername("testMember" + i);
                member.setAge(i);
                em.persist(member);
            }


            em.flush();
            em.clear();

            String query = "select m from Member m where m.age > (select avg(m2.age) from Member m2)";
            List<Member> result1 = em.createQuery(query, Member.class)
                    .getResultList();

            for (Member member : result1) {
                System.out.println("member.getAge() = " + member.getAge());
            }

            String query2 = "select m from Member m where m.team = ANY (select t from Team t)";
            List<Member> result2 = em.createQuery(query2, Member.class)
                    .getResultList();

            for (Member member : result2) {
                System.out.println("member = " + member.getUsername());
            }

            tx.commit();
        } catch (Exception e) {
            tx.rollback();
        } finally {
            em.close();
        }

        emf.close();
    }
}
