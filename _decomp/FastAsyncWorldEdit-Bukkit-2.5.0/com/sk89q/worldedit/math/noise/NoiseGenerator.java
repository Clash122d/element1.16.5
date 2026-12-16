// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.math.noise;

import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.math.Vector2;

public interface NoiseGenerator
{
    float noise(final Vector2 position);
    
    float noise(final Vector3 position);
}
