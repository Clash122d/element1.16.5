// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.pattern;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Set;
import com.google.common.base.Preconditions;
import java.util.HashMap;
import com.fastasyncworldedit.core.math.random.TrueRandom;
import java.util.LinkedHashSet;
import com.fastasyncworldedit.core.util.collection.RandomCollection;
import java.util.Map;
import com.fastasyncworldedit.core.math.random.SimpleRandom;

public class RandomPattern extends AbstractPattern
{
    private final SimpleRandom random;
    private Map<Pattern, Double> weights;
    private RandomCollection<Pattern> collection;
    private LinkedHashSet<Pattern> patterns;
    
    public RandomPattern() {
        this(new TrueRandom());
    }
    
    public RandomPattern(final SimpleRandom random) {
        this.weights = new HashMap<Pattern, Double>();
        this.patterns = new LinkedHashSet<Pattern>();
        this.random = random;
    }
    
    public RandomPattern(final SimpleRandom random, final RandomPattern parent) {
        this.weights = new HashMap<Pattern, Double>();
        this.patterns = new LinkedHashSet<Pattern>();
        this.random = random;
        this.weights = parent.weights;
        this.collection = RandomCollection.of(this.weights, random);
        this.patterns = parent.patterns;
    }
    
    public void add(final Pattern pattern, double chance) {
        Preconditions.checkNotNull((Object)pattern);
        final Double existingWeight = this.weights.get(pattern);
        if (existingWeight != null) {
            chance += existingWeight;
        }
        this.weights.put(pattern, chance);
        this.collection = RandomCollection.of(this.weights, this.random);
        this.patterns.add(pattern);
    }
    
    public Set<Pattern> getPatterns() {
        return this.patterns;
    }
    
    public RandomCollection<Pattern> getCollection() {
        return this.collection;
    }
    
    @Override
    public BaseBlock applyBlock(final BlockVector3 position) {
        return this.collection.next(position.getBlockX(), position.getBlockY(), position.getBlockZ()).applyBlock(position);
    }
    
    @Override
    public boolean apply(final Extent extent, final BlockVector3 get, final BlockVector3 set) throws WorldEditException {
        return this.collection.next(get.getBlockX(), get.getBlockY(), get.getBlockZ()).apply(extent, get, set);
    }
}
