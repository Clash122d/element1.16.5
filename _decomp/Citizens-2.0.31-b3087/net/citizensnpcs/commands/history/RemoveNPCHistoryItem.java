// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.commands.history;

import net.citizensnpcs.api.CitizensAPI;
import net.citizensnpcs.api.npc.NPCSelector;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.trait.trait.MobType;
import net.citizensnpcs.api.util.MemoryDataKey;
import net.citizensnpcs.api.npc.NPC;
import java.util.UUID;
import org.bukkit.entity.EntityType;
import net.citizensnpcs.api.util.DataKey;

public class RemoveNPCHistoryItem implements CommandHistoryItem
{
    private final int id;
    private final DataKey key;
    private final EntityType type;
    private final UUID uuid;
    
    public RemoveNPCHistoryItem(final NPC from) {
        from.save(this.key = new MemoryDataKey());
        this.type = from.getOrAddTrait(MobType.class).getType();
        this.uuid = from.getUniqueId();
        this.id = from.getId();
    }
    
    @Override
    public void undo(final CommandSender sender, final NPCSelector selector) {
        final NPC npc = CitizensAPI.getNPCRegistry().createNPC(this.type, this.uuid, this.id, this.key.getString("name"));
        npc.load(this.key);
        selector.select(sender, npc);
    }
}
