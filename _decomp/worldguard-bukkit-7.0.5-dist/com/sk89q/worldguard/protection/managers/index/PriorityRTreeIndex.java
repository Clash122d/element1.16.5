// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.managers.index;

import java.util.function.Function;
import com.sk89q.worldguard.protection.regions.ProtectedRegionMBRConverter;
import java.util.Iterator;
import org.khelekore.prtree.MBR;
import java.util.Set;
import org.khelekore.prtree.SimpleMBR;
import java.util.HashSet;
import java.util.function.Predicate;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Collection;
import java.util.Collections;
import org.khelekore.prtree.PRTree;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import org.khelekore.prtree.MBRConverter;

public class PriorityRTreeIndex extends HashMapIndex
{
    private static final int BRANCH_FACTOR = 30;
    private static final MBRConverter<ProtectedRegion> CONVERTER;
    private PRTree<ProtectedRegion> tree;
    
    public PriorityRTreeIndex() {
        (this.tree = new PRTree<ProtectedRegion>(PriorityRTreeIndex.CONVERTER, 30)).load((Collection<? extends ProtectedRegion>)Collections.emptyList());
    }
    
    @Override
    protected void rebuildIndex() {
        final PRTree<ProtectedRegion> newTree = new PRTree<ProtectedRegion>(PriorityRTreeIndex.CONVERTER, 30);
        newTree.load(this.values());
        this.tree = newTree;
    }
    
    @Override
    public void applyContaining(final BlockVector3 position, final Predicate<ProtectedRegion> consumer) {
        final Set<ProtectedRegion> seen = new HashSet<ProtectedRegion>();
        final MBR pointMBR = new SimpleMBR(new double[] { position.getX(), position.getX(), position.getY(), position.getY(), position.getZ(), position.getZ() });
        for (final ProtectedRegion region : this.tree.find(pointMBR)) {
            if (region.contains(position) && !seen.contains(region)) {
                seen.add(region);
                if (!consumer.test(region)) {
                    break;
                }
                continue;
            }
        }
    }
    
    @Override
    public void applyIntersecting(final ProtectedRegion region, final Predicate<ProtectedRegion> consumer) {
        final BlockVector3 min = region.getMinimumPoint().floor();
        final BlockVector3 max = region.getMaximumPoint().ceil();
        final Set<ProtectedRegion> candidates = new HashSet<ProtectedRegion>();
        final MBR pointMBR = new SimpleMBR(new double[] { min.getX(), max.getX(), min.getY(), max.getY(), min.getZ(), max.getZ() });
        for (final ProtectedRegion found : this.tree.find(pointMBR)) {
            candidates.add(found);
        }
        for (final ProtectedRegion found : region.getIntersectingRegions(candidates)) {
            if (!consumer.test(found)) {
                break;
            }
        }
    }
    
    static {
        CONVERTER = new ProtectedRegionMBRConverter();
    }
    
    public static final class Factory implements Function<String, PriorityRTreeIndex>
    {
        @Override
        public PriorityRTreeIndex apply(final String name) {
            return new PriorityRTreeIndex();
        }
    }
}
