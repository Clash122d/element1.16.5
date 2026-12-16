// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.waterbending.combo;

import com.jedk1.jedcore.JedCore;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import com.jedk1.jedcore.util.RegenTempBlock;
import com.jedk1.jedcore.util.VersionUtil;
import com.jedk1.jedcore.util.MaterialUtil;
import com.projectkorra.projectkorra.earthbending.Catapult;
import com.projectkorra.projectkorra.waterbending.WaterSpoutAdm;
import com.projectkorra.projectkorra.waterbending.WaterSpout;
import com.projectkorra.projectkorra.airbending.AirSpout;
import org.bukkit.entity.Entity;
import java.util.Collection;
import com.projectkorra.projectkorra.ability.AirAbility;
import com.projectkorra.projectkorra.waterbending.util.WaterReturn;
import com.projectkorra.projectkorra.waterbending.plant.PlantRegrowth;
import com.projectkorra.projectkorra.util.TempBlockManager;
import com.projectkorra.projectkorra.util.BlockSource;
import com.projectkorra.projectkorra.util.ClickType;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import com.projectkorra.projectkorra.ability.Ability;
import java.util.Iterator;
import org.bukkit.Material;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.waterbending.WaterManipulation;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.block.Block;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import java.util.Random;
import com.projectkorra.projectkorra.ability.ComboAbility;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.WaterAbility;

public class WaterFlow extends WaterAbility implements AddonAbility, ComboAbility
{
    Random rand;
    private int sourcerange;
    private int maxrange;
    private int minrange;
    private long duration;
    private long cooldown;
    private long meltdelay;
    private long trail;
    private boolean avatar;
    private boolean stayatsource;
    private int stayrange;
    private boolean fullmoonEnabled;
    private int fullmoonCooldown;
    private int fullmoonDuration;
    private boolean playerRideOwnFlow;
    private int size;
    private int avatarSize;
    private int fullmoonSizeSmall;
    private int fullmoonSizeLarge;
    private long avatarDuration;
    private boolean canUseBottle;
    private boolean canUsePlants;
    private boolean removeOnAnyDamage;
    private long time;
    private Location origin;
    private Location head;
    private int range;
    private Vector direction;
    private Block sourceblock;
    private boolean frozen;
    private double prevHealth;
    private int headsize;
    private boolean usingBottle;
    private ConcurrentHashMap<Block, Location> directions;
    private List<Block> blocks;
    private List<Block> sources;
    
    public WaterFlow(final Player player) {
        super(player);
        this.directions = new ConcurrentHashMap<Block, Location>();
        this.blocks = new ArrayList<Block>();
        this.sources = new ArrayList<Block>();
        this.rand = new Random();
        if (!this.bPlayer.canBendIgnoreBinds((CoreAbility)this)) {
            return;
        }
        if (isLunarEclipse(player.getWorld())) {
            return;
        }
        if (hasAbility(player, (Class)WaterFlow.class)) {
            ((WaterFlow)getAbility(player, (Class)WaterFlow.class)).remove();
            return;
        }
        this.setFields();
        this.usingBottle = false;
        if (this.prepare()) {
            this.headsize = this.size;
            this.trail *= this.size;
            this.range = this.maxrange;
            this.prevHealth = player.getHealth();
            this.time = System.currentTimeMillis();
            final int augment = (int)Math.round(getNightFactor(player.getWorld()));
            if (isFullMoon(player.getWorld()) && this.fullmoonEnabled) {
                this.sources = getNearbySources(this.sourceblock, 3);
                if (this.sources != null) {
                    if (this.sources.size() > 9) {
                        this.headsize = this.fullmoonSizeSmall;
                    }
                    if (this.sources.size() > 36) {
                        this.headsize = this.fullmoonSizeLarge;
                    }
                    this.trail *= augment;
                    this.range -= this.range / 3;
                    this.maxrange = this.range;
                    this.duration *= this.fullmoonDuration;
                    this.cooldown *= this.fullmoonCooldown;
                }
            }
            if (this.bPlayer.isAvatarState()) {
                this.headsize = this.avatarSize;
                if (this.avatar) {
                    this.duration = 0L;
                }
                else {
                    this.duration = this.avatarDuration;
                }
            }
            this.start();
            if (hasAbility(player, (Class)WaterManipulation.class)) {
                final WaterManipulation manip = (WaterManipulation)getAbility(player, (Class)WaterManipulation.class);
                manip.remove();
            }
        }
    }
    
