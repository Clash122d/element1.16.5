// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Chat;

public enum ChatFilterBlockType
{
    All(0), 
    Others(1), 
    None(2);
    
    private int id;
    
    private ChatFilterBlockType(final int id) {
        this.id = id;
    }
    
    public int getId() {
        return this.id;
    }
}
