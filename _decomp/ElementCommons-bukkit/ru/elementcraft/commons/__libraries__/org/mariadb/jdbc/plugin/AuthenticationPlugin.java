// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin;

import java.sql.SQLException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Reader;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;

public interface AuthenticationPlugin
{
    ReadableByteBuf process(final Writer p0, final Reader p1, final Context p2) throws IOException, SQLException;
    
    default boolean isMitMProof() {
        return false;
    }
    
    default byte[] hash(final Credential credential) {
        return null;
    }
}
