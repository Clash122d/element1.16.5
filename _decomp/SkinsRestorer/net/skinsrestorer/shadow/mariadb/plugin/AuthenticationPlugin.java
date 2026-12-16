// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.plugin;

import java.sql.SQLException;
import java.io.IOException;
import net.skinsrestorer.shadow.mariadb.client.ReadableByteBuf;
import net.skinsrestorer.shadow.mariadb.client.Context;
import net.skinsrestorer.shadow.mariadb.client.socket.Reader;
import net.skinsrestorer.shadow.mariadb.client.socket.Writer;
import net.skinsrestorer.shadow.mariadb.Configuration;

public interface AuthenticationPlugin
{
    String type();
    
    void initialize(final String p0, final byte[] p1, final Configuration p2);
    
    ReadableByteBuf process(final Writer p0, final Reader p1, final Context p2) throws IOException, SQLException;
}
