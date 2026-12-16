// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs;

import java.util.Optional;
import net.citizensnpcs.api.npc.NPCRegistry;
import java.util.stream.Stream;
import org.bukkit.Location;
import net.citizensnpcs.api.npc.NPC;
import java.util.function.Function;
import java.util.Objects;
import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.command.CommandSender;
import org.bukkit.OfflinePlayer;
import net.citizensnpcs.npc.NPCSelector;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;

public class CitizensPlaceholders extends PlaceholderExpansion
{
    private final NPCSelector selector;
    
    public CitizensPlaceholders(final NPCSelector selector) {
        this.selector = selector;
    }
    
    public String getAuthor() {
        return "fullwall";
    }
    
    public String getIdentifier() {
        return "citizensplaceholder";
    }
    
    public String getVersion() {
        return "1.0.0";
    }
    
    public String onRequest(final OfflinePlayer player, final String params) {
        if (player == null || !player.isOnline()) {
            return null;
        }
        final NPC selected = this.selector.getSelected((CommandSender)player);
        switch (params) {
            case "citizens_selected_npc_name": {
                return (selected == null) ? "" : selected.getFullName();
            }
            case "citizens_selected_npc_id": {
                return (selected == null) ? "" : Integer.toString(selected.getId());
            }
            case "citizens_selected_npc_uuid": {
                return (selected == null) ? "" : selected.getUniqueId().toString();
            }
            case "citizens_nearest_npc_id": {
                final Location location = player.getPlayer().getLocation();
                final Stream stream = player.getPlayer().getNearbyEntities(25.0, 25.0, 25.0).stream();
                final NPCRegistry npcRegistry = CitizensAPI.getNPCRegistry();
                Objects.requireNonNull(npcRegistry);
                final Optional<NPC> closestNPC = stream.map(npcRegistry::getNPC).filter(e -> e != null && e.getEntity() != player).min((a, b) -> Double.compare(a.getEntity().getLocation().distanceSquared(location), b.getEntity().getLocation().distanceSquared(location)));
                return closestNPC.isPresent() ? Integer.toString(closestNPC.get().getId()) : "";
            }
            default: {
                return null;
            }
        }
    }
    
    public boolean persist() {
        return true;
    }
}
