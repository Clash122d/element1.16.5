// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.contextual;

import ru.elementcraft.commons.__libraries__.panda_std.Result;
import ru.elementcraft.commons.__libraries__.litecommands.command.Invocation;

@FunctionalInterface
public interface Contextual<SENDER, T>
{
    Result<T, ?> extract(final SENDER p0, final Invocation<SENDER> p1);
}
