// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.plugin.authentication.addon.gssapi;

import java.io.IOException;
import com.sun.jna.platform.win32.Sspi;
import net.skinsrestorer.shadow.mariadb.client.ReadableByteBuf;
import waffle.windows.auth.IWindowsSecurityContext;
import com.sun.jna.platform.win32.SspiUtil;
import waffle.windows.auth.impl.WindowsSecurityContextImpl;
import net.skinsrestorer.shadow.mariadb.client.socket.Reader;
import net.skinsrestorer.shadow.mariadb.client.socket.Writer;

public class WindowsNativeSspiAuthentication implements GssapiAuth
{
    @Override
    public void authenticate(final Writer out, final Reader in, final String servicePrincipalName, final String mechanisms) throws IOException {
        final IWindowsSecurityContext clientContext = WindowsSecurityContextImpl.getCurrent(mechanisms, servicePrincipalName);
        while (true) {
            final byte[] tokenForTheServerOnTheClient = clientContext.getToken();
            if (tokenForTheServerOnTheClient != null && tokenForTheServerOnTheClient.length > 0) {
                out.writeBytes(tokenForTheServerOnTheClient);
                out.flush();
            }
            if (!clientContext.isContinue()) {
                break;
            }
            final ReadableByteBuf buf = in.readReusablePacket();
            final byte[] tokenForTheClientOnTheServer = new byte[buf.readableBytes()];
            buf.readBytes(tokenForTheClientOnTheServer);
            final Sspi.SecBufferDesc continueToken = (Sspi.SecBufferDesc)new SspiUtil.ManagedSecBufferDesc(2, tokenForTheClientOnTheServer);
            clientContext.initialize(clientContext.getHandle(), continueToken, servicePrincipalName);
        }
        clientContext.dispose();
    }
}
