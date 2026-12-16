// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.math.transform;

import com.sk89q.worldedit.math.Vector3;

public class Identity implements Transform
{
    @Override
    public boolean isIdentity() {
        return true;
    }
    
    @Override
    public Vector3 apply(final Vector3 vector) {
        return vector;
    }
    
    @Override
    public Transform inverse() {
        return this;
    }
    
    @Override
    public Transform combine(final Transform other) {
        if (other instanceof Identity) {
            return this;
        }
        return other;
    }
}
