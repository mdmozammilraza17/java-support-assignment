import java.sql.Connection;
import java.sql.DataSource;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Task4 {

    private DataSource dataSource;

    public List<ReportEntry> fetchMonthlyReport(String accountId,
                                                int month,
                                                int year)
            throws SQLException {

        // FIX: Used try-with-resources to automatically close
        // ResultSet, PreparedStatement, and Connection
        // to prevent connection pool exhaustion.

        try (
                Connection conn = dataSource.getConnection();

                PreparedStatement ps = conn.prepareStatement(
                        "SELECT * FROM report_entries " +
                                "WHERE account_id = ? AND MONTH(entry_date) = ? " +
                                "AND YEAR(entry_date) = ?"
                )
        ) {

            ps.setString(1, accountId);
            ps.setInt(2, month);
            ps.setInt(3, year);

            // FIX: ResultSet also included in try-with-resources
            // to ensure proper closure order.
            try (ResultSet rs = ps.executeQuery()) {

                List<ReportEntry> entries = new ArrayList<>();

                while (rs.next()) {
                    entries.add(mapRow(rs));
                }

                return entries;
            }
        }
    }

    private ReportEntry mapRow(ResultSet rs) {
        // existing logic
        return null;
    }
}