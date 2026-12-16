// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.api.tree;

import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.Source;

final class LineMapImpl implements LineMap
{
    private final Source source;
    
    LineMapImpl(final Source source) {
        this.source = source;
    }
    
    @Override
    public long getLineNumber(final long pos) {
        return this.source.getLine((int)pos);
    }
    
    @Override
    public long getColumnNumber(final long pos) {
        return this.source.getColumn((int)pos);
    }
}
