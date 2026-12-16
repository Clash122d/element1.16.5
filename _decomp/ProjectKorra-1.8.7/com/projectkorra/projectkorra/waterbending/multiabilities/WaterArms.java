// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending.multiabilities;

import lombok.Generated;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.projectkorra.projectkorra.ability.FireAbility;
import com.projectkorra.projectkorra.firebending.lightning.Lightning;
import java.util.Collection;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.waterbending.util.WaterReturn;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.waterbending.plant.PlantRegrowth;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import java.util.Arrays;
import org.bukkit.Location;
import java.util.Iterator;
import com.projectkorra.projectkorra.util.TempBlockManager;
import com.projectkorra.projectkorra.Element;
import org.bukkit.ChatColor;
import com.projectkorra.projectkorra.ability.util.MultiAbilityManager;
import java.util.HashSet;
import java.util.ArrayList;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.World;
import com.projectkorra.projectkorra.util.TempBlock;
import java.util.Set;
import org.bukkit.block.Block;
import java.util.List;
import org.bukkit.Material;
import com.projectkorra.projectkorra.ability.MultiAbility;
import com.projectkorra.projectkorra.ability.WaterAbility;

public class WaterArms extends WaterAbility implements MultiAbility
{
    private static final Material[] UNBREAKABLES;
    private final List<Block> right;
    private final List<Block> left;
    private final Set<TempBlock> external;
    private boolean cooldownLeft;
    private boolean cooldownRight;
    private boolean fullSource;
    private boolean leftArmConsumed;
    private boolean rightArmConsumed;
    private boolean canUsePlantSource;
    private boolean lightningEnabled;
    private boolean lightningKill;
    private int lengthReduction;
    private int initLength;
    private int sourceGrabRange;
    private int maxPunches;
    private int maxIceBlasts;
    private int maxUses;
    private int selectedSlot;
    private int freezeSlot;
    private long cooldown;
    private long lastClickTime;
    private double lightningDamage;
    private World world;
    private String sneakMsg;
    private Arm activeArm;
    
    public WaterArms(final Player player) {
        super(player);
        this.fullSource = true;
        this.leftArmConsumed = false;
        this.rightArmConsumed = false;
        this.canUsePlantSource = CoreAbility.getConfig().getBoolean("Abilities.Water.WaterArms.Arms.AllowPlantSource");
        this.lightningEnabled = CoreAbility.getConfig().getBoolean("Abilities.Water.WaterArms.Arms.Lightning.Enabled");
        this.lightningKill = CoreAbility.getConfig().getBoolean("Abilities.Water.WaterArms.Arms.Lightning.KillUser");
        this.initLength = CoreAbility.getConfig().getInt("Abilities.Water.WaterArms.Arms.InitialLength");
        this.sourceGrabRange = CoreAbility.getConfig().getInt("Abilities.Water.WaterArms.Arms.SourceGrabRange");
        this.maxPunches = CoreAbility.getConfig().getInt("Abilities.Water.WaterArms.Arms.MaxAttacks");
        this.maxIceBlasts = CoreAbility.getConfig().getInt("Abilities.Water.WaterArms.Arms.MaxIceShots");
        this.maxUses = CoreAbility.getConfig().getInt("Abilities.Water.WaterArms.Arms.MaxAlternateUsage");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Water.WaterArms.Arms.Cooldown");
        this.lightningDamage = CoreAbility.getConfig().getDouble("Abilities.Water.WaterArms.Arms.Lightning.Damage");
        this.sneakMsg = ConfigManager.languageConfig.get().getString("Abilities.Water.WaterArms.SneakMessage");
        this.lengthReduction = 0;
        this.selectedSlot = 0;
        this.freezeSlot = 4;
        this.lastClickTime = 0L;
        this.world = player.getWorld();
        this.activeArm = Arm.RIGHT;
        this.right = new ArrayList<Block>();
        this.left = new ArrayList<Block>();
        this.external = new HashSet<TempBlock>();
        final WaterArms oldArms = CoreAbility.getAbility(player, WaterArms.class);
        if (oldArms != null) {
            if (player.isSneaking()) {
                oldArms.prepareCancel();
            }
            else {
                switch (player.getInventory().getHeldItemSlot()) {
                    case 0: {
                        if (player.hasPermission("bending.ability.WaterArms.Pull")) {
                            new WaterArmsWhip(player, WaterArmsWhip.Whip.PULL);
                            break;
                        }
                        break;
                    }
                    case 1: {
                        if (player.hasPermission("bending.ability.WaterArms.Punch")) {
                            new WaterArmsWhip(player, WaterArmsWhip.Whip.PUNCH);
                            break;
                        }
                        break;
                    }
                    case 2: {
                        if (player.hasPermission("bending.ability.WaterArms.Catch")) {
                            new WaterArmsWhip(player, WaterArmsWhip.Whip.CATCH);
                            break;
                        }
                        break;
                    }
                    case 3: {
                        if (player.hasPermission("bending.ability.WaterArms.Grab")) {
                            new WaterArmsWhip(player, WaterArmsWhip.Whip.GRAB);
                            break;
                        }
                        break;
                    }
                    case 4: {
                        if (player.hasPermission("bending.ability.WaterArms.Freeze") && this.bPlayer.canIcebend()) {
                            new WaterArmsFreeze(player);
                            break;
                        }
                        break;
                    }
                    case 5: {
                        if (!player.hasPermission("bending.ability.WaterArms.Spear")) {
                            break;
                        }
                        if (this.bPlayer.canIcebend()) {
                            new WaterArmsSpear(player, true);
                            break;
                        }
                        new WaterArmsSpear(player, false);
                        break;
                    }
                }
            }
            return;
        }
        if (this.bPlayer.canBend(this) && this.prepare()) {
            this.start();
            MultiAbilityManager.bindMultiAbility(player, "WaterArms");
            if (ChatColor.stripColor(this.bPlayer.getBoundAbilityName()) == null) {
                this.remove();
            }
        }
    }
    
