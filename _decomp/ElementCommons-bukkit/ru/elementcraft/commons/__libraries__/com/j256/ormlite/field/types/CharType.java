// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.types;

import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.SqlType;

public class CharType extends CharacterObjectType
{
    private static final CharType singleTon;
    
    public static CharType getSingleton() {
        return CharType.singleTon;
    }
    
    private CharType() {
        super(SqlType.CHAR, new Class[] { Character.TYPE });
    }
    
    protected CharType(final SqlType sqlType, final Class<?>[] classes) {
        super(sqlType, classes);
    }
    
    @Override
    public Object javaToSqlArg(final FieldType fieldType, final Object javaObject) {
        final Character character = (Character)javaObject;
        if (character == null || character == '\0') {
            return null;
        }
        return character;
    }
    
    @Override
    public boolean isPrimitive() {
        return true;
    }
    
    static {
        singleTon = new CharType();
    }
}
