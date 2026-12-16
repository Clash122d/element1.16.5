// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.spnego;

import java.util.HashMap;
import javax.security.auth.login.AppConfigurationEntry;
import javax.security.auth.login.Configuration;
import javax.security.auth.callback.CallbackHandler;
import java.net.InetAddress;
import java.security.PrivilegedExceptionAction;
import org.ietf.jgss.GSSContext;
import java.security.PrivilegedActionException;
import javax.security.auth.login.LoginException;
import java.io.IOException;
import java.util.Base64;
import org.ietf.jgss.GSSException;
import org.ietf.jgss.GSSCredential;
import javax.security.auth.Subject;
import javax.security.auth.login.LoginContext;
import org.ietf.jgss.GSSName;
import org.ietf.jgss.GSSManager;
import org.ietf.jgss.Oid;
import java.util.Iterator;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import java.util.Map;

public class SpnegoEngine
{
    private static final String SPNEGO_OID = "1.3.6.1.5.5.2";
    private static final String KERBEROS_OID = "1.2.840.113554.1.2.2";
    private static Map<String, SpnegoEngine> instances;
    private final Logger log;
    private final SpnegoTokenGenerator spnegoGenerator;
    private final String username;
    private final String password;
    private final String servicePrincipalName;
    private final String realmName;
    private final boolean useCanonicalHostname;
    private final String loginContextName;
    private final Map<String, String> customLoginConfig;
    
    public SpnegoEngine(final String username, final String password, final String servicePrincipalName, final String realmName, final boolean useCanonicalHostname, final Map<String, String> customLoginConfig, final String loginContextName, final SpnegoTokenGenerator spnegoGenerator) {
        this.log = LoggerFactory.getLogger((Class)this.getClass());
        this.username = username;
        this.password = password;
        this.servicePrincipalName = servicePrincipalName;
        this.realmName = realmName;
        this.useCanonicalHostname = useCanonicalHostname;
        this.customLoginConfig = customLoginConfig;
        this.spnegoGenerator = spnegoGenerator;
        this.loginContextName = loginContextName;
    }
    
    public SpnegoEngine() {
        this(null, null, null, null, true, null, null, null);
    }
    
    public static SpnegoEngine instance(final String username, final String password, final String servicePrincipalName, final String realmName, final boolean useCanonicalHostname, final Map<String, String> customLoginConfig, final String loginContextName) {
        String key = "";
        if (customLoginConfig != null && !customLoginConfig.isEmpty()) {
            final StringBuilder customLoginConfigKeyValues = new StringBuilder();
            for (final String loginConfigKey : customLoginConfig.keySet()) {
                customLoginConfigKeyValues.append(loginConfigKey).append("=").append(customLoginConfig.get(loginConfigKey));
            }
            key = customLoginConfigKeyValues.toString();
        }
        if (username != null) {
            key += username;
        }
        if (loginContextName != null) {
            key += loginContextName;
        }
        if (!SpnegoEngine.instances.containsKey(key)) {
            SpnegoEngine.instances.put(key, new SpnegoEngine(username, password, servicePrincipalName, realmName, useCanonicalHostname, customLoginConfig, loginContextName, null));
        }
        return SpnegoEngine.instances.get(key);
    }
    
