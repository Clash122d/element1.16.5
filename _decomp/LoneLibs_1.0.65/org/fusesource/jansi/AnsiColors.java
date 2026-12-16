// 
// Decompiled by Procyon v0.6.0
// 

package org.fusesource.jansi;

public enum AnsiColors
{
    Colors16("16 colors"), 
    Colors256("256 colors"), 
    TrueColor("24-bit colors");
    
    private final String description;
    
    private AnsiColors(final String description) {
        this.description = description;
    }
    
    String getDescription() {
        return this.description;
    }
}
