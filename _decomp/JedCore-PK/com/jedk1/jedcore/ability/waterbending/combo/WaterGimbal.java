// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.waterbending.combo;

import com.jedk1.jedcore.util.CollisionInitializer;
import com.jedk1.jedcore.JedCore;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import java.util.Iterator;
import com.jedk1.jedcore.util.RegenTempBlock;
import java.util.List;
import java.util.Collections;
import org.bukkit.block.BlockFace;
import java.util.ArrayList;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.potion.PotionType;
import org.bukkit.inventory.meta.PotionMeta;
import com.projectkorra.projectkorra.waterbending.util.WaterReturn;
import com.jedk1.jedcore.JCMethods;
import com.projectkorra.projectkorra.util.BlockSource;
import com.projectkorra.projectkorra.util.ClickType;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.Material;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.Ability;
import com.jedk1.jedcore.ability.waterbending.WaterBlast;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import com.projectkorra.projectkorra.waterbending.OctopusFormAdm;
import com.projectkorra.projectkorra.waterbending.OctopusForm;
import com.projectkorra.projectkorra.waterbending.Torrent;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import java.util.Random;
import org.bukkit.Location;
import com.projectkorra.projectkorra.util.TempBlock;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.ability.ComboAbility;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.WaterAbility;

public class WaterGimbal extends WaterAbility implements AddonAbility, ComboAbility
{
    private int sourcerange;
    private long cooldown;
    private double ringsize;
    private double range;
    private double damage;
    private double speed;
    private int animspeed;
    private boolean plant;
    private boolean requireAdjacentPlants;
    private boolean canUseBottle;
    private double abilityCollisionRadius;
    private double entityCollisionRadius;
    private int step;
    private final double velocity;
    private boolean initializing;
    private boolean leftvisible;
    private boolean rightvisible;
    private boolean rightconsumed;
    private boolean leftconsumed;
    private Block sourceblock;
    private TempBlock source;
    private Location sourceloc;
    private Location origin1;
    private Location origin2;
    private boolean usingBottle;
    private final Random rand;
    
    public WaterGimbal(final Player player) {
        super(player);
        this.velocity = 0.15;
        this.leftvisible = true;
        this.rightvisible = true;
        this.rightconsumed = false;
        this.leftconsumed = false;
        this.rand = new Random();
        if (!this.bPlayer.canBendIgnoreBinds((CoreAbility)this)) {
            return;
        }
        if (isLunarEclipse(player.getWorld())) {
            return;
        }
        if (hasAbility(player, (Class)WaterGimbal.class)) {
            return;
        }
        this.setFields();
        this.usingBottle = false;
        if (this.grabSource()) {
            this.start();
            this.initializing = true;
            if (hasAbility(player, (Class)Torrent.class)) {
                ((Torrent)getAbility(player, (Class)Torrent.class)).remove();
            }
            final OctopusForm octopusForm = (OctopusForm)getAbilitySuper(player, (Class)OctopusForm.class, (Class)OctopusFormAdm.class);
            if (octopusForm != null) {
                octopusForm.remove();
            }
        }
    }
    
    public static void prepareBlast(final Player player) {
        if (hasAbility(player, (Class)WaterGimbal.class)) {
            ((WaterGimbal)getAbility(player, (Class)WaterGimbal.class)).prepareBlast();
            final OctopusForm octopusForm = (OctopusForm)getAbilitySuper(player, (Class)OctopusForm.class, (Class)OctopusFormAdm.class);
            if (octopusForm != null) {
                octopusForm.remove();
            }
        }
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.sourcerange = config.getInt("Abilities.Water.WaterCombo.WaterGimbal.SourceRange");
        this.cooldown = config.getLong("Abilities.Water.WaterCombo.WaterGimbal.Cooldown");
        this.ringsize = config.getDouble("Abilities.Water.WaterCombo.WaterGimbal.RingSize");
        this.range = config.getDouble("Abilities.Water.WaterCombo.WaterGimbal.Range");
        this.damage = config.getDouble("Abilities.Water.WaterCombo.WaterGimbal.Damage");
        this.speed = config.getDouble("Abilities.Water.WaterCombo.WaterGimbal.Speed");
        this.animspeed = config.getInt("Abilities.Water.WaterCombo.WaterGimbal.AnimationSpeed");
        this.plant = config.getBoolean("Abilities.Water.WaterCombo.WaterGimbal.PlantSource");
        this.requireAdjacentPlants = config.getBoolean("Abilities.Water.WaterCombo.WaterGimbal.RequireAdjacentPlants");
        this.canUseBottle = config.getBoolean("Abilities.Water.WaterCombo.WaterGimbal.BottleSource");
        this.abilityCollisionRadius = config.getDouble("Abilities.Water.WaterCombo.WaterGimbal.AbilityCollisionRadius");
        this.entityCollisionRadius = config.getDouble("Abilities.Water.WaterCombo.WaterGimbal.EntityCollisionRadius");
    }
    
