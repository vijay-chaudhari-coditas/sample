/**
 * Configuration class for Xealth Integration
 * Contains all configuration constants and settings
 */
public class XealthConfig {
    
    // API URLs
    public static final String XEALTH_AUTH_URL = "https://auth-sandbox.xealth.io/oauth2/token";
    public static final String XEALTH_API_URL = "https://api-sandbox.xealth.io/v2/partner/read/order";
    
    // Credentials (TODO: Move to properties file or environment variables)
    public static final String CLIENT_ID = "your_client_id";
    public static final String CLIENT_SECRET = "your_client_secret";
    
    // Timeout settings (in milliseconds)
    public static final int CONNECT_TIMEOUT = 10000; // 10 seconds
    public static final int READ_TIMEOUT = 30000; // 30 seconds
    
    // Retry settings
    public static final int MAX_RETRIES = 3;
    public static final int RETRY_DELAY_MS = 1000; // Base delay for exponential backoff
    
    // Sample data file path (for testing)
    public static final String SAMPLE_DATA_FILE = "sample-data.json";
    
    // Date/Time formats
    public static final String DATE_FORMAT = "MM/dd/yyyy";
    public static final String TIME_FORMAT = "hh:mm a";
    
    // HTTP headers
    public static final String CONTENT_TYPE_FORM_URLENCODED = "application/x-www-form-urlencoded";
    public static final String CONTENT_TYPE_JSON = "application/json";
    public static final String ACCEPT_JSON = "application/json";
    
    // OAuth2 settings
    public static final String GRANT_TYPE_CLIENT_CREDENTIALS = "client_credentials";
    public static final String TOKEN_TYPE_BEARER = "Bearer";
    
    // Error messages
    public static final String ERROR_TOKEN_NULL = "Token cannot be null or empty";
    public static final String ERROR_RESPONSE_EMPTY = "Empty response from API";
    public static final String ERROR_INVALID_TOKEN_FORMAT = "Invalid token format";
    public static final String ERROR_MISSING_REQUIRED_FIELDS = "Missing required fields in response";
    
    // Success messages
    public static final String SUCCESS_TOKEN_OBTAINED = "Successfully obtained Xealth token";
    public static final String SUCCESS_DATA_FETCHED = "Successfully fetched appointment data";
    public static final String SUCCESS_DATA_PROCESSED = "Successfully processed appointment data";
    
    // Private constructor to prevent instantiation
    private XealthConfig() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}

