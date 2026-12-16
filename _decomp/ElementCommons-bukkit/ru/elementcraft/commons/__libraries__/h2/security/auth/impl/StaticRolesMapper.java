// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.security.auth.impl;

import ru.elementcraft.commons.__libraries__.h2.security.auth.AuthenticationException;
import ru.elementcraft.commons.__libraries__.h2.security.auth.AuthenticationInfo;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.security.auth.ConfigProperties;
import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.h2.api.UserToRolesMapper;

public class StaticRolesMapper implements UserToRolesMapper
{
    private Collection<String> roles;
    
    public StaticRolesMapper() {
    }
    
    public StaticRolesMapper(final String... a) {
        this.roles = Arrays.asList(a);
    }
    
    @Override
    public void configure(final ConfigProperties configProperties) {
        final String stringValue = configProperties.getStringValue("roles", "");
        if (stringValue != null) {
            this.roles = new HashSet<String>(Arrays.asList(stringValue.split(",")));
        }
    }
    
    @Override
    public Collection<String> mapUserToRoles(final AuthenticationInfo authenticationInfo) throws AuthenticationException {
        return this.roles;
    }
}
