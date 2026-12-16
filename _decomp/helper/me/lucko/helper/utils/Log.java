// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.utils;

import java.util.logging.Level;
import me.lucko.helper.internal.LoaderUtils;
import javax.annotation.Nonnull;

public final class Log
{
    public static void info(@Nonnull final String s) {
        LoaderUtils.getPlugin().getLogger().info(s);
    }
    
    public static void warn(@Nonnull final String s) {
        LoaderUtils.getPlugin().getLogger().warning(s);
    }
    
    public static void severe(@Nonnull final String s) {
        LoaderUtils.getPlugin().getLogger().severe(s);
    }
    
    public static void warn(@Nonnull final String s, final Throwable t) {
        LoaderUtils.getPlugin().getLogger().log(Level.WARNING, s, t);
    }
    
    public static void severe(@Nonnull final String s, final Throwable t) {
        LoaderUtils.getPlugin().getLogger().log(Level.SEVERE, s, t);
    }
    
    private Log() {
        throw new UnsupportedOperationException("This class cannot be instantiated");
    }
}
