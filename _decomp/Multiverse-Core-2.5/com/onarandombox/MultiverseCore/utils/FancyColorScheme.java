// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.utils;

import org.bukkit.ChatColor;

public class FancyColorScheme
{
    private ChatColor headerColor;
    private ChatColor mainColor;
    private ChatColor altColor;
    private ChatColor defContentColor;
    
    public FancyColorScheme(final ChatColor header, final ChatColor main, final ChatColor alt, final ChatColor defaultColor) {
        this.headerColor = header;
        this.mainColor = main;
        this.altColor = alt;
        this.defContentColor = defaultColor;
    }
    
    public ChatColor getHeader() {
        return this.headerColor;
    }
    
    public ChatColor getMain() {
        return this.mainColor;
    }
    
    public ChatColor getAlt() {
        return this.altColor;
    }
    
    public ChatColor getDefault() {
        return this.defContentColor;
    }
    
    public ChatColor getMain(final boolean main) {
        return main ? this.getMain() : this.getAlt();
    }
}
