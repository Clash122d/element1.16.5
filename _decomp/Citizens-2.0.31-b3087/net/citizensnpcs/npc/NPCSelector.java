// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.npc;

import org.bukkit.metadata.FixedMetadataValue;
import net.citizensnpcs.api.event.NPCSelectEvent;
import org.bukkit.block.data.Directional;
import net.citizensnpcs.editor.Editor;
import com.google.common.collect.Lists;
import net.citizensnpcs.api.util.Messaging;
import net.citizensnpcs.api.trait.trait.Owner;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.Settings;
import net.citizensnpcs.api.event.NPCRightClickEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.block.Block;
import org.bukkit.World;
import java.util.Iterator;
import net.citizensnpcs.api.event.NPCRemoveEvent;
import java.util.List;
import org.bukkit.metadata.MetadataValue;
import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.command.BlockCommandSender;
import org.bukkit.metadata.Metadatable;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import net.citizensnpcs.api.event.CitizensGetSelectedNPCEvent;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import java.util.UUID;
import org.bukkit.event.Listener;

public class NPCSelector implements Listener, net.citizensnpcs.api.npc.NPCSelector
{
    private UUID consoleSelectedNPC;
    private final Plugin plugin;
    
    public NPCSelector(final Plugin plugin) {
        this.plugin = plugin;
        Bukkit.getPluginManager().registerEvents((Listener)this, plugin);
    }
    
    public NPC getSelected(final CommandSender sender) {
        final CitizensGetSelectedNPCEvent event = new CitizensGetSelectedNPCEvent(sender);
        Bukkit.getPluginManager().callEvent((Event)event);
        if (event.getSelected() != null) {
            return event.getSelected();
        }
        if (sender instanceof Player) {
            return this.getSelectedFromMetadatable((Metadatable)sender);
        }
        if (sender instanceof BlockCommandSender) {
            return this.getSelectedFromMetadatable((Metadatable)((BlockCommandSender)sender).getBlock());
        }
        if (!(sender instanceof ConsoleCommandSender)) {
            return null;
        }
        if (this.consoleSelectedNPC == null) {
            return null;
        }
        return CitizensAPI.getNPCRegistry().getByUniqueIdGlobal(this.consoleSelectedNPC);
    }
    
    private NPC getSelectedFromMetadatable(final Metadatable sender) {
        final List<MetadataValue> metadata = sender.getMetadata("selected");
        if (metadata.size() == 0) {
            return null;
        }
        if (metadata.get(0).value() == null) {
            sender.removeMetadata("selected", this.plugin);
            return null;
        }
        return CitizensAPI.getNPCRegistry().getByUniqueIdGlobal((UUID)metadata.get(0).value());
    }
    
    @EventHandler
    public void onNPCRemove(final NPCRemoveEvent event) {
        final NPC npc = event.getNPC();
        final List<String> selectors = npc.data().get("selectors");
        if (selectors == null) {
            return;
        }
        for (final String value : selectors) {
            if (value.equals("console")) {
                this.consoleSelectedNPC = null;
            }
            else if (value.startsWith("@")) {
                final String[] parts = value.substring(1, value.length()).split(":");
                final World world = Bukkit.getWorld(parts[0]);
                if (world == null) {
                    continue;
                }
                final Block block = world.getBlockAt(Integer.parseInt(parts[1]), Integer.parseInt(parts[2]), Integer.parseInt(parts[3]));
                this.removeMetadata((Metadatable)block);
            }
            else {
                this.removeMetadata((Metadatable)Bukkit.getPlayer(UUID.fromString(value)));
            }
        }
        npc.data().remove("selectors");
    }
    
    @EventHandler
    public void onNPCRightClick(final NPCRightClickEvent event) {
        final Player player = event.getClicker();
        final NPC npc = event.getNPC();
        final List<MetadataValue> selected = player.getMetadata("selected");
        if ((selected == null || selected.size() == 0 || selected.get(0).asInt() != npc.getId()) && Util.matchesItemInHand(player, Settings.Setting.SELECTION_ITEM.asString()) && npc.getOrAddTrait(Owner.class).isOwnedBy((CommandSender)player)) {
            player.removeMetadata("selected", this.plugin);
            this.select((CommandSender)player, npc);
            Messaging.sendWithNPC((CommandSender)player, Settings.Setting.SELECTION_MESSAGE.asString(), npc);
            event.setDelayedCancellation(true);
        }
    }
    
    private void removeMetadata(final Metadatable metadatable) {
        if (metadatable != null) {
            metadatable.removeMetadata("selected", this.plugin);
        }
    }
    
    public void select(final CommandSender sender, final NPC npc) {
        List<String> selectors = npc.data().get("selectors");
        if (selectors == null) {
            selectors = Lists.newArrayList();
            npc.data().set("selectors", selectors);
        }
        if (sender instanceof Player) {
            final Player player = (Player)sender;
            this.setMetadata(npc, (Metadatable)player);
            selectors.add(player.getUniqueId().toString());
            Editor.leave(player);
        }
        else if (sender instanceof BlockCommandSender) {
            Block block = ((BlockCommandSender)sender).getBlock();
            while (block != null) {
                this.setMetadata(npc, (Metadatable)block);
                selectors.add(this.toName(block));
                if (block.getBlockData() instanceof Directional) {
                    block = block.getRelative(((Directional)block.getBlockData()).getFacing());
                    if (block.getType().name().contains("COMMAND_BLOCK")) {
                        continue;
                    }
                    block = null;
                }
                else {
                    block = null;
                }
            }
        }
        else if (sender instanceof ConsoleCommandSender) {
            this.consoleSelectedNPC = npc.getUniqueId();
            selectors.add("console");
        }
        Bukkit.getPluginManager().callEvent((Event)new NPCSelectEvent(npc, sender));
    }
    
    private void setMetadata(final NPC npc, final Metadatable metadatable) {
        if (metadatable.hasMetadata("selected")) {
            metadatable.removeMetadata("selected", this.plugin);
        }
        metadatable.setMetadata("selected", (MetadataValue)new FixedMetadataValue(this.plugin, (Object)npc.getUniqueId()));
    }
    
    private String toName(final Block block) {
        return '@' + block.getWorld().getName() + ":" + Integer.toString(block.getX()) + ":" + Integer.toString(block.getY()) + ":" + Integer.toString(block.getZ());
    }
}
