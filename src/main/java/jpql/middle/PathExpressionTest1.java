package jpql.middle;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jpql.Member;
import jpql.Team;
import jpql.basic.MemberDto;

import java.util.Collection;
import java.util.List;

public class PathExpressionTest1 {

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
            member.setUsername("관리자1");
            member.setAge(1);
            em.persist(member);

            Member member2 = new Member();
            member2.setUsername("관리자2");
            member2.setAge(1);
            em.persist(member2);

            em.flush();
            em.clear();


            String query = "select m.username from Member m";
            List<Member> result = em.createQuery(query, Member.class)
                    .getResultList();

            String query2 = "select m.team from Member m";
            List<Member> result2 = em.createQuery(query2, Member.class)
                    .getResultList();

            String query3 = "select t.members from Team t";
            Collection result3 = em.createQuery(query3, Collection.class)
                    .getResultList();

            String query4 = "select m.username from Team t join t.members m";
            Collection result4 = em.createQuery(query4, Collection.class)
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
