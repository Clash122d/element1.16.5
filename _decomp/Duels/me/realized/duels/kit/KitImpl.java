// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.kit;

import lombok.Generated;
import me.realized.duels.setting.Settings;
import me.realized.duels.arena.ArenaImpl;
import org.bukkit.command.CommandSender;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import me.realized.duels.api.event.kit.KitEquipEvent;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import me.realized.duels.util.inventory.InventoryUtil;
import java.util.HashSet;
import org.bukkit.entity.Player;
import java.util.HashMap;
import me.realized.duels.util.inventory.ItemBuilder;
import org.bukkit.Material;
import me.realized.duels.DuelsPlugin;
import java.util.Set;
import org.bukkit.inventory.ItemStack;
import java.util.Map;
import me.realized.duels.api.kit.Kit;
import me.realized.duels.gui.BaseButton;

public class KitImpl extends BaseButton implements Kit
{
    private final String name;
    private final Map<String, Map<Integer, ItemStack>> items;
    private boolean usePermission;
    private boolean arenaSpecific;
    private Set<Characteristic> characteristics;
    private boolean removed;
    
    public KitImpl(final DuelsPlugin plugin, final String name, final ItemStack displayed, final boolean usePermission, final boolean arenaSpecific, final Set<Characteristic> characteristics) {
        super(plugin, (displayed != null) ? displayed : ItemBuilder.of(Material.DIAMOND_SWORD).name("&7&l" + name).lore("&aClick to send", "&aa duel request", "&awith this kit!").build());
        this.items = new HashMap<String, Map<Integer, ItemStack>>();
        this.name = name;
        this.usePermission = usePermission;
        this.arenaSpecific = arenaSpecific;
        this.characteristics = characteristics;
    }
    
    public KitImpl(final DuelsPlugin plugin, final String name, final Player player) {
        this(plugin, name, null, false, false, new HashSet<Characteristic>());
        InventoryUtil.addToMap(player, this.items);
    }
    
    @NotNull
    @Override
    public ItemStack getDisplayed() {
        return super.getDisplayed();
    }
    
    @Override
    public void setDisplayed(final ItemStack displayed) {
        super.setDisplayed(displayed);
        this.kitManager.saveKits();
    }
    
    public boolean hasCharacteristic(final Characteristic characteristic) {
        return this.characteristics.contains(characteristic);
    }
    
    public void toggleCharacteristic(final Characteristic characteristic) {
        if (this.hasCharacteristic(characteristic)) {
            this.characteristics.remove(characteristic);
        }
        else {
            this.characteristics.add(characteristic);
        }
        this.kitManager.saveKits();
    }
    
    @Override
    public void setUsePermission(final boolean usePermission) {
        this.usePermission = usePermission;
        this.kitManager.saveKits();
    }
    
    @Override
    public void setArenaSpecific(final boolean arenaSpecific) {
        this.arenaSpecific = arenaSpecific;
        this.kitManager.saveKits();
    }
    
    @Override
    public boolean equip(@NotNull final Player player) {
        Objects.requireNonNull(player, "player");
        final KitEquipEvent event = new KitEquipEvent(player, this);
        Bukkit.getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            return false;
        }
        InventoryUtil.fillFromMap(player, this.items);
        player.updateInventory();
        return true;
    }
    
    @Override
    public void onClick(final Player player) {
        final String permission = String.format("duels.kits.%s", this.name.replace(" ", "-").toLowerCase());
        if (this.usePermission && !player.hasPermission("duels.kits.*") && !player.hasPermission(permission)) {
            this.lang.sendMessage((CommandSender)player, "ERROR.no-permission", "permission", permission);
            return;
        }
        final Settings settings = this.settingManager.getSafely(player);
        if (settings.getArena() != null && !this.arenaManager.isSelectable(this, settings.getArena())) {
            settings.setArena(null);
        }
        settings.setKit(this);
        settings.openGui(player);
    }
    
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || this.getClass() != other.getClass()) {
            return false;
        }
        final KitImpl kit = (KitImpl)other;
        return Objects.equals(this.name, kit.name);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.name);
    }
    
    @Generated
    @Override
    public String getName() {
        return this.name;
    }
    
    @Generated
    public Map<String, Map<Integer, ItemStack>> getItems() {
        return this.items;
    }
    
    @Generated
    @Override
    public boolean isUsePermission() {
        return this.usePermission;
    }
    
    @Generated
    @Override
    public boolean isArenaSpecific() {
        return this.arenaSpecific;
    }
    
    @Generated
    public Set<Characteristic> getCharacteristics() {
        return this.characteristics;
    }
    
    @Generated
    @Override
    public boolean isRemoved() {
        return this.removed;
    }
    
    @Generated
    void setRemoved(final boolean removed) {
        this.removed = removed;
    }
    
    public enum Characteristic
    {
        SOUP, 
        SUMO, 
        UHC, 
        COMBO;
    }
}
