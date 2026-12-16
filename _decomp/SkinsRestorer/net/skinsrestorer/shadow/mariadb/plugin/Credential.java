// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.plugin;

public class Credential
{
    private final String password;
    private final String user;
    
    public Credential(final String user, final String password) {
        this.user = user;
        this.password = password;
    }
    
    public String getUser() {
        return this.user;
    }
    
    public String getPassword() {
        return this.password;
    }
}
