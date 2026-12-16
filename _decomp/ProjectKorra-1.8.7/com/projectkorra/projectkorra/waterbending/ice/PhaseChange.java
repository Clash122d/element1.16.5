// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending.ice;

import java.util.HashMap;
import lombok.Generated;
import com.projectkorra.projectkorra.waterbending.WaterSpoutWave;
import com.projectkorra.projectkorra.waterbending.multiabilities.WaterArmsSpear;
import com.projectkorra.projectkorra.waterbending.Torrent;
import com.projectkorra.projectkorra.waterbending.SurgeWave;
import com.projectkorra.projectkorra.waterbending.SurgeWall;
import com.projectkorra.projectkorra.ability.WaterAbility;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.Material;
import org.bukkit.util.Vector;
import org.bukkit.block.BlockFace;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import java.util.Iterator;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.util.TempBlockManager;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.List;
import com.projectkorra.projectkorra.util.TempBlock;
import org.bukkit.block.Block;
import java.util.Map;
import com.projectkorra.projectkorra.ability.IceAbility;

public class PhaseChange extends IceAbility
{
    private static final Map<Block, PlayerWithBlock> PLAYER_BY_BLOCK;
    private static final Map<TempBlock, PlayerWithBlock> PLAYER_BY_TEMP_BLOCK;
    private final List<PhaseChangeType> active_types;
    private final CopyOnWriteArrayList<TempBlock> frozenBlocks;
    private final Random random;
    private final CopyOnWriteArrayList<Block> melted_blocks;
    private int sourceRange;
    private long freezeCooldown;
    private int freezeRadius;
    private int depth;
    private double controlRadius;
    private Location meltLoc;
    private long meltCooldown;
    private int meltRadius;
    private int meltMaxRadius;
    private double meltSpeed;
    private double meltTicks;
    private boolean allowMeltFlow;
    
    public PhaseChange(final Player player, final PhaseChangeType type) {
        super(player);
        this.active_types = new ArrayList<PhaseChangeType>();
        this.frozenBlocks = new CopyOnWriteArrayList<TempBlock>();
        this.random = new Random();
        this.melted_blocks = new CopyOnWriteArrayList<Block>();
        this.sourceRange = 8;
        this.freezeCooldown = 500L;
        this.freezeRadius = 3;
        this.depth = 1;
        this.controlRadius = 25.0;
        this.meltCooldown = 7000L;
        this.meltMaxRadius = 7;
        this.meltSpeed = 8.0;
        this.meltTicks = 0.0;
        this.startNewType(type);
        this.start();
    }
    
    public static void addFrozenTempBlock(final TempBlock tempBlock, final Player player) {
        final PlayerWithBlock playerWithBlock = new PlayerWithBlock(player, tempBlock);
        PhaseChange.PLAYER_BY_TEMP_BLOCK.put(tempBlock, playerWithBlock);
        PhaseChange.PLAYER_BY_BLOCK.put(tempBlock.getBlock(), playerWithBlock);
    }
    
    public static void removeFrozenTempBlock(final TempBlock tempBlock) {
        PhaseChange.PLAYER_BY_TEMP_BLOCK.remove(tempBlock);
        PhaseChange.PLAYER_BY_BLOCK.remove(tempBlock.getBlock());
    }
    
    public static boolean thaw(final TempBlock tb) {
        final PlayerWithBlock pwb = PhaseChange.PLAYER_BY_TEMP_BLOCK.get(tb);
        if (pwb == null) {
            return false;
        }
        final PhaseChange pc = CoreAbility.getAbilitySuper(pwb.getPlayer(), PhaseChange.class, PhaseChangeAdm.class);
        if (pc == null) {
            return false;
        }
        removeFrozenTempBlock(tb);
        if (pc.getFrozenBlocks() != null) {
            pc.getFrozenBlocks().remove(tb);
            tb.revertBlock();
            return true;
        }
        return false;
    }
    
    public static boolean thaw(final Block b) {
        if (!TempBlockManager.isTempBlock(b)) {
            return false;
        }
        final TempBlock tb = TempBlockManager.getTempBlock(b);
        return thaw(tb);
    }
    
    public static boolean isFrozenTempBlock(final TempBlock tempBlock) {
        return PhaseChange.PLAYER_BY_TEMP_BLOCK.get(tempBlock) != null;
    }
    
