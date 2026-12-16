// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.bukkit.internal;

import org.bukkit.inventory.ItemStack;
import org.bukkit.block.BlockState;
import org.bukkit.block.Block;
import com.sk89q.worldguard.blacklist.target.ItemTarget;
import com.sk89q.worldguard.blacklist.target.BlockTarget;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import org.bukkit.Material;
import java.util.Iterator;
import java.util.Collection;
import com.sk89q.worldguard.blacklist.target.Target;
import com.google.common.base.Preconditions;
import com.google.common.collect.HashMultimap;
import com.sk89q.worldguard.blacklist.target.TargetMatcher;
import com.google.common.collect.Multimap;

public class TargetMatcherSet
{
    private final Multimap<String, TargetMatcher> entries;
    
    public TargetMatcherSet() {
        this.entries = (Multimap<String, TargetMatcher>)HashMultimap.create();
    }
    
    public boolean add(final TargetMatcher matcher) {
        Preconditions.checkNotNull((Object)matcher);
        return this.entries.put((Object)matcher.getMatchedTypeId(), (Object)matcher);
    }
    
    public boolean test(final Target target) {
        final Collection<TargetMatcher> matchers = this.entries.get((Object)target.getTypeId());
        for (final TargetMatcher matcher : matchers) {
            if (matcher.test(target)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean test(final Material material) {
        if (material.isBlock()) {
            return this.test(new BlockTarget(BukkitAdapter.asBlockType(material)));
        }
        return this.test(new ItemTarget(BukkitAdapter.asItemType(material)));
    }
    
    public boolean test(final Block block) {
        return this.test(new BlockTarget(BukkitAdapter.asBlockType(block.getType())));
    }
    
    public boolean test(final BlockState state) {
        return this.test(new BlockTarget(BukkitAdapter.asBlockType(state.getType())));
    }
    
    public boolean test(final ItemStack itemStack) {
        return this.test(new ItemTarget(BukkitAdapter.asItemType(itemStack.getType())));
    }
    
    @Override
    public String toString() {
        return this.entries.toString();
    }
}
