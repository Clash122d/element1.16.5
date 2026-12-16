// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.filter;

import com.fastasyncworldedit.core.extent.filter.block.FilterBlock;

public class CountFilter extends ForkedFilter<CountFilter>
{
    private int total;
    
    public CountFilter() {
        super(null);
    }
    
    private CountFilter(final CountFilter root) {
        super(root);
    }
    
    @Override
    public CountFilter init() {
        return new CountFilter(this);
    }
    
    @Override
    public void join(final CountFilter filter) {
        this.total += filter.getTotal();
    }
    
    @Override
    public final void applyBlock(final FilterBlock block) {
        ++this.total;
    }
    
    public int getTotal() {
        return this.total;
    }
}
