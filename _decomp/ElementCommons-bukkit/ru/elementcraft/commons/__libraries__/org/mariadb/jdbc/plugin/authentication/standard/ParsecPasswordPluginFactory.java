// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.authentication.standard;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.AuthenticationPlugin;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.HostAddress;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.Configuration;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.AuthenticationPluginFactory;

public class ParsecPasswordPluginFactory implements AuthenticationPluginFactory
{
    @Override
    public String type() {
        return "parsec";
    }
    
    @Override
    public AuthenticationPlugin initialize(final String authenticationData, final byte[] seed, final Configuration conf, final HostAddress hostAddress) {
        return new ParsecPasswordPlugin(authenticationData, seed);
    }
}
