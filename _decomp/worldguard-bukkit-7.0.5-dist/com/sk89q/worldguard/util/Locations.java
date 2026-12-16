// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.util;

import com.sk89q.worldedit.util.Location;

public final class Locations
{
    private Locations() {
    }
    
    public static boolean isDifferentBlock(final Location a, final Location b) {
        return a.getBlockX() != b.getBlockX() || a.getBlockY() != b.getBlockY() || a.getBlockZ() != b.getBlockZ();
    }
}
