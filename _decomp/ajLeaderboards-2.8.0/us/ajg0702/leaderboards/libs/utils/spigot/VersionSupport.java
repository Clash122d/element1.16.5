// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.utils.spigot;

import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.ChatMessageType;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;

public class VersionSupport
{
    public static String getVersion() {
        return Bukkit.getVersion().split("\\(MC: ")[1].split("\\)")[0];
    }
    
    public static int getMinorVersion() {
        return Integer.parseInt(getVersion().split("\\.")[1]);
    }
    
    public static void sendActionBar(final Player ply, final String message) {
        if (getMinorVersion() >= 11) {
            ply.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacyText(message));
        }
        else if (getMinorVersion() >= 8) {
            ActionBar.send(ply, message);
        }
    }
}
