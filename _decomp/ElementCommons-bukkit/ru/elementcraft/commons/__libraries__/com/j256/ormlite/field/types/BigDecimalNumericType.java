// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import java.sql.SQLException;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class BigDecimalNumericType extends BaseDataType
{
    private static final BigDecimalNumericType singleTon;
    
    public static BigDecimalNumericType getSingleton() {
        return BigDecimalNumericType.singleTon;
    }
    
    private BigDecimalNumericType() {
        super(SqlType.BIG_DECIMAL);
    }
    
    protected BigDecimalNumericType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    @Override
    public Object parseDefaultString(final FieldType fieldType, final String defaultStr) throws SQLException {
        try {
            return new BigDecimal(defaultStr);
        }
        catch (final IllegalArgumentException e) {
            throw new SQLException("Problems with field " + fieldType + " parsing default BigDecimal string '" + defaultStr + "'", e);
        }
    }
    
    @Override
    public Object resultToSqlArg(final FieldType fieldType, final DatabaseResults results, final int columnPos) throws SQLException {
        return results.getBigDecimal(columnPos);
    }
    
    @Override
    public boolean isAppropriateId() {
        return false;
    }
    
    @Override
    public boolean isEscapedValue() {
        return false;
    }
    
    @Override
    public Class<?> getPrimaryClass() {
        return BigDecimal.class;
    }
    
    static {
        singleTon = new BigDecimalNumericType();
    }
}
