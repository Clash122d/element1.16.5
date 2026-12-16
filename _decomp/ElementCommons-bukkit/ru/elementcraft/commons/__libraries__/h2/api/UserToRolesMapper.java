// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.api;

import ru.elementcraft.commons.__libraries__.h2.security.auth.AuthenticationException;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.h2.security.auth.AuthenticationInfo;
import ru.elementcraft.commons.__libraries__.h2.security.auth.Configurable;

public interface UserToRolesMapper extends Configurable
{
    Collection<String> mapUserToRoles(final AuthenticationInfo p0) throws AuthenticationException;
}
