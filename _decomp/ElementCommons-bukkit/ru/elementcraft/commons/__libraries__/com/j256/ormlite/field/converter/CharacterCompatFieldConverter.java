// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.converter;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.support.DatabaseResults;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldConverter;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.BaseFieldConverter;

public class CharacterCompatFieldConverter extends BaseFieldConverter
{
    private final FieldConverter wrappedConverter;
    
    public CharacterCompatFieldConverter(final FieldConverter wrappedConverter) {
        this.wrappedConverter = wrappedConverter;
    }
    
    @Override
    public SqlType getSqlType() {
        return SqlType.CHAR;
    }
    
    @Override
    public Object parseDefaultString(final FieldType fieldType, final String defaultStr) throws SQLException {
        final Object character = this.wrappedConverter.parseDefaultString(fieldType, defaultStr);
        if (character == null) {
            return null;
        }
        return character.toString();
    }
    
    @Override
    public Object javaToSqlArg(final FieldType fieldType, final Object obj) throws SQLException {
        final Object character = this.wrappedConverter.javaToSqlArg(fieldType, obj);
        if (character == null) {
            return null;
        }
        return character.toString();
    }
    
    @Override
    public Object resultToSqlArg(final FieldType fieldType, final DatabaseResults results, final int columnPos) throws SQLException {
        return this.wrappedConverter.resultToSqlArg(fieldType, results, columnPos);
    }
    
    @Override
    public Object resultToJava(final FieldType fieldType, final DatabaseResults results, final int columnPos) throws SQLException {
        return this.wrappedConverter.resultToJava(fieldType, results, columnPos);
    }
    
    @Override
    public Object sqlArgToJava(final FieldType fieldType, final Object sqlArg, final int columnPos) throws SQLException {
        return this.wrappedConverter.sqlArgToJava(fieldType, sqlArg, columnPos);
    }
    
    @Override
    public Object resultStringToJava(final FieldType fieldType, final String stringValue, final int columnPos) throws SQLException {
        return this.wrappedConverter.resultStringToJava(fieldType, stringValue, columnPos);
    }
    
    @Override
    public Object makeConfigObject(final FieldType fieldType) throws SQLException {
        return this.wrappedConverter.makeConfigObject(fieldType);
    }
}
