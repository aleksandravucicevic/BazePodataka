package org.unibl.etf.bp.olimpis.data;

import org.unibl.etf.bp.olimpis.data.mysql.MySQLDataAccessFactory;

public abstract class DataAccessFactory {
	
	public abstract OlimpijskeIgreDataAccess getOlimpijskeIgreDataAccess();
	public abstract SportDataAccess getSportDataAccess();
	public abstract DisciplinaDataAccess getDisciplinaDataAccess();
	public abstract OlimpijskiKomitetDataAccess getOlimpijskiKomitetDataAccess();
	public abstract UcesnikDataAccess getUcesnikDataAccess();
	public abstract PrijavaDataAccess getPrijavaDataAccess();
	public abstract RundaDataAccess getRundaDataAccess();
	public abstract TakmicenjeDataAccess getTakmicenjeDataAccess();
	public abstract TakmicarskiNastupDataAccess getTakmicarskiNastupDataAccess();
	public abstract IzvestajiDataAccess getIzvestajiDataAccess();

	public static DataAccessFactory getFactory(DataAccessFactoryType type) {
		if (DataAccessFactoryType.MySQL.equals(type)) {
			return new MySQLDataAccessFactory();
		}
		throw new IllegalArgumentException();
	}
	
}
