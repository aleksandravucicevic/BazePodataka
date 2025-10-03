package org.unibl.etf.bp.olimpis.data.mysql;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.unibl.etf.bp.olimpis.data.OlimpijskiKomitetDataAccess;
import org.unibl.etf.bp.olimpis.entity.OlimpijskiKomitet;
import org.unibl.etf.bp.olimpis.enums.TipOK;

public class OlimpijskiKomitetDataAccessImpl implements OlimpijskiKomitetDataAccess {
	
	@Override
	public List<OlimpijskiKomitet> olimpijskiKomiteti(){
		List<OlimpijskiKomitet> retVal = new ArrayList<OlimpijskiKomitet>();
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {
			conn = ConnectionPool.getInstance().checkOut();
			
			String query = "SELECT IdKomiteta, Tip, ImeZaPrikaz "
						+ "FROM olimpijskikomitet ";
				
			ps = conn.prepareStatement(query);
			rs = ps.executeQuery();

			while (rs.next())
				retVal.add(new OlimpijskiKomitet(rs.getInt(1), TipOK.valueOf(rs.getString(2)), rs.getString(3)));
		} catch (SQLException e) {
			e.printStackTrace();
			MySQLUtilities.getInstance().showSQLException(e);
		} finally {
			ConnectionPool.getInstance().checkIn(conn);
			MySQLUtilities.getInstance().close(ps, rs);
		}
		return retVal;
	}
}
