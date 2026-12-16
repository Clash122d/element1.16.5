// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.authentication.addon;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.authentication.addon.gssapi.StandardGssapiAuthentication;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.authentication.addon.gssapi.GssUtility;
import java.sql.SQLException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.impl.StandardReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Reader;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Configuration;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.authentication.addon.gssapi.GssapiAuth;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.AuthenticationPlugin;

public class SendGssApiAuthPacket implements AuthenticationPlugin
{
    private static final GssapiAuth gssapiAuth;
    private byte[] seed;
    private String optionServicePrincipalName;
    
    public SendGssApiAuthPacket(final byte[] seed, final Configuration conf) {
        this.seed = seed;
        this.optionServicePrincipalName = conf.servicePrincipalName();
    }
    
    @Override
    public ReadableByteBuf process(final Writer out, final Reader in, final Context context) throws IOException, SQLException {
        final ReadableByteBuf buf = new StandardReadableByteBuf(this.seed, this.seed.length);
        final String serverSpn = buf.readStringNullEnd();
        final String servicePrincipalName = (this.optionServicePrincipalName != null) ? this.optionServicePrincipalName : serverSpn;
        String mechanisms = buf.readStringNullEnd();
        if (mechanisms.isEmpty()) {
            mechanisms = "Kerberos";
        }
        SendGssApiAuthPacket.gssapiAuth.authenticate(out, in, servicePrincipalName, mechanisms);
        return in.readReusablePacket();
    }
    
    static {
        GssapiAuth init;
        try {
            init = GssUtility.getAuthenticationMethod();
        }
        catch (final Throwable t) {
            init = new StandardGssapiAuthentication();
        }
        gssapiAuth = init;
    }
}
