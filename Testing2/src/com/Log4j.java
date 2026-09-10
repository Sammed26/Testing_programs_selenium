package com;

import java.io.IOException;

import org.apache.log4j.Appender;
import org.apache.log4j.FileAppender;
import org.apache.log4j.Layout;
import org.apache.log4j.Logger;
import org.apache.log4j.SimpleLayout;

public class Log4j {

	static Logger log = Logger.getLogger(Log4j.class.getName());
	
	public static void main(String[] args) throws IOException
	{
		System.out.println("this is log4j implementation");
		Layout lyt = new SimpleLayout();
		Appender ap = new FileAppender(lyt, "logs.txt");
		
		log.addAppender(ap);
		
		log.debug("debug method");
		log.info("info method");
		log.warn("warn method");
		log.error("error method");
		log.fatal("fatal method");
	}
}
