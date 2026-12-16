// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.util;

public interface Parameters
{
    Parameter get(final int p0);
    
    boolean containsKey(final int p0);
    
    void set(final int p0, final Parameter p1);
    
    int size();
    
    Parameters clone();
}
