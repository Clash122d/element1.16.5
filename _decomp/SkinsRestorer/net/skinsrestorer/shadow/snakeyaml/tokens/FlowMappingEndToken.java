// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.snakeyaml.tokens;

import net.skinsrestorer.shadow.snakeyaml.error.Mark;

public final class FlowMappingEndToken extends Token
{
    public FlowMappingEndToken(final Mark startMark, final Mark endMark) {
        super(startMark, endMark);
    }
    
    @Override
    public ID getTokenId() {
        return ID.FlowMappingEnd;
    }
}
