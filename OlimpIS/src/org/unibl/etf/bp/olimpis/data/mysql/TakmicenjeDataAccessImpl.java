package org.unibl.etf.bp.olimpis.data.mysql;

import java.sql.*;
import java.util.*;

import org.unibl.etf.bp.olimpis.data.TakmicenjeDataAccess;
import org.unibl.etf.bp.olimpis.entity.Disciplina;
import org.unibl.etf.bp.olimpis.entity.OlimpijskeIgre;
import org.unibl.etf.bp.olimpis.entity.Sport;
import org.unibl.etf.bp.olimpis.entity.Takmicenje;
import org.unibl.etf.bp.olimpis.enums.Pol;
import org.unibl.etf.bp.olimpis.enums.Sezona;
import org.unibl.etf.bp.olimpis.enums.TipIgara;
import org.unibl.etf.bp.olimpis.enums.TipTakmicenja;

public class TakmicenjeDataAccessImpl implements TakmicenjeDataAccess {

	@Override
	public List<Takmicenje> takmicenja(Integer idOlimpijskihIgara, Integer idSporta, String nazivDiscipline, Pol pol, TipTakmicenja tip) {
		List<Takmicenje> retVal = new ArrayList<Takmicenje>();
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		String query = "SELECT OI.IdOlimpijskihIgara, IdTakmicenja, Godina, Sezona, OI.Tip, DrzavaDomacin, Otvaranje, Zatvaranje, S.IdSporta, S.Naziv, NazivDiscipline, Pol, T.Tip "
				+ "FROM takmicenje T "
				+ "INNER JOIN olimpijskeigre OI ON OI.IdOlimpijskihIgara=T.IdOlimpijskihIgara "
				+ "INNER JOIN sport S ON S.IdSporta=T.IdSporta "
				+ "WHERE 1=1 ";
		if (nazivDiscipline != null && !nazivDiscipline.trim().isEmpty())
			query += "AND NazivDiscipline LIKE ? ";
		if (idOlimpijskihIgara != null)
			query += "AND OI.IdOlimpijskihIgara=? ";
		if (idSporta != null)
			query += "AND S.IdSporta=? ";
		if (pol != null)
			query += "AND Pol=? ";
		if (tip != null)
			query += "AND T.Tip=? ";
		
		query += "ORDER BY OI.IdOlimpijskihIgara ASC, S.IdSporta ASC, IdTakmicenja ASC ";

		try {
			conn = ConnectionPool.getInstance().checkOut();
			ps = conn.prepareStatement(query);
			int paramIndex = 1;
			if (nazivDiscipline != null && !nazivDiscipline.trim().isEmpty())
				ps.setString(paramIndex++, MySQLUtilities.getInstance().preparePattern(nazivDiscipline));
			if (idOlimpijskihIgara != null)
				ps.setInt(paramIndex++, idOlimpijskihIgara);
			if (idSporta != null)
				ps.setInt(paramIndex++, idSporta);
			if (pol != null)
				ps.setString(paramIndex++, pol.toString());
			if (tip != null)
				ps.setString(paramIndex++, tip.toString());
			rs = ps.executeQuery();

			while (rs.next())
				retVal.add(new Takmicenje(rs.getInt(2), new OlimpijskeIgre(rs.getInt(1), rs.getInt(3), 
						Sezona.valueOf(rs.getString(4)), TipIgara.fromLabel(rs.getString(5)), rs.getString(6), rs.getDate(7), rs.getDate(8)), 
						new Disciplina(new Sport(rs.getInt(9), rs.getString(10)), rs.getString(11)), Pol.valueOf(rs.getString(12)), TipTakmicenja.fromLabel(rs.getString(13))));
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
	public Takmicenje takmicenje(Integer idTakmicenja) {
		Takmicenje retVal = null;
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		String query = "SELECT OI.IdOlimpijskihIgara, IdTakmicenja, Godina, Sezona, OI.Tip, DrzavaDomacin, Otvaranje, Zatvaranje, S.IdSporta, S.Naziv, NazivDiscipline, Pol, T.Tip "
				+ "FROM takmicenje T "
				+ "INNER JOIN olimpijskeigre OI ON OI.IdOlimpijskihIgara=T.IdOlimpijskihIgara "
				+ "INNER JOIN sport S ON S.IdSporta=T.IdSporta "
				+ "WHERE 1=1 ";
		if (idTakmicenja != null)
			query += "AND IdTakmicenja=? ";
		query += "ORDER BY OI.IdOlimpijskihIgara ASC, S.IdSporta ASC, IdTakmicenja ASC ";

		try {
			conn = ConnectionPool.getInstance().checkOut();
			ps = conn.prepareStatement(query);
			int paramIndex = 1;
			if (idTakmicenja != null)
				ps.setInt(paramIndex++, idTakmicenja);
			rs = ps.executeQuery();

			while (rs.next())
				retVal = new Takmicenje(rs.getInt(2), new OlimpijskeIgre(rs.getInt(1), rs.getInt(3), 
						Sezona.valueOf(rs.getString(4)), TipIgara.fromLabel(rs.getString(5)), rs.getString(6), rs.getDate(7), rs.getDate(8)), 
						new Disciplina(new Sport(rs.getInt(9), rs.getString(10)), rs.getString(11)), Pol.valueOf(rs.getString(12)), TipTakmicenja.fromLabel(rs.getString(13)));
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
	public boolean dodajTakmicenje(Takmicenje takmicenje) {
		boolean retVal = false;
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet generatedKeys = null;

		String query = "INSERT INTO takmicenje(IdOlimpijskihIgara, IdSporta, NazivDiscipline, Pol, Tip) VALUES "
				+ "(?, ?, ?, ?, ?) ";
		try {
			conn = ConnectionPool.getInstance().checkOut();
			ps = conn.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS);
			ps.setInt(1, takmicenje.getOlimpijskeIgre().getIdOlimpijskihIgara());
			ps.setInt(2, takmicenje.getDisciplina().getSport().getIdSporta());
			ps.setString(3, takmicenje.getDisciplina().getNazivDiscipline());
			ps.setString(4, takmicenje.getPol().toString());
			ps.setString(5, takmicenje.getTipTakmicenja().toString());

			retVal = ps.executeUpdate() == 1;
			if(retVal) {
				generatedKeys = ps.getGeneratedKeys();
				if(generatedKeys.next()) {
					int idTakmicenja = generatedKeys.getInt(1);
					takmicenje.setIdTakmicenja(idTakmicenja);
				}
			}
			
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
	public boolean azurirajTakmicenje(Takmicenje takmicenje) {
		boolean retVal = false;
		Connection conn = null;
		PreparedStatement ps = null;

		String query = "UPDATE takmicenje SET "
				+ "IdSporta=?, "
				+ "NazivDiscipline=?, "
				+ "Pol=?, "
				+ "Tip=? "
				+ "WHERE IdTakmicenja=? ";
		try {
			conn = ConnectionPool.getInstance().checkOut();
			ps = conn.prepareStatement(query);
			ps.setInt(1, takmicenje.getDisciplina().getSport().getIdSporta());
			ps.setString(2, takmicenje.getDisciplina().getNazivDiscipline());
			ps.setString(3, takmicenje.getPol().toString());
			ps.setString(4, takmicenje.getTipTakmicenja().toString());
			ps.setInt(5, takmicenje.getIdTakmicenja());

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
	public boolean obrisiTakmicenje(Integer idTakmicenja) {
		boolean retVal = false;
		Connection conn = null;
		PreparedStatement ps = null;

		String query = "DELETE FROM takmicenje "
				+ "WHERE IdTakmicenja=? ";
		try {
			conn = ConnectionPool.getInstance().checkOut();
			ps = conn.prepareStatement(query);
			ps.setInt(1, idTakmicenja);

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
