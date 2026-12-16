// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.player;

public class Skin
{
    private String value;
    private String signature;
    
    public Skin(final String value, final String signature) {
        this.value = value;
        this.signature = signature;
    }
    
    public String Vulcan_F(final Object[] array) {
        return this.value;
    }
    
    public void Vulcan_A(final Object[] array) {
        this.value = (String)array[0];
    }
    
    public String Vulcan_j(final Object[] array) {
        return this.signature;
    }
    
    public void Vulcan_K(final Object[] array) {
        this.signature = (String)array[0];
    }
}
