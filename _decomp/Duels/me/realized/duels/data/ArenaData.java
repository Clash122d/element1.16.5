// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.data;

import me.realized.duels.kit.KitImpl;
import lombok.Generated;
import java.util.function.Predicate;
import java.util.Objects;
import me.realized.duels.DuelsPlugin;
import org.bukkit.Location;
import me.realized.duels.arena.ArenaImpl;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class ArenaData
{
    private String name;
    private Set<String> kits;
    private Map<Integer, LocationData> positions;
    
    private ArenaData() {
        this.kits = new HashSet<String>();
        this.positions = new HashMap<Integer, LocationData>();
    }
    
    public ArenaData(final ArenaImpl arena) {
        this.kits = new HashSet<String>();
        this.positions = new HashMap<Integer, LocationData>();
        this.name = arena.getName();
        arena.getKits().forEach(kit -> this.kits.add(kit.getName()));
        arena.getPositions().entrySet().stream().filter(entry -> entry.getValue().getWorld() != null).forEach(entry -> this.positions.put(entry.getKey(), LocationData.fromLocation(entry.getValue())));
    }
    
    public ArenaImpl toArena(final DuelsPlugin plugin) {
        final ArenaImpl arena = new ArenaImpl(plugin, this.name);
        this.kits.stream().map(name -> plugin.getKitManager().get(name)).filter(Objects::nonNull).forEach(kit -> arena.getKits().add(kit));
        this.positions.forEach((key, value) -> arena.getPositions().put(key, value.toLocation()));
        arena.refreshGui(arena.isAvailable());
        return arena;
    }
    
    @Generated
    public String getName() {
        return this.name;
    }
}
