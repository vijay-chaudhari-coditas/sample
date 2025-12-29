package designpatterns.v2.singletone;

public class DBConnection {
    private static DBConnection dbConnection;

    private DBConnection(String name) {
        System.out.println("Connection established to database.");
    }

    public static DBConnection getDbConnection(String name){
        if(dbConnection == null) {
            dbConnection = new DBConnection(name);
        }
        return dbConnection;
    }
}
