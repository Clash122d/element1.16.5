// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.handle;

import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import ru.elementcraft.commons.__libraries__.litecommands.schematic.Schematic;

public interface InvalidUsageHandler<SENDER> extends Handler<SENDER, Schematic>
{
    void handle(final SENDER p0, final LiteInvocation p1, final Schematic p2);
}
