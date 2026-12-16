// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.properties;

import java.util.Iterator;
import org.bukkit.ChatColor;
import me.jet315.antiafkpro.JetsAntiAFKPro;
import java.util.ArrayList;

public class Messages extends DataFile
{
    private String noPermission;
    private String failedToLoadStats;
    private ArrayList<String> playtimeMessage;
    private String playtimeOther;
    private String playerGoAFK;
    private String playerGoAFKBroadcast;
    private String playerReturnFromAFK;
    private String playerReturnFromAFKBroadcast;
    private String unableToLoadData;
    private String top10Data;
    private ArrayList<String> playtime_info;
    private String targetPlayerIsAFK;
    private String targetPlayerMustBeOnline;
    private String afkDelayMessage;
    
    public Messages(final String s, final JetsAntiAFKPro jetsAntiAFKPro) {
        super(s, jetsAntiAFKPro);
        this.noPermission = "No permission";
        this.failedToLoadStats = "No stats";
        this.playtimeMessage = new ArrayList<String>();
        this.playtimeOther = "Playtime";
        this.playerGoAFK = "none";
        this.playerGoAFKBroadcast = "none";
        this.playerReturnFromAFK = "none";
        this.playerReturnFromAFKBroadcast = "none";
        this.unableToLoadData = "none";
        this.top10Data = "none";
        this.playtime_info = new ArrayList<String>();
        this.targetPlayerIsAFK = "none";
        this.targetPlayerMustBeOnline = "";
        this.afkDelayMessage = "";
    }
    
    @Override
    public void enable() {
        this.loadProperties();
    }
    
    public void disable() {
    }
    
    private void loadProperties() {
        this.noPermission = ChatColor.translateAlternateColorCodes('&', super.getConfig().getString("no_permission"));
        this.failedToLoadStats = ChatColor.translateAlternateColorCodes('&', super.getConfig().getString("failed_to_load_stats"));
        final Iterator iterator = super.getConfig().getStringList("playtime_message").iterator();
        while (iterator.hasNext()) {
            this.playtimeMessage.add(ChatColor.translateAlternateColorCodes('&', (String)iterator.next()));
        }
        if (this.playtimeMessage.size() == 0) {
            this.playtimeMessage.add(ChatColor.translateAlternateColorCodes('&', super.getConfig().getString("playtime_message")));
        }
        this.playtimeOther = ChatColor.translateAlternateColorCodes('&', super.getConfig().getString("playtime_other"));
        this.playerGoAFK = ChatColor.translateAlternateColorCodes('&', super.getConfig().getString("player_go_afk", "%PREFIX%&7 You have gone AFK!"));
        this.playerGoAFKBroadcast = ChatColor.translateAlternateColorCodes('&', super.getConfig().getString("player_go_afk_broadcast", "none"));
        this.playerReturnFromAFK = ChatColor.translateAlternateColorCodes('&', super.getConfig().getString("player_return_from_afk", "%PREFIX%&7 Back from AFK!"));
        this.playerReturnFromAFKBroadcast = ChatColor.translateAlternateColorCodes('&', super.getConfig().getString("player_return_from_afk_broadcast", "none"));
        this.unableToLoadData = ChatColor.translateAlternateColorCodes('&', super.getConfig().getString("unable_to_load_data", "&cThe top 10 playtimes cannot be loaded at this time. Please try again soon!"));
        this.top10Data = ChatColor.translateAlternateColorCodes('&', super.getConfig().getString("top_10_data", "&c#%NUMBER% &6%NAME% &ahas played for &6%DAYS% day(s), %HOURS% hour(s) and %MINUTES% minute(s)!"));
        this.targetPlayerIsAFK = ChatColor.translateAlternateColorCodes('&', super.getConfig().getString("target_player_is_afk", "%PREFIX%&7The player &a%TARGET_PLAYER%&7 is currently AFK, so may not see your message!"));
        this.targetPlayerMustBeOnline = ChatColor.translateAlternateColorCodes('&', super.getConfig().getString("target_player_must_be_online", "%PREFIX%&cThe target player must be online!"));
        this.afkDelayMessage = ChatColor.translateAlternateColorCodes('&', super.getConfig().getString("afk_delay_message", "%PREFIX%&cPlease wait before running this command!"));
        if (super.getConfig().contains("playtime_info")) {
            final Iterator iterator2 = super.getConfig().getStringList("playtime_info").iterator();
            while (iterator2.hasNext()) {
                this.playtime_info.add(ChatColor.translateAlternateColorCodes('&', (String)iterator2.next()));
            }
        }
        else {
            this.playtime_info.add(ChatColor.translateAlternateColorCodes('&', "&aJetsAntiAFKPro INFO for player &d %TARGET%"));
            this.playtime_info.add(ChatColor.translateAlternateColorCodes('&', "&bThis player has played for: &d%TIME_PLAYED_DAYS% day(s), %TIME_PLAYED_HOURS% hour(s), %TIME_PLAYED_MINUTES% minutes and %TIME_PLAYED_SECONDS% second(s)"));
            this.playtime_info.add(ChatColor.translateAlternateColorCodes('&', "&bThis player has an active session for: &d%TIME_PLAYED_DAYS_CURRENT% day(s), %TIME_PLAYED_HOURS_CURRENT% hour(s), %TIME_PLAYED_MINUTES_CURRENT% minutes and %TIME_PLAYED_SECONDS_CURRENT% second(s)"));
            this.playtime_info.add(ChatColor.translateAlternateColorCodes('&', "&bThis player has been AFK for: &d %TARGET_AFK_TIME% second(s)"));
        }
    }
    
    public String getNoPermission() {
        return this.noPermission;
    }
    
    public String getFailedToLoadStats() {
        return this.failedToLoadStats;
    }
    
    public ArrayList<String> getPlaytimeMessage() {
        return this.playtimeMessage;
    }
    
    public String getPlaytimeOther() {
        return this.playtimeOther;
    }
    
    public String getPlayerGoAFK() {
        return this.playerGoAFK;
    }
    
    public String getPlayerGoAFKBroadcast() {
        return this.playerGoAFKBroadcast;
    }
    
    public String getPlayerReturnFromAFK() {
        return this.playerReturnFromAFK;
    }
    
    public String getPlayerReturnFromAFKBroadcast() {
        return this.playerReturnFromAFKBroadcast;
    }
    
    public String getUnableToLoadData() {
        return this.unableToLoadData;
    }
    
    public String getTop10Data() {
        return this.top10Data;
    }
    
    public ArrayList<String> getPlaytime_info() {
        return this.playtime_info;
    }
    
    public String getTargetPlayerIsAFK() {
        return this.targetPlayerIsAFK;
    }
    
    public String getTargetPlayerMustBeOnline() {
        return this.targetPlayerMustBeOnline;
    }
    
    public String getAfkDelayMessage() {
        return this.afkDelayMessage;
    }
}
