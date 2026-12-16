// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.jdbc;

import java.sql.NClob;
import java.sql.Clob;
import java.sql.Blob;
import java.sql.ResultSet;
import java.sql.Statement;

public interface ResourceRegistry
{
    boolean hasRegisteredResources();
    
    void releaseResources();
    
    void register(final Statement p0, final boolean p1);
    
    void release(final Statement p0);
    
    void register(final ResultSet p0, final Statement p1);
    
    void release(final ResultSet p0, final Statement p1);
    
    void register(final Blob p0);
    
    void release(final Blob p0);
    
    void register(final Clob p0);
    
    void release(final Clob p0);
    
    void register(final NClob p0);
    
    void release(final NClob p0);
    
    void cancelLastQuery();
}
