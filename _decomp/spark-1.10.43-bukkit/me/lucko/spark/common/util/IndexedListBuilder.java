// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.util;

import java.util.ArrayList;
import java.util.List;

public class IndexedListBuilder<T>
{
    private int i;
    private final List<T> nodes;
    
    public IndexedListBuilder() {
        this.i = 0;
        this.nodes = new ArrayList<T>();
    }
    
    public int add(final T node) {
        this.nodes.add(node);
        return this.i++;
    }
    
    public List<T> build() {
        return this.nodes;
    }
}
