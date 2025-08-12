package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadConfig {
        private Properties prop;

        public ReadConfig() {
            try {
                FileInputStream fis = new FileInputStream("./src/main/resources/Userdetails.properties");
                prop = new Properties();
                prop.load(fis);
            } catch (IOException e) {
                e.printStackTrace();
                throw new RuntimeException("Failed to load config.properties file.");
            }
        }

        public String getDob() {
            return prop.getProperty("dob");
        }

        public String getSubjects() {
            return prop.getProperty("subjects");
        }

        public String getHobbies() {
            return prop.getProperty("hobbies");
        }

        public String getPicture() {
            return prop.getProperty("picture");
        }

        public String getStateCity() {
            return prop.getProperty("stateCity");
        }

        public String getImagePath() {
            return prop.getProperty("image");
        }

        // You can add a generic getter too
        public String getProperty(String key) {
            return prop.getProperty(key);
        }



    }


