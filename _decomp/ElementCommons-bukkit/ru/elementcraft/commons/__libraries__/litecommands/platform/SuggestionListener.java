// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.platform;

import ru.elementcraft.commons.__libraries__.litecommands.suggestion.SuggestionStack;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;

@FunctionalInterface
public interface SuggestionListener<SENDER>
{
    SuggestionStack suggest(final SENDER p0, final LiteInvocation p1);
}
