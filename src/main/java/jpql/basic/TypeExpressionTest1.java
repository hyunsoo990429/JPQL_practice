package jpql.basic;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jpql.Member;
import jpql.MemberType;
import jpql.Team;

import java.util.List;

public class TypeExpressionTest1 {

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
            member.setUsername("testTeam");
            member.setAge(1);
            member.setMemberType(MemberType.ADMIN);
            member.setTeam(team);
            em.persist(member);

            em.flush();
            em.clear();

//            String query = "select m.username, 'HELLO', TRUE From Member m" +
//                           " where m.memberType = jpql.MemberType.ADMIN";

            String query = "select m.username, 'HELLO', TRUE From Member m" +
                    " where m.memberType = :usertype";

            List<Object[]> result = em.createQuery(query)
                    .setParameter("usertype", MemberType.ADMIN)
                    .getResultList();

            for (Object[] objects : result) {
                System.out.println("objects[0] = " + objects[0]);
                System.out.println("objects[1] = " + objects[1]);
                System.out.println("objects[2] = " + objects[2]);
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
