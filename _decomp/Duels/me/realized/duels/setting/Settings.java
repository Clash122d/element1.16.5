// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.setting;

import lombok.Generated;
import org.bukkit.Location;
import java.util.HashMap;
import org.bukkit.entity.Player;
import java.util.Map;
import me.realized.duels.arena.ArenaImpl;
import me.realized.duels.kit.KitImpl;
import java.util.UUID;
import me.realized.duels.gui.settings.SettingsGui;
import me.realized.duels.DuelsPlugin;

public class Settings
{
    private final DuelsPlugin plugin;
    private final SettingsGui gui;
    private UUID target;
    private String targetName;
    private KitImpl kit;
    private MatchOption matchOption;
    private ArenaImpl arena;
    private int bet;
    private boolean itemBetting;
    private boolean ownInventory;
    private Map<UUID, CachedInfo> cache;
    
    public Settings(final DuelsPlugin plugin, final Player player) {
        this.matchOption = MatchOption.NONE;
        this.cache = new HashMap<UUID, CachedInfo>();
        this.plugin = plugin;
        this.gui = ((player != null) ? plugin.getGuiListener().addGui(player, new SettingsGui(plugin)) : null);
        this.ownInventory = !plugin.getConfiguration().isKitSelectingEnabled();
    }
    
    public Settings(final DuelsPlugin plugin) {
        this(plugin, null);
    }
    
    public void reset() {
        this.target = null;
        this.targetName = null;
        this.kit = null;
        this.matchOption = MatchOption.NONE;
        this.arena = null;
        this.bet = 0;
        this.itemBetting = false;
        this.ownInventory = !this.plugin.getConfiguration().isKitSelectingEnabled();
    }
    
    public void setTarget(final Player target) {
        if (this.target != null && !this.target.equals(target.getUniqueId())) {
            this.reset();
        }
        this.target = target.getUniqueId();
        this.targetName = target.getName();
    }
    
    public void updateGui(final Player player) {
        if (this.gui != null) {
            this.gui.update(player);
        }
    }
    
    public void openGui(final Player player) {
        this.gui.open(player);
    }
    
    public void setBaseLoc(final Player player) {
        this.cache.computeIfAbsent(player.getUniqueId(), result -> new CachedInfo()).setLocation(player.getLocation().clone());
    }
    
    public Location getBaseLoc(final Player player) {
        final CachedInfo info = this.cache.get(player.getUniqueId());
        if (info == null) {
            return null;
        }
        return info.getLocation();
    }
    
    public void setDuelzone(final Player player, final String duelzone) {
        this.cache.computeIfAbsent(player.getUniqueId(), result -> new CachedInfo()).setDuelzone(duelzone);
    }
    
    public String getDuelzone(final Player player) {
        final CachedInfo info = this.cache.get(player.getUniqueId());
        if (info == null) {
            return null;
        }
        return info.getDuelzone();
    }
    
    public void setKit(final KitImpl kit) {
        this.kit = kit;
        this.ownInventory = false;
    }
    
    public void setOwnInventory(final boolean ownInventory) {
        this.ownInventory = ownInventory;
        if (ownInventory) {
            this.kit = null;
        }
    }
    
    public Settings lightCopy() {
        final Settings copy = new Settings(this.plugin);
        copy.target = this.target;
        copy.targetName = this.targetName;
        copy.kit = this.kit;
        copy.matchOption = this.matchOption;
        copy.arena = this.arena;
        copy.bet = this.bet;
        copy.itemBetting = this.itemBetting;
        copy.ownInventory = this.ownInventory;
        copy.cache = new HashMap<UUID, CachedInfo>(this.cache);
        return copy;
    }
    
    @Generated
    public UUID getTarget() {
        return this.target;
    }
    
    @Generated
    public String getTargetName() {
        return this.targetName;
    }
    
    @Generated
    public KitImpl getKit() {
        return this.kit;
    }
    
    @Generated
    public MatchOption getMatchOption() {
        return this.matchOption;
    }
    
    @Generated
    public void setMatchOption(final MatchOption matchOption) {
        this.matchOption = matchOption;
    }
    
    @Generated
    public ArenaImpl getArena() {
        return this.arena;
    }
    
    @Generated
    public void setArena(final ArenaImpl arena) {
        this.arena = arena;
    }
    
    @Generated
    public int getBet() {
        return this.bet;
    }
    
    @Generated
    public void setBet(final int bet) {
        this.bet = bet;
    }
    
    @Generated
    public boolean isItemBetting() {
        return this.itemBetting;
    }
    
    @Generated
    public void setItemBetting(final boolean itemBetting) {
        this.itemBetting = itemBetting;
    }
    
    @Generated
    public boolean isOwnInventory() {
        return this.ownInventory;
    }
    
    @Generated
    public Map<UUID, CachedInfo> getCache() {
        return this.cache;
    }
}
