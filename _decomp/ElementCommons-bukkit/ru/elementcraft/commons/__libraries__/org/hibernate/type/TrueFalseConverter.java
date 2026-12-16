// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.Converter;

@Converter
public class TrueFalseConverter extends CharBooleanConverter
{
    public static final TrueFalseConverter INSTANCE;
    private static final String[] VALUES;
    
    @Override
    protected String[] getValues() {
        return TrueFalseConverter.VALUES;
    }
    
    @Override
    public Boolean toDomainValue(final Character relationalForm) {
        if (relationalForm == null) {
            return null;
        }
        switch ((char)relationalForm) {
            case 'T': {
                return true;
            }
            case 'F': {
                return false;
            }
            default: {
                return null;
            }
        }
    }
    
    @Override
    public Character toRelationalValue(final Boolean domainForm) {
        if (domainForm == null) {
            return null;
        }
        return domainForm ? 'T' : 'F';
    }
    
    static {
        INSTANCE = new TrueFalseConverter();
        VALUES = new String[] { "F", "T" };
    }
}
