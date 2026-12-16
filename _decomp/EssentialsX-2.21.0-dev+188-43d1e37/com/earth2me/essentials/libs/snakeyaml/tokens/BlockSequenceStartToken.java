// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.snakeyaml.tokens;

import com.earth2me.essentials.libs.snakeyaml.error.Mark;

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
