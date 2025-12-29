//package sample;
//
//import java.util.Properties;
//
//import org.hibernate.Session;
//import org.hibernate.SessionFactory;
//import org.hibernate.Transaction;
//import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
//import org.hibernate.cfg.Configuration;
//import org.hibernate.cfg.Environment;
//import org.hibernate.service.ServiceRegistry;
//
//import jakarta.persistence.Column;
//import jakarta.persistence.Entity;
//import jakarta.persistence.EnumType;
//import jakarta.persistence.Enumerated;
//import jakarta.persistence.Id;
//import jakarta.persistence.Table;
//
//@Entity
//@Table(name = "student")
//class Student {
//	
//	@Id
//	@Column(name = "rollNo")
//	private Integer rollNumber;
//	
//	@Column(name = "name")
//	private String name;
//	
//	@Column(name = "percentage")
//	private Integer percentage;
//	
//	@Column(name = "status")
////	@Enumerated(EnumType.STRING)
//	private String status;
//	
//	public Student() {
//		super();
//	}
//	
//	public Student(Integer rollNumber, String name, Integer percentage, String status) {
//		super();
//		this.rollNumber = rollNumber;
//		this.name = name;
//		this.percentage = percentage;
//		this.status = status;
//	}
//	public Integer getRollNumber() {
//		return rollNumber;
//	}
//	public void setRollNumber(Integer rollNumber) {
//		this.rollNumber = rollNumber;
//	}
//	public String getName() {
//		return name;
//	}
//	public void setName(String name) {
//		this.name = name;
//	}
//	public Integer getPercentage() {
//		return percentage;
//	}
//	public void setPercentage(Integer percentage) {
//		this.percentage = percentage;
//	}
//
//	public String getStatus() {
//		return status;
//	}
//
//	public void setStatus(String status) {
//		this.status = status;
//	}
//	
//}
//
//public class EnumTest {
//	private static SessionFactory sessionFactory;
//	public static SessionFactory getSessionFactory() {
//		if(sessionFactory == null) {
//			try {
//				Configuration configuration = new Configuration();
//				Properties setting = new Properties();
//				setting.put(Environment.DRIVER, "com.mysql.cj.jdbc.Driver");
//				setting.put(Environment.URL, "jdbc:mysql://localhost:3306/test");
//				setting.put(Environment.USER, "root");
//				setting.put(Environment.PASS, "Password@123");
//				setting.put(Environment.DIALECT, "org.hibernate.dialect.MySQLDialect");
//				setting.put(Environment.SHOW_SQL, "true");
//				configuration.setProperties(setting);
//				configuration.addAnnotatedClass(Student.class);
//				ServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder()
//						.applySettings(configuration.getProperties()).build();
//				sessionFactory = configuration.buildSessionFactory(serviceRegistry);
//			}
//			catch (Exception e) {
//				// TODO: handle exception
//			}
//		}
//		return sessionFactory;
//	}
//
//	public static void main(String[] args) {
//        Session session = getSessionFactory().openSession();
//        Student student = new Student(11, "Yuvraj", 97, StatusV2.ACTIVE.getMessage());
//        System.out.println(StatusV2.valueOf("ACTIVE"));
//        Transaction transaction = session.beginTransaction();
//        session.persist(student);
//        transaction.commit();
//	}
//}
