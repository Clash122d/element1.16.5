// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.handle;

import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;

public interface Handler<SENDER, T>
{
    void handle(final SENDER p0, final LiteInvocation p1, final T p2);
}
