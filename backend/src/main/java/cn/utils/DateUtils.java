package cn.utils;
import java.text.ParseException;
import java.text.SimpleDateFormat;
public class DateUtils {
//String 转换成java.sql.Date
	public static java.sql.Date  strToSqlDate(String strDate) {
		String str = strDate;
		SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
		java.util.Date d = null;
		try {
			d = format.parse(str);
			//System.out.println(d);
		} catch (Exception e) {
			e.printStackTrace();
		}
		java.sql.Date date = new java.sql.Date(d.getTime());
		return date;
	}





	/*
	 * 
	 * Mysql 与 java 的时间类型 
		MySql的时间类型有 Java中与之对应的时间类型 
		  date                 java.sql.Date 
		  Datetime          java.sql.Timestamp 
		  Timestamp         java.sql.Timestamp 
		  Time                 java.sql.Time 
		  Year                 java.sql.Date 
		转换相互转换：
		Date date = new Date();//获得系统时间. 
		String nowTime = new SimpleDateFormat(“yyyy-MM-dd HH:mm:ss”).format(date);
		Timestamp goodsC_date = Timestamp.valueOf(nowTime);//把时间转换 
		java.util.Date 是java.sql.Date的父类

	 */
	
	public static java.util.Date string2Date(String date){
		java.util.Date result=null;
		SimpleDateFormat df=new SimpleDateFormat("yyyy-MM-dd");
		try {
			result=df.parse(date);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return result;
	}


	
	public static java.sql.Date  sqlDate2util(java.util.Date util){//java.util.Date 转 java.sql.Date
		java.sql.Date s = new java.sql.Date(util.getTime());
		return s;
	}
	public static java.util.Date  utilDate2sql(java.sql.Date s){// java.sql.Date=>java.util.Date
		java.util.Date u = s;
		return u;
	}
}
