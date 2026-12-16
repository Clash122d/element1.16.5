// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.plugin.authentication.addon;

import net.skinsrestorer.shadow.mariadb.plugin.authentication.addon.gssapi.StandardGssapiAuthentication;
import net.skinsrestorer.shadow.mariadb.plugin.authentication.addon.gssapi.GssUtility;
import java.sql.SQLException;
import java.io.IOException;
import net.skinsrestorer.shadow.mariadb.client.impl.StandardReadableByteBuf;
import net.skinsrestorer.shadow.mariadb.client.ReadableByteBuf;
import net.skinsrestorer.shadow.mariadb.client.Context;
import net.skinsrestorer.shadow.mariadb.client.socket.Reader;
import net.skinsrestorer.shadow.mariadb.client.socket.Writer;
import net.skinsrestorer.shadow.mariadb.Configuration;
import net.skinsrestorer.shadow.mariadb.plugin.authentication.addon.gssapi.GssapiAuth;
import net.skinsrestorer.shadow.mariadb.plugin.AuthenticationPlugin;

public class SendGssApiAuthPacket implements AuthenticationPlugin
{
    private static final GssapiAuth gssapiAuth;
    private byte[] seed;
    private String optionServicePrincipalName;
    
    @Override
    public String type() {
        return "auth_gssapi_client";
    }
    
    @Override
    public void initialize(final String authenticationData, final byte[] seed, final Configuration conf) {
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
