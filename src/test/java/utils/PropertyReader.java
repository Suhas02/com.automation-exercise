package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyReader {
    private static Properties props = new Properties();
    static {
            try {
                FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
                props.load(fis);
            } catch (IOException e) {
                e.printStackTrace();
            }
    }
    public static String get(String key) {
        System.out.println(props.getProperty(key));
        return props.getProperty(key);
    }
}
