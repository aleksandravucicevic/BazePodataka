package org.unibl.etf.bp.olimpis.data.mysql;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.unibl.etf.bp.olimpis.data.DisciplinaDataAccess;
import org.unibl.etf.bp.olimpis.entity.Disciplina;
import org.unibl.etf.bp.olimpis.entity.Sport;
import org.unibl.etf.bp.olimpis.util.Utilities;

public class DisciplinaDataAccessImpl implements DisciplinaDataAccess {

	@Override
	public List<Disciplina> discipline(String nazivSporta) {
		List<Disciplina> retVal = new ArrayList<Disciplina>();
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		String query = "SELECT S.IdSporta, S.Naziv, D.Naziv "
				+ "FROM disciplina D "
				+ "INNER JOIN sport S ON S.IdSporta=D.IdSporta "
				+ "WHERE 1=1 ";
		if (nazivSporta != null && !nazivSporta.trim().isEmpty())
			query += "AND S.Naziv LIKE ? ";
		
		query += "ORDER BY S.IdSporta ASC, D.Naziv ASC ";

		try {
			conn = ConnectionPool.getInstance().checkOut();
			ps = conn.prepareStatement(query);
			if (nazivSporta != null && !nazivSporta.trim().isEmpty()) {
				String pattern = Utilities.toSqlLikePattern(nazivSporta);
				ps.setString(1, pattern);
			}
			rs = ps.executeQuery();

			while (rs.next()) {
				retVal.add(new Disciplina(new Sport(rs.getInt(1), rs.getString(2)), rs.getString(3)));
			}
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
	public boolean dodajDisciplinu(Disciplina disciplina) {
		boolean retVal = false;
		Connection conn = null;
		PreparedStatement ps = null;

		String query = "INSERT INTO disciplina(IdSporta, Naziv) VALUES "
				+ "(?, ?) ";
		try {
			conn = ConnectionPool.getInstance().checkOut();
			ps = conn.prepareStatement(query);
			ps.setInt(1, disciplina.getSport().getIdSporta());
			ps.setString(2, disciplina.getNazivDiscipline());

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
	public boolean azurirajDisciplinu(Disciplina disciplina, String stariNaziv) {
		boolean retVal = false;
		Connection conn = null;
		PreparedStatement ps = null;

		String query = "UPDATE disciplina SET "
				+ "Naziv=? "
				+ "WHERE IdSporta=? AND Naziv LIKE ? ";
		try {
			conn = ConnectionPool.getInstance().checkOut();
			ps = conn.prepareStatement(query);
			ps.setString(1, disciplina.getNazivDiscipline());
			ps.setInt(2, disciplina.getSport().getIdSporta());
			ps.setString(3, stariNaziv);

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
	public boolean obrisiDisciplinu(Integer idSporta, String nazivDiscipline) {
		boolean retVal = false;
		Connection conn = null;
		PreparedStatement ps = null;

		String query = "DELETE FROM disciplina "
				+ "WHERE IdSporta=? AND Naziv=? ";
		try {
			conn = ConnectionPool.getInstance().checkOut();
			ps = conn.prepareStatement(query);
			ps.setInt(1, idSporta);
			ps.setString(2, nazivDiscipline);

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
