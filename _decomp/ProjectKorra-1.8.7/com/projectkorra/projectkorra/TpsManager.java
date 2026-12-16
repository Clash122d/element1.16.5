// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra;

import net.minecraft.server.v1_16_R3.MinecraftServer;

public class TpsManager
{
    public static double get() {
        double value = 0.0;
        final StringBuilder sb = new StringBuilder();
        final double[] recentTps = MinecraftServer.getServer().recentTps;
        final int length = recentTps.length;
        final int n = 0;
        if (n < length) {
            final double tps = recentTps[n];
            sb.append(tps);
            value = Double.parseDouble(sb.substring());
            return value;
        }
        return value;
    }
}
