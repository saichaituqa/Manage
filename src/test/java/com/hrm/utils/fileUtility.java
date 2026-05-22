package com.hrm.utils;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class fileUtility {

	public String readingPropertyData(String key) throws IOException {
		
		FileInputStream fis= new FileInputStream("./src/main/resources/commondata.properties");
		
		Properties p=new Properties();
		
		p.load(fis);
		
		String data=p.getProperty(key);
		
		return data;
	}
}
