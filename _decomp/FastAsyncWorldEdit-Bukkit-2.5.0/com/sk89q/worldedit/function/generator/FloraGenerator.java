// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.generator;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.extension.platform.Capability;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.function.pattern.RandomPattern;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.function.RegionFunction;

public class FloraGenerator implements RegionFunction
{
    private final EditSession editSession;
    private final boolean biomeAware = false;
    private final Pattern desertPattern;
    private final Pattern temperatePattern;
    private final Pattern mushroomPattern;
    private final Pattern netherPattern;
    private final Pattern warpedNyliumPattern;
    
    public FloraGenerator(final EditSession editSession) {
        this.desertPattern = getDesertPattern();
        this.temperatePattern = getTemperatePattern();
        this.mushroomPattern = mushroomPattern();
        this.netherPattern = netherPattern();
        this.warpedNyliumPattern = warpedNyliumPattern();
        this.editSession = editSession;
    }
    
    public boolean isBiomeAware() {
        return false;
    }
    
    public void setBiomeAware(final boolean biomeAware) {
        if (biomeAware) {
            throw new IllegalArgumentException("Cannot enable biome-aware mode; not yet implemented");
        }
    }
    
    public static Pattern getDesertPattern() {
        final RandomPattern pattern = new RandomPattern();
        pattern.add(BlockTypes.DEAD_BUSH.getDefaultState(), 30.0);
        pattern.add(BlockTypes.CACTUS.getDefaultState(), 20.0);
        pattern.add(BlockTypes.AIR.getDefaultState(), 300.0);
        return pattern;
    }
    
    public static Pattern getTemperatePattern() {
        final RandomPattern pattern = new RandomPattern();
        pattern.add(BlockTypes.GRASS.getDefaultState(), 300.0);
        pattern.add(BlockTypes.POPPY.getDefaultState(), 5.0);
        pattern.add(BlockTypes.DANDELION.getDefaultState(), 5.0);
        return pattern;
    }
    
    public static Pattern mushroomPattern() {
        final RandomPattern pattern = new RandomPattern();
        pattern.add(BlockTypes.RED_MUSHROOM.getDefaultState(), 10.0);
        pattern.add(BlockTypes.BROWN_MUSHROOM.getDefaultState(), 10.0);
        return pattern;
    }
    
    public static Pattern netherPattern() {
        final RandomPattern pattern = new RandomPattern();
        pattern.add(BlockTypes.CRIMSON_ROOTS.getDefaultState(), 10.0);
        pattern.add(BlockTypes.CRIMSON_FUNGUS.getDefaultState(), 20.0);
        pattern.add(BlockTypes.WARPED_FUNGUS.getDefaultState(), 5.0);
        return pattern;
    }
    
    public static Pattern warpedNyliumPattern() {
        final RandomPattern pattern = new RandomPattern();
        pattern.add(BlockTypes.WARPED_ROOTS.getDefaultState(), 15.0);
        pattern.add(BlockTypes.NETHER_SPROUTS.getDefaultState(), 20.0);
        pattern.add(BlockTypes.WARPED_FUNGUS.getDefaultState(), 7.0);
        pattern.add(BlockTypes.CRIMSON_ROOTS.getDefaultState(), 10.0);
        return pattern;
    }
    
    @Override
    public boolean apply(final BlockVector3 position) throws WorldEditException {
        final int dataVersion = WorldEdit.getInstance().getPlatformManager().queryCapability(Capability.GAME_HOOKS).getDataVersion();
        final BlockState block = this.editSession.getBlock(position);
        if (block.getBlockType() == BlockTypes.GRASS_BLOCK) {
            this.editSession.setBlock(position.add(0, 1, 0), this.temperatePattern.applyBlock(position));
            return true;
        }
        if (block.getBlockType() == BlockTypes.SAND || block.getBlockType() == BlockTypes.RED_SAND) {
            this.editSession.setBlock(position.add(0, 1, 0), this.desertPattern.applyBlock(position));
            return true;
        }
        if (block.getBlockType() == BlockTypes.MYCELIUM || block.getBlockType() == BlockTypes.NETHERRACK) {
            this.editSession.setBlock(position.add(0, 1, 0), this.mushroomPattern.applyBlock(position));
            return true;
        }
        if (dataVersion >= 2566) {
            if (block.getBlockType() == BlockTypes.SOUL_SOIL || block.getBlockType() == BlockTypes.CRIMSON_NYLIUM) {
                this.editSession.setBlock(position.add(0, 1, 0), this.netherPattern.applyBlock(position));
                return true;
            }
            if (block.getBlockType() == BlockTypes.WARPED_NYLIUM) {
                this.editSession.setBlock(position.add(0, 1, 0), this.warpedNyliumPattern.applyBlock(position));
            }
        }
        return false;
    }
}
