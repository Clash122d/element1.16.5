// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Chat;

public enum listMoveDirection
{
    Up(-1), 
    Down(1);
    
    private int dir;
    
    private listMoveDirection(final int dir) {
        this.dir = dir;
    }
    
    public int getDir() {
        return this.dir;
    }
    
    public void setDir(final int dir) {
        this.dir = dir;
    }
}
