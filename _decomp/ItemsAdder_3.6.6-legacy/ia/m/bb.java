// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

public enum bb
{
    RIGHT("RIGHT"), 
    LEFT("LEFT");
    
    private final String text;
    
    private bb(final String text) {
        this.text = text;
    }
    
    @Override
    public String toString() {
        return this.text;
    }
}
