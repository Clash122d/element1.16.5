// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.credential.env;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.Credential;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.HostAddress;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Configuration;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.CredentialPlugin;

public class EnvCredentialPlugin implements CredentialPlugin
{
    private Configuration conf;
    private String userName;
    
    @Override
    public String type() {
        return "ENV";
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
        final String envUser = System.getenv((userKey != null) ? userKey : "MARIADB_USER");
        return new Credential((envUser == null) ? this.userName : envUser, System.getenv((pwdKey != null) ? pwdKey : "MARIADB_PWD"));
    }
}
