// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.plugin.authentication.addon;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import net.skinsrestorer.shadow.mariadb.client.ReadableByteBuf;
import net.skinsrestorer.shadow.mariadb.client.Context;
import net.skinsrestorer.shadow.mariadb.client.socket.Reader;
import net.skinsrestorer.shadow.mariadb.client.socket.Writer;
import net.skinsrestorer.shadow.mariadb.Configuration;
import net.skinsrestorer.shadow.mariadb.plugin.AuthenticationPlugin;

public class ClearPasswordPlugin implements AuthenticationPlugin
{
    public static final String TYPE = "mysql_clear_password";
    private String authenticationData;
    
    @Override
    public String type() {
        return "mysql_clear_password";
    }
    
    @Override
    public void initialize(final String authenticationData, final byte[] authData, final Configuration conf) {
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
