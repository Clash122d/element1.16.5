// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.snakeyaml.tokens;

import com.viaversion.viaversion.libs.snakeyaml.error.Mark;

public final class BlockSequenceStartToken extends Token
{
    public BlockSequenceStartToken(final Mark startMark, final Mark endMark) {
        super(startMark, endMark);
    }
    
    @Override
    public ID getTokenId() {
        return ID.BlockSequenceStart;
    }
}
