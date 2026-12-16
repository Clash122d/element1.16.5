// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.math.transform;

import com.sk89q.worldedit.math.Vector3;

public interface Transform
{
    boolean isIdentity();
    
    Vector3 apply(final Vector3 input);
    
    Transform inverse();
    
    Transform combine(final Transform other);
}
