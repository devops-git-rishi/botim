#Hi it's a sample file
#Sample java related file
#simple java code
public class DBUtils {

    public static void connectDatabase(String dbName) {
        System.out.println("Connecting to database: " + dbName);
        // Imagine JDBC connection code here
    }

    public static void disconnectDatabase(String dbName) {
        System.out.println("Disconnecting from database: " + dbName);
    }

    public static void main(String[] args) {
        connectDatabase("FacebookDB");
        disconnectDatabase("FacebookDB");
    }
}

