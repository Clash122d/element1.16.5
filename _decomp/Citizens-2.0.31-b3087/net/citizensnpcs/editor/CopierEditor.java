// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.editor;

import org.bukkit.event.EventHandler;
import org.bukkit.Location;
import net.citizensnpcs.trait.CurrentLocation;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.util.Messaging;
import org.bukkit.entity.Player;
import net.citizensnpcs.api.npc.NPC;

public class CopierEditor extends Editor
{
    private final String name;
    private final NPC npc;
    private final Player player;
    
    public CopierEditor(final Player player, final NPC npc) {
        this.player = player;
        this.npc = npc;
        this.name = npc.getRawName();
    }
    
    @Override
    public void begin() {
        Messaging.sendTr((CommandSender)this.player, "citizens.editors.copier.begin", new Object[0]);
    }
    
    @Override
    public void end() {
        Messaging.sendTr((CommandSender)this.player, "citizens.editors.copier.end", new Object[0]);
    }
    
    @EventHandler
    public void onBlockClick(final PlayerInteractEvent event) {
        if (event.getClickedBlock() == null || !event.getPlayer().equals(this.player)) {
            return;
        }
        final NPC copy = this.npc.clone();
        if (!copy.getRawName().equals(this.name)) {
            copy.setName(this.name);
        }
        if (copy.isSpawned() && this.player.isOnline()) {
            final Location location = this.player.getLocation();
            location.getChunk().load();
            copy.teleport(location, PlayerTeleportEvent.TeleportCause.PLUGIN);
            copy.getOrAddTrait(CurrentLocation.class).setLocation(location);
        }
        Messaging.sendTr((CommandSender)this.player, "citizens.commands.npc.copy.copied", this.npc.getName());
    }
}
