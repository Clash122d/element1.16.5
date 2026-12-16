// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.transform;

import java.util.Set;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import java.util.Collection;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.extent.AbstractDelegateExtent;
import java.util.HashMap;
import com.fastasyncworldedit.core.math.random.TrueRandom;
import java.util.LinkedHashSet;
import com.fastasyncworldedit.core.util.collection.RandomCollection;
import com.fastasyncworldedit.core.extent.ResettableExtent;
import java.util.Map;
import com.fastasyncworldedit.core.math.random.SimpleRandom;

public class RandomTransform extends SelectTransform
{
    private final SimpleRandom random;
    private final Map<ResettableExtent, Double> weights;
    private transient RandomCollection<ResettableExtent> collection;
    private transient LinkedHashSet<ResettableExtent> extents;
    
    public RandomTransform() {
        this(new TrueRandom());
    }
    
    public RandomTransform(final SimpleRandom random) {
        this.weights = new HashMap<ResettableExtent, Double>();
        this.extents = new LinkedHashSet<ResettableExtent>();
        this.random = random;
    }
    
    @Override
    public AbstractDelegateExtent getExtent(final int x, final int y, final int z) {
        return this.collection.next(x, y, z);
    }
    
    @Override
    public AbstractDelegateExtent getExtent(final int x, final int z) {
        return this.collection.next(x, 0, z);
    }
    
    @Override
    public ResettableExtent setExtent(final Extent extent) {
        if (this.collection == null) {
            this.collection = RandomCollection.of(this.weights, this.random);
            this.extents = new LinkedHashSet<ResettableExtent>(this.weights.keySet());
        }
        super.setExtent(extent);
        for (final ResettableExtent current : this.extents) {
            current.setExtent(extent);
        }
        return this;
    }
    
    public void add(final ResettableExtent extent, final double chance) {
        Preconditions.checkNotNull((Object)extent);
        this.weights.put(extent, chance);
        this.collection = RandomCollection.of(this.weights, this.random);
        this.extents.add(extent);
    }
    
    public Set<ResettableExtent> getExtents() {
        return this.extents;
    }
    
    public RandomCollection<ResettableExtent> getCollection() {
        return this.collection;
    }
}
