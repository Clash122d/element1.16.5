// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.parser;

class ParserContextBlockNode extends ParserContextBaseNode implements ParserContextBreakableNode
{
    private final long token;
    
    public ParserContextBlockNode(final long token) {
        this.token = token;
    }
    
    @Override
    public boolean isBreakableWithoutLabel() {
        return false;
    }
    
    public long getToken() {
        return this.token;
    }
}
