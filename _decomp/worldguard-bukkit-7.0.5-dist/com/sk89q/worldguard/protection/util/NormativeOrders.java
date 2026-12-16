// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.util;

import javax.annotation.Nullable;
import java.util.Iterator;
import java.util.Map;
import java.util.Comparator;
import java.util.Collections;
import com.google.common.collect.Maps;
import com.google.common.collect.Lists;
import java.util.Arrays;
import java.util.Set;
import com.google.common.collect.Sets;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.List;

public final class NormativeOrders
{
    private static final PriorityComparator PRIORITY_COMPARATOR;
    
    private NormativeOrders() {
    }
    
    public static void sort(final List<ProtectedRegion> regions) {
        sortInto(Sets.newHashSet((Iterable)regions), regions);
    }
    
    public static List<ProtectedRegion> fromSet(final Set<ProtectedRegion> regions) {
        final List<ProtectedRegion> sorted = Arrays.asList(new ProtectedRegion[regions.size()]);
        sortInto(regions, sorted);
        return sorted;
    }
    
    private static void sortInto(final Set<ProtectedRegion> regions, final List<ProtectedRegion> sorted) {
        final List<RegionNode> root = Lists.newArrayList();
        final Map<ProtectedRegion, RegionNode> nodes = Maps.newHashMap();
        for (final ProtectedRegion region : regions) {
            addNode(nodes, root, region);
        }
        int index = regions.size() - 1;
        for (RegionNode node : root) {
            while (node != null) {
                if (regions.contains(node.region)) {
                    sorted.set(index, node.region);
                    --index;
                }
                node = node.next;
            }
        }
        Collections.sort(sorted, NormativeOrders.PRIORITY_COMPARATOR);
    }
    
    private static RegionNode addNode(final Map<ProtectedRegion, RegionNode> nodes, final List<RegionNode> root, final ProtectedRegion region) {
        RegionNode node = nodes.get(region);
        if (node == null) {
            node = new RegionNode(region);
            nodes.put(region, node);
            if (region.getParent() != null) {
                addNode(nodes, root, region.getParent()).insertAfter(node);
            }
            else {
                root.add(node);
            }
        }
        return node;
    }
    
    static {
        PRIORITY_COMPARATOR = new PriorityComparator();
    }
    
    private static class RegionNode
    {
        @Nullable
        private RegionNode next;
        private final ProtectedRegion region;
        
        private RegionNode(final ProtectedRegion region) {
            this.region = region;
        }
        
        private void insertAfter(final RegionNode node) {
            if (this.next == null) {
                this.next = node;
            }
            else {
                node.next = this.next;
                this.next = node;
            }
        }
    }
    
    private static class PriorityComparator implements Comparator<ProtectedRegion>
    {
        @Override
        public int compare(final ProtectedRegion o1, final ProtectedRegion o2) {
            if (o1.getPriority() > o2.getPriority()) {
                return -1;
            }
            if (o1.getPriority() < o2.getPriority()) {
                return 1;
            }
            return 0;
        }
    }
}
