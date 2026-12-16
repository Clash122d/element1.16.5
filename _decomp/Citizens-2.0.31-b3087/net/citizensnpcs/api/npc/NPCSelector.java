// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.npc;

import org.bukkit.command.CommandSender;

public interface NPCSelector
{
    NPC getSelected(final CommandSender p0);
    
    void select(final CommandSender p0, final NPC p1);
}
