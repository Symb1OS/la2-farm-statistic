package ru.namibios.la2_farm_statistic.utils;

import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public final class DateUtils {

    private DateUtils(){}

    private static final DateFormat TIMER_FORMAT = new SimpleDateFormat("mm:ss");

    public static String getYYYY_MM_DD_HH_MM_SS() {
        SimpleDateFormat format = new SimpleDateFormat("yyyyMMdd_HHmmss");
        return format.format(new Date());
    }

    public static String getYYYY_MM_DD_HH_MM_SS_S() {
        SimpleDateFormat format = new SimpleDateFormat("yyyyMMdd_HHmmss_S");
        return format.format(new Date());
    }

    public static String getDDMMYYYY(Date date){
        SimpleDateFormat format = new SimpleDateFormat("dd.MM.yyyy");
        return format.format(date);
    }

    public static long now(){
        return new Date().getTime();
    }

    public static Timestamp nowTimestamp(){
        return new Timestamp(System.currentTimeMillis());
    }

    public static String time(Long timer) {
        return TIMER_FORMAT.format(new Date(timer));
    }

}