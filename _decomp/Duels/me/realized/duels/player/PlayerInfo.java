// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.player;

import lombok.Generated;
import java.util.Collection;
import me.realized.duels.util.PlayerUtil;
import me.realized.duels.util.inventory.InventoryUtil;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import org.bukkit.entity.Player;
import java.util.ArrayList;
import java.util.HashMap;
import org.bukkit.Location;
import org.bukkit.potion.PotionEffect;
import java.util.List;
import org.bukkit.inventory.ItemStack;
import java.util.Map;

public class PlayerInfo
{
    private final Map<String, Map<Integer, ItemStack>> items;
    private final List<PotionEffect> effects;
    private final double health;
    private final int hunger;
    private final List<ItemStack> extra;
    private Location location;
    
    public PlayerInfo(final List<PotionEffect> effects, final double health, final int hunger, final Location location) {
        this.items = new HashMap<String, Map<Integer, ItemStack>>();
        this.extra = new ArrayList<ItemStack>();
        this.effects = effects;
        this.health = health;
        this.hunger = hunger;
        this.location = location;
    }
    
    public PlayerInfo(final Player player, final boolean excludeInventory) {
        this(Lists.newArrayList((Iterable)player.getActivePotionEffects()), player.getHealth(), player.getFoodLevel(), player.getLocation().clone());
        if (excludeInventory) {
            return;
        }
        InventoryUtil.addToMap(player, this.items);
    }
    
    public void restore(final Player player) {
        final double maxHealth = PlayerUtil.getMaxHealth(player);
        player.addPotionEffects((Collection)this.effects);
        player.setHealth((this.health > maxHealth) ? maxHealth : this.health);
        player.setFoodLevel(this.hunger);
        InventoryUtil.fillFromMap(player, this.items);
        InventoryUtil.addOrDrop(player, this.extra);
        player.updateInventory();
    }
    
    @Generated
    public Map<String, Map<Integer, ItemStack>> getItems() {
        return this.items;
    }
    
    @Generated
    public List<PotionEffect> getEffects() {
        return this.effects;
    }
    
    @Generated
    public double getHealth() {
        return this.health;
    }
    
    @Generated
    public int getHunger() {
        return this.hunger;
    }
    
    @Generated
    public List<ItemStack> getExtra() {
        return this.extra;
    }
    
    @Generated
    public Location getLocation() {
        return this.location;
    }
    
    @Generated
    public void setLocation(final Location location) {
        this.location = location;
    }
}
