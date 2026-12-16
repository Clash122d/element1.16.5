// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import java.text.DateFormat;
import java.util.Date;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import java.text.ParseException;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class DateStringType extends BaseDateType
{
    public static int DEFAULT_WIDTH;
    private static final DateStringType singleTon;
    
    public static DateStringType getSingleton() {
        return DateStringType.singleTon;
    }
    
    private DateStringType() {
        super(SqlType.STRING);
    }
    
    protected DateStringType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    protected DateStringType(final SqlType sqlType) {
        super(sqlType);
    }
    
    @Override
    public Object parseDefaultString(final FieldType fieldType, final String defaultStr) throws SQLException {
        final DateStringFormatConfig formatConfig = BaseDateType.convertDateStringConfig(fieldType, this.getDefaultDateFormatConfig());
        try {
            return BaseDateType.normalizeDateString(formatConfig, defaultStr);
        }
        catch (final ParseException e) {
            throw new SQLException("Problems with field " + fieldType + " parsing default date-string '" + defaultStr + "' using '" + formatConfig + "'", e);
        }
    }
    
    @Override
    public Object resultToSqlArg(final FieldType fieldType, final DatabaseResults results, final int columnPos) throws SQLException {
        return results.getString(columnPos);
    }
    
    @Override
    public Object sqlArgToJava(final FieldType fieldType, final Object sqlArg, final int columnPos) throws SQLException {
        final String value = (String)sqlArg;
        final DateStringFormatConfig formatConfig = BaseDateType.convertDateStringConfig(fieldType, this.getDefaultDateFormatConfig());
        try {
            return BaseDateType.parseDateString(formatConfig, value);
        }
        catch (final ParseException e) {
            throw new SQLException("Problems with column " + columnPos + " parsing date-string '" + value + "' using '" + formatConfig + "'", e);
        }
    }
    
    @Override
    public Object javaToSqlArg(final FieldType fieldType, final Object obj) {
        final DateFormat dateFormat = BaseDateType.convertDateStringConfig(fieldType, this.getDefaultDateFormatConfig()).getDateFormat();
        return dateFormat.format((Date)obj);
    }
    
    @Override
    public Object makeConfigObject(final FieldType fieldType) {
        final String format = fieldType.getFormat();
        if (format == null) {
            return this.getDefaultDateFormatConfig();
        }
        return new DateStringFormatConfig(format);
    }
    
    @Override
    public int getDefaultWidth() {
        return DateStringType.DEFAULT_WIDTH;
    }
    
    @Override
    public Object resultStringToJava(final FieldType fieldType, final String stringValue, final int columnPos) throws SQLException {
        return this.sqlArgToJava(fieldType, stringValue, columnPos);
    }
    
    @Override
    public Class<?> getPrimaryClass() {
        return byte[].class;
    }
    
    static {
        DateStringType.DEFAULT_WIDTH = 50;
        singleTon = new DateStringType();
    }
}