    public static List<Block> getNearbySources(final Block block, final int searchrange) {
        final List<Block> sources = new ArrayList<Block>();
        for (final Location l : GeneralMethods.getCircle(block.getLocation(), searchrange, 2, false, false, -1)) {
            final Block blocki = l.getBlock();
            if (isWater(block) && (blocki.getType() == Material.WATER || blocki.getType() == Material.WATER) && blocki.getData() == 0 && WaterManipulation.canPhysicsChange(blocki)) {
                sources.add(blocki);
            }
            if (isLava(block) && (blocki.getType() == Material.LAVA || blocki.getType() == Material.LAVA) && blocki.getData() == 0 && WaterManipulation.canPhysicsChange(blocki)) {
                sources.add(blocki);
            }
        }
        return sources;
    }
    
    public static void freeze(final Player player) {
        if (hasAbility(player, (Class)WaterFlow.class)) {
            final WaterFlow wf = (WaterFlow)getAbility(player, (Class)WaterFlow.class);
            if (!wf.bPlayer.canIcebend()) {
                return;
            }
            if (!wf.frozen) {
                wf.bPlayer.addCooldown((Ability)wf);
                wf.freeze();
            }
        }
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.sourcerange = config.getInt("Abilities.Water.WaterCombo.WaterFlow.SourceRange");
        this.maxrange = config.getInt("Abilities.Water.WaterCombo.WaterFlow.MaxRange");
        this.minrange = config.getInt("Abilities.Water.WaterCombo.WaterFlow.MinRange");
        this.duration = config.getLong("Abilities.Water.WaterCombo.WaterFlow.Duration");
        this.cooldown = config.getInt("Abilities.Water.WaterCombo.WaterFlow.Cooldown");
        this.meltdelay = config.getInt("Abilities.Water.WaterCombo.WaterFlow.MeltDelay");
        this.trail = config.getInt("Abilities.Water.WaterCombo.WaterFlow.Trail");
        this.avatar = config.getBoolean("Abilities.Water.WaterCombo.WaterFlow.IsAvatarStateToggle");
        this.avatarDuration = config.getLong("Abilities.Water.WaterCombo.WaterFlow.AvatarStateDuration");
        this.stayatsource = config.getBoolean("Abilities.Water.WaterCombo.WaterFlow.PlayerStayNearSource");
        this.stayrange = config.getInt("Abilities.Water.WaterCombo.WaterFlow.MaxDistanceFromSource");
        this.canUseBottle = config.getBoolean("Abilities.Water.WaterCombo.WaterFlow.BottleSource");
        this.canUsePlants = config.getBoolean("Abilities.Water.WaterCombo.WaterFlow.PlantSource");
        this.removeOnAnyDamage = config.getBoolean("Abilities.Water.WaterCombo.WaterFlow.RemoveOnAnyDamage");
        this.fullmoonCooldown = config.getInt("Abilities.Water.WaterCombo.WaterFlow.FullMoon.Modifier.Cooldown");
        this.fullmoonDuration = config.getInt("Abilities.Water.WaterCombo.WaterFlow.FullMoon.Modifier.Duration");
        this.fullmoonEnabled = config.getBoolean("Abilities.Water.WaterCombo.WaterFlow.FullMoon.Enabled");
        this.playerRideOwnFlow = config.getBoolean("Abilities.Water.WaterCombo.WaterFlow.PlayerRideOwnFlow");
        this.size = config.getInt("Abilities.Water.WaterCombo.WaterFlow.Size.Normal");
        this.avatarSize = config.getInt("Abilities.Water.WaterCombo.WaterFlow.Size.AvatarState");
        this.fullmoonSizeSmall = config.getInt("Abilities.Water.WaterCombo.WaterFlow.Size.FullmoonSmall");
        this.fullmoonSizeLarge = config.getInt("Abilities.Water.WaterCombo.WaterFlow.Size.FullmoonLarge");
    }
    
