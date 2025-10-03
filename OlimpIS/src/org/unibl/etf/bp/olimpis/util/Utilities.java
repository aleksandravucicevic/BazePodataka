package org.unibl.etf.bp.olimpis.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Calendar;

import javax.swing.JSpinner;

import org.unibl.etf.bp.olimpis.data.DataAccessFactory;
import org.unibl.etf.bp.olimpis.data.DataAccessFactoryType;

public class Utilities {
	
	private static DataAccessFactory factory;
	private static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

	public static DataAccessFactory getDataAccessFactory() {
		if (factory == null) {
			factory = DataAccessFactory.getFactory(DataAccessFactoryType.MySQL);
		}
		return factory;
	}
	
	public static final String IMAGE_RESOURCES_PATH = "/org/unibl/etf/bp/olimpis/img/";

	public static final String[] YES_NO_OPTIONS = new String[] {
			"   Da   ",
			"   Ne   "
	};

	public static boolean isTextValid(String text) {
		boolean retVal = true;
		for (int i = 0; i < text.length(); i++) {
			char c = text.charAt(i);
			if (!(Character.isLetterOrDigit(c) || c == '-' || c == '_'
					|| c == ' ' || c == '.' || c == ',')) {
				retVal = false;
				break;
			}
		}
		return retVal;
	}

	public static boolean isSearchPatternValid(String pattern) {
		boolean retVal = true;
		for (int i = 0; i < pattern.length(); i++) {
			char c = pattern.charAt(i);
			if (!(Character.isLetterOrDigit(c) || c == '-' || c == '_'
					|| c == ' ' || c == '.' || c == ',' || c == '?' || c == '*')) {
				retVal = false;
				break;
			}
		}
		return retVal;
	}

	public static String toSqlLikePattern(String input) {
		if(input == null || input.isBlank())
			return "%";
		
		String pattern = input.replace("*", "%").replace("?", "_");
		
		return "%" + pattern + "%";
	}
	
	public static String toSqlLikePatternSpec(String input) {
		if(input == null || input.isBlank())
			return "%";
		
		String pattern = input.replace("*", "%").replace("?", "_");
		
		return pattern;
	}
	
	public static boolean isSafeInput(String input) {
	    return input != null && !input.contains("'") && !input.contains(";") && !input.contains("--");
	}
	
	public static boolean tryParseInt(String s) {
		boolean retVal = false;
		if(s == null || s.trim().isEmpty())
			return false;
		try {
			Integer.valueOf(s);
			retVal = true;
		} catch (NumberFormatException e) {
			e.printStackTrace();
		}
		return retVal;
	}

	public static boolean tryParseShort(String s) {
		boolean retVal = false;
		try {
			Short.valueOf(s);
			retVal = true;
		} catch (NumberFormatException e) {
			e.printStackTrace();
		}
		return retVal;
	}

	public static boolean tryParseByte(String s) {
		boolean retVal = false;
		try {
			Byte.valueOf(s);
			retVal = true;
		} catch (NumberFormatException e) {
			e.printStackTrace();
		}
		return retVal;
	}
	
	public static boolean isDateValid(String s) {
		boolean retVal = false;
		try {
			LocalDate.parse(s, formatter);
			retVal = true;
		} catch(DateTimeParseException e) {
			e.printStackTrace();
		}
		return retVal;
	}
	
	public static boolean isYearValid(String s) {
		boolean retVal = false;
		try {
			int year = Integer.parseInt(s);
			retVal = (year>=1901 && year<=2155);
		} catch(NumberFormatException e) {
			e.printStackTrace();
		}
		return retVal;
	}
	
	public static <E extends Enum<E>> boolean isEnumValid(String s, Class<E> enumType) {
		if(s == null)
			return false;
		
		for(E e: enumType.getEnumConstants()) {
			if(e.toString().equalsIgnoreCase(s))
				return true;
		}
		
		return false;
	}
	
	public static java.sql.Date getSqlDateFromSpinner(JSpinner spinner) {
		java.util.Date utilDate = (java.util.Date) spinner.getValue();
		
		Calendar cal = Calendar.getInstance();
		cal.setTime(utilDate);
		cal.set(Calendar.HOUR_OF_DAY, 12);
		cal.set(Calendar.MINUTE, 0);
		cal.set(Calendar.SECOND, 0);
		cal.set(Calendar.MILLISECOND, 0);
		
		return new java.sql.Date(cal.getTimeInMillis());
	}
	
}
