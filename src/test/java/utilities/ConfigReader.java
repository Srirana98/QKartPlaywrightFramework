package utilities;
import java.io.InputStream;
import java.io.IOException;
import java.util.Properties;
public final class ConfigReader {
    private static final Properties p=new Properties();
    static {
        try(InputStream in=ConfigReader.class.getResourceAsStream("/config.properties")){
            if(in==null)throw new IOException("config.properties missing");
            p.load(in);
        }catch(IOException ex){throw new ExceptionInInitializerError(ex);}
    }
    private ConfigReader(){}
    public static String get(String key){
        String value=System.getProperty(key,p.getProperty(key));
        if(value==null)throw new IllegalArgumentException("Missing property: "+key);
        return value;
    }
    public static int number(String key){return Integer.parseInt(get(key));}
    public static boolean flag(String key){return Boolean.parseBoolean(get(key));}
}
