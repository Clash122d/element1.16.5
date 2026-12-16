// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util;

import java.io.IOException;
import java.io.File;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.world.block.BlockType;
import java.io.FileNotFoundException;

public class DelegateTextureUtil extends TextureUtil
{
    private final TextureUtil parent;
    
    public DelegateTextureUtil(final TextureUtil parent) throws FileNotFoundException {
        super(parent.getFolder());
        this.parent = parent;
    }
    
    @Override
    public BlockType getNearestBlock(final int color) {
        return this.parent.getNearestBlock(color);
    }
    
    @Override
    public BlockType getNextNearestBlock(final int color) {
        return this.parent.getNextNearestBlock(color);
    }
    
    @Override
    public BlockType[] getNearestLayer(final int color) {
        return this.parent.getNearestLayer(color);
    }
    
    @Override
    public BlockType getLighterBlock(final BlockType block) {
        return this.parent.getLighterBlock(block);
    }
    
    @Override
    public BlockType getDarkerBlock(final BlockType block) {
        return this.parent.getDarkerBlock(block);
    }
    
    @Override
    public BlockType getLighterBlock(final int color) {
        return this.parent.getLighterBlock(color);
    }
    
    @Override
    public BlockType getDarkerBlock(final int color) {
        return this.parent.getDarkerBlock(color);
    }
    
    @Override
    public int getColor(final BlockType block) {
        return this.parent.getColor(block);
    }
    
    @Override
    public int getColor(final BiomeType biome) {
        return this.parent.getColor(biome);
    }
    
    public boolean getIsBlockCloserThanBiome(final char[] blockAndBiomeIdOutput, final int color, final int biomePriority) {
        return this.parent.getIsBlockCloserThanBiome(blockAndBiomeIdOutput, color, biomePriority);
    }
    
    public int getBiomeMix(final int[] biomeIdsOutput, final int color) {
        return this.parent.getBiomeMix(biomeIdsOutput, color);
    }
    
    @Override
    public BiomeColor getBiome(final int biome) {
        return this.parent.getBiome(biome);
    }
    
    @Override
    public BiomeColor getNearestBiome(final int color) {
        return this.parent.getNearestBiome(color);
    }
    
    public File getFolder() {
        return this.parent.getFolder();
    }
    
    public void calculateLayerArrays() {
        this.parent.calculateLayerArrays();
    }
    
    @Override
    public void loadModTextures() throws IOException {
        this.parent.loadModTextures();
    }
    
    public BlockType getNearestBlock(final BlockType block, final boolean darker) {
        return this.parent.getNearestBlock(block, darker);
    }
    
    public BlockType getNearestBlock(final int color, final boolean darker) {
        return this.parent.getNearestBlock(color, darker);
    }
    
    public boolean hasAlpha(final int color) {
        return this.parent.hasAlpha(color);
    }
}
