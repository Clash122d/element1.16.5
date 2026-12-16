// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.earthbending;

import com.projectkorra.projectkorra.BendingPlayer;
import java.util.List;
import org.bukkit.GameMode;
import com.projectkorra.projectkorra.command.Commands;
import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.util.ParticleEffect;
import java.util.Iterator;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.Color;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.inventory.ItemStack;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.Material;
import org.bukkit.block.BlockFace;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.util.TempArmor;
import org.bukkit.potion.PotionEffect;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.material.MaterialData;
import com.projectkorra.projectkorra.ability.EarthAbility;

public class EarthArmor extends EarthAbility
{
    private boolean formed;
    private MaterialData headData;
    private MaterialData legsData;
    private long cooldown;
    private long interval;
    private long maxDuration;
    private double selectRange;
    private Block headBlock;
    private Block legsBlock;
    private Location headBlockLocation;
    private Location legsBlockLocation;
    private boolean active;
    private PotionEffect oldAbsorbtion;
    private float goldHearts;
    private int maxGoldHearts;
    private TempArmor armor;
    
    public EarthArmor(final Player player) {
        super(player);
        this.oldAbsorbtion = null;
        if (CoreAbility.hasAbility(player, EarthArmor.class) || !this.canBend()) {
            return;
        }
        this.formed = false;
        this.active = true;
        this.interval = 2000L;
        this.goldHearts = 0.0f;
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Earth.EarthArmor.Cooldown");
        this.maxDuration = CoreAbility.getConfig().getLong("Abilities.Earth.EarthArmor.MaxDuration");
        this.selectRange = CoreAbility.getConfig().getDouble("Abilities.Earth.EarthArmor.SelectRange");
        this.maxGoldHearts = CoreAbility.getConfig().getInt("Abilities.Earth.EarthArmor.GoldHearts");
        if (this.bPlayer.isAvatarState()) {
            this.cooldown = CoreAbility.getConfig().getLong("Abilities.Avatar.AvatarState.Earth.EarthArmor.Cooldown");
            this.maxGoldHearts = CoreAbility.getConfig().getInt("Abilities.Avatar.AvatarState.Earth.EarthArmor.GoldHearts");
        }
        this.headBlock = this.getTargetEarthBlock((int)this.selectRange);
        if (!GeneralMethods.isRegionProtectedFromBuild(this, this.headBlock.getLocation()) && this.getEarthbendableBlocksLength(this.headBlock, new Vector(0, -1, 0), 2) >= 2) {
            this.legsBlock = this.headBlock.getRelative(BlockFace.DOWN);
            this.headData = this.headBlock.getState().getData();
            this.legsData = this.legsBlock.getState().getData();
            this.headBlockLocation = this.headBlock.getLocation();
            this.legsBlockLocation = this.legsBlock.getLocation();
            final Block oldHeadBlock = this.headBlock;
            final Block oldLegsBlock = this.legsBlock;
            if (!this.moveBlocks()) {
                return;
            }
            if (isEarthRevertOn()) {
                EarthAbility.addTempAirBlock(oldHeadBlock);
                EarthAbility.addTempAirBlock(oldLegsBlock);
            }
            else {
                GeneralMethods.removeBlock(oldHeadBlock);
                GeneralMethods.removeBlock(oldLegsBlock);
            }
            EarthAbility.playEarthbendingSound(this.headBlock.getLocation());
            this.start();
        }
    }
    
    public static int getColor(final Material material) {
        return getColor(material, (byte)0);
    }
    
