package utilities;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

	private static Properties prop;

	public static void loadConfig() {

		try {
			FileReader fr = new FileReader("src/test/resources/configfiles/config.properties");

			prop = new Properties();
			prop.load(fr);

		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public static String getProperty(String key) {
		return prop.getProperty(key);
	}
}