    public String generateToken(final String host) throws SpnegoEngineException {
        GSSContext gssContext = null;
        byte[] token = null;
        try {
            Oid negotiationOid = new Oid("1.3.6.1.5.5.2");
            boolean tryKerberos = false;
            final String spn = this.getCompleteServicePrincipalName(host);
            try {
                final GSSManager manager = GSSManager.getInstance();
                final GSSName serverName = manager.createName(spn, GSSName.NT_HOSTBASED_SERVICE);
                GSSCredential myCred = null;
                if (this.username != null || this.loginContextName != null || (this.customLoginConfig != null && !this.customLoginConfig.isEmpty())) {
                    String contextName = this.loginContextName;
                    if (contextName == null) {
                        contextName = "";
                    }
                    final LoginContext loginContext = new LoginContext(contextName, null, this.getUsernamePasswordHandler(), this.getLoginConfiguration());
                    loginContext.login();
                    final Oid negotiationOidFinal = negotiationOid;
                    final PrivilegedExceptionAction<GSSCredential> action = () -> manager.createCredential(null, Integer.MAX_VALUE, negotiationOidFinal, 0);
                    myCred = Subject.doAs(loginContext.getSubject(), action);
                }
                gssContext = manager.createContext(this.useCanonicalHostname ? serverName.canonicalize(negotiationOid) : serverName, negotiationOid, myCred, 0);
                gssContext.requestMutualAuth(true);
                gssContext.requestCredDeleg(true);
            }
            catch (final GSSException ex) {
                this.log.error("generateToken", (Throwable)ex);
                if (ex.getMajor() != 2) {
                    throw ex;
                }
                this.log.debug("GSSException BAD_MECH, retry with Kerberos MECH");
                tryKerberos = true;
            }
            if (tryKerberos) {
                this.log.debug("Using Kerberos MECH {}", (Object)"1.2.840.113554.1.2.2");
                negotiationOid = new Oid("1.2.840.113554.1.2.2");
                final GSSManager manager = GSSManager.getInstance();
                final GSSName serverName = manager.createName(spn, GSSName.NT_HOSTBASED_SERVICE);
                gssContext = manager.createContext(serverName.canonicalize(negotiationOid), negotiationOid, null, 0);
                gssContext.requestMutualAuth(true);
                gssContext.requestCredDeleg(true);
            }
            if (token == null) {
                token = new byte[0];
            }
            token = gssContext.initSecContext(token, 0, token.length);
            if (token == null) {
                throw new SpnegoEngineException("GSS security context initialization failed");
            }
            if (this.spnegoGenerator != null && negotiationOid.toString().equals("1.2.840.113554.1.2.2")) {
                token = this.spnegoGenerator.generateSpnegoDERObject(token);
            }
            gssContext.dispose();
            final String tokenstr = Base64.getEncoder().encodeToString(token);
            this.log.debug("Sending response '{}' back to the server", (Object)tokenstr);
            return tokenstr;
        }
        catch (final GSSException gsse) {
            this.log.error("generateToken", (Throwable)gsse);
            if (gsse.getMajor() == 9 || gsse.getMajor() == 8) {
                throw new SpnegoEngineException(gsse.getMessage(), gsse);
            }
            if (gsse.getMajor() == 13) {
                throw new SpnegoEngineException(gsse.getMessage(), gsse);
            }
            if (gsse.getMajor() == 10 || gsse.getMajor() == 19 || gsse.getMajor() == 20) {
                throw new SpnegoEngineException(gsse.getMessage(), gsse);
            }
            throw new SpnegoEngineException(gsse.getMessage());
        }
        catch (final IOException | LoginException | PrivilegedActionException ex2) {
            throw new SpnegoEngineException(ex2.getMessage());
        }
    }
    
    String getCompleteServicePrincipalName(String host) {
        String name;
        if (this.servicePrincipalName == null) {
            if (this.useCanonicalHostname) {
                host = this.getCanonicalHostname(host);
            }
            name = "HTTP@" + host;
        }
        else {
            name = this.servicePrincipalName;
            if (this.realmName != null && !name.contains("@")) {
                name = name + "@" + this.realmName;
            }
        }
        this.log.debug("Service Principal Name is {}", (Object)name);
        return name;
    }
    
    private String getCanonicalHostname(final String hostname) {
        String canonicalHostname = hostname;
        try {
            final InetAddress in = InetAddress.getByName(hostname);
            canonicalHostname = in.getCanonicalHostName();
            this.log.debug("Resolved hostname={} to canonicalHostname={}", (Object)hostname, (Object)canonicalHostname);
        }
        catch (final Exception e) {
            this.log.warn("Unable to resolve canonical hostname", (Throwable)e);
        }
        return canonicalHostname;
    }
    
    private CallbackHandler getUsernamePasswordHandler() {
        if (this.username == null) {
            return null;
        }
        return new NamePasswordCallbackHandler(this.username, this.password);
    }
    
    public Configuration getLoginConfiguration() {
        if (this.customLoginConfig != null && !this.customLoginConfig.isEmpty()) {
            return new Configuration() {
                @Override
                public AppConfigurationEntry[] getAppConfigurationEntry(final String name) {
                    return new AppConfigurationEntry[] { new AppConfigurationEntry("com.sun.security.auth.module.Krb5LoginModule", AppConfigurationEntry.LoginModuleControlFlag.REQUIRED, SpnegoEngine.this.customLoginConfig) };
                }
            };
        }
        return null;
    }
    
    static {
        SpnegoEngine.instances = new HashMap<String, SpnegoEngine>();
    }
}