    @Override
    public ArrayList<MultiAbilityManager.MultiAbilityInfoSub> getMultiAbilities() {
        final ArrayList<MultiAbilityManager.MultiAbilityInfoSub> waterArms = new ArrayList<MultiAbilityManager.MultiAbilityInfoSub>();
        waterArms.add(new MultiAbilityManager.MultiAbilityInfoSub("Pull", Element.WATER));
        waterArms.add(new MultiAbilityManager.MultiAbilityInfoSub("Punch", Element.WATER));
        waterArms.add(new MultiAbilityManager.MultiAbilityInfoSub("Catch", Element.WATER));
        waterArms.add(new MultiAbilityManager.MultiAbilityInfoSub("Grab", Element.WATER));
        waterArms.add(new MultiAbilityManager.MultiAbilityInfoSub("Freeze", Element.WATER));
        waterArms.add(new MultiAbilityManager.MultiAbilityInfoSub("Spear", Element.WATER));
        return waterArms;
    }
    
    private static void progressRevert(final boolean ignoreTime) {
        for (final Block block : WaterArmsSpear.getIceBlocks().keySet()) {
            final long time = WaterArmsSpear.getIceBlocks().get(block);
            if (System.currentTimeMillis() > time || ignoreTime) {
                if (TempBlockManager.isTempBlock(block)) {
                    TempBlockManager.revertBlock(block, Material.AIR);
                }
                WaterArmsSpear.getIceBlocks().remove(block);
            }
        }
    }
    
    private static List<Location> getOffsetLocations(final int amount, final Location location, final double offset) {
        final List<Location> locations = new ArrayList<Location>();
        for (int i = 0; i < amount; ++i) {
            locations.add(location.clone().add((double)(float)(Math.random() * offset), (double)(float)(Math.random() * offset), (double)(float)(Math.random() * offset)));
        }
        return locations;
    }
    
    public static void progressAllCleanup() {
        progressRevert(false);
        for (final WaterArms waterArms : CoreAbility.getAbilities(WaterArms.class)) {
            waterArms.displayLeftArm();
            waterArms.displayRightArm();
        }
        WaterArmsWhip.progressAllCleanup();
    }
    
    public static void removeAllCleanup() {
        progressRevert(true);
        WaterArmsSpear.getIceBlocks().clear();
        WaterArmsWhip.removeAllCleanup();
    }
    
    public static boolean isUnbreakable(final Block block) {
        return Arrays.asList(WaterArms.UNBREAKABLES).contains(block.getType());
    }
    
    public static Material[] getUnbreakables() {
        return WaterArms.UNBREAKABLES;
    }
    
