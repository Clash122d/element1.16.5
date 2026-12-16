// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.graph.entities;

import java.util.Objects;
import java.util.ArrayList;
import java.util.List;

public class Node extends GraphEntity
{
    private final List<String> labels;
    
    public Node() {
        this.labels = new ArrayList<String>();
    }
    
    public Node(final int labelsCapacity, final int propertiesCapacity) {
        super(propertiesCapacity);
        this.labels = new ArrayList<String>(labelsCapacity);
    }
    
    public void addLabel(final String label) {
        this.labels.add(label);
    }
    
    public void removeLabel(final String label) {
        this.labels.remove(label);
    }
    
    public String getLabel(final int index) {
        return this.labels.get(index);
    }
    
    public int getNumberOfLabels() {
        return this.labels.size();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Node)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final Node node = (Node)o;
        return Objects.equals(this.labels, node.labels);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), this.labels);
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Node{");
        sb.append("labels=").append(this.labels);
        sb.append(", id=").append(this.id);
        sb.append(", propertyMap=").append(this.propertyMap);
        sb.append('}');
        return sb.toString();
    }
}
