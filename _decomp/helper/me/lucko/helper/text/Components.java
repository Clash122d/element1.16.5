// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text;

public interface Components
{
    default Component empty() {
        return Components0.EMPTY;
    }
    
    default Component newline() {
        return Components0.NEWLINE;
    }
    
    default Component space() {
        return Components0.SPACE;
    }
}
