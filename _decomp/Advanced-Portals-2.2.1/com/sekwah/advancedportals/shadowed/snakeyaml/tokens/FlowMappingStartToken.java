// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.snakeyaml.tokens;

import com.sekwah.advancedportals.shadowed.snakeyaml.error.Mark;

public final class FlowMappingStartToken extends Token
{
    public FlowMappingStartToken(final Mark startMark, final Mark endMark) {
        super(startMark, endMark);
    }
    
    @Override
    public ID getTokenId() {
        return ID.FlowMappingStart;
    }
}
