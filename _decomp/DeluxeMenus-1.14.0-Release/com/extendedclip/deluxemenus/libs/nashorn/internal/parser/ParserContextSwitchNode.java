// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.parser;

class ParserContextSwitchNode extends ParserContextBaseNode implements ParserContextBreakableNode
{
    @Override
    public boolean isBreakableWithoutLabel() {
        return true;
    }
}
