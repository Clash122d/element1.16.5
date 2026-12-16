// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import java.io.UnsupportedEncodingException;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class StringBytesType extends BaseDataType
{
    private static final String DEFAULT_STRING_BYTES_CHARSET_NAME = "Unicode";
    private static final StringBytesType singleTon;
    
    public static StringBytesType getSingleton() {
        return StringBytesType.singleTon;
    }
    
    private StringBytesType() {
        super(SqlType.BYTE_ARRAY);
    }
    
    protected StringBytesType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    @Override
    public Object parseDefaultString(final FieldType fieldType, final String defaultStr) throws SQLException {
        if (defaultStr == null) {
            return null;
        }
        try {
            return defaultStr.getBytes(this.getCharsetName(fieldType));
        }
        catch (final UnsupportedEncodingException e) {
            throw new SQLException("Could not convert default string: " + defaultStr, e);
        }
    }
    
    @Override
    public Object resultToSqlArg(final FieldType fieldType, final DatabaseResults results, final int columnPos) throws SQLException {
        return results.getBytes(columnPos);
    }
    
    @Override
    public Object sqlArgToJava(final FieldType fieldType, final Object sqlArg, final int columnPos) throws SQLException {
        final byte[] bytes = (byte[])sqlArg;
        final String charsetName = this.getCharsetName(fieldType);
        try {
            return new String(bytes, charsetName);
        }
        catch (final UnsupportedEncodingException e) {
            throw new SQLException("Could not convert string with charset name: " + charsetName, e);
        }
    }
    
    @Override
    public Object javaToSqlArg(final FieldType fieldType, final Object javaObject) throws SQLException {
        final String string = (String)javaObject;
        final String charsetName = this.getCharsetName(fieldType);
        try {
            return string.getBytes(charsetName);
        }
        catch (final UnsupportedEncodingException e) {
            throw new SQLException("Could not convert string with charset name: " + charsetName, e);
        }
    }
    
    @Override
    public boolean isArgumentHolderRequired() {
        return true;
    }
    
    @Override
    public Object resultStringToJava(final FieldType fieldType, final String stringValue, final int columnPos) throws SQLException {
        throw new SQLException("String-bytes type cannot be converted from string to Java");
    }
    
    @Override
    public Class<?> getPrimaryClass() {
        return String.class;
    }
    
    private String getCharsetName(final FieldType fieldType) {
        if (fieldType == null || fieldType.getFormat() == null) {
            return "Unicode";
        }
        return fieldType.getFormat();
    }
    
    static {
        singleTon = new StringBytesType();
    }
}
