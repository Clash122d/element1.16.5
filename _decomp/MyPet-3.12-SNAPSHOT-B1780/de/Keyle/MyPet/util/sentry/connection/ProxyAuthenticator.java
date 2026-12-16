// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.connection;

import java.net.PasswordAuthentication;
import java.net.Authenticator;

public class ProxyAuthenticator extends Authenticator
{
    private String user;
    private String pass;
    
    public ProxyAuthenticator(final String user, final String pass) {
        this.user = user;
        this.pass = pass;
    }
    
    @Override
    protected PasswordAuthentication getPasswordAuthentication() {
        if (this.getRequestorType() == RequestorType.PROXY) {
            return new PasswordAuthentication(this.user, this.pass.toCharArray());
        }
        return null;
    }
}
