package jpql.basic;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jpql.Member;
import jpql.Team;

import java.util.List;

public class JoinTest2 {

    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("hello");
        EntityManager em = emf.createEntityManager();

        EntityTransaction tx = em.getTransaction();
        tx.begin();

        try {

            Team team = new Team();
            team.setName("testTeam");
            em.persist(team);

            Member member = new Member();
            member.setUsername("testMember");
            member.setAge(1);
            member.setTeam(team);
            em.persist(member);


            em.flush();
            em.clear();

            List<Member> result1 = em.createQuery("select m from Member m left join m.team t on t.name = 'testTeam'", Member.class)
                    .getResultList();


            tx.commit();
        } catch (Exception e) {
            tx.rollback();
        } finally {
            em.close();
        }

        emf.close();
    }
}
