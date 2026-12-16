// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.yaml.snakeyaml.tokens;

import com.loohp.imageframe.libs.org.yaml.snakeyaml.error.Mark;

public final class BlockEntryToken extends Token
{
    public BlockEntryToken(final Mark startMark, final Mark endMark) {
        super(startMark, endMark);
    }
    
    @Override
    public ID getTokenId() {
        return ID.BlockEntry;
    }
}
