// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.Converter;

@Converter
public class YesNoConverter extends CharBooleanConverter
{
    public static final YesNoConverter INSTANCE;
    private static final String[] VALUES;
    
    @Override
    protected String[] getValues() {
        return YesNoConverter.VALUES;
    }
    
    @Override
    public Boolean toDomainValue(final Character relationalForm) {
        if (relationalForm == null) {
            return null;
        }
        switch ((char)relationalForm) {
            case 'Y': {
                return true;
            }
            case 'N': {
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
        return domainForm ? 'Y' : 'N';
    }
    
    static {
        INSTANCE = new YesNoConverter();
        VALUES = new String[] { "N", "Y" };
    }
}
