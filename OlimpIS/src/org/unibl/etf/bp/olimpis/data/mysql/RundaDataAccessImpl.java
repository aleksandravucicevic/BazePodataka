package org.unibl.etf.bp.olimpis.data.mysql;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.unibl.etf.bp.olimpis.data.RundaDataAccess;
import org.unibl.etf.bp.olimpis.entity.Disciplina;
import org.unibl.etf.bp.olimpis.entity.OlimpijskeIgre;
import org.unibl.etf.bp.olimpis.entity.Runda;
import org.unibl.etf.bp.olimpis.entity.Sport;
import org.unibl.etf.bp.olimpis.entity.Takmicenje;
import org.unibl.etf.bp.olimpis.enums.Faza;
import org.unibl.etf.bp.olimpis.enums.Pol;
import org.unibl.etf.bp.olimpis.enums.Sezona;
import org.unibl.etf.bp.olimpis.enums.TipIgara;
import org.unibl.etf.bp.olimpis.enums.TipTakmicenja;

public class RundaDataAccessImpl implements RundaDataAccess {

	@Override
	public List<Runda> runde(Integer redniBroj, Integer idTakmicenja, Faza faza){
		List<Runda> retVal = new ArrayList<Runda>();
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		String query = "SELECT RedniBroj, r.IdTakmicenja, Faza, "
				+ "oi.IdOlimpijskihIgara, Godina, Sezona, oi.Tip, DrzavaDomacin, Otvaranje, Zatvaranje, "
				+ "s.IdSporta, s.Naziv, d.Naziv, "
				+ "Pol, t.Tip "
				+ "from runda r "
				+ "INNER JOIN takmicenje t ON t.IdTakmicenja=r.IdTakmicenja "
				+ "INNER JOIN olimpijskeigre oi ON oi.IdOlimpijskihIgara=t.IdOlimpijskihIgara "
				+ "INNER JOIN disciplina d ON d.IdSporta=t.IdSporta AND d.Naziv=t.NazivDiscipline "
				+ "INNER JOIN sport s ON s.IdSporta=d.IdSporta "
				+ "WHERE 1=1 ";
		if(redniBroj != null)
			query += "AND RedniBroj=? ";
		if(idTakmicenja != null)
			query += "AND r.IdTakmicenja=? ";
		if(faza != null)
			query += "AND Faza=? ";

		try {
			conn = ConnectionPool.getInstance().checkOut();
			ps = conn.prepareStatement(query);
			int paramIndex = 1;
			if (redniBroj != null)
				ps.setInt(paramIndex++, redniBroj);
			if (idTakmicenja != null)
				ps.setInt(paramIndex++, idTakmicenja);
			if (faza != null)
				ps.setString(paramIndex++, faza.toString());
			rs = ps.executeQuery();

			while (rs.next()) {
				Takmicenje takmicenje = new Takmicenje(rs.getInt(2), new OlimpijskeIgre(rs.getInt(4), rs.getInt(5), Sezona.valueOf(rs.getString(6)), TipIgara.fromLabel(rs.getString(7)), rs.getString(8), rs.getDate(9), rs.getDate(10)), 
						new Disciplina(new Sport(rs.getInt(11), rs.getString(12)), rs.getString(13)), Pol.valueOf(rs.getString(14)), TipTakmicenja.fromLabel(rs.getString(15)));
				retVal.add(new Runda(rs.getInt(1), takmicenje, Faza.fromLabel(rs.getString(3))));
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
	public Runda runda(Integer redniBroj, Integer idTakmicenja, Faza faza) {
		Runda retVal = null;
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		String query = "SELECT RedniBroj, r.IdTakmicenja, Faza, "
					+ "oi.IdOlimpijskihIgara, Godina, Sezona, oi.Tip, DrzavaDomacin, Otvaranje, Zatvaranje, "
					+ "s.IdSporta, s.Naziv, d.Naziv, "
					+ "Pol, t.Tip "
					+ "from runda r "
					+ "INNER JOIN takmicenje t ON t.IdTakmicenja=r.IdTakmicenja "
					+ "INNER JOIN olimpijskeigre oi ON oi.IdOlimpijskihIgara=t.IdOlimpijskihIgara "
					+ "INNER JOIN disciplina d ON d.IdSporta=t.IdSporta AND d.Naziv=t.NazivDiscipline "
					+ "INNER JOIN sport s ON s.IdSporta=d.IdSporta "
					+ "WHERE RedniBroj=? AND r.IdTakmicenja=? AND Faza=? ";

		try {
			conn = ConnectionPool.getInstance().checkOut();
			ps = conn.prepareStatement(query);
			ps.setInt(1, redniBroj);
			ps.setInt(2, idTakmicenja);
			ps.setString(3, faza.toString());
			rs = ps.executeQuery();
			
			if (rs.next()) {
				Takmicenje takmicenje = new Takmicenje(rs.getInt(2), new OlimpijskeIgre(rs.getInt(4), rs.getInt(5), Sezona.valueOf(rs.getString(6)), TipIgara.fromLabel(rs.getString(7)), rs.getString(8), rs.getDate(9), rs.getDate(10)), 
						new Disciplina(new Sport(rs.getInt(11), rs.getString(12)), rs.getString(13)), Pol.valueOf(rs.getString(14)), TipTakmicenja.fromLabel(rs.getString(15)));

				retVal = new Runda(rs.getInt(1), takmicenje, Faza.fromLabel(rs.getString(3)));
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
	public boolean dodajRunda(Runda runda) {
		boolean retVal = false;
		Connection conn = null;
		PreparedStatement ps = null;

		String query = "INSERT INTO runda VALUES "
				+ "(?, ?, ?) ";
		try {
			conn = ConnectionPool.getInstance().checkOut();
			ps = conn.prepareStatement(query);
			ps.setInt(1, runda.getRedniBroj());
			ps.setInt(2, runda.getTakmicenje().getIdTakmicenja());
			ps.setString(3, runda.getFaza().toString());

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
	public boolean azurirajRunda(Runda stara, Runda nova) {
		boolean retVal = false;
		Connection conn = null;
		PreparedStatement ps = null;

		String query = "UPDATE runda SET "
				+ "RedniBroj=?, "
				+ "Faza=? "
				+ "WHERE IdTakmicenja=? AND RedniBroj=? AND Faza=? ";
		try {
			conn = ConnectionPool.getInstance().checkOut();
			ps = conn.prepareStatement(query);
			ps.setInt(1, nova.getRedniBroj());
			ps.setString(2, nova.getFaza().toString());
			ps.setInt(3, stara.getTakmicenje().getIdTakmicenja());
			ps.setInt(4, stara.getRedniBroj());
			ps.setString(5, stara.getFaza().toString());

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
	public boolean obrisiRundu(Integer redniBroj, Integer idTakmicenja, Faza faza) {
		boolean retVal = false;
		Connection conn = null;
		PreparedStatement ps = null;

		String query = "DELETE FROM runda "
				+ "WHERE RedniBroj=? AND IdTakmicenja=? AND Faza=? ";
		try {
			conn = ConnectionPool.getInstance().checkOut();
			ps = conn.prepareStatement(query);
			ps.setInt(1, redniBroj);
			ps.setInt(2, idTakmicenja);
			ps.setString(3, faza.toString());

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
