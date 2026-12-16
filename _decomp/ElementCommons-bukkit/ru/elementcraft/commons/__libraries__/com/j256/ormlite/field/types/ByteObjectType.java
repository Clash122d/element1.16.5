// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class ByteObjectType extends BaseDataType
{
    private static final ByteObjectType singleTon;
    
    public static ByteObjectType getSingleton() {
        return ByteObjectType.singleTon;
    }
    
    private ByteObjectType() {
        super(SqlType.BYTE, new Class[] { Byte.class });
    }
    
    protected ByteObjectType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    @Override
    public Object parseDefaultString(final FieldType fieldType, final String defaultStr) {
        return Byte.parseByte(defaultStr);
    }
    
    @Override
    public Object resultToSqlArg(final FieldType fieldType, final DatabaseResults results, final int columnPos) throws SQLException {
        return results.getByte(columnPos);
    }
    
    @Override
    public Object convertIdNumber(final Number number) {
        return number.byteValue();
    }
    
    @Override
    public boolean isEscapedValue() {
        return false;
    }
    
    static {
        singleTon = new ByteObjectType();
    }
}
