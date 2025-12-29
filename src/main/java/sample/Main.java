//package sample;
//
//import java.io.FileInputStream;
//import java.nio.charset.Charset;
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.SQLException;
//import java.text.Normalizer;
//import java.text.ParseException;
//import java.text.SimpleDateFormat;
//import java.time.LocalDate;
//import java.time.LocalDateTime;
//import java.time.ZoneId;
//import java.time.format.DateTimeFormatter;
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.Date;
//import java.util.Formatter;
//import java.util.List;
//import java.util.Random;
//import java.util.TimeZone;
//import java.util.regex.Matcher;
//import java.util.regex.Pattern;
//
//import org.apache.commons.lang3.StringEscapeUtils;
//import org.hibernate.Session;
//import org.hibernate.Transaction;
//
//import com.google.auth.oauth2.GoogleCredentials;
//import com.google.auth.oauth2.ServiceAccountCredentials;
//import com.google.cloud.sql.mysql.SocketFactory;
//import com.google.gson.Gson;
//import com.google.protobuf.ByteString;
//
//
//class ActivityEventDto {
//	private String resource;
//	private String eventType;
//	private String eventSubType;
//	private String accountSlug;
//	private Long accountId;
//	private String actor;
//	private String version;
//	private Object responseData;
//	
//	public ActivityEventDto() {
//		super();
//		// TODO Auto-generated constructor stub
//	}
//
//	public ActivityEventDto(String resource, String eventType, String eventSubType, String accountSlug, Long accountId,
//			String actor, String version, Object responseData) {
//		super();
//		this.resource = resource;
//		this.eventType = eventType;
//		this.eventSubType = eventSubType;
//		this.accountSlug = accountSlug;
//		this.accountId = accountId;
//		this.actor = actor;
//		this.version = version;
//		this.responseData = responseData;
//	}
//
//	public String getResource() {
//		return resource;
//	}
//
//	public void setResource(String resource) {
//		this.resource = resource;
//	}
//
//	public String getEventType() {
//		return eventType;
//	}
//
//	public void setEventType(String eventType) {
//		this.eventType = eventType;
//	}
//
//	public String getEventSubType() {
//		return eventSubType;
//	}
//
//	public void setEventSubType(String eventSubType) {
//		this.eventSubType = eventSubType;
//	}
//
//	public String getAccountSlug() {
//		return accountSlug;
//	}
//
//	public void setAccountSlug(String accountSlug) {
//		this.accountSlug = accountSlug;
//	}
//
//	public Long getAccountId() {
//		return accountId;
//	}
//
//	public void setAccountId(Long accountId) {
//		this.accountId = accountId;
//	}
//
//	public String getActor() {
//		return actor;
//	}
//
//	public void setActor(String actor) {
//		this.actor = actor;
//	}
//
//	public String getVersion() {
//		return version;
//	}
//
//	public void setVersion(String version) {
//		this.version = version;
//	}
//
//	public Object getResponseData() {
//		return responseData;
//	}
//
//	public void setResponseData(Object responseData) {
//		this.responseData = responseData;
//	}
//
//}
//
//
//public class Main {
//	
//	
//	public static void pullHistoricOrders(String startDate, String endDate) {
//		DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
//		LocalDate startLocalDate = LocalDate.parse(startDate, dateTimeFormatter);
//		LocalDate endLocalDate = LocalDate.parse(endDate, dateTimeFormatter);
//		LocalDate currentDate = startLocalDate;
//		currentDate.lengthOfMonth();
//		while(!currentDate.isAfter(endLocalDate) || currentDate.isEqual(endLocalDate)) {
//			LocalDate nextDate = currentDate.plusDays(4);
//			if(nextDate.isEqual(endLocalDate) || nextDate.isBefore(endLocalDate)) {
//				System.out.println(currentDate + " " + nextDate);
//			}
//			currentDate = nextDate.plusDays(1);
//		}
//		if(endLocalDate.lengthOfMonth() == 31) {
//			System.out.println(endDate + " " + endDate);
//		}
//		
//	}
//	
//    public static String removeEmojis(String input) {
//        // Define a regular expression pattern to match emojis
//        Pattern emojiPattern = Pattern.compile("[\\x{1F600}-\\x{1F64F}\\x{1F300}-\\x{1F5FF}\\x{1F680}-\\x{1F6FF}\\x{1F700}-\\x{1F77F}\\x{1F780}-\\x{1F7FF}\\x{1F800}-\\x{1F8FF}\\x{1F900}-\\x{1F9FF}\\x{1FA00}-\\x{1FA6F}\\x{1FA70}-\\x{1FAFF}\\x{1FAB0}-\\x{1FABF}\\x{2B50}]");
//
//        // Use a Matcher to find and replace emojis in the input string
//        Matcher emojiMatcher = emojiPattern.matcher(input);
//        String cleanedString = emojiMatcher.replaceAll("");
//
//        return cleanedString;
//    }
//    
//    private static Random random = new Random();
//    
//    //Method to generate a unique 8 digit number
//    public static String generateUniqueNumber() {
//        long timestamp = System.currentTimeMillis();
//
//        // Generate a random number between 0 and 99999999 (inclusive)
//        int randomNumber = random.nextInt(100000000);
//
//        // Combine timestamp and random number
//        String uniqueNumber = String.format("%013d%08d", timestamp, randomNumber);
//
//        // Take the last 8 digits
//        uniqueNumber = uniqueNumber.substring(uniqueNumber.length() - 8);
//
//        return uniqueNumber;
//    }
//    public static void main(String[] args) {
//        Session session = HibernateUtil.getSessionFactory().openSession();
//        Student student = new Student(11, "Yuvraj", 97, StatusV2.ACTIVE.getMessage());
//        Transaction transaction = session.beginTransaction();
//        session.save(student);
//        transaction.commit();
//    }
//    	
//}
