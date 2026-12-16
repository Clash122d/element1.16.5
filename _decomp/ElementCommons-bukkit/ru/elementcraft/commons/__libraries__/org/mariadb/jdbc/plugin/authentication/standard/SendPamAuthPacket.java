// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.authentication.standard;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Reader;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Configuration;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.AuthenticationPlugin;

public class SendPamAuthPacket implements AuthenticationPlugin
{
    private String authenticationData;
    private Configuration conf;
    private int counter;
    
    public SendPamAuthPacket(final String authenticationData, final Configuration conf) {
        this.counter = 0;
        this.authenticationData = authenticationData;
        this.conf = conf;
    }
    
    @Override
    public ReadableByteBuf process(final Writer out, final Reader in, final Context context) throws SQLException, IOException {
        while (true) {
            ++this.counter;
            String password;
            if (this.counter == 1) {
                password = this.authenticationData;
            }
            else {
                if (!this.conf.nonMappedOptions().containsKey("password" + this.counter)) {
                    throw new SQLException("PAM authentication request multiple passwords, but 'password" + this.counter + "' is not set");
                }
                password = (String)this.conf.nonMappedOptions().get("password" + this.counter);
            }
            final byte[] bytePwd = (password != null) ? password.getBytes(StandardCharsets.UTF_8) : new byte[0];
            out.writeBytes(bytePwd, 0, bytePwd.length);
            out.writeByte(0);
            out.flush();
            final ReadableByteBuf buf = in.readReusablePacket();
            final int type = buf.getUnsignedByte();
            if (type == 254 || type == 0 || type == 255) {
                return buf;
            }
        }
    }
}
