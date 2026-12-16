// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.antlr4.runtime.tree.pattern;

class TextChunk extends Chunk
{
    private final String text;
    
    public TextChunk(final String text) {
        if (text == null) {
            throw new IllegalArgumentException("text cannot be null");
        }
        this.text = text;
    }
    
    public final String getText() {
        return this.text;
    }
    
    @Override
    public String toString() {
        return "'" + this.text + "'";
    }
}
