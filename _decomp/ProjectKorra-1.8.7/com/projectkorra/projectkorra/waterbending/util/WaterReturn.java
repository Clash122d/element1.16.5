// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending.util;

import lombok.Generated;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.block.Container;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.potion.PotionData;
import org.bukkit.potion.PotionType;
import org.bukkit.inventory.meta.PotionMeta;
import java.util.Iterator;
import java.util.HashMap;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import com.projectkorra.projectkorra.waterbending.ice.IceSpikeBlast;
import com.projectkorra.projectkorra.waterbending.SurgeWallAdm;
import com.projectkorra.projectkorra.waterbending.SurgeWall;
import com.projectkorra.projectkorra.waterbending.OctopusFormAdm;
import com.projectkorra.projectkorra.waterbending.OctopusForm;
import com.projectkorra.projectkorra.waterbending.WaterManipulation;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Material;
import com.projectkorra.projectkorra.util.TempBlockManager;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.util.TempBlock;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.WaterAbility;

public class WaterReturn extends WaterAbility
{
    private long time;
    private long interval;
    private double range;
    private Location location;
    private TempBlock block;
    
    public WaterReturn(final Player player, final Block block) {
        super(player);
        if (!this.isEnabled()) {
            return;
        }
        if (CoreAbility.hasAbility(player, WaterReturn.class)) {
            return;
        }
        this.location = block.getLocation();
        this.range = 30.0;
        this.interval = 50L;
        this.range = this.getNightFactor(this.range);
        if (this.bPlayer.canBendIgnoreBindsCooldowns(this) && ElementalAbility.isTransparent(player, block) && ((TempBlockManager.isTempBlock(block) && block.isLiquid()) || !block.isLiquid()) && this.hasEmptyWaterBottle()) {
            this.block = GeneralMethods.createStaticLiquidBlock(block, Material.WATER, 0, 100);
        }
        this.start();
    }
    
    private static boolean isBending(final Player player) {
        return CoreAbility.hasAbility(player, WaterManipulation.class) || CoreAbility.hasAbility(player, WaterManipulation.class) || CoreAbility.hasAbilitySuper(player, OctopusForm.class, OctopusFormAdm.class) || CoreAbility.hasAbilitySuper(player, SurgeWall.class, SurgeWallAdm.class) || CoreAbility.hasAbility(player, IceSpikeBlast.class);
    }
    
    public static boolean hasWaterBottle(final Player player) {
        if (CoreAbility.hasAbility(player, WaterReturn.class) || isBending(player)) {
            return false;
        }
        final PlayerInventory inventory = player.getInventory();
        return findWaterBottle(inventory) >= 0;
    }
    
    public static void emptyWaterBottle(final Player player) {
        final PlayerInventory inventory = player.getInventory();
        final int index = findWaterBottle(inventory);
        if (index != -1) {
            final ItemStack item = inventory.getItem(index);
            if (item.getAmount() == 1) {
                inventory.setItem(index, new ItemStack(Material.GLASS_BOTTLE));
            }
            else {
                item.setAmount(item.getAmount() - 1);
                inventory.setItem(index, item);
                final HashMap<Integer, ItemStack> leftover = inventory.addItem(new ItemStack[] { new ItemStack(Material.GLASS_BOTTLE) });
                for (final int left : leftover.keySet()) {
                    player.getWorld().dropItemNaturally(player.getLocation(), (ItemStack)leftover.get(left));
                }
            }
        }
    }
    
    public static int findWaterBottle(final PlayerInventory inventory) {
        int index = inventory.first(Material.POTION);
        if (index != -1) {
            final int aux = index;
            index = -1;
            for (int i = aux; i < inventory.getSize(); ++i) {
                if (inventory.getItem(i) != null && inventory.getItem(i).getType() == Material.POTION && inventory.getItem(i).hasItemMeta()) {
                    final PotionMeta meta = (PotionMeta)inventory.getItem(i).getItemMeta();
                    if (meta.getBasePotionData().getType().equals((Object)PotionType.WATER)) {
                        index = i;
                        break;
                    }
                }
            }
        }
        return index;
    }
    