    public void progress() {
        if (this.player == null || this.player.isDead() || !this.player.isOnline() || !this.player.isSneaking()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBendIgnoreBinds((CoreAbility)this) || !this.bPlayer.canBendIgnoreCooldowns(getAbility("OctopusForm"))) {
            this.remove();
            return;
        }
        final OctopusForm octopusForm = (OctopusForm)getAbilitySuper(this.player, (Class)OctopusForm.class, (Class)OctopusFormAdm.class);
        if (octopusForm != null) {
            octopusForm.remove();
        }
        if (this.leftconsumed && this.rightconsumed) {
            this.remove();
            return;
        }
        if (!this.initializing) {
            this.getGimbalBlocks(this.player.getLocation());
            if (!this.leftvisible && !this.leftconsumed && this.origin1.getBlockY() <= this.player.getEyeLocation().getBlockY()) {
                new WaterBlast(this.player, this.origin1, this.range, this.damage, this.speed, this.entityCollisionRadius, this.abilityCollisionRadius, (Ability)this);
                this.leftconsumed = true;
            }
            if (!this.rightvisible && !this.rightconsumed && this.origin2.getBlockY() <= this.player.getEyeLocation().getBlockY()) {
                new WaterBlast(this.player, this.origin2, this.range, this.damage, this.speed, this.entityCollisionRadius, this.abilityCollisionRadius, (Ability)this);
                this.rightconsumed = true;
            }
        }
        else {
            final Vector direction = GeneralMethods.getDirection(this.sourceloc, this.player.getEyeLocation());
            this.sourceloc = this.sourceloc.add(direction.multiply(1).normalize());
            if (this.source == null || !this.sourceloc.getBlock().getLocation().equals((Object)this.source.getLocation())) {
                if (this.source != null) {
                    this.source.revertBlock();
                }
                if (this.isTransparent(this.sourceloc.getBlock())) {
                    this.source = TempBlockManager.createTempBlock(this.sourceloc.getBlock(), Material.WATER);
                }
            }
            if (this.source != null && this.source.getLocation().distance(this.player.getLocation()) < 2.5) {
                this.source.revertBlock();
                this.initializing = false;
            }
        }
    }
    
    private boolean grabSource() {
        this.sourceblock = BlockSource.getWaterSourceBlock(this.player, (double)this.sourcerange, ClickType.SHIFT_DOWN, true, true, this.plant);
        if (this.sourceblock != null) {
            if (isPlant(this.sourceblock)) {
                if (!this.requireAdjacentPlants || JCMethods.isAdjacentToThreeOrMoreSources(this.sourceblock, this.sourceblock.getType())) {
                    playFocusWaterEffect(this.sourceblock);
                    this.sourceloc = this.sourceblock.getLocation();
                    this.sourceblock.setType(Material.AIR);
                    return true;
                }
            }
            else if (GeneralMethods.isAdjacentToThreeOrMoreSources(this.sourceblock) || (TempBlockManager.isTempBlock(this.sourceblock) && WaterAbility.isBendableWaterTempBlock(this.sourceblock))) {
                playFocusWaterEffect(this.sourceblock);
                this.sourceloc = this.sourceblock.getLocation();
                this.sourceblock.setType(Material.AIR);
                return true;
            }
        }
        if (this.canUseBottle && this.hasWaterBottle(this.player)) {
            final Location eye = this.player.getEyeLocation();
            final Location forward = eye.clone().add(eye.getDirection());
            if (this.isTransparent(eye.getBlock()) && this.isTransparent(forward.getBlock())) {
                this.sourceloc = forward;
                this.sourceblock = this.sourceloc.getBlock();
                this.usingBottle = true;
                WaterReturn.emptyWaterBottle(this.player);
                return true;
            }
        }
        return false;
    }
    
    private boolean hasWaterBottle(final Player player) {
        final PlayerInventory inventory = player.getInventory();
        if (inventory.contains(Material.POTION)) {
            final ItemStack item = inventory.getItem(inventory.first(Material.POTION));
            final PotionMeta meta = (PotionMeta)item.getItemMeta();
            return meta.getBasePotionData().getType().equals((Object)PotionType.WATER);
        }
        return false;
    }
    
    public void prepareBlast() {
        if (this.leftvisible) {
            this.leftvisible = false;
            return;
        }
        if (this.rightvisible) {
            this.rightvisible = false;
        }
    }
    
