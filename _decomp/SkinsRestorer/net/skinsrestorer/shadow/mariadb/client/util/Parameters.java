// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.client.util;

public interface Parameters
{
    Parameter get(final int p0);
    
    boolean containsKey(final int p0);
    
    void set(final int p0, final Parameter p1);
    
    int size();
    
    Parameters clone();
}
