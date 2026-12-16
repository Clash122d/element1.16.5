// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.authentication.addon.gssapi;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.ReadableByteBuf;
import org.ietf.jgss.GSSContext;
import java.security.PrivilegedExceptionAction;
import javax.security.auth.Subject;
import javax.security.auth.login.LoginException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util.ThreadUtils;
import org.ietf.jgss.GSSException;
import org.ietf.jgss.GSSCredential;
import org.ietf.jgss.GSSName;
import org.ietf.jgss.GSSManager;
import org.ietf.jgss.Oid;
import javax.security.auth.login.LoginContext;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.FileOutputStream;
import java.io.File;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Reader;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;

public class StandardGssapiAuthentication implements GssapiAuth
{
    @Override
    public void authenticate(final Writer out, final Reader in, final String servicePrincipalName, final String mechanisms) throws SQLException, IOException {
        if ("".equals(servicePrincipalName)) {
            throw new SQLException("No principal name defined on server. Please set server variable \"gssapi-principal-name\" or set option \"servicePrincipalName\"", "28000");
        }
        if (System.getProperty("java.security.auth.login.config") == null) {
            File jaasConfFile;
            try {
                jaasConfFile = File.createTempFile("jaas.conf", null);
                try (final PrintStream bos = new PrintStream(new FileOutputStream(jaasConfFile))) {
                    bos.print("Krb5ConnectorContext {\ncom.sun.security.auth.module.Krb5LoginModule required useTicketCache=true debug=true renewTGT=true doNotPrompt=true; };");
                }
                jaasConfFile.deleteOnExit();
            }
            catch (final IOException ex) {
                throw new UncheckedIOException(ex);
            }
            System.setProperty("java.security.auth.login.config", jaasConfFile.getCanonicalPath());
        }
        try {
            final LoginContext loginContext = new LoginContext("Krb5ConnectorContext");
            loginContext.login();
            final Subject mySubject = loginContext.getSubject();
            if (!mySubject.getPrincipals().isEmpty()) {
                try {
                    final PrivilegedExceptionAction<Void> action = (PrivilegedExceptionAction<Void>)(() -> {
                        try {
                            final Oid krb5Mechanism = new Oid("1.2.840.113554.1.2.2");
                            final GSSManager manager = GSSManager.getInstance();
                            final GSSName peerName = manager.createName(servicePrincipalName, GSSName.NT_USER_NAME);
                            final GSSContext context = manager.createContext(peerName, krb5Mechanism, null, 0);
                            context.requestMutualAuth(true);
                            byte[] inToken = new byte[0];
                            while (true) {
                                final byte[] outToken = context.initSecContext(inToken, 0, inToken.length);
                                if (outToken != null) {
                                    out.writeBytes(outToken);
                                    out.flush();
                                }
                                if (context.isEstablished()) {
                                    break;
                                }
                                else {
                                    final ReadableByteBuf buf = in.readReusablePacket();
                                    inToken = new byte[buf.readableBytes()];
                                    buf.readBytes(inToken);
                                }
                            }
                        }
                        catch (final GSSException le2) {
                            throw new SQLException("GSS-API authentication exception", "28000", 1045, le2);
                        }
                        return null;
                    });
                    ThreadUtils.callAs(mySubject, () -> action);
                    return;
                }
                catch (final Exception exception) {
                    throw new SQLException("GSS-API authentication exception", "28000", 1045, exception);
                }
                throw new SQLException("GSS-API authentication exception : no credential cache not found.", "28000", 1045);
            }
            throw new SQLException("GSS-API authentication exception : no credential cache not found.", "28000", 1045);
        }
        catch (final LoginException le) {
            throw new SQLException("GSS-API authentication exception", "28000", 1045, le);
        }
    }
}
