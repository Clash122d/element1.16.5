// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.IntegerJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BooleanJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Converter;

@Converter
public class NumericBooleanConverter implements StandardBooleanConverter<Integer>
{
    public static final NumericBooleanConverter INSTANCE;
    
    @Override
    public Integer convertToDatabaseColumn(final Boolean attribute) {
        return this.toRelationalValue(attribute);
    }
    
    @Override
    public Boolean convertToEntityAttribute(final Integer dbData) {
        return this.toDomainValue(dbData);
    }
    
    @Override
    public Boolean toDomainValue(final Integer relationalForm) {
        if (relationalForm == null) {
            return null;
        }
        if (1 == relationalForm) {
            return true;
        }
        if (0 == relationalForm) {
            return false;
        }
        return null;
    }
    
    @Override
    public Integer toRelationalValue(final Boolean domainForm) {
        if (domainForm == null) {
            return null;
        }
        return ((boolean)domainForm) ? 1 : 0;
    }
    
    @Override
    public JavaType<Boolean> getDomainJavaType() {
        return BooleanJavaType.INSTANCE;
    }
    
    @Override
    public JavaType<Integer> getRelationalJavaType() {
        return IntegerJavaType.INSTANCE;
    }
    
    static {
        INSTANCE = new NumericBooleanConverter();
    }
}
