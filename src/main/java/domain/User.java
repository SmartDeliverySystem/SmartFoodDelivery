package domain;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.Scanner;

public class User {

    private String email;
    private String pass;

    public boolean check(String inputEmail, String inputPass) {

        String filePath = "src" + File.separator + "main" + File.separator + "resources" + File.separator + "users.properties";
        Properties properties = new Properties();

        try {
            FileInputStream fileInputStream = new FileInputStream(filePath);
            properties.load(fileInputStream);
            fileInputStream.close();

            // نرسل الإيميل المدخل كمفتاح (Key)، فيرجع لنا كلمة السر المسجلة له
            String savedPass = properties.getProperty(inputEmail);

            // إذا كان الإيميل موجوداً وكلمة السر مطابقة
            if (savedPass != null && savedPass.equals(inputPass)) {
                this.email = inputEmail;
                this.pass = inputPass;
                return true;
            }

        } catch (IOException e) {
            System.out.println("حدث خطأ أثناء قراءة الملف: " + e.getMessage());
        }

        return false;
    }

    public static void main(String[] args) {
        User u = new User();

        // 1. إنشاء أوبجيكت واحد فقط من Scanner لقراءة كل المدخلات
        Scanner scanner = new Scanner(System.in);

        // 2. قراءة الإيميل من المستخدم
        System.out.println("Enter email:");
        String inputEmail = scanner.nextLine();

        // 3. قراءة كلمة السر من المستخدم
        System.out.println("Enter pass:");
        String inputPass = scanner.nextLine();

        // 4. استدعاء الدالة وتخزين النتيجة في متغير boolean
        boolean isSuccess = u.check(inputEmail, inputPass);

        // 5. طباعة النتيجة
        if (isSuccess) {
            System.out.println("تم تسجيل الدخول بنجاح!");
        } else {
            System.out.println("فشل تسجيل الدخول، البيانات غير مطابقة!");
        }

        // إغلاق الـ scanner بعد الانتهاء
        scanner.close();
    }
}