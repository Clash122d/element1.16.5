// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.commands.history;

import net.citizensnpcs.api.CitizensAPI;
import net.citizensnpcs.api.npc.NPCSelector;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.npc.NPC;
import java.util.UUID;

public class CreateNPCHistoryItem implements CommandHistoryItem
{
    private final UUID uuid;
    
    public CreateNPCHistoryItem(final NPC npc) {
        this.uuid = npc.getUniqueId();
    }
    
    @Override
    public void undo(final CommandSender sender, final NPCSelector selector) {
        final NPC npc = CitizensAPI.getNPCRegistry().getByUniqueIdGlobal(this.uuid);
        if (npc != null) {
            npc.destroy();
        }
    }
}
