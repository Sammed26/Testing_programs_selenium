import java.io.IOException;
import java.time.LocalDate;
import java.util.Random;

import org.apache.log4j.Appender;
import org.apache.log4j.ConsoleAppender;
import org.apache.log4j.FileAppender;
import org.apache.log4j.HTMLLayout;
import org.apache.log4j.Layout;
import org.apache.log4j.Logger;
import org.apache.log4j.PatternLayout;
import org.apache.log4j.SimpleLayout;

public class Log4jDemo {

	static Logger log = Logger.getLogger(Log4jDemo.class.getName());
	
	public static void main(String[] args) throws IOException
	{
		
		Random r = new Random();
		
		/*
		 Log4j	
		 	- logging purpose
		 	- open source tool given by apache foundation to record or write the status of 
		 		application at different stages
		 	- log4j we create log4j.properties file
		 	- properties file include information related to appender and layout
		 	- 3 components
		 		- Logger = responsible for logging the details
		 		
		 		- Layout = msg's displaying in which layout
		 			- SimpleLayout, PatternLayout, HTMLLayout, XMLLayout
		 			
		 		- Appender = where to append (in file or console, etc)
		 			- FileAppender, ConsoleAppender, JDBCAppender
		 
		 	- for using log4j
		 		- 2 jar files required / 2 dependencies
		 		- log4j-api
		 		- log4j-core
		 
		 */
		
//		Layout lay = new SimpleLayout();
//		Layout lay = new HTMLLayout();
		Layout lay = new PatternLayout();
		
//		Appender ap = new ConsoleAppender(lay);
		
//		Appender ap = new FileAppender(lay, "fileappender.txt");
		
//		Appender ap = new FileAppender(lay, "logs.html");
//		Appender ap = new FileAppender(lay, "patternlayout"+r.nextInt(100)+".txt");
		LocalDate curr_date = LocalDate.now();
		Appender ap = new FileAppender(lay, "patternlayout"+curr_date + ".txt");
		
		
		log.addAppender(ap);		
		
		log.debug("debugging the code");
		log.info("info here");
		log.warn("warn - here something is wrong but not cause any issue to project");
		log.error("error can be possible here");
		log.fatal("fatal can cause shut down of our application");
		

		
		
		// debug < info < warn < error < fatal
		
		
	}
	
}
