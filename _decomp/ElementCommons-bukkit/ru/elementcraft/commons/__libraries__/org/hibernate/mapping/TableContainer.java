// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

public interface TableContainer
{
    Table findTable(final String p0);
    
    Table getTable(final String p0);
    
    Join findSecondaryTable(final String p0);
    
    Join getSecondaryTable(final String p0);
}
