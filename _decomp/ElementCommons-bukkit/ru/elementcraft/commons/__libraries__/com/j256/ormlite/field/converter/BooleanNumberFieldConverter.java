// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.converter;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.BaseFieldConverter;

public class BooleanNumberFieldConverter extends BaseFieldConverter
{
    private static final BooleanNumberFieldConverter singleTon;
    
    public static BooleanNumberFieldConverter getSingleton() {
        return BooleanNumberFieldConverter.singleTon;
    }
    
    @Override
    public SqlType getSqlType() {
        return SqlType.BYTE;
    }
    
    @Override
    public Object parseDefaultString(final FieldType fieldType, final String defaultStr) {
        final boolean bool = Boolean.parseBoolean(defaultStr);
        return bool ? 1 : ((Byte)0);
    }
    
    @Override
    public Object javaToSqlArg(final FieldType fieldType, final Object obj) {
        final Boolean bool = (Boolean)obj;
        return bool ? 1 : ((Byte)0);
    }
    
    @Override
    public Object resultToSqlArg(final FieldType fieldType, final DatabaseResults results, final int columnPos) throws SQLException {
        return results.getByte(columnPos);
    }
    
    @Override
    public Object sqlArgToJava(final FieldType fieldType, final Object sqlArg, final int columnPos) {
        final byte arg = (byte)sqlArg;
        return arg == 1;
    }
    
    @Override
    public Object resultStringToJava(final FieldType fieldType, final String stringValue, final int columnPos) {
        return this.sqlArgToJava(fieldType, Byte.parseByte(stringValue), columnPos);
    }
    
    static {
        singleTon = new BooleanNumberFieldConverter();
    }
}
