// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.trait.trait;

import net.citizensnpcs.api.npc.NPC;
import java.util.Iterator;
import org.bukkit.Bukkit;
import net.milkbowl.vault.permission.Permission;
import com.google.common.collect.Sets;
import org.bukkit.entity.Entity;
import java.util.function.BiConsumer;
import java.util.UUID;
import net.citizensnpcs.api.persistence.Persist;
import java.util.Set;
import org.bukkit.entity.Player;
import java.util.function.Function;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("playerfilter")
public class PlayerFilter extends Trait
{
    private Function<Player, Boolean> filter;
    @Persist
    private Set<String> groups;
    private final Set<UUID> hiddenPlayers;
    private BiConsumer<Player, Entity> hideFunction;
    @Persist
    private Mode mode;
    @Persist
    private Set<UUID> players;
    private BiConsumer<Player, Entity> viewFunction;
    private final Set<UUID> viewingPlayers;
    
    public PlayerFilter() {
        super("playerfilter");
        this.groups = null;
        this.hiddenPlayers = Sets.newHashSet();
        this.mode = Mode.DENYLIST;
        this.players = null;
        this.viewingPlayers = Sets.newHashSet();
    }
    
    public PlayerFilter(final BiConsumer<Player, Entity> hideFunction, final BiConsumer<Player, Entity> viewFunction) {
        this();
        this.filter = (Function<Player, Boolean>)(p -> {
            switch (this.mode) {
                case DENYLIST: {
                    if (this.players != null && this.players.contains(p.getUniqueId())) {
                        return Boolean.valueOf(true);
                    }
                    else if (this.groups != null) {
                        final Permission permission = (Permission)Bukkit.getServicesManager().getRegistration((Class)Permission.class).getProvider();
                        if (this.groups.stream().anyMatch(group -> permission.playerInGroup(p, group))) {
                            return Boolean.valueOf(true);
                        }
                        else {
                            break;
                        }
                    }
                    else {
                        break;
                    }
                    break;
                }
                case ALLOWLIST: {
                    if (this.players != null && !this.players.contains(p.getUniqueId())) {
                        return Boolean.valueOf(true);
                    }
                    else if (this.groups != null) {
                        final Permission permission2 = (Permission)Bukkit.getServicesManager().getRegistration((Class)Permission.class).getProvider();
                        final Permission permission;
                        if (!this.groups.stream().anyMatch(group -> permission.playerInGroup(p, group))) {
                            return Boolean.valueOf(true);
                        }
                        else {
                            break;
                        }
                    }
                    else {
                        break;
                    }
                    break;
                }
            }
            return Boolean.valueOf(false);
        });
        this.hideFunction = hideFunction;
        this.viewFunction = viewFunction;
    }
    
    public void addGroup(final String group) {
        if (this.groups == null) {
            this.groups = Sets.newHashSet();
        }
        this.groups.add(group);
        this.recalculate();
    }
    
    public void addPlayer(final UUID uuid) {
        if (this.players == null) {
            this.players = Sets.newHashSet();
        }
        this.players.add(uuid);
        this.getSet().add(uuid);
        this.recalculate();
    }
    
    public void clear() {
        this.players = null;
        this.groups = null;
    }
    
    public Set<String> getGroups() {
        return this.groups;
    }
    
    private Set<UUID> getInverseSet() {
        return (this.mode == Mode.ALLOWLIST) ? this.viewingPlayers : this.hiddenPlayers;
    }
    
    public Set<UUID> getPlayerUUIDs() {
        return this.players;
    }
    
    private Set<UUID> getSet() {
        return (this.mode == Mode.DENYLIST) ? this.viewingPlayers : this.hiddenPlayers;
    }
    
    public boolean isHidden(final Player player) {
        return this.filter != null && this.filter.apply(player);
    }
    
    @Override
    public void onDespawn() {
        this.hiddenPlayers.clear();
        this.viewingPlayers.clear();
    }
    
    public boolean onSeenByPlayer(final Player player) {
        if (this.isHidden(player)) {
            this.hiddenPlayers.add(player.getUniqueId());
            return true;
        }
        this.viewingPlayers.add(player.getUniqueId());
        return false;
    }
    
    public void recalculate() {
        Iterator<UUID> itr = this.viewingPlayers.iterator();
        while (itr.hasNext()) {
            final UUID uuid = itr.next();
            final Player player = Bukkit.getPlayer(uuid);
            if (player == null) {
                itr.remove();
            }
            else {
                if (this.hideFunction == null || !this.filter.apply(player)) {
                    continue;
                }
                this.hideFunction.accept(player, this.npc.getEntity());
                itr.remove();
            }
        }
        itr = this.hiddenPlayers.iterator();
        while (itr.hasNext()) {
            final UUID uuid = itr.next();
            final Player player = Bukkit.getPlayer(uuid);
            if (player == null) {
                itr.remove();
            }
            else {
                if (this.viewFunction == null || this.filter.apply(player)) {
                    continue;
                }
                this.viewFunction.accept(player, this.npc.getEntity());
                itr.remove();
            }
        }
    }
    
    public void removeGroup(final String group) {
        if (this.groups != null) {
            this.groups.remove(group);
        }
        this.recalculate();
    }
    
    public void removePlayer(final UUID uuid) {
        if (this.players != null) {
            this.players.remove(uuid);
        }
        this.getInverseSet().add(uuid);
        this.recalculate();
    }
    
    @Override
    public void run() {
        if (!this.npc.isSpawned() || !this.npc.isUpdating(NPC.NPCUpdate.PACKET)) {
            return;
        }
        this.recalculate();
    }
    
    public void setAllowlist() {
        this.mode = Mode.ALLOWLIST;
        this.recalculate();
    }
    
    public void setDenylist() {
        this.mode = Mode.DENYLIST;
        this.recalculate();
    }
    
    public void setPlayerFilter(final Function<Player, Boolean> filter) {
        this.filter = filter;
        this.recalculate();
    }
    
    public void setPlayers(final Set<UUID> players) {
        this.players = ((players == null) ? null : Sets.newHashSet((Iterable)players));
    }
    
    public enum Mode
    {
        ALLOWLIST, 
        DENYLIST;
    }
}
