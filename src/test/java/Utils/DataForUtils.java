package Utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Properties;
import com.google.gson.JsonParser;
import com.jayway.jsonpath.JsonPath;

public class DataForUtils {
	/**
	 * Read a JSON file and return it as a string
	 * Reads the entire content of a JSON file into a single string
	 * IOException if file is missing or unreadable
	 * @param filePath
	 * @return
	 * @throws IOException
	 */
	public static String readJsonFileToString(String filePath)throws IOException{
		byte[] data=Files.readAllBytes(Paths.get(filePath));
		return new String(data);
		}
	/**
	 * Load a .properties file and fetch a value by key
	 * Reads a .properties file and returns the value for a given key
	 * @param filePath
	 * @param key
	 * @return
	 */
	public static String readPropertiesFile(String filePath,String key) {
		String value=null;
		System.out.println("Reading properties file  from  :: "+filePath);
		Properties properties=new Properties();
		try {
			FileInputStream input=new FileInputStream(filePath);
			  properties.load(input);
		value=properties.getProperty(key);
		  System.out.println("Value for Key '"+key+ "' "+value);
		} catch (IOException e) {
			System.out.println("Error reading property files :: "+e.getMessage());
			e.printStackTrace();
		}
		return value;
		}
	
	/**
	 * Load a test JSON file and parse it into a JSON object
	 * Loads test data from a predefined JSON file and parses it.
	 * @param jsonPath
	 * @return
	 */
	public static Object getTestData(String jsonPath) {
		Object data=null;
		try {
			String jsonString=readJsonFileToString(constants1.FileConstants.TEST_DATA_PATH);
			//data=com.google.gson.JsonParser.parseString(jsonData);
			//JsonPath.read(jsonString,jsonPath);
			data=JsonPath.read(jsonString,jsonPath);
			System.out.println("Data Loaded from JSON :: "+data);
		} catch (IOException e) {
			System.out.println("Error Reading JSON File :: "+e.getMessage());
			e.printStackTrace();
		}
		return data;
		}

}
