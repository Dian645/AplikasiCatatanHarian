package controller;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateUtil {

    private static final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    public static String format(Date date) {
        if (date == null) return "";
        return sdf.format(date);
    }

    public static String today() {
        return sdf.format(new Date());
    }
    
    public static Date parse(String text) {
    try {
        return sdf.parse(text);
    } catch (Exception e) {
        return null;
    }
}

}
