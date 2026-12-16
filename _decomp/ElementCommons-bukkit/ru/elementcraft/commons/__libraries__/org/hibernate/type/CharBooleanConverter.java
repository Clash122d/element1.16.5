// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.CharacterJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BooleanJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;

public abstract class CharBooleanConverter implements StandardBooleanConverter<Character>
{
    @Override
    public Character convertToDatabaseColumn(final Boolean attribute) {
        return this.toRelationalValue(attribute);
    }
    
    @Override
    public Boolean convertToEntityAttribute(final Character dbData) {
        return this.toDomainValue(dbData);
    }
    
    @Override
    public JavaType<Boolean> getDomainJavaType() {
        return BooleanJavaType.INSTANCE;
    }
    
    @Override
    public JavaType<Character> getRelationalJavaType() {
        return CharacterJavaType.INSTANCE;
    }
    
    protected abstract String[] getValues();
}