    private boolean prepare() {
        this.sourceblock = BlockSource.getWaterSourceBlock(this.player, (double)this.sourcerange, ClickType.SHIFT_DOWN, true, this.bPlayer.canIcebend(), this.canUsePlants);
        if (this.sourceblock != null) {
            final boolean isGoodSource = GeneralMethods.isAdjacentToThreeOrMoreSources(this.sourceblock) || (TempBlockManager.isTempBlock(this.sourceblock) && WaterAbility.isBendableWaterTempBlock(this.sourceblock));
            if (isGoodSource || isPlant(this.sourceblock)) {
                this.head = this.sourceblock.getLocation().clone();
                this.origin = this.sourceblock.getLocation().clone();
                if (isPlant(this.sourceblock)) {
                    new PlantRegrowth(this.player, this.sourceblock);
                }
                return true;
            }
        }
        if (this.canUseBottle && WaterReturn.hasWaterBottle(this.player)) {
            final Location eye = this.player.getEyeLocation();
            final Location forward = eye.clone().add(eye.getDirection());
            if (this.isTransparent(eye.getBlock()) && this.isTransparent(forward.getBlock())) {
                this.head = forward.clone();
                this.origin = forward.clone();
                this.usingBottle = true;
                WaterReturn.emptyWaterBottle(this.player);
                return true;
            }
        }
        return false;
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBendIgnoreBinds((CoreAbility)this) || !this.bPlayer.canBendIgnoreCooldowns(getAbility("WaterManipulation"))) {
            this.remove();
            return;
        }
        if (this.duration > 0L && System.currentTimeMillis() > this.time + this.duration) {
            this.remove();
            return;
        }
        if ((this.stayatsource && this.player.getLocation().distance(this.origin) >= this.stayrange) || this.head.getY() > 255.0 || this.head.getY() < 1.0) {
            this.remove();
            return;
        }
        if (GeneralMethods.isRegionProtectedFromBuild(this.player, "Torrent", this.head)) {
            this.remove();
            return;
        }
        if (AirAbility.isWithinAirShield(this.head)) {
            this.remove();
            return;
        }
        if (this.prevHealth > this.player.getHealth()) {
            this.remove();
            return;
        }
        if (this.removeOnAnyDamage) {
            this.prevHealth = this.player.getHealth();
        }
        if (!this.frozen) {
            if (this.player.isSneaking()) {
                if (this.range >= this.minrange) {
                    this.range -= 2;
                }
            }
            else if (this.range < this.maxrange) {
                this.range += 2;
            }
            this.moveWater();
            this.manageLength();
        }
    }
    
    private void manageLength() {
        int pos = 0;
        int ids = 0;
        final List<Block> templist = new ArrayList<Block>(this.blocks);
        for (final Block block : templist) {
            for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(block.getLocation(), 2.8)) {
                if (entity.getEntityId() == this.player.getEntityId() && !this.playerRideOwnFlow) {
                    continue;
                }
                if (getPlayers((Class)AirSpout.class).contains(entity)) {
                    continue;
                }
                if (getPlayers((Class)WaterSpout.class).contains(entity)) {
                    continue;
                }
                if (getPlayers((Class)WaterSpoutAdm.class).contains(entity)) {
                    continue;
                }
                if (getPlayers((Class)Catapult.class).contains(entity)) {
                    continue;
                }
                final Location temp = this.directions.get(block);
                final Vector dir = GeneralMethods.getDirection(entity.getLocation(), this.directions.get(block).add(temp.getDirection().multiply(1.5)));
                entity.setVelocity(dir.clone().normalize().multiply(1));
                entity.setFallDistance(0.0f);
            }
            if (!MaterialUtil.isTransparent(block) || GeneralMethods.isRegionProtectedFromBuild(this.player, "Torrent", block.getLocation())) {
                this.blocks.remove(block);
                this.directions.remove(block);
                if (TempBlockManager.isTempBlock(block)) {
                    TempBlockManager.revertBlock(block, Material.AIR);
                }
            }
            else if (!isWater(block)) {
                GeneralMethods.createStaticLiquidBlock(block, Material.WATER, 0, 0);
            }
            if (++pos > this.trail) {
                ++ids;
            }
        }
        for (int i = 0; i < ids && i < this.blocks.size(); ++i) {
            final Block block = this.blocks.get(i);
            this.blocks.remove(block);
            this.directions.remove(block);
            if (TempBlockManager.isTempBlock(block)) {
                TempBlockManager.revertBlock(block, Material.AIR);
            }
        }
        templist.clear();
    }
    
    private void moveWater() {
        if (!MaterialUtil.isTransparent(this.head.getBlock()) || GeneralMethods.isRegionProtectedFromBuild(this.player, "Torrent", this.head)) {
            this.range -= 2;
        }
        this.direction = GeneralMethods.getDirection(this.head, VersionUtil.getTargetedLocation(this.player, this.range, Material.WATER, Material.WATER)).normalize();
        (this.head = this.head.add(this.direction.clone().multiply(1))).setDirection(this.direction);
        playWaterbendingSound(this.head);
        for (final Block block : GeneralMethods.getBlocksAroundPoint(this.head, (double)this.headsize)) {
            if (this.directions.containsKey(block)) {
                this.directions.replace(block, this.head.clone());
            }
            else {
                this.directions.put(block, this.head.clone());
                this.blocks.add(block);
            }
        }
    }
    
    private void removeBlocks() {
        for (final Block block : this.directions.keySet()) {
            if (TempBlockManager.isTempBlock(block)) {
                TempBlockManager.revertBlock(block, Material.AIR);
            }
        }
    }
    
    private void freeze() {
        this.frozen = true;
        for (final Block block : this.directions.keySet()) {
            if (TempBlockManager.isTempBlock(block)) {
                if (this.rand.nextInt(5) == 0) {
                    playIcebendingSound(block.getLocation());
                }
                RegenTempBlock.addTempRegen(block, Material.ICE, (byte)0, this.randInt((int)this.meltdelay - 250, (int)this.meltdelay + 250));
            }
        }
    }
    
    public int randInt(final int min, final int max) {
        return this.rand.nextInt(max - min) + min;
    }
    
    public void remove() {
        if (this.player.isOnline() && this.cooldown > 0L) {
            this.bPlayer.addCooldown((Ability)this);
        }
        if (!this.frozen) {
            this.removeBlocks();
        }
        if (this.usingBottle) {
            new WaterReturn(this.player, this.head.getBlock());
        }
        super.remove();
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return this.head;
    }
    
    public String getName() {
        return "WaterFlow";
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
        return new WaterFlow(player);
    }
    
    public ArrayList<ComboManager.AbilityInformation> getCombination() {
        final ArrayList<ComboManager.AbilityInformation> combination = new ArrayList<ComboManager.AbilityInformation>();
        combination.add(new ComboManager.AbilityInformation("WaterManipulation", ClickType.SHIFT_DOWN));
        combination.add(new ComboManager.AbilityInformation("WaterManipulation", ClickType.SHIFT_UP));
        combination.add(new ComboManager.AbilityInformation("Torrent", ClickType.SHIFT_DOWN));
        combination.add(new ComboManager.AbilityInformation("Torrent", ClickType.SHIFT_UP));
        combination.add(new ComboManager.AbilityInformation("Torrent", ClickType.SHIFT_DOWN));
        combination.add(new ComboManager.AbilityInformation("WaterManipulation", ClickType.SHIFT_UP));
        return combination;
    }
    
    public String getInstructions() {
        return "WaterManipulation (Tap Shift) > Torrent (Tap Shift) > Torrent (Hold Shift) > WaterManipulation (Release Shift)";
    }
    
    public String getDescription() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return "* JedCore Addon *\n" + config.getString("Abilities.Water.WaterCombo.WaterFlow.Description");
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
        return config.getBoolean("Abilities.Water.WaterCombo.WaterFlow.Enabled");
    }
}
