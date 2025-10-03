package org.unibl.etf.bp.olimpis.data.mysql;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.unibl.etf.bp.olimpis.data.PrijavaDataAccess;
import org.unibl.etf.bp.olimpis.entity.Disciplina;
import org.unibl.etf.bp.olimpis.entity.OlimpijskeIgre;
import org.unibl.etf.bp.olimpis.entity.OlimpijskiKomitet;
import org.unibl.etf.bp.olimpis.entity.Prijava;
import org.unibl.etf.bp.olimpis.entity.Sport;
import org.unibl.etf.bp.olimpis.entity.Sportista;
import org.unibl.etf.bp.olimpis.entity.Takmicenje;
import org.unibl.etf.bp.olimpis.enums.Pol;
import org.unibl.etf.bp.olimpis.enums.PolSportiste;
import org.unibl.etf.bp.olimpis.enums.Sezona;
import org.unibl.etf.bp.olimpis.enums.TipIgara;
import org.unibl.etf.bp.olimpis.enums.TipOK;
import org.unibl.etf.bp.olimpis.enums.TipTakmicenja;
import org.unibl.etf.bp.olimpis.util.SessionContext;

public class PrijavaDataAccessImpl implements PrijavaDataAccess {

	@Override
	public List<Prijava> prijaveZaTakmicenje(Integer idTakmicenja) {
		List<Prijava> retVal = new ArrayList<Prijava>();
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		String query = "SELECT * FROM view_individualne_prijave "
				+ "WHERE 1=1 ";
		
		Integer aktivniOKId = SessionContext.getInstance().getIdAktivnogKomiteta();
		TipOK aktivniOKTip = SessionContext.getInstance().getTipAktivnogKomiteta();

		if(idTakmicenja != null)
			query += "AND IdTakmicenja=? ";
		if(aktivniOKTip != TipOK.MOK)
			query += "AND IdKomiteta=? ";

		try {
			conn = ConnectionPool.getInstance().checkOut();
			ps = conn.prepareStatement(query);
			int index = 1;
			if(idTakmicenja != null)
				ps.setInt(index++, idTakmicenja);
			if(aktivniOKTip != TipOK.MOK)
				ps.setInt(index++, aktivniOKId);
			
			rs = ps.executeQuery();

			Takmicenje takmicenje = null;
			Prijava prijava = null;
			
			while (rs.next()) {
				takmicenje = new Takmicenje(rs.getInt("IdTakmicenja"), new OlimpijskeIgre(rs.getInt("IdOlimpijskihIgara"), rs.getInt("Godina"), Sezona.valueOf(rs.getString("Sezona")), TipIgara.fromLabel(rs.getString("TipIgara")), rs.getString("DrzavaDomacin"), rs.getDate("Otvaranje"), rs.getDate("Zatvaranje")), 
						new Disciplina(new Sport(rs.getInt("IdSporta"), rs.getString("NazivSporta")), rs.getString("NazivDiscipline")), Pol.valueOf(rs.getString("TakmicenjePol")), TipTakmicenja.fromLabel(rs.getString("TipTakmicenja")));
				prijava = new Prijava(takmicenje, new Sportista(rs.getInt("IdUcesnika"), new OlimpijskiKomitet(rs.getInt("IdKomiteta"), TipOK.valueOf(rs.getString("TipKomiteta")), rs.getString("ImeZaPrikaz")), rs.getString("Ime"), rs.getString("Prezime"), rs.getDate("DatumRodjenja"), PolSportiste.valueOf(rs.getString("PolSportiste"))), rs.getDate("DatumPrijave"));
			
				retVal.add(prijava);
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
	public Prijava prijavaZaTakmicenje(Integer idTakmicenja, Integer idUcesnika) {
		Prijava retVal = null;
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		String query = "SELECT * FROM view_individualne_prijave "
				+ "WHERE 1=1 ";
		
		if(idTakmicenja != null)
			query += "AND IdTakmicenja=? ";
		if(idUcesnika != null)
			query += "AND IdUcesnika=? ";

		try {
			conn = ConnectionPool.getInstance().checkOut();
			ps = conn.prepareStatement(query);
			int index = 1;
			if(idTakmicenja != null)
				ps.setInt(index++, idTakmicenja);
			if(idUcesnika != null)
				ps.setInt(index++, idUcesnika);
			
			rs = ps.executeQuery();

			Takmicenje takmicenje = null;
			
			while (rs.next()) {
				takmicenje = new Takmicenje(rs.getInt("IdTakmicenja"), new OlimpijskeIgre(rs.getInt("IdOlimpijskihIgara"), rs.getInt("Godina"), Sezona.valueOf(rs.getString("Sezona")), TipIgara.fromLabel(rs.getString("TipIgara")), rs.getString("DrzavaDomacin"), rs.getDate("Otvaranje"), rs.getDate("Zatvaranje")), 
						new Disciplina(new Sport(rs.getInt("IdSporta"), rs.getString("NazivSporta")), rs.getString("NazivDiscipline")), Pol.valueOf(rs.getString("TakmicenjePol")), TipTakmicenja.fromLabel(rs.getString("TipTakmicenja")));
				retVal = new Prijava(takmicenje, new Sportista(rs.getInt("IdUcesnika"), new OlimpijskiKomitet(rs.getInt("IdKomiteta"), TipOK.valueOf(rs.getString("TipKomiteta")), rs.getString("ImeZaPrikaz")), rs.getString("Ime"), rs.getString("Prezime"), rs.getDate("DatumRodjenja"), PolSportiste.valueOf(rs.getString("PolSportiste"))), rs.getDate("DatumPrijave"));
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
	public boolean dodajPrijavu(Prijava prijava) {
		boolean retVal = false;
		Connection conn = null;
		PreparedStatement ps = null;

		String query = "INSERT INTO prijava (IdTakmicenja, IdUcesnika, DatumPrijave) VALUES "
				+ "(?, ?, curdate()) ";
		try {
			conn = ConnectionPool.getInstance().checkOut();
			ps = conn.prepareStatement(query);
			ps.setInt(1, prijava.getTakmicenje().getIdTakmicenja());
			ps.setInt(2, prijava.getUcesnik().getIdUcesnika());

			retVal = ps.executeUpdate() == 1;
		} catch (SQLException e) {
			if(e.getErrorCode() == 1644) {
				throw new RuntimeException("Učesnik ne može biti prijavljen na ovo takmičenje!");
			} else {
				e.printStackTrace();
				throw new RuntimeException("Učesnik je već prijavljen na odabrano takmičenje!");
			}
			//MySQLUtilities.getInstance().showSQLException(e);
		} finally {
			ConnectionPool.getInstance().checkIn(conn);
			MySQLUtilities.getInstance().close(ps);
		}
		return retVal;
	}
	
	@Override
	public boolean azurirajPrijavu(Prijava prijava) {
		boolean retVal = false;
		
		Integer aktivniOKId = SessionContext.getInstance().getIdAktivnogKomiteta();
		TipOK aktivniOKTip = SessionContext.getInstance().getTipAktivnogKomiteta();
		
		if (aktivniOKTip != TipOK.MOK && !aktivniOKId.equals(prijava.getUcesnik().getKomitet().getIdKomiteta())) {
			return false;
		}
		
		Connection conn = null;
		PreparedStatement ps = null;

		String query = "UPDATE prijava SET "
				+ "DatumPrijave=curdate() "
				+ "WHERE IdTakmicenja=? AND IdUcesnika=? ";
		try {
			conn = ConnectionPool.getInstance().checkOut();
			ps = conn.prepareStatement(query);
			ps.setInt(1, prijava.getTakmicenje().getIdTakmicenja());
			ps.setInt(2, prijava.getUcesnik().getIdUcesnika());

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
	public boolean obrisiPrijavu(Integer idTakmicenja, Integer idUcesnika) {
		Prijava prijava = prijavaZaTakmicenje(idTakmicenja, idUcesnika);
		
		Integer aktivniOKId = SessionContext.getInstance().getIdAktivnogKomiteta();
		TipOK aktivniOKTip = SessionContext.getInstance().getTipAktivnogKomiteta();
		
		if (prijava == null || (aktivniOKTip != TipOK.MOK && !aktivniOKId.equals(prijava.getUcesnik().getKomitet().getIdKomiteta()))) {
			return false;
		}
		
		boolean retVal = false;
		Connection conn = null;
		PreparedStatement ps = null;

		String query = "DELETE FROM prijava "
				+ "WHERE IdTakmicenja=? AND IdUcesnika=? ";
		try {
			conn = ConnectionPool.getInstance().checkOut();
			ps = conn.prepareStatement(query);
			ps.setInt(1, idTakmicenja);
			ps.setInt(2, idUcesnika);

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
