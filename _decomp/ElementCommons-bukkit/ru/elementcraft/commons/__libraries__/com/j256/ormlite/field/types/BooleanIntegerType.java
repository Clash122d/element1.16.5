// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class BooleanIntegerType extends BooleanType
{
    private static final Integer TRUE_VALUE;
    private static final Integer FALSE_VALUE;
    private static final BooleanIntegerType singleTon;
    
    public static BooleanIntegerType getSingleton() {
        return BooleanIntegerType.singleTon;
    }
    
    public BooleanIntegerType() {
        super(SqlType.INTEGER);
    }
    
    @Override
    public Object parseDefaultString(final FieldType fieldType, final String defaultStr) {
        return this.javaToSqlArg(fieldType, Boolean.parseBoolean(defaultStr));
    }
    
    @Override
    public Object javaToSqlArg(final FieldType fieldType, final Object obj) {
        return obj ? BooleanIntegerType.TRUE_VALUE : BooleanIntegerType.FALSE_VALUE;
    }
    
    @Override
    public Object resultToSqlArg(final FieldType fieldType, final DatabaseResults results, final int columnPos) throws SQLException {
        return results.getInt(columnPos);
    }
    
    @Override
    public Object sqlArgToJava(final FieldType fieldType, final Object sqlArg, final int columnPos) {
        return ((int)sqlArg == 0) ? Boolean.FALSE : Boolean.TRUE;
    }
    
    @Override
    public Object resultStringToJava(final FieldType fieldType, final String stringValue, final int columnPos) {
        if (stringValue.length() == 0) {
            return Boolean.FALSE;
        }
        return this.sqlArgToJava(fieldType, Integer.parseInt(stringValue), columnPos);
    }
    
    static {
        TRUE_VALUE = 1;
        FALSE_VALUE = 0;
        singleTon = new BooleanIntegerType();
    }
}