    private boolean prepare() {
        final Block sourceBlock = WaterAbility.getWaterSourceBlock(this.player, this.sourceGrabRange, this.canUsePlantSource);
        if (sourceBlock != null) {
            if (ElementalAbility.isPlant(sourceBlock) || WaterAbility.isSnow(sourceBlock)) {
                new PlantRegrowth(this.player, sourceBlock);
                sourceBlock.setType(Material.AIR);
                this.fullSource = false;
            }
            ParticleEffect.LARGE_SMOKE.display(sourceBlock.getLocation().clone().add(0.5, 0.5, 0.5), 0.0f, 0.0f, 0.0f, 0.0f, 4);
            return true;
        }
        if (WaterReturn.hasWaterBottle(this.player)) {
            WaterReturn.emptyWaterBottle(this.player);
            this.fullSource = false;
            return true;
        }
        return false;
    }
    
    @Override
    public void progress() {
        if (!this.world.equals(this.player.getWorld()) || !this.bPlayer.canBendIgnoreBindsCooldowns(this) || !this.bPlayer.hasElement(Element.WATER)) {
            this.remove();
            return;
        }
        if (!this.bPlayer.isToggled()) {
            this.remove();
            return;
        }
        if (!MultiAbilityManager.hasMultiAbilityBound(this.player, "WaterArms")) {
            this.remove();
            return;
        }
        if (this.maxPunches == 0 || this.maxUses == 0 || this.maxIceBlasts == 0 || (this.leftArmConsumed && this.rightArmConsumed)) {
            this.remove();
            return;
        }
        this.selectedSlot = this.player.getInventory().getHeldItemSlot();
        this.displayRightArm();
        this.displayLeftArm();
        if (this.lightningEnabled) {
            this.checkIfZapped();
        }
    }
    
    private boolean canPlaceBlock(final Block block) {
        return (!TempBlockManager.isTempBlock(block) || !this.external.contains(TempBlockManager.getTempBlock(block))) && (WaterAbility.isWaterbendableBlock(block) || ElementalAbility.isIce(block) || ElementalAbility.isWater(block) || ElementalAbility.isAir(block.getType()));
    }
    
    public boolean displayRightArm() {
        final List<Block> newBlocks = new ArrayList<Block>();
        if (this.rightArmConsumed) {
            return false;
        }
        final Location r1 = GeneralMethods.getRightSide(this.player.getLocation(), 1.0).add(0.0, 1.5, 0.0);
        if (!this.canPlaceBlock(r1.getBlock())) {
            this.right.clear();
            return false;
        }
        if (!this.getRightHandPos().getBlock().getLocation().equals((Object)r1.getBlock().getLocation())) {
            this.addBlock(r1.getBlock(), Material.WATER, 0, 100);
            newBlocks.add(r1.getBlock());
        }
        final Location r2 = GeneralMethods.getRightSide(this.player.getLocation(), 2.0).add(0.0, 1.5, 0.0);
        if (!this.canPlaceBlock(r2.getBlock()) || !this.canPlaceBlock(r1.getBlock())) {
            this.right.clear();
            this.right.addAll(newBlocks);
            return false;
        }
        this.addBlock(r2.getBlock(), Material.WATER, 0, 100);
        newBlocks.add(r2.getBlock());
        for (int j = 1; j <= this.initLength; ++j) {
            final Location r3 = r2.clone().toVector().add(this.player.getLocation().clone().getDirection().multiply(j)).toLocation(this.player.getWorld());
            if (!this.canPlaceBlock(r3.getBlock()) || !this.canPlaceBlock(r2.getBlock()) || !this.canPlaceBlock(r1.getBlock())) {
                this.right.clear();
                this.right.addAll(newBlocks);
                return false;
            }
            newBlocks.add(r3.getBlock());
            if (j >= 1 && this.selectedSlot == this.freezeSlot && this.bPlayer.canIcebend()) {
                this.addBlock(r3.getBlock(), Material.ICE, 0, 100);
            }
            else {
                this.addBlock(r3.getBlock(), Material.WATER, 0, 100);
            }
        }
        this.right.clear();
        this.right.addAll(newBlocks);
        return true;
    }
    