    public static boolean isFrozenTempBlock(final Block block) {
        return PhaseChange.PLAYER_BY_BLOCK.get(block) != null;
    }
    
    @Override
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (this.active_types.contains(PhaseChangeType.FREEZE)) {
            if (this.frozenBlocks.isEmpty()) {
                this.active_types.remove(PhaseChangeType.FREEZE);
                return;
            }
            for (final TempBlock tb : this.frozenBlocks) {
                if (tb.getLocation().getWorld() != this.player.getWorld()) {
                    tb.revertBlock();
                    this.frozenBlocks.remove(tb);
                    removeFrozenTempBlock(tb);
                }
                else {
                    if (tb.getLocation().distanceSquared(this.player.getLocation()) <= this.controlRadius * this.controlRadius) {
                        continue;
                    }
                    tb.revertBlock();
                    this.frozenBlocks.remove(tb);
                    removeFrozenTempBlock(tb);
                }
            }
        }
        if (this.active_types.contains(PhaseChangeType.MELT)) {
            if (!this.player.isSneaking() || !this.bPlayer.canBend(this)) {
                this.active_types.remove(PhaseChangeType.MELT);
                this.bPlayer.addCooldown("PhaseChangeMelt", this.meltCooldown);
                this.meltRadius = 1;
                this.meltTicks = 0.0;
                return;
            }
            if (this.meltRadius >= this.meltMaxRadius) {
                this.meltRadius = 1;
            }
            final Location l = GeneralMethods.getTargetedLocation(this.player, this.sourceRange);
            this.resetMeltLocation(l);
            this.meltArea(l, this.meltRadius);
        }
        if (this.active_types.contains(PhaseChangeType.CUSTOM)) {
            for (final TempBlock tb : this.frozenBlocks) {
                if (tb.getLocation().getWorld() != this.player.getWorld()) {
                    tb.revertBlock();
                    this.frozenBlocks.remove(tb);
                    removeFrozenTempBlock(tb);
                }
                else {
                    if (tb.getLocation().distanceSquared(this.player.getLocation()) <= this.controlRadius * this.controlRadius) {
                        continue;
                    }
                    tb.revertBlock();
                    this.frozenBlocks.remove(tb);
                    removeFrozenTempBlock(tb);
                }
            }
        }
        if (this.active_types.isEmpty()) {
            this.remove();
        }
    }
    
    public void startNewType(final PhaseChangeType type) {
        if (type == PhaseChangeType.MELT && this.bPlayer.isOnCooldown("PhaseChangeMelt")) {
            return;
        }
        this.active_types.add(type);
        this.setFields(type);
    }
    
    public void setFields(final PhaseChangeType type) {
        int night = 1;
        if (ElementalAbility.isNight(this.player.getWorld())) {
            night = (int)Math.round(this.getNightFactor());
        }
        final String name = this.getName();
        this.sourceRange = night * CoreAbility.getConfig().getInt("Abilities.Water." + name + ".SourceRange");
        switch (type) {
            case FREEZE: {
                this.depth = night * CoreAbility.getConfig().getInt("Abilities.Water." + name + ".Freeze.Depth");
                this.controlRadius = night * CoreAbility.getConfig().getDouble("Abilities.Water." + name + ".Freeze.ControlRadius");
                this.freezeCooldown = CoreAbility.getConfig().getLong("Abilities.Water." + name + ".Freeze.Cooldown");
                this.freezeRadius = night * CoreAbility.getConfig().getInt("Abilities.Water." + name + ".Freeze.Radius");
                this.freezeArea(GeneralMethods.getTargetedLocation(this.player, this.sourceRange));
            }
            case MELT: {
                this.meltRadius = 1;
                this.meltCooldown = CoreAbility.getConfig().getLong("Abilities.Water." + name + ".Melt.Cooldown");
                this.meltSpeed = CoreAbility.getConfig().getDouble("Abilities.Water." + name + ".Melt.Speed") * night;
                this.meltMaxRadius = night * CoreAbility.getConfig().getInt("Abilities.Water." + name + ".Melt.Radius");
                this.allowMeltFlow = CoreAbility.getConfig().getBoolean("Abilities.Water." + name + ".Melt.AllowFlow");
            }
            case CUSTOM: {
                this.depth = night * CoreAbility.getConfig().getInt("Abilities.Water." + name + ".Freeze.Depth");
                this.controlRadius = night * CoreAbility.getConfig().getDouble("Abilities.Water." + name + ".Freeze.ControlRadius");
                this.freezeCooldown = CoreAbility.getConfig().getLong("Abilities.Water." + name + ".Freeze.Cooldown");
                this.freezeRadius = night * CoreAbility.getConfig().getInt("Abilities.Water." + name + ".Freeze.Radius");
                this.meltRadius = 1;
                this.meltCooldown = CoreAbility.getConfig().getLong("Abilities.Water." + name + ".Melt.Cooldown");
                this.meltSpeed = CoreAbility.getConfig().getDouble("Abilities.Water." + name + ".Melt.Speed") * night;
                this.meltMaxRadius = night * CoreAbility.getConfig().getInt("Abilities.Water." + name + ".Melt.Radius");
                this.allowMeltFlow = CoreAbility.getConfig().getBoolean("Abilities.Water." + name + ".Melt.AllowFlow");
                break;
            }
        }
    }
    
    public void resetMeltLocation(final Location loc) {
        if (this.meltLoc == null) {
            this.meltLoc = loc;
            return;
        }
        if (this.meltLoc.distance(loc) < 1.0) {
            return;
        }
        if (!loc.equals((Object)this.meltLoc)) {
            this.meltLoc = loc;
            this.meltRadius = 1;
        }
    }
    
    public ArrayList<BlockFace> getBlockFacesTowardsPlayer(final Location center) {
        final ArrayList<BlockFace> faces = new ArrayList<BlockFace>();
        final Vector toPlayer = GeneralMethods.getDirection(center, this.player.getEyeLocation());
        final double[] vars = { toPlayer.getX(), toPlayer.getY(), toPlayer.getZ() };
        for (int i = 0; i < 3; ++i) {
            if (vars[i] != 0.0) {
                faces.add(GeneralMethods.getBlockFaceFromValue(i, vars[i]));
            }
        }
        return faces;
    }
    
    public ArrayList<Block> getBlocksToFreeze(final Location center, final int radius) {
        final ArrayList<Block> blocks = new ArrayList<Block>();
        for (final Location l : GeneralMethods.getCircle(center, radius, this.depth, false, true, 0)) {
            final Block b = l.getBlock();
        Label_0141:
            for (int i = 1; i <= this.depth; ++i) {
                for (final BlockFace face : this.getBlockFacesTowardsPlayer(center)) {
                    if (b.getRelative(face, i).getType() == Material.AIR) {
                        blocks.add(b);
                        break Label_0141;
                    }
                }
            }
        }
        return blocks;
    }
    
    public void freezeArea(final Location center, final int radius, final PhaseChangeType type) {
        if (type == PhaseChangeType.FREEZE && this.bPlayer.isOnCooldown("PhaseChangeFreeze")) {
            return;
        }
        if (this.depth > 1) {
            center.subtract(0.0, (double)(this.depth - 1), 0.0);
        }
        final ArrayList<Block> toFreeze = this.getBlocksToFreeze(center, radius);
        for (final Block b : toFreeze) {
            this.freeze(b);
        }
        if (!this.frozenBlocks.isEmpty() && type == PhaseChangeType.FREEZE) {
            this.bPlayer.addCooldown("PhaseChangeFreeze", this.freezeCooldown);
        }
    }
    
    public void freezeArea(final Location center, final int radius) {
        this.freezeArea(center, radius, PhaseChangeType.FREEZE);
    }
    
    public void freezeArea(final Location center, final PhaseChangeType type) {
        this.freezeArea(center, this.freezeRadius, type);
    }
    
    public void freezeArea(final Location center) {
        this.freezeArea(center, this.freezeRadius);
    }
    
    public void freeze(final Block b) {
        if (b.getWorld() != this.player.getWorld()) {
            return;
        }
        if (b.getLocation().distanceSquared(this.player.getLocation()) > this.controlRadius * this.controlRadius) {
            return;
        }
        if (GeneralMethods.isRegionProtectedFromBuild(this, b.getLocation())) {
            return;
        }
        if (!ElementalAbility.isWater(b)) {
            return;
        }
        TempBlock tb = null;
        if (TempBlockManager.isTempBlock(b)) {
            tb = TempBlockManager.getTempBlock(b);
            if (this.melted_blocks.contains(tb.getBlock())) {
                this.melted_blocks.remove(tb.getBlock());
                tb.revertBlock();
                tb.setType(Material.ICE);
            }
        }
        if (tb == null) {
            tb = TempBlockManager.createTempBlock(b, Material.ICE);
        }
        this.frozenBlocks.add(tb);
        addFrozenTempBlock(tb, this.player);
        WaterAbility.playIcebendingSound(b.getLocation());
    }
    
    public void meltArea(final Location center, final int radius) {
        final List<Block> ice = new ArrayList<Block>();
        for (final Location l : GeneralMethods.getCircle(center, radius, 3, true, true, 0)) {
            if (ElementalAbility.isIce(l.getBlock()) || WaterAbility.isSnow(l.getBlock())) {
                ice.add(l.getBlock());
            }
        }
        this.meltTicks += this.meltSpeed / 20.0;
        for (int i = 0; i < this.meltTicks % this.meltSpeed; ++i) {
            if (ice.isEmpty()) {
                ++this.meltRadius;
                return;
            }
            final Block b = ice.get(this.random.nextInt(ice.size()));
            this.melt(b);
            ice.remove(b);
        }
    }
    
    public void meltArea(final Location center) {
        this.meltArea(center, this.meltRadius);
    }
    
    public void melt(final Block b) {
        if (b.getWorld() != this.player.getWorld()) {
            return;
        }
        if (b.getLocation().distanceSquared(this.player.getLocation()) > this.controlRadius * this.controlRadius) {
            return;
        }
        if (GeneralMethods.isRegionProtectedFromBuild(this, b.getLocation())) {
            return;
        }
        if (SurgeWall.getWallBlocks().containsKey(b)) {
            return;
        }
        if (SurgeWave.isBlockWave(b)) {
            return;
        }
        if (!SurgeWave.canThaw(b)) {
            SurgeWave.thaw(b);
            return;
        }
        if (!Torrent.canThaw(b)) {
            Torrent.thaw(b);
            return;
        }
        if (WaterArmsSpear.canThaw(b)) {
            WaterArmsSpear.thaw(b);
            return;
        }
        if (WaterSpoutWave.canThaw(b)) {
            WaterSpoutWave.thaw(b);
            return;
        }
        if (TempBlockManager.isTempBlock(b)) {
            final TempBlock tb = TempBlockManager.getTempBlock(b);
            if (!ElementalAbility.isIce(tb.getBlock()) && !WaterAbility.isSnow(tb.getBlock())) {
                return;
            }
            if (PhaseChange.PLAYER_BY_TEMP_BLOCK.containsKey(tb)) {
                thaw(tb);
            }
            if (b.getType() == Material.SNOW) {
                if (b.getData() == 0) {
                    tb.revertBlock();
                    TempBlockManager.createTempBlock(b, Material.AIR).setRevertTime(120000L);
                }
                else {
                    final byte data = b.getData();
                    tb.revertBlock();
                    TempBlockManager.createTempBlock(b, Material.SNOW).setRevertTime(120000L);
                }
            }
        }
        else if (!ElementalAbility.isWater(b)) {
            if (ElementalAbility.isIce(b)) {
                final Material m = Material.WATER;
                b.setType(m);
                this.melted_blocks.add(b);
            }
            else if (b.getType() == Material.SNOW_BLOCK || b.getType() == Material.SNOW) {
                if (b.getData() == 0) {
                    TempBlockManager.createTempBlock(b, Material.AIR).setRevertTime(120000L);
                }
                else {
                    TempBlockManager.createTempBlock(b, Material.SNOW).setRevertTime(120000L);
                }
                this.melted_blocks.add(b);
            }
        }
        WaterAbility.playWaterbendingSound(b.getLocation());
    }
    
    public void revertFrozenBlocks() {
        if (this.active_types.contains(PhaseChangeType.FREEZE)) {
            for (final TempBlock tb : this.frozenBlocks) {
                removeFrozenTempBlock(tb);
                tb.revertBlock();
            }
            this.frozenBlocks.clear();
        }
    }
    
    public void revertMeltedBlocks() {
        if (this.active_types.contains(PhaseChangeType.MELT)) {
            for (final Block b : this.melted_blocks) {
                if (TempBlockManager.isTempBlock(b)) {
                    TempBlockManager.getTempBlock(b).revertBlock();
                }
                else {
                    b.setType(Material.ICE);
                }
            }
            this.melted_blocks.clear();
        }
    }
    
    @Override
    public void remove() {
        super.remove();
        this.revertFrozenBlocks();
        this.revertMeltedBlocks();
    }
    
    @Override
    public boolean isSneakAbility() {
        return true;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    @Override
    public long getCooldown() {
        return 0L;
    }
    
    @Override
    public String getName() {
        return "PhaseChange";
    }
    
    @Override
    public Location getLocation() {
        return null;
    }
    
    @Generated
    public List<PhaseChangeType> getActive_types() {
        return this.active_types;
    }
    
    @Generated
    public CopyOnWriteArrayList<TempBlock> getFrozenBlocks() {
        return this.frozenBlocks;
    }
    
    @Generated
    public Random getRandom() {
        return this.random;
    }
    
    @Generated
    public CopyOnWriteArrayList<Block> getMelted_blocks() {
        return this.melted_blocks;
    }
    
    @Generated
    public int getSourceRange() {
        return this.sourceRange;
    }
    
    @Generated
    public long getFreezeCooldown() {
        return this.freezeCooldown;
    }
    
    @Generated
    public int getFreezeRadius() {
        return this.freezeRadius;
    }
    
    @Generated
    public int getDepth() {
        return this.depth;
    }
    
    @Generated
    public double getControlRadius() {
        return this.controlRadius;
    }
    
    @Generated
    public Location getMeltLoc() {
        return this.meltLoc;
    }
    
    @Generated
    public long getMeltCooldown() {
        return this.meltCooldown;
    }
    
    @Generated
    public int getMeltRadius() {
        return this.meltRadius;
    }
    
    @Generated
    public int getMeltMaxRadius() {
        return this.meltMaxRadius;
    }
    
    @Generated
    public double getMeltSpeed() {
        return this.meltSpeed;
    }
    
    @Generated
    public double getMeltTicks() {
        return this.meltTicks;
    }
    
    @Generated
    public boolean isAllowMeltFlow() {
        return this.allowMeltFlow;
    }
    
    @Generated
    public void setSourceRange(final int sourceRange) {
        this.sourceRange = sourceRange;
    }
    
    @Generated
    public void setFreezeCooldown(final long freezeCooldown) {
        this.freezeCooldown = freezeCooldown;
    }
    
    @Generated
    public void setFreezeRadius(final int freezeRadius) {
        this.freezeRadius = freezeRadius;
    }
    
    @Generated
    public void setDepth(final int depth) {
        this.depth = depth;
    }
    
    @Generated
    public void setControlRadius(final double controlRadius) {
        this.controlRadius = controlRadius;
    }
    
    @Generated
    public void setMeltLoc(final Location meltLoc) {
        this.meltLoc = meltLoc;
    }
    
    @Generated
    public void setMeltCooldown(final long meltCooldown) {
        this.meltCooldown = meltCooldown;
    }
    
    @Generated
    public void setMeltRadius(final int meltRadius) {
        this.meltRadius = meltRadius;
    }
    
    @Generated
    public void setMeltMaxRadius(final int meltMaxRadius) {
        this.meltMaxRadius = meltMaxRadius;
    }
    
    @Generated
    public void setMeltSpeed(final double meltSpeed) {
        this.meltSpeed = meltSpeed;
    }
    
    @Generated
    public void setMeltTicks(final double meltTicks) {
        this.meltTicks = meltTicks;
    }
    
    @Generated
    public void setAllowMeltFlow(final boolean allowMeltFlow) {
        this.allowMeltFlow = allowMeltFlow;
    }
    
    static {
        PLAYER_BY_BLOCK = new HashMap<Block, PlayerWithBlock>();
        PLAYER_BY_TEMP_BLOCK = new HashMap<TempBlock, PlayerWithBlock>();
    }
    
    public enum PhaseChangeType
    {
        FREEZE("Freeze"), 
        MELT("Melt"), 
        CUSTOM("Custom");
        
        private final String name;
        
        @Override
        public String toString() {
            return this.name;
        }
        
        @Generated
        private PhaseChangeType(final String name) {
            this.name = name;
        }
        
        @Generated
        public String getName() {
            return this.name;
        }
    }
    
    private static class PlayerWithBlock
    {
        private final Player player;
        private final TempBlock tempBlock;
        
        public PlayerWithBlock(final Player player, final TempBlock tempBlock) {
            this.player = player;
            this.tempBlock = tempBlock;
        }
        
        @Generated
        public Player getPlayer() {
            return this.player;
        }
        
        @Generated
        public TempBlock getTempBlock() {
            return this.tempBlock;
        }
    }
}
