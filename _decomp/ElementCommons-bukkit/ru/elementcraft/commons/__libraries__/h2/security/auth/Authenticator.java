// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.security.auth;

import ru.elementcraft.commons.__libraries__.h2.engine.User;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;

public interface Authenticator
{
    User authenticate(final AuthenticationInfo p0, final Database p1) throws AuthenticationException;
    
    void init(final Database p0) throws AuthConfigException;
}
