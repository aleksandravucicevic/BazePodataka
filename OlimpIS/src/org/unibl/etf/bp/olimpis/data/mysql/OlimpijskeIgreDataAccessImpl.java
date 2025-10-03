package org.unibl.etf.bp.olimpis.data.mysql;

import java.sql.*;
import java.util.*;

import org.unibl.etf.bp.olimpis.data.OlimpijskeIgreDataAccess;
import org.unibl.etf.bp.olimpis.entity.OlimpijskeIgre;
import org.unibl.etf.bp.olimpis.enums.Sezona;
import org.unibl.etf.bp.olimpis.enums.TipIgara;
import org.unibl.etf.bp.olimpis.util.Utilities;

public class OlimpijskeIgreDataAccessImpl implements OlimpijskeIgreDataAccess {

	@Override
	public List<OlimpijskeIgre> olimpijskeIgre(String drzavaDomacin, Integer godina, Sezona sezona, TipIgara tip) {
		List<OlimpijskeIgre> retVal = new ArrayList<OlimpijskeIgre>();
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {
			conn = ConnectionPool.getInstance().checkOut();
		
			String query = "SELECT * FROM olimpijskeigre "
						+ "WHERE 1=1 ";
			if(drzavaDomacin != null && !drzavaDomacin.trim().isEmpty())
				query += " AND DrzavaDomacin LIKE ? ";
			if(godina != null)
				query += "AND Godina=? ";
			if(sezona != null)
				query += "AND Sezona=? ";
			if(tip != null)
				query += "AND Tip=? ";
				
			query += "ORDER BY Godina DESC ";
			
			ps = conn.prepareStatement(query);
			int index = 1;
			
			if(drzavaDomacin != null && !drzavaDomacin.trim().isEmpty()) {
				String pattern = Utilities.toSqlLikePattern(drzavaDomacin);
				ps.setString(index++, pattern);
			}
			if(godina != null)
				ps.setInt(index++, godina);
			if(sezona != null)
				ps.setString(index++, sezona.name());
			if(tip != null)
				ps.setString(index++, tip.getLabel());
			
			rs = ps.executeQuery();

			while (rs.next())
				retVal.add(new OlimpijskeIgre(rs.getInt("IdOlimpijskihIgara"), rs.getInt("Godina"), Sezona.valueOf(rs.getString("Sezona")), TipIgara.fromLabel(rs.getString("Tip")), rs.getString("DrzavaDomacin"), rs.getDate("Otvaranje") ,rs.getDate("Zatvaranje")));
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
	public boolean dodajOlimpijskeIgre(OlimpijskeIgre olimpijskeIgre) {
		boolean retVal = false;
		Connection conn = null;
		PreparedStatement ps = null;

		String query = "INSERT INTO olimpijskeigre (Godina, Sezona, Tip, DrzavaDomacin, Otvaranje, Zatvaranje) VALUES "
				+ "(?, ?, ?, ?, ?, ?) ";
		try {
			conn = ConnectionPool.getInstance().checkOut();
			ps = conn.prepareStatement(query);
			ps.setInt(1, olimpijskeIgre.getGodina());
			ps.setString(2, olimpijskeIgre.getSezona().toString());
			ps.setString(3, olimpijskeIgre.getTip().toString());
			ps.setString(4, olimpijskeIgre.getDrzavaDomacin());
			ps.setDate(5, olimpijskeIgre.getOtvaranje());
			ps.setDate(6, olimpijskeIgre.getZatvaranje());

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
	public boolean azurirajOlimpijskeIgre(OlimpijskeIgre olimpijskeIgre) {
		boolean retVal = false;
		Connection conn = null;
		PreparedStatement ps = null;

		String query = "UPDATE olimpijskeigre SET "
				+ "Godina=?, Sezona=?, Tip=?, DrzavaDomacin=?, Otvaranje=?, Zatvaranje=? "
				+ "WHERE IdOlimpijskihIgara=? ";
		try {
			conn = ConnectionPool.getInstance().checkOut();
			ps = conn.prepareStatement(query);
			ps.setInt(1, olimpijskeIgre.getGodina());
			ps.setString(2, olimpijskeIgre.getSezona().name());
			ps.setString(3, olimpijskeIgre.getTip().getLabel());
			ps.setString(4, olimpijskeIgre.getDrzavaDomacin());
			ps.setDate(5, olimpijskeIgre.getOtvaranje());
			ps.setDate(6, olimpijskeIgre.getZatvaranje());
			ps.setInt(7, olimpijskeIgre.getIdOlimpijskihIgara());
			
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
	public boolean obrisiOlimpijskeIgre(Integer IdOlimpijskihIgara) {
		boolean retVal = false;
		Connection conn = null;
		PreparedStatement ps = null;

		String query = "DELETE FROM olimpijskeigre "
				+ "WHERE IdOlimpijskihIgara=? ";
		try {
			conn = ConnectionPool.getInstance().checkOut();
			ps = conn.prepareStatement(query);
			ps.setInt(1, IdOlimpijskihIgara);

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
