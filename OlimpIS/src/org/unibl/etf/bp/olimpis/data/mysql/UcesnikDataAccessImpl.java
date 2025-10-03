package org.unibl.etf.bp.olimpis.data.mysql;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.unibl.etf.bp.olimpis.data.UcesnikDataAccess;
import org.unibl.etf.bp.olimpis.entity.OlimpijskiKomitet;
import org.unibl.etf.bp.olimpis.entity.Ucesnik;
import org.unibl.etf.bp.olimpis.entity.Sportista;
import org.unibl.etf.bp.olimpis.enums.PolSportiste;
import org.unibl.etf.bp.olimpis.enums.TipOK;
import org.unibl.etf.bp.olimpis.util.SessionContext;
import org.unibl.etf.bp.olimpis.util.Utilities;

public class UcesnikDataAccessImpl implements UcesnikDataAccess {

	@Override
	public List<Ucesnik> ucesnici(String ime, String prezime, Integer godinaRodjenja, PolSportiste pol, boolean prijavljeni, Integer idTakmicenja) {
		List<Ucesnik> retVal = new ArrayList<Ucesnik>();
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		String query = "SELECT U.IdUcesnika, Ime, Prezime, DatumRodjenja, Pol, OK.IdKomiteta, OK.Tip, OK.ImeZaPrikaz "
				+ "FROM ucesnik U "
				+ "INNER JOIN sportista S ON S.IdUcesnika=U.IdUcesnika "
				+ "INNER JOIN olimpijskikomitet OK ON OK.IdKomiteta=U.IdKomiteta ";
		
		if(prijavljeni)
			query += "INNER JOIN prijava P ON P.IdUcesnika=U.IdUcesnika AND P.IdTakmicenja=? ";
			
		query += "WHERE 1=1 ";
		
		if(ime != null && !ime.trim().isEmpty())
			query += "AND Ime LIKE ? "; 
		if(prezime != null && !prezime.trim().isEmpty())
			query += "AND Prezime LIKE ? ";
		if(godinaRodjenja != null)
			query += "AND YEAR(DatumRodjenja)=? ";
		if(pol != null)
			query += "AND Pol=? ";
		
		Integer aktivniOKId = SessionContext.getInstance().getIdAktivnogKomiteta();
		TipOK aktivniOKTip = SessionContext.getInstance().getTipAktivnogKomiteta();

		if(aktivniOKTip != TipOK.MOK)
			query += "AND OK.IdKomiteta=? ";
		
		query += "ORDER BY U.IdUcesnika ASC ";
		
		try {
			conn = ConnectionPool.getInstance().checkOut();
			ps = conn.prepareStatement(query);
			
			int index = 1;
			if(prijavljeni)
				ps.setInt(index++, idTakmicenja);
			if(ime != null && !ime.trim().isEmpty())
				ps.setString(index++, Utilities.toSqlLikePattern(ime));
			if(prezime != null && !prezime.trim().isEmpty())
				ps.setString(index++, Utilities.toSqlLikePattern(prezime));
			if(godinaRodjenja != null)
				ps.setInt(index++, godinaRodjenja);
			if(pol != null)
				ps.setString(index++, pol.toString());
			if(aktivniOKTip != TipOK.MOK)
				ps.setInt(index++, aktivniOKId);
			
			rs = ps.executeQuery();

			while (rs.next())
				retVal.add(new Sportista(rs.getInt(1), new OlimpijskiKomitet(Integer.valueOf(rs.getInt(6)), TipOK.valueOf(rs.getString(7)), rs.getString(8)), rs.getString(2), rs.getString(3), rs.getDate(4), PolSportiste.valueOf(rs.getString(5))));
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
	public boolean dodajUcesnika(Ucesnik ucesnik) {
		boolean retVal = false;
		if (!SessionContext.getInstance().getIdAktivnogKomiteta().equals(ucesnik.getKomitet().getIdKomiteta())) {
			return retVal;
		}
		Connection conn = null;
		PreparedStatement psUcesnik = null;
		PreparedStatement psSportista = null;
		ResultSet generatedKeys = null;

		String queryUcesnik = "INSERT INTO ucesnik(IdKomiteta) VALUES (?) ";
		String querySportista = "INSERT INTO sportista(IdUcesnika,Ime,Prezime,DatumRodjenja,Pol) VALUES (?, ?, ?, ?, ?) ";
		try {
			conn = ConnectionPool.getInstance().checkOut();
			conn.setAutoCommit(false);
			psUcesnik = conn.prepareStatement(queryUcesnik, PreparedStatement.RETURN_GENERATED_KEYS);
			psUcesnik.setInt(1, ucesnik.getKomitet().getIdKomiteta());
			psUcesnik.executeUpdate();
			
			generatedKeys = psUcesnik.getGeneratedKeys();
			if(generatedKeys.next()) {
				int idUcesnika = generatedKeys.getInt(1);
				ucesnik.setIdUcesnika(idUcesnika);
				
			
				if(ucesnik instanceof Sportista sportista){
					psSportista = conn.prepareStatement(querySportista);
					psSportista.setInt(1, idUcesnika);
					psSportista.setString(2, sportista.getIme());
					psSportista.setString(3, sportista.getPrezime());
					psSportista.setDate(4, sportista.getDatumRodjenja());
					psSportista.setString(5, sportista.getPol().toString());
					psSportista.executeUpdate();
				}
			} else {
				throw new SQLException("Greška: Nije moguće dobiti generisani identifikator učesnika.");
			}
			
			conn.commit();
			retVal = true;
		} catch (SQLException e) {
			e.printStackTrace();
			MySQLUtilities.getInstance().showSQLException(e);
			try {
				if(conn != null)
					conn.rollback();
			} catch(SQLException rollBackEx) {
				rollBackEx.printStackTrace();
			}
		} finally {
			try {
				if(conn != null)
					conn.setAutoCommit(true);
			} catch(SQLException e) {
				e.printStackTrace();
			}
			ConnectionPool.getInstance().checkIn(conn);
			MySQLUtilities.getInstance().close(generatedKeys);
			MySQLUtilities.getInstance().close(psSportista);
			MySQLUtilities.getInstance().close(psUcesnik);
		}
		return retVal;
	}

	
	@Override
	public boolean azurirajUcesnika(Ucesnik ucesnik) {
		boolean retVal = false;
		
		Integer aktivniOKId = SessionContext.getInstance().getIdAktivnogKomiteta();
		TipOK aktivniOKTip = SessionContext.getInstance().getTipAktivnogKomiteta();
		
		if (aktivniOKTip != TipOK.MOK && !aktivniOKId.equals(ucesnik.getKomitet().getIdKomiteta())) {
			return false;
		}
		
		Connection conn = null;
		PreparedStatement psSportista = null;
		
		String querySportista = "UPDATE sportista SET "
				+ "Ime=?, "
				+ "Prezime=?, "
				+ "DatumRodjenja=?, "
				+ "Pol=? "
				+ "WHERE IdUcesnika=? ";
		try {
			conn = ConnectionPool.getInstance().checkOut();
			conn.setAutoCommit(false);
			
			if(ucesnik instanceof Sportista sportista) {
				psSportista = conn.prepareStatement(querySportista);
				psSportista.setString(1, sportista.getIme());
				psSportista.setString(2, sportista.getPrezime());
				psSportista.setDate(3, sportista.getDatumRodjenja());
				psSportista.setString(4, sportista.getPol().toString());
				psSportista.setInt(5, sportista.getIdUcesnika());
				
				psSportista.executeUpdate();
			}
			
			conn.commit();
			retVal = true;
		} catch (SQLException e) {
			e.printStackTrace();
			MySQLUtilities.getInstance().showSQLException(e);
			try {
				if(conn != null)
					conn.rollback();
			} catch(SQLException rollBackEx) {
				rollBackEx.printStackTrace();
			}
		} finally {
			try {
				if(conn != null)
					conn.setAutoCommit(true);
			} catch(SQLException e) {
				e.printStackTrace();
			}
			ConnectionPool.getInstance().checkIn(conn);
			MySQLUtilities.getInstance().close(psSportista);
		}
		return retVal;
	}
	
	
	@Override
	public Ucesnik ucesnik(Integer idUcesnika) {
		Sportista retVal = null;
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		String query = "SELECT U.IdUcesnika, Ime, Prezime, DatumRodjenja, Pol, OK.IdKomiteta, OK.Tip, OK.ImeZaPrikaz "
				+ "FROM ucesnik U "
				+ "INNER JOIN sportista S ON S.IdUcesnika=U.IdUcesnika "
				+ "INNER JOIN olimpijskikomitet OK ON OK.IdKomiteta=U.IdKomiteta "
				+ "WHERE U.IdUcesnika=? ";
		try {
			conn = ConnectionPool.getInstance().checkOut();
			ps = conn.prepareStatement(query);
			ps.setInt(1, idUcesnika);
			rs = ps.executeQuery();

			if (rs.next()) {
				retVal = new Sportista(rs.getInt(1), new OlimpijskiKomitet(rs.getInt(6), TipOK.valueOf(rs.getString(7)), rs.getString(8)), rs.getString(2), rs.getString(3), rs.getDate(4), PolSportiste.valueOf(rs.getString(5)));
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
	public boolean obrisiUcesnika(Integer idUcesnika) {
		Ucesnik ucesnik = ucesnik(idUcesnika);
		
		Integer aktivniOKId = SessionContext.getInstance().getIdAktivnogKomiteta();
		TipOK aktivniOKTip = SessionContext.getInstance().getTipAktivnogKomiteta();
		
		if (ucesnik == null || (aktivniOKTip != TipOK.MOK && !aktivniOKId.equals(ucesnik.getKomitet().getIdKomiteta()))) {
			return false;
		}
		
		boolean retVal = false;
		Connection conn = null;
		PreparedStatement psUcesnik = null;
		PreparedStatement psSportista = null;

		String queryUcesnik = "DELETE FROM ucesnik WHERE IdUcesnika=? ";
		String querySportista = "DELETE FROM sportista WHERE IdUcesnika=? ";
		try {
			conn = ConnectionPool.getInstance().checkOut();
			conn.setAutoCommit(false);
			
			if(ucesnik instanceof Sportista) {
				psSportista = conn.prepareStatement(querySportista);
				psSportista.setInt(1, idUcesnika);
				psSportista.executeUpdate();
			}
			
			psUcesnik = conn.prepareStatement(queryUcesnik);
			psUcesnik.setInt(1, idUcesnika);
			psUcesnik.executeUpdate();
			
			conn.commit();
			retVal = true;
		} catch (SQLException e) {
			e.printStackTrace();
			MySQLUtilities.getInstance().showSQLException(e);
			try {
				if(conn != null)
					conn.rollback();
			} catch(SQLException rollBackEx) {
				rollBackEx.printStackTrace();
			}
		} finally {
			try {
				if(conn != null)
					conn.setAutoCommit(true);
			} catch(SQLException e) {
				e.printStackTrace();
			}
			ConnectionPool.getInstance().checkIn(conn);
			MySQLUtilities.getInstance().close(psSportista);
			MySQLUtilities.getInstance().close(psUcesnik);
		}
		return retVal;
	}
}
