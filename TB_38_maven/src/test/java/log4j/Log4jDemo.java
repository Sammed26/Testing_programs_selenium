package log4j;

import java.io.IOException;

import org.apache.log4j.Appender;
import org.apache.log4j.ConsoleAppender;
import org.apache.log4j.FileAppender;
import org.apache.log4j.HTMLLayout;
import org.apache.log4j.Layout;
import org.apache.log4j.Logger;
import org.apache.log4j.PatternLayout;
import org.apache.log4j.SimpleLayout;
import org.testng.annotations.Test;

public class Log4jDemo {
	
	static Logger log = Logger.getLogger(Log4jDemo.class.getName());	

	@Test
	public void log4jDemoMethod() throws IOException
	{
		Layout lay = new SimpleLayout();
//		Layout lay = new HTMLLayout();
//		Layout lay = new PatternLayout();
		
//		Appender ap = new ConsoleAppender(lay);
		Appender ap = new FileAppender(lay, "simplelayout.txt");
//		Appender ap = new FileAppender(lay, "htmllayout.html");
		
		log.addAppender(ap);

		log.debug("debugging the code");
		log.info("info here");
		log.warn("warn - something is wrong but not causes project shutdown");
		log.error("error can be possible here");
		log.fatal("fatal can cause project shutdown");
	}
	
}
