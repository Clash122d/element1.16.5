// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import java.util.Currency;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class CurrencyType extends BaseDataType
{
    public static int DEFAULT_WIDTH;
    private static final CurrencyType singleTon;
    
    public static CurrencyType getSingleton() {
        return CurrencyType.singleTon;
    }
    
    public CurrencyType() {
        super(SqlType.STRING, new Class[] { Currency.class });
    }
    
    public CurrencyType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    @Override
    public int getDefaultWidth() {
        return CurrencyType.DEFAULT_WIDTH;
    }
    
    @Override
    public Object javaToSqlArg(final FieldType fieldType, final Object javaObject) {
        final Currency currency = (Currency)javaObject;
        return currency.getCurrencyCode();
    }
    
    @Override
    public Object parseDefaultString(final FieldType fieldType, final String defaultStr) throws SQLException {
        try {
            return Currency.getInstance(defaultStr).getCurrencyCode();
        }
        catch (final IllegalArgumentException iae) {
            throw new SQLException("Problems with field " + fieldType + " parsing default Currency '", iae);
        }
    }
    
    @Override
    public Object resultToSqlArg(final FieldType fieldType, final DatabaseResults results, final int columnPos) throws SQLException {
        return results.getString(columnPos);
    }
    
    @Override
    public Object sqlArgToJava(final FieldType fieldType, final Object sqlArg, final int columnPos) throws SQLException {
        final String currencyStr = (String)sqlArg;
        try {
            return Currency.getInstance(currencyStr);
        }
        catch (final IllegalArgumentException iae) {
            throw new SQLException("Problems with column " + columnPos + " parsing Currency '" + currencyStr + "'", iae);
        }
    }
    
    @Override
    public boolean isAppropriateId() {
        return false;
    }
    
    static {
        CurrencyType.DEFAULT_WIDTH = 30;
        singleTon = new CurrencyType();
    }
}
