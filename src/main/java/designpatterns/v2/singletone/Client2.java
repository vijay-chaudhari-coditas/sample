package designpatterns.v2.singletone;

public class Client2 {
    public static void main(String[] args) {
        DBConnection dbConnection = DBConnection.getDbConnection("mysql");
    }
}
