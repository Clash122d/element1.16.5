// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model;

public enum MutationType
{
    INSERT(true), 
    UPDATE(true), 
    DELETE(false);
    
    private final boolean canSkipTables;
    
    private MutationType(final boolean canSkipTables) {
        this.canSkipTables = canSkipTables;
    }
    
    public boolean canSkipTables() {
        return this.canSkipTables;
    }
}
