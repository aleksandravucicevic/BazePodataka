package org.unibl.etf.bp.olimpis.data.mysql;

import java.sql.*;
import java.util.*;

import org.unibl.etf.bp.olimpis.data.IzvestajiDataAccess;

public class IzvestajiDataAccessImpl implements IzvestajiDataAccess {

	@Override
	public Vector<Vector<Object>> osvojeneMedalje(){
		Vector<Vector<Object>> retVal = new Vector<>();
		Connection conn = null;
		CallableStatement cs = null;
		ResultSet rs = null;
		
		String query = "SELECT * FROM medalje_po_komitetu ";
		
		try {
			conn = ConnectionPool.getInstance().checkOut();
			cs = conn.prepareCall(query);
			rs = cs.executeQuery();
			
			while (rs.next()) {
				Vector<Object> red = new Vector<>();
				red.add(rs.getString(1)); // komitet
				red.add(rs.getInt(2)); // zlatne
				red.add(rs.getInt(3)); // srebrne
				red.add(rs.getInt(4)); // bronzane medalje
				red.add(rs.getInt(5)); // ukupno medalja
				retVal.add(red);
			}
		} catch (SQLException e) {
			e.printStackTrace();
			MySQLUtilities.getInstance().showSQLException(e);
		} finally {
			ConnectionPool.getInstance().checkIn(conn);
			MySQLUtilities.getInstance().close(cs, rs);
		}
		
		return retVal;
	}

}
