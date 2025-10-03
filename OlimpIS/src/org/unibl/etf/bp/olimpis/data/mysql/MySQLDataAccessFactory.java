package org.unibl.etf.bp.olimpis.data.mysql;

import org.unibl.etf.bp.olimpis.data.DataAccessFactory;
import org.unibl.etf.bp.olimpis.data.DisciplinaDataAccess;
import org.unibl.etf.bp.olimpis.data.IzvestajiDataAccess;
import org.unibl.etf.bp.olimpis.data.OlimpijskeIgreDataAccess;
import org.unibl.etf.bp.olimpis.data.OlimpijskiKomitetDataAccess;
import org.unibl.etf.bp.olimpis.data.PrijavaDataAccess;
import org.unibl.etf.bp.olimpis.data.RundaDataAccess;
import org.unibl.etf.bp.olimpis.data.SportDataAccess;
import org.unibl.etf.bp.olimpis.data.TakmicarskiNastupDataAccess;
import org.unibl.etf.bp.olimpis.data.TakmicenjeDataAccess;
import org.unibl.etf.bp.olimpis.data.UcesnikDataAccess;

public class MySQLDataAccessFactory extends DataAccessFactory {

	@Override
	public OlimpijskeIgreDataAccess getOlimpijskeIgreDataAccess() {
		return new OlimpijskeIgreDataAccessImpl();
	}

	@Override
	public SportDataAccess getSportDataAccess() {
		return new SportDataAccessImpl();
	}
	
	@Override
	public DisciplinaDataAccess getDisciplinaDataAccess() {
		return new DisciplinaDataAccessImpl();
	}
	
	@Override
	public OlimpijskiKomitetDataAccess getOlimpijskiKomitetDataAccess() {
		return new OlimpijskiKomitetDataAccessImpl();
	}
	
	@Override
	public UcesnikDataAccess getUcesnikDataAccess() {
		return new UcesnikDataAccessImpl();
	}
	
	@Override
	public PrijavaDataAccess getPrijavaDataAccess() {
		return new PrijavaDataAccessImpl();
	}
	
	@Override
	public RundaDataAccess getRundaDataAccess() {
		return new RundaDataAccessImpl();
	}
	
	@Override
	public TakmicenjeDataAccess getTakmicenjeDataAccess() {
		return new TakmicenjeDataAccessImpl();
	}

	@Override
	public TakmicarskiNastupDataAccess getTakmicarskiNastupDataAccess() {
		return new TakmicarskiNastupDataAccessImpl();
	}

	@Override
	public IzvestajiDataAccess getIzvestajiDataAccess() {
		return new IzvestajiDataAccessImpl();
	}

}
