// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.security.auth.impl;

import ru.elementcraft.commons.__libraries__.h2.security.auth.AuthenticationException;
import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.h2.security.auth.AuthenticationInfo;
import ru.elementcraft.commons.__libraries__.h2.security.auth.ConfigProperties;
import ru.elementcraft.commons.__libraries__.h2.api.UserToRolesMapper;

public class AssignRealmNameRole implements UserToRolesMapper
{
    private String roleNameFormat;
    
    public AssignRealmNameRole() {
        this("@%s");
    }
    
    public AssignRealmNameRole(final String roleNameFormat) {
        this.roleNameFormat = roleNameFormat;
    }
    
    @Override
    public void configure(final ConfigProperties configProperties) {
        this.roleNameFormat = configProperties.getStringValue("roleNameFormat", this.roleNameFormat);
    }
    
    @Override
    public Collection<String> mapUserToRoles(final AuthenticationInfo authenticationInfo) throws AuthenticationException {
        return Arrays.asList(String.format(this.roleNameFormat, authenticationInfo.getRealm()));
    }
}
