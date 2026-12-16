// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class BigDecimalStringType extends BaseDataType
{
    public static int DEFAULT_WIDTH;
    private static final BigDecimalStringType singleTon;
    
    public static BigDecimalStringType getSingleton() {
        return BigDecimalStringType.singleTon;
    }
    
    private BigDecimalStringType() {
        super(SqlType.STRING, new Class[] { BigDecimal.class });
    }
    
    protected BigDecimalStringType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    @Override
    public Object parseDefaultString(final FieldType fieldType, final String defaultStr) throws SQLException {
        try {
            return new BigDecimal(defaultStr).toString();
        }
        catch (final IllegalArgumentException e) {
            throw new SQLException("Problems with field " + fieldType + " parsing default BigDecimal string '" + defaultStr + "'", e);
        }
    }
    
    @Override
    public Object resultToSqlArg(final FieldType fieldType, final DatabaseResults results, final int columnPos) throws SQLException {
        return results.getString(columnPos);
    }
    
    @Override
    public Object sqlArgToJava(final FieldType fieldType, final Object sqlArg, final int columnPos) throws SQLException {
        try {
            return new BigDecimal((String)sqlArg);
        }
        catch (final IllegalArgumentException e) {
            throw new SQLException("Problems with column " + columnPos + " parsing BigDecimal string '" + sqlArg + "'", e);
        }
    }
    
    @Override
    public Object javaToSqlArg(final FieldType fieldType, final Object obj) {
        final BigDecimal bigInteger = (BigDecimal)obj;
        return bigInteger.toString();
    }
    
    @Override
    public int getDefaultWidth() {
        return BigDecimalStringType.DEFAULT_WIDTH;
    }
    
    @Override
    public boolean isAppropriateId() {
        return false;
    }
    
    static {
        BigDecimalStringType.DEFAULT_WIDTH = 255;
        singleTon = new BigDecimalStringType();
    }
}
