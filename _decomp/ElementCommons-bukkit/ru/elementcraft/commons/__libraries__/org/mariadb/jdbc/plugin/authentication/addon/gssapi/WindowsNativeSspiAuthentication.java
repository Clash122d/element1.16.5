// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.authentication.addon.gssapi;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.sun.jna.platform.win32.Sspi;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import ru.elementcraft.commons.__libraries__.waffle.windows.auth.IWindowsSecurityContext;
import ru.elementcraft.commons.__libraries__.com.sun.jna.platform.win32.SspiUtil;
import ru.elementcraft.commons.__libraries__.waffle.windows.auth.impl.WindowsSecurityContextImpl;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Reader;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;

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
