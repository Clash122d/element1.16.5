// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util;

import com.sk89q.worldedit.world.block.BlockType;
import java.util.concurrent.ThreadLocalRandom;
import java.io.FileNotFoundException;
import com.sk89q.worldedit.bukkit.fastutil.ints.Int2ObjectOpenHashMap;

public class RandomTextureUtil extends CachedTextureUtil
{
    private int index;
    private final int[] biomeMixBuffer;
    private final Int2ObjectOpenHashMap<Integer> offsets;
    private final Int2ObjectOpenHashMap<int[]> biomeMixes;
    
    public RandomTextureUtil(final TextureUtil parent) throws FileNotFoundException {
        super(parent);
        this.biomeMixBuffer = new int[3];
        this.offsets = new Int2ObjectOpenHashMap<Integer>();
        this.biomeMixes = new Int2ObjectOpenHashMap<int[]>();
    }
    
    protected int addRandomColor(final int c1, final int c2) {
        final int red1 = c1 >> 16 & 0xFF;
        final int green1 = c1 >> 8 & 0xFF;
        final int blue1 = c1 >> 0 & 0xFF;
        final byte red2 = (byte)(c2 >> 16);
        final byte green2 = (byte)(c2 >> 8);
        final byte blue2 = (byte)(c2 >> 0);
        final int red3 = MathMan.clamp(red1 + this.random(red2), 0, 255);
        final int green3 = MathMan.clamp(green1 + this.random(green2), 0, 255);
        final int blue3 = MathMan.clamp(blue1 + this.random(blue2), 0, 255);
        return (red3 << 16) + (green3 << 8) + (blue3 << 0) - 16777216;
    }
    
    private int random(final int i) {
        if (i < 0) {
            final int i2 = -i;
            return -ThreadLocalRandom.current().nextInt(i2);
        }
        if (i == 0) {
            return 0;
        }
        return ThreadLocalRandom.current().nextInt(i);
    }
    
    @Override
    public boolean getIsBlockCloserThanBiome(final char[] blockAndBiomeIdOutput, final int color, final int biomePriority) {
        final BlockType block = this.getNearestBlock(color);
        int[] mix = this.biomeMixes.getOrDefault(color, null);
        if (mix == null) {
            final int average = this.getBiomeMix(this.biomeMixBuffer, color);
            mix = new int[4];
            System.arraycopy(this.biomeMixBuffer, 0, mix, 0, 3);
            mix[3] = average;
            this.biomeMixes.put(color, mix);
        }
        if (++this.index > 2) {
            this.index = 0;
        }
        final int biomeId = mix[this.index];
        final int biomeAvColor = mix[3];
        final int blockColor = this.getColor(block);
        blockAndBiomeIdOutput[0] = block.getDefaultState().getOrdinalChar();
        blockAndBiomeIdOutput[1] = (char)biomeId;
        return TextureUtil.colorDistance(biomeAvColor, color) - biomePriority > TextureUtil.colorDistance(blockColor, color);
    }
    
    @Override
    public BiomeColor getNearestBiome(final int color) {
        int[] mix = this.biomeMixes.getOrDefault(color, null);
        if (mix == null) {
            final int average = this.getBiomeMix(this.biomeMixBuffer, color);
            mix = new int[4];
            System.arraycopy(this.biomeMixBuffer, 0, mix, 0, 3);
            mix[3] = average;
            this.biomeMixes.put(color, mix);
        }
        if (++this.index > 2) {
            this.index = 0;
        }
        final int biomeId = mix[this.index];
        return this.getBiome(biomeId);
    }
    
    @Override
    public BlockType getNearestBlock(final int color) {
        int offsetColor = this.offsets.getOrDefault((Object)color, 0);
        if (offsetColor != 0) {
            offsetColor = this.addRandomColor(color, offsetColor);
        }
        else {
            offsetColor = color;
        }
        final BlockType res = super.getNearestBlock(offsetColor);
        if (res == null) {
            return null;
        }
        final int newColor = this.getColor(res);
        final byte dr = (byte)((color >> 16 & 0xFF) - (newColor >> 16 & 0xFF));
        final byte dg = (byte)((color >> 8 & 0xFF) - (newColor >> 8 & 0xFF));
        final byte db = (byte)((color >> 0 & 0xFF) - (newColor >> 0 & 0xFF));
        this.offsets.put(color, (dr << 16) + (dg << 8) + (db << 0));
        return res;
    }
}
