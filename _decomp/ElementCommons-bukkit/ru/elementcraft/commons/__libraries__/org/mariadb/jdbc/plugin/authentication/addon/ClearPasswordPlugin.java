// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.authentication.addon;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Reader;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.AuthenticationPlugin;

public class ClearPasswordPlugin implements AuthenticationPlugin
{
    private String authenticationData;
    
    public ClearPasswordPlugin(final String authenticationData) {
        this.authenticationData = authenticationData;
    }
    
    @Override
    public ReadableByteBuf process(final Writer out, final Reader in, final Context context) throws IOException {
        if (this.authenticationData == null) {
            out.writeEmptyPacket();
        }
        else {
            final byte[] bytePwd = this.authenticationData.getBytes(StandardCharsets.UTF_8);
            out.writeBytes(bytePwd);
            out.writeByte(0);
            out.flush();
        }
        return in.readReusablePacket();
    }
}
