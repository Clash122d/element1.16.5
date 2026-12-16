// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.commands.history;

import net.citizensnpcs.api.npc.NPCSelector;
import org.bukkit.command.CommandSender;

public interface CommandHistoryItem
{
    void undo(final CommandSender p0, final NPCSelector p1);
}
