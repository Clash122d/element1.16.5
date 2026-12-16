// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.export.Prepare;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.BasePreparedStatement;

public interface PrepareCache
{
    Prepare get(final String p0, final BasePreparedStatement p1);
    
    Prepare put(final String p0, final Prepare p1, final BasePreparedStatement p2);
    
    void reset();
}
