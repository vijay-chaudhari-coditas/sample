//package sample;
//
//import java.util.List;
//
//import org.hibernate.Session;
//import org.hibernate.Transaction;
//
//
//
//public class StudentDao {
//	public List<Student> getStudents() {
//		Transaction transaction = null;
//		try(Session session = HibernateUtil.getSessionFactory().openSession()) {
////			transaction = session.beginTransaction();
//			return session.createQuery("select * from student", Student.class).list();
////			transaction.commit();
//		}
//	}
//	
//	public void addStudent(Student student) {
//		Transaction transaction = null;
//		try(Session session = HibernateUtil.getSessionFactory().openSession()) {
//			transaction = session.beginTransaction();
//			session.persist(student);
//			transaction.commit();
//		}
//	}
//	
//}
