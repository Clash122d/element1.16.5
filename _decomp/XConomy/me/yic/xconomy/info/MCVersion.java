// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xconomy.info;

import net.md_5.bungee.api.ChatColor;

public class MCVersion
{
    public static String MCVersion;
    public static boolean isspigot;
    public static boolean hexsupport;
    
    public static void chatcolorcheck() {
        try {
            Class.forName("net.md_5.bungee.api.ChatColor");
            try {
                ChatColor.of("#000000");
            }
            catch (final NoSuchMethodError e) {
                me.yic.xconomy.info.MCVersion.hexsupport = false;
            }
        }
        catch (final ClassNotFoundException e2) {
            me.yic.xconomy.info.MCVersion.isspigot = false;
        }
    }
    
    static {
        me.yic.xconomy.info.MCVersion.MCVersion = "0.0.0";
        me.yic.xconomy.info.MCVersion.isspigot = true;
        me.yic.xconomy.info.MCVersion.hexsupport = true;
    }
}
