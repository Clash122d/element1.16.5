// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.io.OutputStream;
import java.io.ObjectOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.misc.IOUtils;
import java.util.Arrays;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ByteArrayInputStream;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class SerializableType extends BaseDataType
{
    private static final SerializableType singleTon;
    
    public static SerializableType getSingleton() {
        return SerializableType.singleTon;
    }
    
    private SerializableType() {
        super(SqlType.SERIALIZABLE);
    }
    
    protected SerializableType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    @Override
    public Object parseDefaultString(final FieldType fieldType, final String defaultStr) throws SQLException {
        throw new SQLException("Default values for serializable types are not supported");
    }
    
    @Override
    public Object resultToSqlArg(final FieldType fieldType, final DatabaseResults results, final int columnPos) throws SQLException {
        return results.getBytes(columnPos);
    }
    
    @Override
    public Object sqlArgToJava(final FieldType fieldType, final Object sqlArg, final int columnPos) throws SQLException {
        final byte[] bytes = (byte[])sqlArg;
        ObjectInputStream objInStream = null;
        try {
            objInStream = new ObjectInputStream(new ByteArrayInputStream(bytes));
            return objInStream.readObject();
        }
        catch (final Exception e) {
            throw new SQLException("Could not read serialized object from byte array: " + Arrays.toString(bytes) + "(len " + bytes.length + ")", e);
        }
        finally {
            IOUtils.closeQuietly(objInStream);
        }
    }
    
    @Override
    public Object javaToSqlArg(final FieldType fieldType, final Object obj) throws SQLException {
        ObjectOutputStream objOutStream = null;
        try {
            final ByteArrayOutputStream outStream = new ByteArrayOutputStream();
            objOutStream = new ObjectOutputStream(outStream);
            objOutStream.writeObject(obj);
            objOutStream.close();
            objOutStream = null;
            return outStream.toByteArray();
        }
        catch (final Exception e) {
            throw new SQLException("Could not write serialized object to byte array: " + obj, e);
        }
        finally {
            IOUtils.closeQuietly(objOutStream);
        }
    }
    
    @Override
    public boolean isValidForField(final Field field) {
        return Serializable.class.isAssignableFrom(field.getType());
    }
    
    @Override
    public boolean isStreamType() {
        return true;
    }
    
    @Override
    public boolean isComparable() {
        return false;
    }
    
    @Override
    public boolean isAppropriateId() {
        return false;
    }
    
    @Override
    public boolean isArgumentHolderRequired() {
        return true;
    }
    
    @Override
    public Object resultStringToJava(final FieldType fieldType, final String stringValue, final int columnPos) throws SQLException {
        throw new SQLException("Serializable type cannot be converted from string to Java");
    }
    
    @Override
    public Class<?> getPrimaryClass() {
        return Serializable.class;
    }
    
    static {
        singleTon = new SerializableType();
    }
}
