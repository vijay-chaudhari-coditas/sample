package designpatterns.v2.singletone;

public class Client1 {
    public static void main(String[] args) {
        DBConnection dbConnection = DBConnection.getDbConnection("mysql");
    }
}
