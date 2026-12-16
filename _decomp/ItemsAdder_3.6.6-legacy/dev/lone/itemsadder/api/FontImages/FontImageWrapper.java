// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api.FontImages;

import ia.m.aW;
import org.bukkit.permissions.Permissible;
import org.bukkit.entity.Player;
import ia.m.hF;
import ia.m.G;
import org.bukkit.ChatColor;
import ia.m.aS;

public class FontImageWrapper
{
    private final aS internal;
    private ChatColor color;
    
    public FontImageWrapper(final String key) {
        this.internal = G.k().aT.ki.get(key);
        this.color = ChatColor.WHITE;
    }
    
    public static String replaceFontImages(final String s) {
        return hF.replaceFontImages(s);
    }
    
    public static String replaceFontImages(final Player player, final String s) {
        return hF.a((Permissible)player, s);
    }
    
    public static String applyPixelsOffsetToString(final String s, final int n) {
        return aW.c(s, n);
    }
    
    public aS getInternal() {
        return this.internal;
    }
    
    public String getNamespacedID() {
        return this.internal.getNamespacedID();
    }
    
    public boolean exists() {
        return this.internal != null;
    }
    
    public String getString() {
        return this.color + this.internal.dg() + ChatColor.RESET;
    }
    
    public int getWidth() {
        return this.internal.getWidth();
    }
    
    public int getHeight() {
        return this.internal.getHeight();
    }
    
    public String applyPixelsOffset(final int n) {
        return aW.c(this.internal.dg(), n);
    }
    
    public ChatColor getColor() {
        return this.color;
    }
    
    public void setColor(final ChatColor color) {
        this.color = color;
    }
}
