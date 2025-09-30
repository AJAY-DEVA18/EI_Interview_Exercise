package Shared.Logger;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Logger {
    private static Logger instance;

    
    private Logger() {
        System.out.println("Logger initialized successfully");
    }

   
    public static Logger getInstance() {
        if (instance == null) {
           
            synchronized (Logger.class) {
                if (instance == null) {
                    instance = new Logger();
                }
            }
        }
        return instance;
    }

    private String getTimeStamp() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
    }

    private void log(String level, String message) {
       
        if (message == null || message.isEmpty()) {
            System.out.println("[WARN] Cannot log empty message");
            return;
        }
        System.out.println("[" + getTimeStamp() + "] [" + level + "] " + message);
    }

    public void info(String message) { log("INFO", message); }
    public void warn(String message) { log("WARN", message); }
    public void error(String message) { log("ERROR", message); }
}