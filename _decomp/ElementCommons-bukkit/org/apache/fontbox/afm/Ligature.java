// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.afm;

public class Ligature
{
    private String successor;
    private String ligature;
    
    public String getLigature() {
        return this.ligature;
    }
    
    public void setLigature(final String lig) {
        this.ligature = lig;
    }
    
    public String getSuccessor() {
        return this.successor;
    }
    
    public void setSuccessor(final String successorValue) {
        this.successor = successorValue;
    }
}
