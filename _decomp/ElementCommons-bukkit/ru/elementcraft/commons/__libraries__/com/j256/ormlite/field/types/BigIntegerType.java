// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class BigIntegerType extends BaseDataType
{
    public static int DEFAULT_WIDTH;
    private static final BigIntegerType singleTon;
    
    public static BigIntegerType getSingleton() {
        return BigIntegerType.singleTon;
    }
    
    protected BigIntegerType() {
        super(SqlType.STRING, new Class[] { BigInteger.class });
    }
    
    protected BigIntegerType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    @Override
    public Object parseDefaultString(final FieldType fieldType, final String defaultStr) throws SQLException {
        try {
            return new BigInteger(defaultStr).toString();
        }
        catch (final IllegalArgumentException e) {
            throw new SQLException("Problems with field " + fieldType + " parsing default BigInteger string '" + defaultStr + "'", e);
        }
    }
    
    @Override
    public Object resultToSqlArg(final FieldType fieldType, final DatabaseResults results, final int columnPos) throws SQLException {
        return results.getString(columnPos);
    }
    
    @Override
    public Object sqlArgToJava(final FieldType fieldType, final Object sqlArg, final int columnPos) throws SQLException {
        try {
            return new BigInteger((String)sqlArg);
        }
        catch (final IllegalArgumentException e) {
            throw new SQLException("Problems with column " + columnPos + " parsing BigInteger string '" + sqlArg + "'", e);
        }
    }
    
    @Override
    public Object javaToSqlArg(final FieldType fieldType, final Object obj) {
        final BigInteger bigInteger = (BigInteger)obj;
        return bigInteger.toString();
    }
    
    @Override
    public Object moveToNextValue(final Object currentValue) {
        if (currentValue == null) {
            return BigInteger.ONE;
        }
        return ((BigInteger)currentValue).add(BigInteger.ONE);
    }
    
    @Override
    public Object convertIdNumber(final Number number) {
        return BigInteger.valueOf(number.longValue());
    }
    
    @Override
    public boolean isValidGeneratedType() {
        return true;
    }
    
    @Override
    public boolean isValidForVersion() {
        return true;
    }
    
    @Override
    public int getDefaultWidth() {
        return BigIntegerType.DEFAULT_WIDTH;
    }
    
    static {
        BigIntegerType.DEFAULT_WIDTH = 255;
        singleTon = new BigIntegerType();
    }
}
