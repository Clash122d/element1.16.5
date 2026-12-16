// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.api;

import me.neznamy.tab.api.bossbar.BossBar;
import java.util.Set;
import io.netty.channel.Channel;
import me.neznamy.tab.shared.packets.IChatBaseComponent;
import me.neznamy.tab.shared.Property;
import me.neznamy.tab.shared.cpu.TabFeature;
import me.neznamy.tab.shared.packets.UniversalPacketPlayOut;
import me.neznamy.tab.shared.ProtocolVersion;
import java.util.UUID;

public interface TabPlayer
{
    void setValueTemporarily(final EnumProperty p0, final String p1);
    
    void setValuePermanently(final EnumProperty p0, final String p1);
    
    String getTemporaryValue(final EnumProperty p0);
    
    boolean hasTemporaryValue(final EnumProperty p0);
    
    void removeTemporaryValue(final EnumProperty p0);
    
    String getOriginalValue(final EnumProperty p0);
    
    void hideNametag();
    
    void hideNametag(final UUID p0);
    
    void showNametag();
    
    void showNametag(final UUID p0);
    
    boolean hasHiddenNametag();
    
    void forceRefresh();
    
    void showScoreboard(final Scoreboard p0);
    
    void showScoreboard(final String p0);
    
    void removeCustomScoreboard();
    
    String getName();
    
    UUID getUniqueId();
    
    UUID getTablistUUID();
    
    ProtocolVersion getVersion();
    
    Object getPlayer();
    
    String getWorldName();
    
    void setWorldName(final String p0);
    
    boolean hasPermission(final String p0);
    
    void sendCustomPacket(final UniversalPacketPlayOut p0);
    
    void sendCustomPacket(final UniversalPacketPlayOut p0, final TabFeature p1);
    
    void sendPacket(final Object p0);
    
    void sendPacket(final Object p0, final TabFeature p1);
    
    Property getProperty(final String p0);
    
    void sendMessage(final String p0, final boolean p1);
    
    void sendMessage(final IChatBaseComponent p0);
    
    String getGroup();
    
    void toggleNametagPreview();
    
    boolean isPreviewingNametag();
    
    boolean isStaff();
    
    Channel getChannel();
    
    long getPing();
    
    Object getSkin();
    
    ArmorStandManager getArmorStandManager();
    
    void setArmorStandManager(final ArmorStandManager p0);
    
    void unregisterTeam();
    
    void unregisterTeam(final TabPlayer p0);
    
    void registerTeam();
    
    void registerTeam(final TabPlayer p0);
    
    void updateTeam();
    
    void updateTeamData();
    
    boolean isLoaded();
    
    void markAsLoaded();
    
    boolean hasBossbarVisible();
    
    void setBossbarVisible(final boolean p0);
    
    Set<BossBar> getActiveBossBars();
    
    void setProperty(final String p0, final String p1);
    
    void loadPropertyFromConfig(final String p0);
    
    void loadPropertyFromConfig(final String p0, final String p1);
    
    void setTeamName(final String p0);
    
    String getTeamName();
    
    void setTeamNameNote(final String p0);
    
    String getTeamNameNote();
    
    void setCollisionRule(final Boolean p0);
    
    Boolean getCollisionRule();
    
    boolean isDisguised();
    
    void setOnBoat(final boolean p0);
    
    boolean isOnBoat();
    
    void setScoreboardVisible(final boolean p0, final boolean p1);
    
    void toggleScoreboard(final boolean p0);
    
    boolean isScoreboardVisible();
    
    void setActiveScoreboard(final Scoreboard p0);
    
    Scoreboard getActiveScoreboard();
    
    void setGroup(final String p0, final boolean p1);
    
    boolean hasInvisibilityPotion();
    
    boolean hasForcedScoreboard();
    
    boolean isVanished();
    
    void showBossBar(final BossBar p0);
    
    void removeBossBar(final BossBar p0);
    
    void setAttribute(final String p0, final String p1);
    
    void updateCollision();
    
    void setOtherPluginScoreboard(final String p0);
    
    String getOtherPluginScoreboard();
}
