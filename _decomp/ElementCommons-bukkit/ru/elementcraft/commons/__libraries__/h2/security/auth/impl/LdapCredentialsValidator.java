// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.security.auth.impl;

import javax.naming.Context;
import javax.naming.directory.InitialDirContext;
import java.util.Hashtable;
import ru.elementcraft.commons.__libraries__.h2.security.auth.AuthenticationInfo;
import ru.elementcraft.commons.__libraries__.h2.security.auth.ConfigProperties;
import ru.elementcraft.commons.__libraries__.h2.api.CredentialsValidator;

public class LdapCredentialsValidator implements CredentialsValidator
{
    private String bindDnPattern;
    private String host;
    private int port;
    private boolean secure;
    private String url;
    
    @Override
    public void configure(final ConfigProperties configProperties) {
        this.bindDnPattern = configProperties.getStringValue("bindDnPattern");
        this.host = configProperties.getStringValue("host");
        this.secure = configProperties.getBooleanValue("secure", true);
        this.port = configProperties.getIntValue("port", this.secure ? 636 : 389);
        this.url = "ldap" + (this.secure ? "s" : "") + "://" + this.host + ":" + this.port;
    }
    
    @Override
    public boolean validateCredentials(final AuthenticationInfo authenticationInfo) throws Exception {
        Context context = null;
        try {
            final String replace = this.bindDnPattern.replace("%u", authenticationInfo.getUserName());
            final Hashtable environment = new Hashtable();
            environment.put("java.naming.factory.initial", "com.sun.jndi.ldap.LdapCtxFactory");
            environment.put("java.naming.provider.url", this.url);
            environment.put("java.naming.security.authentication", "simple");
            environment.put("java.naming.security.principal", replace);
            environment.put("java.naming.security.credentials", authenticationInfo.getPassword());
            if (this.secure) {
                environment.put("java.naming.security.protocol", "ssl");
            }
            context = new InitialDirContext(environment);
            authenticationInfo.setNestedIdentity(replace);
            return true;
        }
        finally {
            if (context != null) {
                context.close();
            }
        }
    }
}