    public boolean displayLeftArm() {
        final List<Block> newBlocks = new ArrayList<Block>();
        if (this.leftArmConsumed) {
            return false;
        }
        final Location l1 = GeneralMethods.getLeftSide(this.player.getLocation(), 1.0).add(0.0, 1.5, 0.0);
        if (!this.canPlaceBlock(l1.getBlock())) {
            this.left.clear();
            return false;
        }
        if (!this.getLeftHandPos().getBlock().getLocation().equals((Object)l1.getBlock().getLocation())) {
            this.addBlock(l1.getBlock(), Material.WATER, 0, 100);
            newBlocks.add(l1.getBlock());
        }
        final Location l2 = GeneralMethods.getLeftSide(this.player.getLocation(), 2.0).add(0.0, 1.5, 0.0);
        if (!this.canPlaceBlock(l2.getBlock()) || !this.canPlaceBlock(l1.getBlock())) {
            this.left.clear();
            this.left.addAll(newBlocks);
            return false;
        }
        this.addBlock(l2.getBlock(), Material.WATER, 0, 100);
        newBlocks.add(l2.getBlock());
        for (int j = 1; j <= this.initLength; ++j) {
            final Location l3 = l2.clone().toVector().add(this.player.getLocation().clone().getDirection().multiply(j)).toLocation(this.player.getWorld());
            if (!this.canPlaceBlock(l3.getBlock()) || !this.canPlaceBlock(l2.getBlock()) || !this.canPlaceBlock(l1.getBlock())) {
                this.left.clear();
                this.left.addAll(newBlocks);
                return false;
            }
            newBlocks.add(l3.getBlock());
            if (j >= 1 && this.selectedSlot == this.freezeSlot && this.bPlayer.canIcebend()) {
                this.addBlock(l3.getBlock(), Material.ICE, 0, 100);
            }
            else {
                this.addBlock(l3.getBlock(), Material.WATER, 0, 100);
            }
        }
        this.left.clear();
        this.left.addAll(newBlocks);
        return true;
    }
    
    public void addBlock(final Block b, final Material m, final int level, final int revertTime) {
        if (TempBlockManager.isTempBlock(b)) {
            final TempBlock tb = TempBlockManager.getTempBlock(b);
            if (this.right.contains(b) || this.left.contains(b)) {
                tb.setType(m, level);
                tb.setRevertTime(revertTime);
            }
            else {
                this.external.add(tb);
            }
        }
        else if (m == Material.WATER) {
            GeneralMethods.createStaticLiquidBlock(b, m, level, revertTime).setSuffocate(false);
        }
        else {
            TempBlockManager.createTempBlock(b, m, true, false).setRevertTime(revertTime).setSuffocate(false);
        }
    }
    
    private Location getRightHandPos() {
        return GeneralMethods.getRightSide(this.player.getLocation(), 0.34).add(0.0, 1.5, 0.0);
    }
    
    private Location getLeftHandPos() {
        return GeneralMethods.getLeftSide(this.player.getLocation(), 0.34).add(0.0, 1.5, 0.0);
    }
    
    public Location getRightArmEnd() {
        final Location r1 = GeneralMethods.getRightSide(this.player.getLocation(), 2.0).add(0.0, 1.5, 0.0);
        return r1.clone().add(this.player.getLocation().getDirection().normalize().multiply(this.initLength));
    }
    
    public Location getLeftArmEnd() {
        final Location l1 = GeneralMethods.getLeftSide(this.player.getLocation(), 2.0).add(0.0, 1.5, 0.0);
        return l1.clone().add(this.player.getLocation().getDirection().normalize().multiply(this.initLength));
    }
    
    private void checkIfZapped() {
        final List<Block> blocks = new ArrayList<Block>(this.right);
        blocks.addAll(this.left);
        for (final Lightning lightning : CoreAbility.getAbilities(Lightning.class)) {
            for (final Lightning.Arc arc : lightning.getArcs()) {
                for (final Block arm : blocks) {
                    for (final Location loc : arc.getPoints()) {
                        if (arm.getLocation().getWorld().equals(loc.getWorld()) && loc.distance(arm.getLocation()) <= 2.5) {
                            for (final Location l1 : getOffsetLocations(4, arm.getLocation(), 1.25)) {
                                FireAbility.playLightningbendingParticle(l1);
                            }
                            if (this.lightningKill) {
                                DamageHandler.damageEntity((Entity)this.player, 60.0, lightning);
                            }
                            else {
                                DamageHandler.damageEntity((Entity)this.player, this.lightningDamage, lightning);
                            }
                        }
                    }
                }
            }
        }
    }
    