    public static int getColor(final Material material, final byte damage) {
        if (material == Material.DIRT) {
            return 11038277;
        }
        if (material == Material.GRASS) {
            return 11038277;
        }
        if (material == Material.MYCELIUM) {
            return 11038277;
        }
        if (material == Material.CLAY) {
            return 12239569;
        }
        if (material == Material.STONE && damage == 0) {
            return 10395294;
        }
        if (material == Material.STONE && (damage == 1 || damage == 2)) {
            return 13014153;
        }
        if (material == Material.STONE && (damage == 3 || damage == 4)) {
            return 14935013;
        }
        if (material == Material.STONE && (damage == 5 || damage == 6)) {
            return 10724259;
        }
        if (material == Material.COBBLESTONE) {
            return 7039851;
        }
        if (material == Material.SAND && damage == 0) {
            return 16777135;
        }
        if (material == Material.SAND && damage == 1) {
            return 12082981;
        }
        if (material == Material.SANDSTONE) {
            return 16777135;
        }
        if (material == Material.RED_SANDSTONE) {
            return 12343834;
        }
        if (material == Material.GRAVEL) {
            return 11183262;
        }
        if (material == Material.GOLD_ORE) {
            return 10658703;
        }
        if (material == Material.GOLD_BLOCK) {
            return 15921668;
        }
        if (material == Material.IRON_ORE) {
            return 10722705;
        }
        if (material == Material.IRON_BLOCK) {
            return 16053492;
        }
        if (material == Material.COAL_ORE) {
            return 8158332;
        }
        if (material == Material.LAPIS_ORE) {
            return 9541795;
        }
        if (material == Material.LAPIS_BLOCK) {
            return 24762;
        }
        if (material == Material.DIAMOND_ORE) {
            return 11058879;
        }
        if (material == Material.NETHERRACK) {
            return 10170673;
        }
        if (material == Material.NETHER_QUARTZ_ORE) {
            return 12015190;
        }
        if (material == Material.QUARTZ_BLOCK) {
            return 16774388;
        }
        if (material == Material.CLAY && damage == 0) {
            return 13610912;
        }
        if (material == Material.CLAY && damage == 1) {
            return 10965801;
        }
        if (material == Material.CLAY && damage == 2) {
            return 9787758;
        }
        if (material == Material.CLAY && damage == 3) {
            return 7564938;
        }
        if (material == Material.CLAY && damage == 4) {
            return 12224549;
        }
        if (material == Material.CLAY && damage == 5) {
            return 7042870;
        }
        if (material == Material.CLAY && damage == 6) {
            return 10636623;
        }
        if (material == Material.CLAY && damage == 7) {
            return 3811619;
        }
        if (material == Material.CLAY && damage == 8) {
            return 8874593;
        }
        if (material == Material.CLAY && damage == 9) {
            return 5725019;
        }
        if (material == Material.CLAY && damage == 10) {
            return 7554131;
        }
        if (material == Material.CLAY && damage == 11) {
            return 4799066;
        }
        if (material == Material.CLAY && damage == 12) {
            return 4993571;
        }
        if (material == Material.CLAY && damage == 13) {
            return 4936234;
        }
        if (material == Material.CLAY && damage == 14) {
            return 9255726;
        }
        if (material == Material.CLAY && damage == 15) {
            return 2430480;
        }
        return 10395294;
    }
    
    private void formArmor() {
        if (TempBlockManager.isTempBlock(this.headBlock)) {
            TempBlockManager.revertBlock(this.headBlock, Material.AIR);
        }
        if (TempBlockManager.isTempBlock(this.legsBlock)) {
            TempBlockManager.revertBlock(this.legsBlock, Material.AIR);
        }
        final ItemStack head = new ItemStack(Material.LEATHER_HELMET, 1);
        final ItemStack chestplate = new ItemStack(Material.LEATHER_CHESTPLATE, 1);
        final ItemStack leggings = new ItemStack(Material.LEATHER_LEGGINGS, 1);
        final ItemStack boots = new ItemStack(Material.LEATHER_BOOTS, 1);
        final LeatherArmorMeta metaHead = (LeatherArmorMeta)head.getItemMeta();
        final LeatherArmorMeta metaChest = (LeatherArmorMeta)chestplate.getItemMeta();
        final LeatherArmorMeta metaLegs = (LeatherArmorMeta)leggings.getItemMeta();
        final LeatherArmorMeta metaBottom = (LeatherArmorMeta)boots.getItemMeta();
        metaHead.setColor(Color.fromRGB(getColor(this.headData.getItemType(), this.headData.getData())));
        metaChest.setColor(Color.fromRGB(getColor(this.headData.getItemType(), this.headData.getData())));
        metaLegs.setColor(Color.fromRGB(getColor(this.legsData.getItemType(), this.legsData.getData())));
        metaBottom.setColor(Color.fromRGB(getColor(this.legsData.getItemType(), this.legsData.getData())));
        head.setItemMeta((ItemMeta)metaHead);
        chestplate.setItemMeta((ItemMeta)metaChest);
        leggings.setItemMeta((ItemMeta)metaLegs);
        boots.setItemMeta((ItemMeta)metaBottom);
        final ItemStack[] armors = { boots, leggings, chestplate, head };
        (this.armor = new TempArmor((LivingEntity)this.player, 72000000L, this, armors)).setRemovesAbilityOnForceRevert(true);
        this.formed = true;
        for (final PotionEffect effect : this.player.getActivePotionEffects()) {
            if (effect.getType() == PotionEffectType.ABSORPTION) {
                this.oldAbsorbtion = effect;
                this.player.removePotionEffect(PotionEffectType.ABSORPTION);
                break;
            }
        }
        final int level = this.maxGoldHearts / 2 - 1 + this.maxGoldHearts % 2;
        this.player.addPotionEffect(new PotionEffect(PotionEffectType.ABSORPTION, Integer.MAX_VALUE, level, true, false));
        this.goldHearts = (float)(this.maxGoldHearts * 2);
        GeneralMethods.setAbsorbationHealth(this.player, this.goldHearts);
    }
    
