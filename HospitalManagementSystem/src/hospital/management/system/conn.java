package hospital.management.system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class conn {
	Connection conncetion;
	Statement statement;

	public conn() {
		try {
			conncetion = DriverManager.getConnection("jdbc:mysql://localhost:3306/hospital_maanagement_system", "root",
					"root123");

			statement = conncetion.createStatement();
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}

	}

}