    @Override
    public void remove() {
        super.remove();
        MultiAbilityManager.unbindMultiAbility(this.player);
        if (this.player.isOnline()) {
            this.bPlayer.addCooldown("WaterArms", this.cooldown);
        }
        new WaterReturn(this.player, this.player.getLocation().getBlock());
    }
    
    public void prepareCancel() {
        if (System.currentTimeMillis() < this.lastClickTime + 500L) {
            this.remove();
        }
        else {
            this.lastClickTime = System.currentTimeMillis();
        }
    }
    
    public void displayBoundMsg(final int slot) {
        final String name = this.bPlayer.getAbilities().get(slot);
        if (name != null) {
            this.player.sendMessage(String.valueOf(this.getElement().getColor()) + this.sneakMsg + " " + name);
        }
    }
    
    public void switchActiveArm() {
        if (this.activeArm.equals(Arm.RIGHT)) {
            this.activeArm = Arm.LEFT;
        }
        else {
            this.activeArm = Arm.RIGHT;
        }
    }
    
    public Arm switchPreferredArm() {
        this.switchActiveArm();
        if (this.activeArm.equals(Arm.LEFT) && !this.displayLeftArm()) {
            this.switchActiveArm();
        }
        if (this.activeArm.equals(Arm.RIGHT) && !this.displayRightArm()) {
            this.switchActiveArm();
        }
        return this.getActiveArm();
    }
    
    public boolean canDisplayActiveArm() {
        switch (this.activeArm) {
            case LEFT: {
                return this.displayLeftArm();
            }
            case RIGHT: {
                return this.displayRightArm();
            }
            default: {
                return false;
            }
        }
    }
    
    public Location getActiveArmEnd() {
        switch (this.activeArm) {
            case LEFT: {
                return this.getLeftArmEnd();
            }
            case RIGHT: {
                return this.getRightArmEnd();
            }
            default: {
                return null;
            }
        }
    }
    
    public Boolean isFullSource() {
        return this.fullSource;
    }
    
    public boolean getLeftArmConsumed() {
        return this.leftArmConsumed;
    }
    
    public boolean getRightArmConsumed() {
        return this.rightArmConsumed;
    }
    
    public Integer getLengthReduction() {
        return this.lengthReduction;
    }
    
    public Integer getMaxPunches() {
        return this.maxPunches;
    }
    
    public Integer getMaxUses() {
        return this.maxUses;
    }
    
    public Integer getMaxIceBlasts() {
        return this.maxIceBlasts;
    }
    
    public boolean canLightningDamage() {
        return this.lightningEnabled;
    }
    
    public void setCanLightningDamage(final boolean lightningEnabled) {
        this.lightningEnabled = lightningEnabled;
    }
    
    public boolean isLeftArmCooldown() {
        return this.cooldownLeft;
    }
    
    public void setLeftArmCooldown(final boolean cooldown) {
        this.cooldownLeft = cooldown;
    }
    
    public boolean isRightArmCooldown() {
        return this.cooldownRight;
    }
    
    public void setRightArmCooldown(final boolean cooldown) {
        this.cooldownRight = cooldown;
    }
    
    public void setActiveArmCooldown(final boolean cooldown) {
        switch (this.activeArm) {
            case LEFT: {
                this.setLeftArmCooldown(cooldown);
                return;
            }
            case RIGHT: {
                this.setRightArmCooldown(cooldown);
            }
            default: {}
        }
    }
    
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Override
    public String getName() {
        return "WaterArms";
    }
    
    @Override
    public Location getLocation() {
        return (this.player != null) ? this.player.getLocation() : null;
    }
    