    private void getGimbalBlocks(final Location location) {
        final List<Block> ring1 = new ArrayList<Block>();
        final List<Block> ring2 = new ArrayList<Block>();
        final Location l = location.clone().add(0.0, 1.0, 0.0);
        int count = 0;
        while (count < this.animspeed) {
            boolean completed = false;
            final double angle = 3.0 + this.step * this.velocity;
            final double xRotation = 2.3394838909711226;
            final Vector v1 = new Vector(Math.cos(angle), Math.sin(angle), 0.0).multiply(this.ringsize);
            final Vector v2 = new Vector(Math.cos(angle), Math.sin(angle), 0.0).multiply(this.ringsize);
            this.rotateAroundAxisX(v1, 2.3394838909711226);
            this.rotateAroundAxisX(v2, -2.3394838909711226);
            this.rotateAroundAxisY(v1, -(location.getYaw() * 3.141592653589793 / 180.0 - 1.575));
            this.rotateAroundAxisY(v2, -(location.getYaw() * 3.141592653589793 / 180.0 - 1.575));
            if (!ring1.contains(l.clone().add(v1).getBlock()) && !this.leftconsumed) {
                completed = true;
                final Block block = l.clone().add(v1).getBlock();
                if (this.isTransparent(block)) {
                    ring1.add(block);
                }
                else {
                    for (int i = 0; i < 4; ++i) {
                        if (this.isTransparent(block.getRelative(BlockFace.UP, i))) {
                            ring1.add(block.getRelative(BlockFace.UP, i));
                            break;
                        }
                    }
                }
            }
            if (!ring2.contains(l.clone().add(v2).getBlock()) && !this.rightconsumed) {
                completed = true;
                final Block block = l.clone().add(v2).getBlock();
                if (this.isTransparent(block)) {
                    ring2.add(block);
                }
                else {
                    for (int i = 0; i < 4; ++i) {
                        if (this.isTransparent(block.getRelative(BlockFace.UP, i))) {
                            ring2.add(block.getRelative(BlockFace.UP, i));
                            break;
                        }
                    }
                }
            }
            if (completed) {
                ++count;
            }
            if (this.leftconsumed && this.rightconsumed) {
                break;
            }
            ++this.step;
        }
        if (!this.leftconsumed) {
            if (!ring1.isEmpty()) {
                Collections.reverse(ring1);
                this.origin1 = ring1.get(0).getLocation();
            }
            for (final Block block2 : ring1) {
                RegenTempBlock.addTempRegen(block2, Material.WATER, (byte)8, 150L);
                if (this.rand.nextInt(10) == 0) {
                    playWaterbendingSound(block2.getLocation());
                }
            }
        }
        if (!this.rightconsumed) {
            if (!ring2.isEmpty()) {
                Collections.reverse(ring2);
                this.origin2 = ring2.get(0).getLocation();
            }
            for (final Block block2 : ring2) {
                RegenTempBlock.addTempRegen(block2, Material.WATER, (byte)8, 150L);
                if (this.rand.nextInt(10) == 0) {
                    playWaterbendingSound(block2.getLocation());
                }
            }
        }
    }
    
    private Vector rotateAroundAxisX(final Vector v, final double angle) {
        final double cos = Math.cos(angle);
        final double sin = Math.sin(angle);
        final double y = v.getY() * cos - v.getZ() * sin;
        final double z = v.getY() * sin + v.getZ() * cos;
        return v.setY(y).setZ(z);
    }
    
    private Vector rotateAroundAxisY(final Vector v, final double angle) {
        final double cos = Math.cos(angle);
        final double sin = Math.sin(angle);
        final double x = v.getX() * cos + v.getZ() * sin;
        final double z = v.getX() * -sin + v.getZ() * cos;
        return v.setX(x).setZ(z);
    }
    
    public void remove() {
        if (this.source != null) {
            this.source.revertBlock();
        }
        if (this.player.isOnline() && !this.initializing) {
            this.bPlayer.addCooldown((Ability)this);
        }
        if (this.usingBottle) {
            new WaterReturn(this.player, this.sourceblock);
        }
        super.remove();
    }
    
    public Player getPlayer() {
        return this.player;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "WaterGimbal";
    }
    
    public boolean isHiddenAbility() {
        return true;
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public Object createNewComboInstance(final Player player) {
        return new WaterGimbal(player);
    }
    
    public ArrayList<ComboManager.AbilityInformation> getCombination() {
        final ArrayList<ComboManager.AbilityInformation> combination = new ArrayList<ComboManager.AbilityInformation>();
        combination.add(new ComboManager.AbilityInformation("Torrent", ClickType.SHIFT_DOWN));
        combination.add(new ComboManager.AbilityInformation("Torrent", ClickType.SHIFT_UP));
        combination.add(new ComboManager.AbilityInformation("Torrent", ClickType.SHIFT_DOWN));
        combination.add(new ComboManager.AbilityInformation("Torrent", ClickType.SHIFT_UP));
        combination.add(new ComboManager.AbilityInformation("OctopusForm", ClickType.SHIFT_DOWN));
        return combination;
    }
    
    public String getInstructions() {
        return "Torrent (Tap Shift) > Torrent (Tap Shift) > OctopusForm (Hold Shift) > OctopusForm (Left Click Multiple times)";
    }
    
    public String getDescription() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return "* JedCore Addon *\n" + config.getString("Abilities.Water.WaterCombo.WaterGimbal.Description");
    }
    
    public String getAuthor() {
        return JedCore.dev;
    }
    
    public String getVersion() {
        return JedCore.version;
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Water.WaterCombo.WaterGimbal.Enabled");
    }
    
    static {
        CollisionInitializer.abilityMap.put("WaterGimbal", "");
    }
}
