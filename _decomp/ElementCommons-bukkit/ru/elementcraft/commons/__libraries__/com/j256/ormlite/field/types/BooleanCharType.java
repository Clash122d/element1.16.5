// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class BooleanCharType extends BooleanType
{
    private static final String DEFAULT_TRUE_FALSE_FORMAT = "10";
    private static final BooleanCharType singleTon;
    
    public static BooleanCharType getSingleton() {
        return BooleanCharType.singleTon;
    }
    
    public BooleanCharType() {
        super(SqlType.CHAR);
    }
    
    @Override
    public Object parseDefaultString(final FieldType fieldType, final String defaultStr) {
        return this.javaToSqlArg(fieldType, Boolean.parseBoolean(defaultStr));
    }
    
    @Override
    public Object javaToSqlArg(final FieldType fieldType, final Object obj) {
        String format = (String)fieldType.getDataTypeConfigObj();
        if (format == null || format.length() < 2) {
            format = "10";
        }
        return obj ? format.charAt(0) : format.charAt(1);
    }
    
    @Override
    public Object resultToSqlArg(final FieldType fieldType, final DatabaseResults results, final int columnPos) throws SQLException {
        return results.getChar(columnPos);
    }
    
    @Override
    public Object sqlArgToJava(final FieldType fieldType, final Object sqlArg, final int columnPos) {
        String format = (String)fieldType.getDataTypeConfigObj();
        if (format == null || format.length() < 2) {
            format = "10";
        }
        return ((char)sqlArg == format.charAt(0)) ? Boolean.TRUE : Boolean.FALSE;
    }
    
    @Override
    public Object resultStringToJava(final FieldType fieldType, final String stringValue, final int columnPos) {
        if (stringValue.length() == 0) {
            return Boolean.FALSE;
        }
        return this.sqlArgToJava(fieldType, stringValue.charAt(0), columnPos);
    }
    
    @Override
    public Object makeConfigObject(final FieldType fieldType) throws SQLException {
        final String format = fieldType.getFormat();
        if (format == null) {
            return "10";
        }
        if (format.length() == 2 && format.charAt(0) != format.charAt(1)) {
            return format;
        }
        throw new SQLException("Invalid boolean format must have 2 different characters that represent true/false like \"10\" or \"tf\": " + format);
    }
    
    static {
        singleTon = new BooleanCharType();
    }
}
