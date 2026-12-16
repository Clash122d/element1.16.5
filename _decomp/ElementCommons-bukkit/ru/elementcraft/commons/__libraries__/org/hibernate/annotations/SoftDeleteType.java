// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations;

import java.util.Locale;

public enum SoftDeleteType
{
    ACTIVE, 
    DELETED;
    
    private final String defaultColumnName;
    
    private SoftDeleteType() {
        this.defaultColumnName = this.name().toLowerCase(Locale.ROOT);
    }
    
    public String getDefaultColumnName() {
        return this.defaultColumnName;
    }
}
