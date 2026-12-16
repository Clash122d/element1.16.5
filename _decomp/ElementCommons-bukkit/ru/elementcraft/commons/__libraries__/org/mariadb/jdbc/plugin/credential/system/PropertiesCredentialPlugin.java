// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.credential.system;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.Credential;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.HostAddress;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Configuration;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.CredentialPlugin;

public class PropertiesCredentialPlugin implements CredentialPlugin
{
    private Configuration conf;
    private String userName;
    
    @Override
    public String type() {
        return "PROPERTY";
    }
    
    @Override
    public CredentialPlugin initialize(final Configuration conf, final String userName, final HostAddress hostAddress) {
        this.conf = conf;
        this.userName = userName;
        return this;
    }
    
    @Override
    public Credential get() {
        final String userKey = this.conf.nonMappedOptions().getProperty("userKey");
        final String pwdKey = this.conf.nonMappedOptions().getProperty("pwdKey");
        final String propUser = System.getProperty((userKey != null) ? userKey : "mariadb.user");
        return new Credential((propUser == null) ? this.userName : propUser, System.getProperty((pwdKey != null) ? pwdKey : "mariadb.pwd"));
    }
}
