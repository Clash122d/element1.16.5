// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.platform;

import ru.elementcraft.commons.__libraries__.litecommands.command.section.CommandSection;

public interface RegistryPlatform<SENDER>
{
    void registerListener(final CommandSection<SENDER> p0, final ExecuteListener<SENDER> p1, final SuggestionListener<SENDER> p2);
    
    void unregisterListener(final CommandSection<SENDER> p0);
    
    void unregisterAll();
}
