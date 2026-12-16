// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

public interface RLiveObject extends RExpirable
{
    Object getLiveObjectId();
    
    void setLiveObjectId(final Object p0);
    
    RMap getLiveObjectLiveMap();
}
