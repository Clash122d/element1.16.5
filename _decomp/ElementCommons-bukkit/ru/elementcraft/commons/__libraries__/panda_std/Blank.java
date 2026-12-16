// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.panda_std;

public final class Blank
{
    public static final Blank BLANK;
    
    public Void toVoid() {
        return voidness();
    }
    
    @Override
    public int hashCode() {
        return 0;
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof Blank;
    }
    
    public static Void voidness() {
        return null;
    }
    
    static {
        BLANK = new Blank();
    }
}
