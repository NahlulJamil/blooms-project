package blooms.config;

import com.mysql.cj.jdbc.MysqlDataSource;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * Konfigurasi koneksi database MySQL.
 *
 * Nilai default dapat ditimpa lewat environment variable:
 * BLOOMS_DB_URL, BLOOMS_DB_USER, BLOOMS_DB_PASSWORD.
 */
public final class Koneksi {

    private static final String DEFAULT_URL =
            "jdbc:mysql://localhost:3306/blooms"
            + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Jakarta";
    private static final String DEFAULT_USER = "root";
    private static final String DEFAULT_PASSWORD = "";

    private static final MysqlDataSource DATA_SOURCE = buatDataSource();

    private Koneksi() {
    }

    private static MysqlDataSource buatDataSource() {
        MysqlDataSource dataSource = new MysqlDataSource();
        dataSource.setUrl(env("BLOOMS_DB_URL", DEFAULT_URL));
        dataSource.setUser(env("BLOOMS_DB_USER", DEFAULT_USER));
        dataSource.setPassword(env("BLOOMS_DB_PASSWORD", DEFAULT_PASSWORD));
        return dataSource;
    }

    private static String env(String key, String fallback) {
        String value = System.getenv(key);
        return value == null || value.isBlank() ? fallback : value;
    }

    public static Connection getConnection() throws SQLException {
        return DATA_SOURCE.getConnection();
    }
}
