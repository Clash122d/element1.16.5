// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.engine;

import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;
import ru.elementcraft.commons.__libraries__.h2.security.auth.AuthenticationInfo;

public class UserBuilder
{
    public static User buildUser(final AuthenticationInfo authenticationInfo, final Database database, final boolean b) {
        final User user = new User(database, b ? database.allocateObjectId() : -1, authenticationInfo.getFullyQualifiedName(), false);
        user.setUserPasswordHash((authenticationInfo.getRealm() == null) ? authenticationInfo.getConnectionInfo().getUserPasswordHash() : MathUtils.secureRandomBytes(64));
        user.setTemporary(!b);
        return user;
    }
}