    private boolean inPosition() {
        return this.headBlock.equals(this.player.getEyeLocation().getBlock()) && this.legsBlock.equals(this.player.getLocation().getBlock());
    }
    
    private boolean moveBlocks() {
        if (!this.player.getWorld().equals(this.headBlock.getWorld())) {
            this.remove();
            return false;
        }
        final Location headLocation = this.player.getEyeLocation();
        final Location legsLocation = this.player.getLocation();
        Vector headDirection = headLocation.toVector().subtract(this.headBlockLocation.toVector()).normalize().multiply(0.5);
        Block newHeadBlock = this.headBlock;
        Block newLegsBlock = this.legsBlock;
        final int yDiff = this.player.getEyeLocation().getBlockY() - this.headBlock.getY();
        if (yDiff != 0) {
            final Block checkBlock = (yDiff > 0) ? this.headBlock.getRelative(BlockFace.UP) : this.legsBlock.getRelative(BlockFace.DOWN);
            if (this.isTransparent(checkBlock) && !checkBlock.isLiquid()) {
                GeneralMethods.breakBlock(checkBlock);
                headDirection = new Vector(0.0, (yDiff > 0) ? 0.5 : -0.5, 0.0);
            }
        }
        if (!headLocation.getBlock().equals(this.headBlock)) {
            this.headBlockLocation = this.headBlockLocation.clone().add(headDirection);
            newHeadBlock = this.headBlockLocation.getBlock();
        }
        if (!legsLocation.getBlock().equals(this.legsBlock)) {
            this.legsBlockLocation = this.headBlockLocation.clone().add(0.0, -1.0, 0.0);
            newLegsBlock = newHeadBlock.getRelative(BlockFace.DOWN);
        }
        if (this.isTransparent(newHeadBlock) && !newHeadBlock.isLiquid()) {
            GeneralMethods.breakBlock(newHeadBlock);
        }
        else if (!this.isEarthbendable(newHeadBlock) && !newHeadBlock.isLiquid() && newHeadBlock.getType() != Material.AIR) {
            ParticleEffect.BLOCK_CRACK.display(new ParticleEffect.BlockData(this.headData.getItemType()), 0.5f, 0.5f, 0.5f, 1.0f, 32, newLegsBlock.getLocation(), 128.0);
            this.remove();
            return false;
        }
        if (this.isTransparent(newLegsBlock) && !newLegsBlock.isLiquid()) {
            GeneralMethods.breakBlock(newLegsBlock);
        }
        else if (!this.isEarthbendable(newLegsBlock) && !newLegsBlock.isLiquid() && newLegsBlock.getType() != Material.AIR) {
            newLegsBlock.getLocation().getWorld().playSound(newLegsBlock.getLocation(), Sound.BLOCK_GRASS_BREAK, 1.0f, 1.0f);
            ParticleEffect.BLOCK_CRACK.display(new ParticleEffect.BlockData(this.legsData.getItemType()), 0.5f, 0.5f, 0.5f, 1.0f, 32, newLegsBlock.getLocation(), 128.0);
            this.remove();
            return false;
        }
        if (this.headBlock.getLocation().distanceSquared(this.player.getEyeLocation()) > this.selectRange * this.selectRange) {
            this.remove();
            return false;
        }
        if (!newHeadBlock.equals(this.headBlock)) {
            TempBlockManager.createTempBlock(newHeadBlock, this.headData.getItemType());
            if (TempBlockManager.isTempBlock(this.headBlock)) {
                TempBlockManager.revertBlock(this.headBlock, Material.AIR);
            }
        }
        if (!newLegsBlock.equals(this.legsBlock)) {
            TempBlockManager.createTempBlock(newLegsBlock, this.legsData.getItemType());
            if (TempBlockManager.isTempBlock(this.legsBlock)) {
                TempBlockManager.revertBlock(this.legsBlock, Material.AIR);
            }
        }
        this.headBlock = newHeadBlock;
        this.legsBlock = newLegsBlock;
        return true;
    }
    
