package org.unibl.etf.bp.olimpis.data.mysql;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import org.unibl.etf.bp.olimpis.data.TakmicarskiNastupDataAccess;
import org.unibl.etf.bp.olimpis.entity.OlimpijskeIgre;
import org.unibl.etf.bp.olimpis.entity.OlimpijskiKomitet;
import org.unibl.etf.bp.olimpis.entity.Sport;
import org.unibl.etf.bp.olimpis.entity.Sportista;
import org.unibl.etf.bp.olimpis.entity.Disciplina;
import org.unibl.etf.bp.olimpis.entity.Prijava;
import org.unibl.etf.bp.olimpis.entity.Runda;
import org.unibl.etf.bp.olimpis.entity.TakmicarskiNastup;
import org.unibl.etf.bp.olimpis.entity.Takmicenje;
import org.unibl.etf.bp.olimpis.enums.Faza;
import org.unibl.etf.bp.olimpis.enums.Medalja;
import org.unibl.etf.bp.olimpis.enums.Pol;
import org.unibl.etf.bp.olimpis.enums.PolSportiste;
import org.unibl.etf.bp.olimpis.enums.Sezona;
import org.unibl.etf.bp.olimpis.enums.StatusNastupa;
import org.unibl.etf.bp.olimpis.enums.TipIgara;
import org.unibl.etf.bp.olimpis.enums.TipOK;
import org.unibl.etf.bp.olimpis.enums.TipSkora;
import org.unibl.etf.bp.olimpis.enums.TipTakmicenja;
import org.unibl.etf.bp.olimpis.enums.VrstaNastupa;

public class TakmicarskiNastupDataAccessImpl implements TakmicarskiNastupDataAccess {
	
	@Override
	public List<TakmicarskiNastup> nastupi(Integer redniBrojRunde, Faza faza, Integer idTakmicenja) {
		List<TakmicarskiNastup> retVal = new ArrayList<TakmicarskiNastup>();
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		String query = "SELECT * FROM view_takmicarski_nastup_detaljno "
				+ "WHERE 1=1 ";
		
		if(redniBrojRunde != null)
			query += "AND RedniBroj=? ";
		if(faza != null)
			query += "AND Faza=? ";
		if(idTakmicenja != null)
			query += "AND IdTakmicenja=? ";
		
		try {
			conn = ConnectionPool.getInstance().checkOut();
			ps = conn.prepareStatement(query);
			
			int index = 1;
			if(redniBrojRunde != null)
				ps.setInt(index++, redniBrojRunde);
			if(faza != null)
				ps.setString(index++, faza.toString());
			if(idTakmicenja != null)
				ps.setInt(index++, idTakmicenja);
			
			rs = ps.executeQuery();
			
			Takmicenje takmicenje = null;
			Prijava prijava = null;
			
			while (rs.next()) {
				takmicenje = new Takmicenje(rs.getInt(3), new OlimpijskeIgre(rs.getInt(5), rs.getInt(6), Sezona.valueOf(rs.getString(7)), TipIgara.fromLabel(rs.getString(8)), rs.getString(9), rs.getDate(10), rs.getDate(11)), new Disciplina(new Sport(rs.getInt(12), rs.getString(13)), rs.getString(14)), Pol.valueOf(rs.getString(15)), TipTakmicenja.fromLabel(rs.getString(16)));
				prijava = new Prijava(takmicenje, new Sportista(rs.getInt(17), new OlimpijskiKomitet(rs.getInt(23), TipOK.valueOf(rs.getString(24)), rs.getString(25)), rs.getString(19), rs.getString(20), rs.getDate(21), PolSportiste.valueOf(rs.getString(22))), rs.getDate(18));
			
				retVal.add(new TakmicarskiNastup(rs.getInt(1), new Runda(rs.getInt(2), takmicenje, Faza.fromLabel(rs.getString(4))),
						prijava,VrstaNastupa.valueOf(rs.getString(26)), StatusNastupa.valueOf(rs.getString(27)), rs.getString(28), 
						TipSkora.fromLabel(rs.getString(29)), rs.getInt(30), Medalja.fromLabel(rs.getString(31))));
			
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
	public boolean dodajTakmicarskiNastup(TakmicarskiNastup nastup) {
		String call = "{ CALL dodaj_nastup(?,?,?,?,?,?,?,?,?, ?) }";
		try (Connection c = ConnectionPool.getInstance().checkOut();
				CallableStatement cs = c.prepareCall(call)) {
			cs.setInt(1, nastup.getRunda().getTakmicenje().getIdTakmicenja());
			cs.setInt(2, nastup.getPrijava().getUcesnik().getIdUcesnika());
			cs.setInt(3, nastup.getRunda().getRedniBroj());
			cs.setString(4, nastup.getRunda().getFaza().toString());
			cs.setString(5, nastup.getVrstaNastupa().toString());
			cs.setString(6, nastup.getStatus().toString());
			cs.setString(7, nastup.getSkor());
			cs.setString(8, nastup.getTipSkora().toString());
			if(nastup.getPlasman() != null)
				cs.setInt(9, nastup.getPlasman());
			else
				cs.setNull(9, Types.INTEGER);
			
			if(nastup.getMedalja() != null)
				cs.setString(10, nastup.getMedalja().toString());
			else
				cs.setNull(10, Types.VARCHAR);
			
			cs.execute();
			return true;
		} catch (SQLException e) {
			MySQLUtilities.getInstance().showSQLException(e);
			return false;
		}
	}
	

	@Override
	public boolean azurirajTakmicarskiNastup(TakmicarskiNastup nastup) {
		String call = "{ CALL azuriraj_nastup(?,?,?,?,?,?,?,?,?,?,?) }";
		try (Connection c = ConnectionPool.getInstance().checkOut();
				CallableStatement cs = c.prepareCall(call)) {
			cs.setInt(1, nastup.getIdNastupa());
			cs.setInt(2, nastup.getRunda().getTakmicenje().getIdTakmicenja());
			cs.setInt(3, nastup.getPrijava().getUcesnik().getIdUcesnika());
			cs.setInt(4, nastup.getRunda().getRedniBroj());
			cs.setString(5, nastup.getRunda().getFaza().toString());
			cs.setString(6, nastup.getVrstaNastupa().toString());
			cs.setString(7, nastup.getStatus().toString());
			cs.setString(8, nastup.getSkor());
			cs.setString(9, nastup.getTipSkora().toString());
			if(nastup.getPlasman() != null)
				cs.setInt(10, nastup.getPlasman());
			else
				cs.setNull(10, Types.INTEGER);
			
			if(nastup.getMedalja() != null)
				cs.setString(11, nastup.getMedalja().toString());
			else
				cs.setNull(11, Types.VARCHAR);
			
			cs.execute();
			return true;
		} catch (SQLException e) {
			MySQLUtilities.getInstance().showSQLException(e);
			return false;
		}
	}
	
	@Override
	public boolean obrisiTakmicarskiNastup(Integer idNastupa) {
		boolean retVal = false;
		Connection conn = null;
		PreparedStatement ps = null;
		
		String query = "DELETE FROM takmicarskinastup WHERE IdNastupa=? ";
		try {
			conn = ConnectionPool.getInstance().checkOut();
			ps = conn.prepareStatement(query);
			ps.setInt(1, idNastupa);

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
