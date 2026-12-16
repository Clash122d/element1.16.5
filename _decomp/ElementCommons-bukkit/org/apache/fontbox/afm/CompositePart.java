// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.afm;

public class CompositePart
{
    private String name;
    private int xDisplacement;
    private int yDisplacement;
    
    public String getName() {
        return this.name;
    }
    
    public void setName(final String nameValue) {
        this.name = nameValue;
    }
    
    public int getXDisplacement() {
        return this.xDisplacement;
    }
    
    public void setXDisplacement(final int xDisp) {
        this.xDisplacement = xDisp;
    }
    
    public int getYDisplacement() {
        return this.yDisplacement;
    }
    
    public void setYDisplacement(final int yDisp) {
        this.yDisplacement = yDisp;
    }
}