    public static ItemStack createWaterBottle() {
        final ItemStack water = new ItemStack(Material.POTION);
        final PotionMeta meta = (PotionMeta)water.getItemMeta();
        meta.setBasePotionData(new PotionData(PotionType.WATER));
        water.setItemMeta((ItemMeta)meta);
        return water;
    }
    
    @Override
    public void progress() {
        if (!this.bPlayer.canBendIgnoreBindsCooldowns(this)) {
            this.remove();
            return;
        }
        if (!this.hasEmptyWaterBottle()) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() < this.time + this.interval) {
            return;
        }
        final Vector direction = GeneralMethods.getDirection(this.location, this.player.getEyeLocation()).normalize();
        this.time = System.currentTimeMillis();
        this.location = this.location.clone().add(direction);
        if (this.location == null || this.block == null) {
            this.remove();
            return;
        }
        if (this.location.getBlock().equals(this.block.getLocation().getBlock())) {
            return;
        }
        if (this.location.distanceSquared(this.player.getEyeLocation()) > this.range * this.range) {
            this.remove();
            return;
        }
        if (this.location.distanceSquared(this.player.getEyeLocation()) <= 2.25) {
            this.fillBottle();
            return;
        }
        final Block newblock = this.location.getBlock();
        if (ElementalAbility.isTransparent(this.player, newblock) && !newblock.isLiquid()) {
            final Block bukkitBlock = this.block.getBlock();
            if (!(bukkitBlock.getState() instanceof Container)) {
                this.block.revertBlock();
            }
            this.block = GeneralMethods.createStaticLiquidBlock(newblock, Material.WATER, 0, 100);
        }
        else if (ElementalAbility.isTransparent(this.player, newblock)) {
            if (ElementalAbility.isWater(newblock)) {
                ParticleEffect.WATER_BUBBLE.display((float)Math.random(), (float)Math.random(), (float)Math.random(), 0.0f, 5, newblock.getLocation().clone().add(0.5, 0.5, 0.5), 255.0);
            }
        }
        else {
            this.remove();
        }
    }
    
    @Override
    public void remove() {
        super.remove();
        if (this.block != null) {
            final Block bukkitBlock = this.block.getBlock();
            if (!(bukkitBlock.getState() instanceof Container)) {
                this.block.revertBlock();
            }
        }
    }
    
    private boolean hasEmptyWaterBottle() {
        final PlayerInventory inventory = this.player.getInventory();
        return inventory.contains(Material.GLASS_BOTTLE);
    }
    
    private void fillBottle() {
        final PlayerInventory inventory = this.player.getInventory();
        final int index = inventory.first(Material.GLASS_BOTTLE);
        if (index >= 0) {
            final ItemStack item = inventory.getItem(index);
            final ItemStack water = createWaterBottle();
            if (item.getAmount() == 1) {
                inventory.setItem(index, water);
            }
            else {
                item.setAmount(item.getAmount() - 1);
                inventory.setItem(index, item);
                final HashMap<Integer, ItemStack> leftover = inventory.addItem(new ItemStack[] { water });
                for (final int left : leftover.keySet()) {
                    this.player.getWorld().dropItemNaturally(this.player.getLocation(), (ItemStack)leftover.get(left));
                }
            }
        }
        this.remove();
    }
    
    @Override
    public Location getLocation() {
        return this.location;
    }
    
    @Override
    public boolean isSneakAbility() {
        return false;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return true;
    }
    
    @Override
    public String getName() {
        return "Bottlebending";
    }
    
    @Override
    public long getCooldown() {
        return 0L;
    }
    
    @Override
    public boolean isHiddenAbility() {
        return true;
    }
    
    @Generated
    public long getTime() {
        return this.time;
    }
    
    @Generated
    public long getInterval() {
        return this.interval;
    }
    
    @Generated
    public double getRange() {
        return this.range;
    }
    
    @Generated
    public TempBlock getBlock() {
        return this.block;
    }
    
    @Generated
    public void setTime(final long time) {
        this.time = time;
    }
    
    @Generated
    public void setInterval(final long interval) {
        this.interval = interval;
    }
    
    @Generated
    public void setRange(final double range) {
        this.range = range;
    }
    
    @Generated
    public void setLocation(final Location location) {
        this.location = location;
    }
    
    @Generated
    public void setBlock(final TempBlock block) {
        this.block = block;
    }
}
