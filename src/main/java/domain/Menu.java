package domain;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Menu {

    public void checkMenu() {
        String filePath = "src" + File.separator + "main" + File.separator + "resources" + File.separator + "menu.properties";
        Properties properties = new Properties();

        try {
            FileInputStream fileInputStream = new FileInputStream(filePath);
            properties.load(fileInputStream);
            fileInputStream.close();

            System.out.println("الاكل الموجود:");

            // هاد اللوب بيمر على كل المطاعم الموجودة بالملف مهما كان عددها
            for (String orderName : properties.stringPropertyNames()) {
                String state = properties.getProperty(orderName);

                if (state != null && state.equalsIgnoreCase("available")) {
                    System.out.println(orderName);
                }
            }

        } catch (IOException e) {
            System.out.println("حدث خطأ أثناء قراءة الملف: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Menu m = new Menu();
        m.checkMenu();
    }
}