// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.handle;

import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.RequiredPermissions;

public interface PermissionHandler<SENDER> extends Handler<SENDER, RequiredPermissions>
{
    void handle(final SENDER p0, final LiteInvocation p1, final RequiredPermissions p2);
}
