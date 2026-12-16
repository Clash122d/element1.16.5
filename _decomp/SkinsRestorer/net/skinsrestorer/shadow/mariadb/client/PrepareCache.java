// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.client;

import net.skinsrestorer.shadow.mariadb.export.Prepare;
import net.skinsrestorer.shadow.mariadb.ServerPreparedStatement;

public interface PrepareCache
{
    Prepare get(final String p0, final ServerPreparedStatement p1);
    
    Prepare put(final String p0, final Prepare p1, final ServerPreparedStatement p2);
    
    void reset();
}
