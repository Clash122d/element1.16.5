// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.security.auth;

import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.engine.ConnectionInfo;

public class AuthenticationInfo
{
    private ConnectionInfo connectionInfo;
    private String password;
    private String realm;
    Object nestedIdentity;
    
    public AuthenticationInfo(final ConnectionInfo connectionInfo) {
        this.connectionInfo = connectionInfo;
        this.realm = connectionInfo.getProperty("AUTHREALM", null);
        if (this.realm != null) {
            this.realm = StringUtils.toUpperEnglish(this.realm);
        }
        this.password = connectionInfo.getProperty("AUTHZPWD", null);
    }
    
    public String getUserName() {
        return this.connectionInfo.getUserName();
    }
    
    public String getRealm() {
        return this.realm;
    }
    
    public String getPassword() {
        return this.password;
    }
    
    public ConnectionInfo getConnectionInfo() {
        return this.connectionInfo;
    }
    
    public String getFullyQualifiedName() {
        if (this.realm == null) {
            return this.connectionInfo.getUserName();
        }
        return this.connectionInfo.getUserName() + "@" + this.realm;
    }
    
    public Object getNestedIdentity() {
        return this.nestedIdentity;
    }
    
    public void setNestedIdentity(final Object nestedIdentity) {
        this.nestedIdentity = nestedIdentity;
    }
    
    public void clean() {
        this.password = null;
        this.nestedIdentity = null;
        this.connectionInfo.cleanAuthenticationInfo();
    }
}
