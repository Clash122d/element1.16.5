// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.org.yaml.snakeyaml.tokens;

import ru.cwcode.tkach.config.relocate.org.yaml.snakeyaml.error.Mark;

public class WhitespaceToken extends Token
{
    public WhitespaceToken(final Mark startMark, final Mark endMark) {
        super(startMark, endMark);
    }
    
    @Override
    public ID getTokenId() {
        return ID.Whitespace;
    }
}