    @Override
    public boolean isSneakAbility() {
        return true;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public void addToArm(final Block block, final Arm arm) {
        if (arm.equals(Arm.LEFT)) {
            this.left.add(block);
        }
        else {
            this.right.add(block);
        }
    }
    
    @Generated
    public List<Block> getRight() {
        return this.right;
    }
    
    @Generated
    public List<Block> getLeft() {
        return this.left;
    }
    
    @Generated
    public Set<TempBlock> getExternal() {
        return this.external;
    }
    
    @Generated
    public boolean isCooldownLeft() {
        return this.cooldownLeft;
    }
    
    @Generated
    public boolean isCooldownRight() {
        return this.cooldownRight;
    }
    
    @Generated
    public boolean isCanUsePlantSource() {
        return this.canUsePlantSource;
    }
    
    @Generated
    public boolean isLightningEnabled() {
        return this.lightningEnabled;
    }
    
    @Generated
    public boolean isLightningKill() {
        return this.lightningKill;
    }
    
    @Generated
    public int getInitLength() {
        return this.initLength;
    }
    
    @Generated
    public int getSourceGrabRange() {
        return this.sourceGrabRange;
    }
    
    @Generated
    public int getSelectedSlot() {
        return this.selectedSlot;
    }
    
    @Generated
    public int getFreezeSlot() {
        return this.freezeSlot;
    }
    
    @Generated
    public long getLastClickTime() {
        return this.lastClickTime;
    }
    
    @Generated
    public double getLightningDamage() {
        return this.lightningDamage;
    }
    
    @Generated
    public World getWorld() {
        return this.world;
    }
    
    @Generated
    public String getSneakMsg() {
        return this.sneakMsg;
    }
    
    @Generated
    public Arm getActiveArm() {
        return this.activeArm;
    }
    
    @Generated
    public void setCooldownLeft(final boolean cooldownLeft) {
        this.cooldownLeft = cooldownLeft;
    }
    
    @Generated
    public void setCooldownRight(final boolean cooldownRight) {
        this.cooldownRight = cooldownRight;
    }
    
    @Generated
    public void setFullSource(final boolean fullSource) {
        this.fullSource = fullSource;
    }
    
    @Generated
    public void setLeftArmConsumed(final boolean leftArmConsumed) {
        this.leftArmConsumed = leftArmConsumed;
    }
    
    @Generated
    public void setRightArmConsumed(final boolean rightArmConsumed) {
        this.rightArmConsumed = rightArmConsumed;
    }
    
    @Generated
    public void setCanUsePlantSource(final boolean canUsePlantSource) {
        this.canUsePlantSource = canUsePlantSource;
    }
    
    @Generated
    public void setLightningEnabled(final boolean lightningEnabled) {
        this.lightningEnabled = lightningEnabled;
    }
    
    @Generated
    public void setLightningKill(final boolean lightningKill) {
        this.lightningKill = lightningKill;
    }
    
    @Generated
    public void setLengthReduction(final int lengthReduction) {
        this.lengthReduction = lengthReduction;
    }
    
    @Generated
    public void setInitLength(final int initLength) {
        this.initLength = initLength;
    }
    
    @Generated
    public void setSourceGrabRange(final int sourceGrabRange) {
        this.sourceGrabRange = sourceGrabRange;
    }
    
    @Generated
    public void setMaxPunches(final int maxPunches) {
        this.maxPunches = maxPunches;
    }
    
    @Generated
    public void setMaxIceBlasts(final int maxIceBlasts) {
        this.maxIceBlasts = maxIceBlasts;
    }
    
    @Generated
    public void setMaxUses(final int maxUses) {
        this.maxUses = maxUses;
    }
    
    @Generated
    public void setSelectedSlot(final int selectedSlot) {
        this.selectedSlot = selectedSlot;
    }
    
    @Generated
    public void setFreezeSlot(final int freezeSlot) {
        this.freezeSlot = freezeSlot;
    }
    
    @Generated
    public void setLastClickTime(final long lastClickTime) {
        this.lastClickTime = lastClickTime;
    }
    
    @Generated
    public void setLightningDamage(final double lightningDamage) {
        this.lightningDamage = lightningDamage;
    }
    
    @Generated
    public void setWorld(final World world) {
        this.world = world;
    }
    
    @Generated
    public void setSneakMsg(final String sneakMsg) {
        this.sneakMsg = sneakMsg;
    }
    
    @Generated
    public void setActiveArm(final Arm activeArm) {
        this.activeArm = activeArm;
    }
    
    @Generated
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    static {
        UNBREAKABLES = new Material[] { Material.BEDROCK, Material.LAVA, Material.OBSIDIAN, Material.CHEST, Material.NETHER_PORTAL, Material.END_PORTAL, Material.END_PORTAL_FRAME, Material.ENDER_CHEST, Material.TRAPPED_CHEST };
    }
    
    public enum Arm
    {
        RIGHT, 
        LEFT;
    }
}
