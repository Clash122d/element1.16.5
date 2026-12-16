// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class CharacterObjectType extends BaseDataType
{
    private static final CharacterObjectType singleTon;
    
    public static CharacterObjectType getSingleton() {
        return CharacterObjectType.singleTon;
    }
    
    private CharacterObjectType() {
        super(SqlType.CHAR, new Class[] { Character.class });
    }
    
    protected CharacterObjectType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    @Override
    public Object parseDefaultString(final FieldType fieldType, final String defaultStr) throws SQLException {
        if (defaultStr.length() != 1) {
            throw new SQLException("Problems with field " + fieldType + ", default string to long for Character: '" + defaultStr + "'");
        }
        return defaultStr.charAt(0);
    }
    
    @Override
    public Object resultToSqlArg(final FieldType fieldType, final DatabaseResults results, final int columnPos) throws SQLException {
        return results.getChar(columnPos);
    }
    
    static {
        singleTon = new CharacterObjectType();
    }
}