    @Override
    public void progress() {
        if (!this.canBend()) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() - this.getStartTime() > this.maxDuration) {
            this.player.getLocation().getWorld().playSound(this.player.getLocation(), Sound.BLOCK_STONE_BREAK, 2.0f, 1.0f);
            this.player.getLocation().getWorld().playSound(this.player.getLocation(), Sound.BLOCK_STONE_BREAK, 2.0f, 1.0f);
            this.player.getLocation().getWorld().playSound(this.player.getLocation(), Sound.BLOCK_STONE_BREAK, 2.0f, 1.0f);
            ParticleEffect.BLOCK_CRACK.display(new ParticleEffect.BlockData(this.headData.getItemType()), 0.1f, 0.1f, 0.1f, 1.0f, 32, this.player.getEyeLocation(), 128.0);
            ParticleEffect.BLOCK_CRACK.display(new ParticleEffect.BlockData(this.legsData.getItemType()), 0.1f, 0.1f, 0.1f, 1.0f, 32, this.player.getLocation(), 128.0);
            this.bPlayer.addCooldown(this);
            this.remove();
            return;
        }
        if (this.formed) {
            if (!this.player.hasPotionEffect(PotionEffectType.ABSORPTION)) {
                this.player.addPotionEffect(new PotionEffect(PotionEffectType.ABSORPTION, Integer.MAX_VALUE, 1, true, false));
                GeneralMethods.setAbsorbationHealth(this.player, this.goldHearts);
            }
            if (!this.active) {
                this.bPlayer.addCooldown(this);
                this.remove();
                return;
            }
            this.player.setFireTicks(0);
        }
        else {
            if (!this.moveBlocks()) {
                return;
            }
            if (this.inPosition()) {
                this.formArmor();
            }
        }
    }
    
    @Override
    public void remove() {
        super.remove();
        if (isEarthRevertOn()) {
            if (TempBlockManager.isTempBlock(this.headBlock)) {
                TempBlockManager.revertBlock(this.headBlock, Material.AIR);
            }
            if (TempBlockManager.isTempBlock(this.legsBlock)) {
                TempBlockManager.revertBlock(this.legsBlock, Material.AIR);
            }
        }
        else {
            this.headBlock.breakNaturally();
            this.legsBlock.breakNaturally();
        }
        if (TempArmor.getTempArmorList((LivingEntity)this.player).contains(this.armor)) {
            this.armor.revert();
        }
        this.player.removePotionEffect(PotionEffectType.ABSORPTION);
        if (this.oldAbsorbtion != null) {
            this.player.addPotionEffect(this.oldAbsorbtion);
        }
    }
    
    public void updateAbsorbtion() {
        final EarthArmor abil = this;
        new BukkitRunnable() {
            public void run() {
                EarthArmor.this.goldHearts = GeneralMethods.getAbsorbationHealth(EarthArmor.this.player);
                if (EarthArmor.this.formed && EarthArmor.this.goldHearts < 0.9f) {
                    EarthArmor.this.bPlayer.addCooldown(abil);
                    EarthArmor.this.player.getLocation().getWorld().playSound(EarthArmor.this.player.getLocation(), Sound.BLOCK_STONE_BREAK, 2.0f, 1.0f);
                    EarthArmor.this.player.getLocation().getWorld().playSound(EarthArmor.this.player.getLocation(), Sound.BLOCK_STONE_BREAK, 2.0f, 1.0f);
                    EarthArmor.this.player.getLocation().getWorld().playSound(EarthArmor.this.player.getLocation(), Sound.BLOCK_STONE_BREAK, 2.0f, 1.0f);
                    ParticleEffect.BLOCK_CRACK.display(new ParticleEffect.BlockData(EarthArmor.this.headData.getItemType()), 0.1f, 0.1f, 0.1f, 1.0f, 32, EarthArmor.this.player.getEyeLocation(), 128.0);
                    ParticleEffect.BLOCK_CRACK.display(new ParticleEffect.BlockData(EarthArmor.this.legsData.getItemType()), 0.1f, 0.1f, 0.1f, 1.0f, 32, EarthArmor.this.player.getLocation(), 128.0);
                    EarthArmor.this.remove();
                }
            }
        }.runTaskLater((Plugin)ProjectKorra.plugin, 1L);
    }
    
    public void click() {
        if (!this.player.isSneaking()) {
            return;
        }
        this.player.getLocation().getWorld().playSound(this.player.getLocation(), Sound.BLOCK_STONE_BREAK, 2.0f, 1.0f);
        this.player.getLocation().getWorld().playSound(this.player.getLocation(), Sound.BLOCK_STONE_BREAK, 2.0f, 1.0f);
        this.player.getLocation().getWorld().playSound(this.player.getLocation(), Sound.BLOCK_STONE_BREAK, 2.0f, 1.0f);
        ParticleEffect.BLOCK_CRACK.display(new ParticleEffect.BlockData(this.headData.getItemType()), 0.1f, 0.1f, 0.1f, 1.0f, 32, this.player.getEyeLocation(), 128.0);
        ParticleEffect.BLOCK_CRACK.display(new ParticleEffect.BlockData(this.legsData.getItemType()), 0.1f, 0.1f, 0.1f, 1.0f, 32, this.player.getLocation(), 128.0);
        this.bPlayer.addCooldown(this);
        this.remove();
    }
    
    private boolean canBend() {
        final List<String> disabledWorlds = CoreAbility.getConfig().getStringList("Properties.DisabledWorlds");
        final Location playerLoc = this.player.getLocation();
        return this.player.isOnline() && !this.player.isDead() && !this.bPlayer.isOnCooldown("EarthArmor") && this.bPlayer.canBind(this) && (this.getPlayer() == null || this.getLocation() == null || this.getLocation().getWorld().equals(this.player.getWorld())) && (disabledWorlds == null || !disabledWorlds.contains(this.player.getWorld().getName())) && !Commands.isToggledForAll && this.bPlayer.isToggled() && this.bPlayer.isElementToggled(this.getElement()) && this.player.getGameMode() != GameMode.SPECTATOR && !GeneralMethods.isRegionProtectedFromBuild(this.player, this.getName(), playerLoc);
    }
    
    @Override
    public String getName() {
        return "EarthArmor";
    }
    
    @Override
    public Location getLocation() {
        return this.headBlockLocation;
    }
    
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    @Override
    public boolean isSneakAbility() {
        return this.player != null;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isFormed() {
        return this.formed;
    }
    
    public void setFormed(final boolean formed) {
        this.formed = formed;
    }
    
    public MaterialData getHeadData() {
        return this.headData;
    }
    
    public void setHeadData(final MaterialData materialdata) {
        this.headData = materialdata;
    }
    
    public MaterialData getLegsData() {
        return this.legsData;
    }
    
    public void setLegsData(final MaterialData materialdata) {
        this.legsData = materialdata;
    }
    
    public double getSelectRange() {
        return this.selectRange;
    }
    
    public void setSelectRange(final double selectRange) {
        this.selectRange = selectRange;
    }
    
    public long getInterval() {
        return this.interval;
    }
    
    public void setInterval(final long interval) {
        this.interval = interval;
    }
    
    public Block getHeadBlock() {
        return this.headBlock;
    }
    
    public void setHeadBlock(final Block headBlock) {
        this.headBlock = headBlock;
    }
    
    public Block getLegsBlock() {
        return this.legsBlock;
    }
    
    public void setLegsBlock(final Block legsBlock) {
        this.legsBlock = legsBlock;
    }
    
    public Location getHeadBlockLocation() {
        return this.headBlockLocation;
    }
    
    public void setHeadBlockLocation(final Location headBlockLocation) {
        this.headBlockLocation = headBlockLocation;
    }
    
    public Location getLegsBlockLocation() {
        return this.legsBlockLocation;
    }
    
    public void setLegsBlockLocation(final Location legsBlockLocation) {
        this.legsBlockLocation = legsBlockLocation;
    }
    
    public float getGoldHearts() {
        return this.goldHearts;
    }
    
    public void setGoldHearts(final float goldHearts) {
        this.goldHearts = goldHearts;
    }
    
    public int getMaxGoldHearts() {
        return this.maxGoldHearts;
    }
    
    public void setMaxGoldHearts(final int maxGoldHearts) {
        this.maxGoldHearts = maxGoldHearts;
    }
}
