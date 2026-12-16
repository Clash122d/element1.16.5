// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.plugin.authentication.addon.gssapi;

import java.sql.SQLException;
import java.io.IOException;
import net.skinsrestorer.shadow.mariadb.client.socket.Reader;
import net.skinsrestorer.shadow.mariadb.client.socket.Writer;

public interface GssapiAuth
{
    void authenticate(final Writer p0, final Reader p1, final String p2, final String p3) throws IOException, SQLException;
}
