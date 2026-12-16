// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Container;

public enum BlockStateType
{
    disarmed((Class<?>)Boolean.TYPE), 
    triggered((Class<?>)Boolean.TYPE), 
    half((Class<?>)String.class), 
    powered((Class<?>)Boolean.TYPE), 
    conditional((Class<?>)Boolean.TYPE), 
    axis((Class<?>)String.class), 
    type((Class<?>)String.class), 
    down((Class<?>)Boolean.TYPE), 
    mode((Class<?>)String.class), 
    lit((Class<?>)Boolean.TYPE), 
    west((Class<?>)Boolean.TYPE), 
    layers((Class<?>)Integer.TYPE), 
    up((Class<?>)Boolean.TYPE), 
    drag((Class<?>)Boolean.TYPE), 
    persistent((Class<?>)Boolean.TYPE), 
    locked((Class<?>)Boolean.TYPE), 
    inverted((Class<?>)Boolean.TYPE), 
    eggs((Class<?>)Integer.TYPE), 
    shape((Class<?>)String.class), 
    level((Class<?>)Integer.TYPE), 
    hatch((Class<?>)Integer.TYPE), 
    moisture((Class<?>)Integer.TYPE), 
    unstable((Class<?>)Boolean.TYPE), 
    eye((Class<?>)Boolean.TYPE), 
    in_wall((Class<?>)Boolean.TYPE), 
    delay((Class<?>)Integer.TYPE), 
    has_record((Class<?>)Boolean.TYPE), 
    has_bottle_0((Class<?>)Boolean.TYPE), 
    attached((Class<?>)Boolean.TYPE), 
    has_bottle_1((Class<?>)Boolean.TYPE), 
    has_bottle_2((Class<?>)Boolean.TYPE), 
    note((Class<?>)Integer.TYPE), 
    hinge((Class<?>)String.class), 
    waterlogged((Class<?>)Boolean.TYPE), 
    distance((Class<?>)Integer.TYPE), 
    south((Class<?>)Boolean.TYPE), 
    part((Class<?>)String.class), 
    north((Class<?>)Boolean.TYPE), 
    facing((Class<?>)String.class), 
    instrument((Class<?>)String.class), 
    extended((Class<?>)Boolean.TYPE), 
    enabled((Class<?>)Boolean.TYPE), 
    east((Class<?>)Boolean.TYPE), 
    pickles((Class<?>)Integer.TYPE), 
    power((Class<?>)Integer.TYPE), 
    snowy((Class<?>)Boolean.TYPE), 
    occupied((Class<?>)Boolean.TYPE), 
    rotation((Class<?>)Integer.TYPE), 
    bites((Class<?>)Integer.TYPE), 
    face((Class<?>)String.class), 
    stage((Class<?>)Integer.TYPE), 
    Short((Class<?>)Boolean.TYPE), 
    age((Class<?>)Integer.TYPE), 
    open((Class<?>)Boolean.TYPE);
    
    private Class<?> c;
    
    private BlockStateType(final Class<?> c) {
        this.c = c;
    }
    
    public static BlockStateType getByName(final String name) {
        for (final BlockStateType one : values()) {
            if (one.toString().equalsIgnoreCase(name)) {
                return one;
            }
        }
        return null;
    }
    
    public Class<?> getClassType() {
        return this.c;
    }
}
