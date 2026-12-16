// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import java.lang.reflect.Field;
import java.text.ParseException;
import java.text.DateFormat;
import java.util.Date;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public abstract class BaseDateType extends BaseDataType
{
    private static final DateStringFormatConfig DEFAULT_DATE_FORMAT_CONFIG;
    private static final DateStringFormatConfig NO_MILLIS_DATE_FORMAT_CONFIG;
    
    protected BaseDateType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    protected BaseDateType(final SqlType sqlType) {
        super(sqlType);
    }
    
    protected static DateStringFormatConfig convertDateStringConfig(final FieldType fieldType, final DateStringFormatConfig defaultDateFormatConfig) {
        if (fieldType == null) {
            return defaultDateFormatConfig;
        }
        final DateStringFormatConfig configObj = (DateStringFormatConfig)fieldType.getDataTypeConfigObj();
        if (configObj == null) {
            return defaultDateFormatConfig;
        }
        return configObj;
    }
    
    protected static Date parseDateString(final DateStringFormatConfig formatConfig, final String dateStr) throws ParseException {
        final DateFormat dateFormat = conditionalFormat(formatConfig, dateStr);
        return dateFormat.parse(dateStr);
    }
    
    protected static String normalizeDateString(final DateStringFormatConfig formatConfig, final String dateStr) throws ParseException {
        final DateFormat dateFormat = conditionalFormat(formatConfig, dateStr);
        final Date date = dateFormat.parse(dateStr);
        return dateFormat.format(date);
    }
    
    @Override
    public boolean isValidForVersion() {
        return true;
    }
    
    @Override
    public Object moveToNextValue(final Object currentValue) {
        final long newVal = System.currentTimeMillis();
        if (currentValue == null) {
            return new Date(newVal);
        }
        if (newVal == ((Date)currentValue).getTime()) {
            return new Date(newVal + 1L);
        }
        return new Date(newVal);
    }
    
    @Override
    public boolean isValidForField(final Field field) {
        return field.getType() == Date.class;
    }
    
    protected DateStringFormatConfig getDefaultDateFormatConfig() {
        return BaseDateType.DEFAULT_DATE_FORMAT_CONFIG;
    }
    
    private static DateFormat conditionalFormat(final DateStringFormatConfig formatConfig, final String dateStr) {
        if (formatConfig == BaseDateType.DEFAULT_DATE_FORMAT_CONFIG && dateStr.indexOf(46) < 0) {
            return BaseDateType.NO_MILLIS_DATE_FORMAT_CONFIG.getDateFormat();
        }
        return formatConfig.getDateFormat();
    }
    
    static {
        DEFAULT_DATE_FORMAT_CONFIG = new DateStringFormatConfig("yyyy-MM-dd HH:mm:ss.SSSSSS");
        NO_MILLIS_DATE_FORMAT_CONFIG = new DateStringFormatConfig("yyyy-MM-dd HH:mm:ss");
    }
}
