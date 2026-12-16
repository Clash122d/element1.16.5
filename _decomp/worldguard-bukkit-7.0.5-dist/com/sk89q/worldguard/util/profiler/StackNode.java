// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.util.profiler;

import java.util.Iterator;
import java.util.List;
import java.util.Collections;
import com.google.common.collect.Lists;
import java.util.Collection;
import com.google.common.collect.Maps;
import java.util.Map;

public class StackNode implements Comparable<StackNode>
{
    private final String name;
    private final Map<String, StackNode> children;
    private long totalTime;
    
    public StackNode(final String name) {
        this.children = Maps.newHashMap();
        this.name = name;
    }
    
    public String getName() {
        return this.name;
    }
    
    public Collection<StackNode> getChildren() {
        final List<StackNode> list = Lists.newArrayList((Iterable)this.children.values());
        Collections.sort(list);
        return list;
    }
    
    public StackNode getChild(final String name) {
        StackNode child = this.children.get(name);
        if (child == null) {
            child = new StackNode(name);
            this.children.put(name, child);
        }
        return child;
    }
    
    public StackNode getChild(final String className, final String methodName) {
        final StackTraceNode node = new StackTraceNode(className, methodName);
        StackNode child = this.children.get(node.getName());
        if (child == null) {
            child = node;
            this.children.put(node.getName(), node);
        }
        return child;
    }
    
    public long getTotalTime() {
        return this.totalTime;
    }
    
    public void log(final long time) {
        this.totalTime += time;
    }
    
    private void log(final StackTraceElement[] elements, final int skip, final long time) {
        this.log(time);
        if (elements.length - skip == 0) {
            return;
        }
        final StackTraceElement bottom = elements[elements.length - (skip + 1)];
        this.getChild(bottom.getClassName(), bottom.getMethodName()).log(elements, skip + 1, time);
    }
    
    public void log(final StackTraceElement[] elements, final long time) {
        this.log(elements, 0, time);
    }
    
    @Override
    public int compareTo(final StackNode o) {
        return this.getName().compareTo(o.getName());
    }
    
    void writeString(final StringBuilder builder, final int indent) {
        final StringBuilder b = new StringBuilder();
        for (int i = 0; i < indent; ++i) {
            b.append(" ");
        }
        final String padding = b.toString();
        for (final StackNode child : this.getChildren()) {
            builder.append(padding).append(child.getName());
            builder.append(" ");
            builder.append(child.getTotalTime()).append("ms");
            builder.append("\n");
            child.writeString(builder, indent + 1);
        }
    }
    
    @Override
    public String toString() {
        final StringBuilder builder = new StringBuilder();
        this.writeString(builder, 0);
        return builder.toString();
    }
}
