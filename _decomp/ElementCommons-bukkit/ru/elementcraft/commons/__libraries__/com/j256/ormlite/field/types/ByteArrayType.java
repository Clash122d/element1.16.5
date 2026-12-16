// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class ByteArrayType extends BaseDataType
{
    private static final ByteArrayType singleTon;
    
    public static ByteArrayType getSingleton() {
        return ByteArrayType.singleTon;
    }
    
    private ByteArrayType() {
        super(SqlType.BYTE_ARRAY);
    }
    
    protected ByteArrayType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    @Override
    public Object parseDefaultString(final FieldType fieldType, final String defaultStr) throws SQLException {
        return (defaultStr == null) ? null : this.getBytesImpl(fieldType, defaultStr);
    }
    
    @Override
    public Object resultToSqlArg(final FieldType fieldType, final DatabaseResults results, final int columnPos) throws SQLException {
        return results.getBytes(columnPos);
    }
    
    @Override
    public boolean isArgumentHolderRequired() {
        return true;
    }
    
    @Override
    public boolean dataIsEqual(final Object fieldObj1, final Object fieldObj2) {
        if (fieldObj1 == null) {
            return fieldObj2 == null;
        }
        return fieldObj2 != null && Arrays.equals((byte[])fieldObj1, (byte[])fieldObj2);
    }
    
    @Override
    public Object resultStringToJava(final FieldType fieldType, final String stringValue, final int columnPos) throws SQLException {
        return this.getBytesImpl(fieldType, stringValue);
    }
    
    @Override
    public Class<?> getPrimaryClass() {
        return byte[].class;
    }
    
    @Override
    public boolean isAppropriateId() {
        return true;
    }
    
    private Object getBytesImpl(final FieldType fieldType, final String stringValue) throws SQLException {
        if (fieldType == null || fieldType.getFormat() == null) {
            return stringValue.getBytes();
        }
        try {
            return stringValue.getBytes(fieldType.getFormat());
        }
        catch (final UnsupportedEncodingException e) {
            throw new SQLException("Could not convert default string: " + stringValue, e);
        }
    }
    
    static {
        singleTon = new ByteArrayType();
    }
}
