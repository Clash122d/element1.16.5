// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale.paper.papi;

import net.kyori.adventure.audience.Audience;
import org.bukkit.Bukkit;

public class PapiWrapper
{
    public static boolean isPapiLoaded() {
        return Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null;
    }
    
    public static String process(final String text, final Audience receiver) {
        return isPapiLoaded() ? PapiProcessor.process(text, receiver) : text;
    }
}
