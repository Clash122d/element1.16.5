// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.listeners;

import java.util.Iterator;
import me.jet315.antiafkpro.manager.AFKPlayer;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import me.jet315.antiafkpro.properties.Properties;
import me.jet315.antiafkpro.JetsAntiAFKPro;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;

public class PlaceHolderListener extends PlaceholderExpansion
{
    private JetsAntiAFKPro instance;
    private Properties properties;
    
    public PlaceHolderListener(final JetsAntiAFKPro instance, final Properties properties) {
        this.instance = instance;
        this.properties = properties;
    }
    
    public String onRequest(final OfflinePlayer offlinePlayer, final String str) {
        if (this.instance == null) {
            return "null";
        }
        if (str.contains("isafk_total")) {
            int i = 0;
            final Iterator iterator = Bukkit.getOnlinePlayers().iterator();
            while (iterator.hasNext()) {
                final AFKPlayer afkPlayer = this.instance.getAntiAFKProAPI().getAFKPlayer((Player)iterator.next());
                if (afkPlayer != null && afkPlayer.getSecondsAFK() > this.properties.getSecondsUntilAfk()) {
                    ++i;
                }
            }
            return String.valueOf(i);
        }
        AFKPlayer afkPlayer2;
        if (str.contains("top_")) {
            final int intValue = Integer.valueOf(str.replaceAll("\\D+", ""));
            if (intValue > 100 || intValue < 1) {
                return "Invalid placeholder: " + str;
            }
            afkPlayer2 = this.instance.getAntiAFKProAPI().getTop100().get(intValue);
            if (afkPlayer2 == null) {
                return "Top player not found";
            }
            if (str.contains("player_name")) {
                return (afkPlayer2.getOfflinePlayer() == null) ? "null" : afkPlayer2.getOfflinePlayer().getName();
            }
        }
        else {
            if (offlinePlayer == null) {
                return "Player not found";
            }
            afkPlayer2 = this.instance.getAntiAFKProAPI().getAFKPlayer(offlinePlayer.getPlayer());
        }
        if (afkPlayer2 == null) {
            return "0";
        }
        if (str.contains("isafk")) {
            if (afkPlayer2.getSecondsAFK() >= this.properties.getSecondsUntilAfk() || afkPlayer2.isPlayerAFKByCommand()) {
                return this.properties.getAfkPlaceholder();
            }
            return this.properties.getNonAfkPlaceholder();
        }
        else {
            if (afkPlayer2 == null) {
                return "0";
            }
            if (str.contains("timeplayed_years")) {
                return String.valueOf(afkPlayer2.getPlaytimeMonthsAndYears(false)[0]);
            }
            if (str.contains("timeplayed_months")) {
                return String.valueOf(afkPlayer2.getPlaytimeMonthsAndYears(false)[1]);
            }
            if (str.contains("timeplayed_days")) {
                if (str.contains("session")) {
                    return String.valueOf(afkPlayer2.getSessionPlaytime(false)[0]);
                }
                return String.valueOf(afkPlayer2.getPlaytime(false)[0]);
            }
            else {
                if (str.contains("timeplayed_seconds_unformatted")) {
                    return String.valueOf(afkPlayer2.getSecondsPlayed());
                }
                if (str.contains("timeplayed_minutes_unformatted")) {
                    return String.valueOf(afkPlayer2.getSecondsPlayed() / 60);
                }
                if (str.contains("timeplayed_hours_unformatted")) {
                    return String.valueOf(afkPlayer2.getSecondsPlayed() / 3600);
                }
                if (str.contains("timeplayed_hours")) {
                    if (str.contains("session")) {
                        return String.valueOf(afkPlayer2.getSessionPlaytime(false)[1]);
                    }
                    return String.valueOf(afkPlayer2.getPlaytime(false)[1]);
                }
                else if (str.contains("timeplayed_minutes")) {
                    if (str.contains("session")) {
                        return String.valueOf(afkPlayer2.getSessionPlaytime(false)[2]);
                    }
                    return String.valueOf(afkPlayer2.getPlaytime(false)[2]);
                }
                else if (str.contains("timeplayed_seconds")) {
                    if (str.contains("session")) {
                        return String.valueOf(afkPlayer2.getSessionPlaytime(false)[3]);
                    }
                    return String.valueOf(afkPlayer2.getPlaytime(false)[3]);
                }
                else {
                    if (str.contains("afk_seconds")) {
                        return String.valueOf(afkPlayer2.getSecondsAFK());
                    }
                    if (str.contains("afk_minutes")) {
                        return String.valueOf(afkPlayer2.getSecondsAFK() / 60);
                    }
                    return "null";
                }
            }
        }
    }
    
    public String getIdentifier() {
        return "jetsantiafkpro";
    }
    
    public String getAuthor() {
        return "jet315";
    }
    
    public String getVersion() {
        return "1.0.0";
    }
}
