package domain;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Restaurant {

    public void checkRes() {
        String filePath = "src" + File.separator + "main" + File.separator + "resources" + File.separator + "Rest.properties";
        Properties properties = new Properties();

        try {
            FileInputStream fileInputStream = new FileInputStream(filePath);
            properties.load(fileInputStream);
            fileInputStream.close();

            System.out.println("المطاعم المفتوحة:");

            // هاد اللوب بيمر على كل المطاعم الموجودة بالملف مهما كان عددها
            for (String restaurantName : properties.stringPropertyNames()) {
                String state = properties.getProperty(restaurantName);

                if (state != null && state.equalsIgnoreCase("open")) {
                    System.out.println(restaurantName);
                }
            }

        } catch (IOException e) {
            System.out.println("حدث خطأ أثناء قراءة الملف: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Restaurant r = new Restaurant();
        r.checkRes();
    }
}