// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.utils;

import org.bukkit.Bukkit;

public final class NMSUtil
{
    private static final int VERSION_NUMBER;
    private static final int MINOR_VERSION_NUMBER;
    private static final boolean IS_PAPER;
    private static final boolean IS_FOLIA;
    
    private NMSUtil() {
    }
    
    public static int getVersionNumber() {
        return NMSUtil.VERSION_NUMBER;
    }
    
    public static int getMinorVersionNumber() {
        return NMSUtil.MINOR_VERSION_NUMBER;
    }
    
    public static boolean isPaper() {
        return NMSUtil.IS_PAPER;
    }
    
    public static boolean isFolia() {
        return NMSUtil.IS_FOLIA;
    }
    
    static {
        final String bukkitVersion = Bukkit.getBukkitVersion();
        final String[] parts = bukkitVersion.split("-")[0].split("\\.");
        VERSION_NUMBER = Integer.parseInt(parts[1]);
        MINOR_VERSION_NUMBER = ((parts.length >= 3) ? Integer.parseInt(parts[2]) : 0);
        IS_PAPER = ClassUtils.checkClass("com.destroystokyo.paper.PaperConfig");
        IS_FOLIA = ClassUtils.checkClass("io.papermc.paper.threadedregions.RegionizedServer");
    }
}
