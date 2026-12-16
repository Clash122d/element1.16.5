// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

public enum ResultColumnReferenceStrategy
{
    SOURCE, 
    ALIAS, 
    ORDINAL;
    
    public static ResultColumnReferenceStrategy resolveByName(final String name) {
        if (ResultColumnReferenceStrategy.ALIAS.name().equalsIgnoreCase(name)) {
            return ResultColumnReferenceStrategy.ALIAS;
        }
        if (ResultColumnReferenceStrategy.ORDINAL.name().equalsIgnoreCase(name)) {
            return ResultColumnReferenceStrategy.ORDINAL;
        }
        return ResultColumnReferenceStrategy.SOURCE;
    }
}
