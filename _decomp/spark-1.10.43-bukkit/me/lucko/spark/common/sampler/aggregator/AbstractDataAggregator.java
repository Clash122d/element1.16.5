// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.sampler.aggregator;

import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.function.IntPredicate;
import java.util.function.Function;
import java.util.concurrent.ConcurrentHashMap;
import me.lucko.spark.common.sampler.ThreadGrouper;
import me.lucko.spark.common.sampler.node.ThreadNode;
import java.util.Map;

public abstract class AbstractDataAggregator implements DataAggregator
{
    protected final Map<String, ThreadNode> threadData;
    protected final ThreadGrouper threadGrouper;
    
    protected AbstractDataAggregator(final ThreadGrouper threadGrouper) {
        this.threadData = new ConcurrentHashMap<String, ThreadNode>();
        this.threadGrouper = threadGrouper;
    }
    
    protected ThreadNode getNode(final String group) {
        final ThreadNode node = this.threadData.get(group);
        if (node != null) {
            return node;
        }
        return this.threadData.computeIfAbsent(group, ThreadNode::new);
    }
    
    @Override
    public void pruneData(final IntPredicate timeWindowPredicate) {
        this.threadData.values().removeIf(node -> node.removeTimeWindowsRecursively(timeWindowPredicate));
    }
    
    @Override
    public List<ThreadNode> exportData() {
        final List<ThreadNode> data = new ArrayList<ThreadNode>(this.threadData.values());
        for (final ThreadNode node : data) {
            node.setThreadLabel(this.threadGrouper.getLabel(node.getThreadGroup()));
        }
        return data;
    }
}
