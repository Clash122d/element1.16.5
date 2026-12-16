// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.commands.history;

import java.util.List;
import org.bukkit.entity.Entity;
import org.bukkit.command.CommandSender;
import com.google.common.collect.ArrayListMultimap;
import net.citizensnpcs.npc.NPCSelector;
import java.util.UUID;
import com.google.common.collect.ListMultimap;

public class CommandHistory
{
    private final ListMultimap<UUID, CommandHistoryItem> history;
    private final NPCSelector selector;
    
    public CommandHistory(final NPCSelector selector) {
        this.history = (ListMultimap<UUID, CommandHistoryItem>)ArrayListMultimap.create();
        this.selector = selector;
    }
    
    public void add(final CommandSender sender, final CommandHistoryItem item) {
        this.history.put((Object)((sender instanceof Entity) ? ((Entity)sender).getUniqueId() : null), (Object)item);
    }
    
    public boolean undo(final CommandSender sender) {
        final UUID uuid = (sender instanceof Entity) ? ((Entity)sender).getUniqueId() : null;
        final List<CommandHistoryItem> hist = this.history.get((Object)uuid);
        if (hist.size() == 0) {
            return false;
        }
        final CommandHistoryItem item = hist.remove(hist.size() - 1);
        item.undo(sender, this.selector);
        return true;
    }
}
