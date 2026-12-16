// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.search.aggregate;

import ru.elementcraft.commons.__libraries__.org.redisson.api.SortOrder;

public final class SortedField
{
    private final String name;
    private final SortOrder order;
    
    public SortedField(final String name) {
        this(name, SortOrder.ASC);
    }
    
    public SortedField(final String name, final SortOrder order) {
        this.name = name;
        this.order = order;
    }
    
    public String getName() {
        return this.name;
    }
    
    public SortOrder getOrder() {
        return this.order;
    }
}
