// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.core.command;

import org.by1337.blib.core.chat.TellRaw;
import org.bukkit.entity.Player;
import org.by1337.blib.core.SummonCommand;
import org.jetbrains.annotations.Nullable;
import org.by1337.blib.world.BLocation;
import org.jetbrains.annotations.NotNull;
import org.by1337.blib.command.CommandUtil;

public class BCommandUtil implements CommandUtil
{
    @Override
    public void summon(@NotNull final String entityType, @NotNull final BLocation location, @Nullable final String nbt) {
        SummonCommand.execute(entityType, location, nbt);
    }
    
    @Override
    public void tellRaw(@NotNull final String message, @NotNull final Player player) {
        TellRaw.tell(message, player);
    }
}
