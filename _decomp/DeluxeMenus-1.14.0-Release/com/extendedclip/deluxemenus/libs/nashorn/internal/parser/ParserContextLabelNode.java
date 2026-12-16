// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.parser;

class ParserContextLabelNode extends ParserContextBaseNode
{
    private final String name;
    
    public ParserContextLabelNode(final String name) {
        this.name = name;
    }
    
    public String getLabelName() {
        return this.name;
    }
}
