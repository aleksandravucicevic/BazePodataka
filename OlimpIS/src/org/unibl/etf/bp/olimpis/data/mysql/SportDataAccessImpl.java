package org.unibl.etf.bp.olimpis.data.mysql;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.unibl.etf.bp.olimpis.data.SportDataAccess;
import org.unibl.etf.bp.olimpis.entity.Sport;
import org.unibl.etf.bp.olimpis.util.Utilities;

public class SportDataAccessImpl implements SportDataAccess {

	@Override
	public List<Sport> sportovi(String naziv) {
		List<Sport> retVal = new ArrayList<Sport>();
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		
		try {
			conn = ConnectionPool.getInstance().checkOut();
			
			String query = "SELECT * FROM sport "
					+ "WHERE 1=1 ";
			
			if(naziv != null && !naziv.trim().isEmpty())
				query += "AND Naziv LIKE ? ";
			
			query += "ORDER BY IdSporta ASC ";
				
			ps = conn.prepareStatement(query);
			if(naziv != null && !naziv.trim().isEmpty()) {
				String pattern = Utilities.toSqlLikePattern(naziv);
				ps.setString(1, pattern);
			}
				
			rs = ps.executeQuery();

			while (rs.next())
				retVal.add(new Sport(rs.getInt("IdSporta"), rs.getString("Naziv")));
		} catch (SQLException e) {
			e.printStackTrace();
			MySQLUtilities.getInstance().showSQLException(e);
		} finally {
			ConnectionPool.getInstance().checkIn(conn);
			MySQLUtilities.getInstance().close(ps, rs);
		}
		return retVal;
	}

	@Override
	public boolean dodajSport(Sport sport) {
		boolean retVal = false;
		Connection conn = null;
		PreparedStatement ps = null;

		String query = "INSERT INTO sport(Naziv) VALUES (?) ";
		try {
			conn = ConnectionPool.getInstance().checkOut();
			ps = conn.prepareStatement(query);
			ps.setString(1, sport.getNazivSporta());

			retVal = ps.executeUpdate() == 1;
		} catch (SQLException e) {
			e.printStackTrace();
			MySQLUtilities.getInstance().showSQLException(e);
		} finally {
			ConnectionPool.getInstance().checkIn(conn);
			MySQLUtilities.getInstance().close(ps);
		}
		return retVal;
	}

	@Override
	public boolean azurirajSport(Sport sport) {
		boolean retVal = false;
		Connection conn = null;
		PreparedStatement ps = null;

		String query = "UPDATE sport SET "
				+ "Naziv=? "
				+ "WHERE IdSporta=? ";
		try {
			conn = ConnectionPool.getInstance().checkOut();
			ps = conn.prepareStatement(query);
			ps.setString(1, sport.getNazivSporta());
			ps.setInt(2, sport.getIdSporta());

			retVal = ps.executeUpdate() == 1;
		} catch (SQLException e) {
			e.printStackTrace();
			MySQLUtilities.getInstance().showSQLException(e);
		} finally {
			ConnectionPool.getInstance().checkIn(conn);
			MySQLUtilities.getInstance().close(ps);
		}
		return retVal;
	}

	@Override
	public boolean obrisiSport(Integer idSporta) {
		boolean retVal = false;
		Connection conn = null;
		PreparedStatement ps = null;

		String query = "DELETE FROM sport "
				+ "WHERE IdSporta=? ";
		try {
			conn = ConnectionPool.getInstance().checkOut();
			ps = conn.prepareStatement(query);
			ps.setInt(1, idSporta);

			retVal = ps.executeUpdate() == 1;
		} catch (SQLException e) {
			e.printStackTrace();
			MySQLUtilities.getInstance().showSQLException(e);
		} finally {
			ConnectionPool.getInstance().checkIn(conn);
			MySQLUtilities.getInstance().close(ps);
		}
		return retVal;
	}

}