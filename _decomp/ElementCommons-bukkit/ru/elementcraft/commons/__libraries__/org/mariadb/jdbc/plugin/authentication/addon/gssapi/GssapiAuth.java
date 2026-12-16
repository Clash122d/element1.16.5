// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.authentication.addon.gssapi;

import java.sql.SQLException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Reader;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;

public interface GssapiAuth
{
    void authenticate(final Writer p0, final Reader p1, final String p2, final String p3) throws IOException, SQLException;
}
