// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared;

import me.neznamy.tab.shared.features.bossbar.BossBarLine;
import me.neznamy.tab.shared.packets.EnumChatFormat;
import java.util.Collection;
import java.util.Arrays;
import java.util.Iterator;
import me.neznamy.tab.shared.packets.PacketPlayOutScoreboardTeam;
import me.neznamy.tab.shared.cpu.TabFeature;
import me.neznamy.tab.shared.features.scoreboard.ScoreboardManager;
import me.neznamy.tab.shared.command.level1.PlayerCommand;
import me.neznamy.tab.api.EnumProperty;
import me.neznamy.tab.shared.packets.UniversalPacketPlayOut;
import me.neznamy.tab.shared.packets.PacketPlayOutChat;
import me.neznamy.tab.shared.packets.IChatBaseComponent;
import me.neznamy.tab.shared.features.GroupRefresher;
import java.util.HashSet;
import java.util.HashMap;
import me.neznamy.tab.api.Scoreboard;
import me.neznamy.tab.api.bossbar.BossBar;
import java.util.Set;
import io.netty.channel.Channel;
import me.neznamy.tab.api.ArmorStandManager;
import java.util.Map;
import java.util.UUID;
import me.neznamy.tab.api.TabPlayer;

public abstract class ITabPlayer implements TabPlayer
{
    protected String name;
    protected UUID uniqueId;
    protected String world;
    private String permissionGroup;
    private String teamName;
    private String teamNameNote;
    private Map<String, Property> properties;
    private ArmorStandManager armorStandManager;
    protected ProtocolVersion version;
    protected Channel channel;
    private boolean bossbarVisible;
    private boolean previewingNametag;
    private Set<BossBar> activeBossBars;
    private boolean collision;
    private Boolean forcedCollision;
    private boolean onJoinFinished;
    private boolean hiddenNametag;
    private Set<UUID> hiddenNametagFor;
    private boolean onBoat;
    private Scoreboard activeScoreboard;
    private boolean scoreboardVisible;
    private Scoreboard forcedScoreboard;
    private String otherPluginScoreboard;
    protected Map<String, String> attributes;
    
    public ITabPlayer() {
        this.permissionGroup = "<null>";
        this.properties = new HashMap<String, Property>();
        this.version = ProtocolVersion.SERVER_VERSION;
        this.activeBossBars = new HashSet<BossBar>();
        this.hiddenNametagFor = new HashSet<UUID>();
        this.attributes = new HashMap<String, String>();
    }
    
    public void init() {
        this.setGroup(((GroupRefresher)TAB.getInstance().getFeatureManager().getFeature("group")).detectPermissionGroup(this), false);
    }
    
    @Override
    public abstract boolean hasPermission(final String p0);
    
    @Override
    public abstract long getPing();
    
    @Override
    public abstract void sendPacket(final Object p0);
    
    @Override
    public void sendMessage(final String message, final boolean translateColors) {
        if (message == null || message.length() == 0) {
            return;
        }
        IChatBaseComponent component;
        if (translateColors) {
            component = IChatBaseComponent.fromColoredText(message);
        }
        else {
            component = new IChatBaseComponent(message);
        }
        this.sendCustomPacket(new PacketPlayOutChat(component));
    }
    
    @Override
    public void sendMessage(final IChatBaseComponent message) {
        this.sendCustomPacket(new PacketPlayOutChat(message));
    }
    
    @Override
    public abstract Object getSkin();
    
    private boolean getTeamVisibility(final TabPlayer viewer) {
        return (!TAB.getInstance().getFeatureManager().isFeatureEnabled("nametagx") || this.onBoat) && !this.hiddenNametag && !(boolean)TAB.getInstance().getConfiguration().getSecretOption("invisible-nametags", false) && !this.hiddenNametagFor.contains(viewer.getUniqueId()) && !TAB.getInstance().getFeatureManager().getNameTagFeature().getInvisiblePlayers().contains(this.getName());
    }
    
    public void setProperty(final String identifier, final String rawValue, final String source) {
        final Property p = this.getProperty(identifier);
        if (p == null) {
            this.properties.put(identifier, new Property(this, rawValue, source));
        }
        else {
            p.changeRawValue(rawValue);
            p.setSource(source);
        }
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public UUID getUniqueId() {
        return this.uniqueId;
    }
    
    @Override
    public UUID getTablistUUID() {
        return this.uniqueId;
    }
    
    @Override
    public void setValueTemporarily(final EnumProperty type, final String value) {
        TAB.getInstance().getPlaceholderManager().checkForRegistration(value);
        final Property pr = this.getProperty(type.toString());
        if (pr == null) {
            throw new IllegalStateException("Feature handling this property is not enabled");
        }
        pr.setTemporaryValue(value);
        if (TAB.getInstance().getFeatureManager().isFeatureEnabled("nametagx") && type.toString().contains("tag")) {
            this.setProperty("nametag", this.getProperty("tagprefix").getCurrentRawValue() + this.getProperty("customtagname").getCurrentRawValue() + this.getProperty("tagsuffix").getCurrentRawValue(), null);
        }
        this.forceRefresh();
    }
    
    @Override
    public void setValuePermanently(final EnumProperty type, final String value) {
        TAB.getInstance().getPlaceholderManager().checkForRegistration(value);
        TAB.getInstance().command.subcommands.get("player").savePlayer(null, this.getName(), type.toString(), value);
        if (TAB.getInstance().getFeatureManager().isFeatureEnabled("nametagx") && type.toString().contains("tag")) {
            this.setProperty("nametag", this.getProperty("tagprefix").getCurrentRawValue() + this.getProperty("customtagname").getCurrentRawValue() + this.getProperty("tagsuffix").getCurrentRawValue(), null);
        }
        final Property pr = this.getProperty(type.toString());
        if (pr == null) {
            return;
        }
        pr.changeRawValue(value);
        this.forceRefresh();
    }
    
    @Override
    public String getTemporaryValue(final EnumProperty type) {
        return this.getProperty(type.toString()).getTemporaryValue();
    }
    
    @Override
    public boolean hasTemporaryValue(final EnumProperty type) {
        return this.getTemporaryValue(type) != null;
    }
    
    @Override
    public void removeTemporaryValue(final EnumProperty type) {
        this.setValueTemporarily(type, null);
    }
    
    @Override
    public String getOriginalValue(final EnumProperty type) {
        return this.getProperty(type.toString()).getOriginalRawValue();
    }
    
    @Override
    public void hideNametag() {
        this.hiddenNametag = true;
        this.updateTeamData();
    }
    
    @Override
    public void showNametag() {
        this.hiddenNametag = false;
        this.updateTeamData();
    }
    
    @Override
    public boolean hasHiddenNametag() {
        return this.hiddenNametag;
    }
    
    @Override
    public void forceRefresh() {
        TAB.getInstance().getFeatureManager().refresh(this, true);
    }
    
    @Override
    public void showScoreboard(final Scoreboard scoreboard) {
        if (this.forcedScoreboard != null) {
            this.forcedScoreboard.unregister(this);
        }
        if (this.activeScoreboard != null) {
            this.activeScoreboard.unregister(this);
            this.activeScoreboard = null;
        }
        (this.forcedScoreboard = scoreboard).register(this);
    }
    
    @Override
    public void showScoreboard(final String name) {
        final ScoreboardManager sbm = (ScoreboardManager)TAB.getInstance().getFeatureManager().getFeature("scoreboard");
        if (sbm == null) {
            throw new IllegalStateException("Scoreboard feature is not enabled");
        }
        final Scoreboard scoreboard = sbm.getScoreboards().get(name);
        if (scoreboard == null) {
            throw new IllegalArgumentException("No scoreboard found with name: " + name);
        }
        this.showScoreboard(scoreboard);
    }
    
    @Override
    public void removeCustomScoreboard() {
        if (this.forcedScoreboard == null) {
            return;
        }
        final ScoreboardManager sbm = (ScoreboardManager)TAB.getInstance().getFeatureManager().getFeature("scoreboard");
        if (sbm == null) {
            throw new IllegalStateException("Scoreboard feature is not enabled");
        }
        final Scoreboard sb = sbm.getScoreboards().get(sbm.detectHighestScoreboard(this));
        if (sb == null) {
            return;
        }
        (this.activeScoreboard = sb).register(this);
        this.forcedScoreboard = null;
    }
    
    @Override
    public ProtocolVersion getVersion() {
        return this.version;
    }
    
    @Override
    public String getWorldName() {
        return this.world;
    }
    
    @Override
    public void setWorldName(final String name) {
        this.world = name;
    }
    
    @Override
    public void sendCustomPacket(final UniversalPacketPlayOut packet) {
        this.sendPacket(packet.create(this.getVersion()));
    }
    
    @Override
    public void sendCustomPacket(final UniversalPacketPlayOut packet, final TabFeature feature) {
        this.sendPacket(packet.create(this.getVersion()));
        TAB.getInstance().getCPUManager().packetSent(feature);
    }
    
    @Override
    public Property getProperty(final String name) {
        return this.properties.get(name);
    }
    
    @Override
    public String getGroup() {
        return this.permissionGroup;
    }
    
    @Override
    public void toggleNametagPreview() {
        if (this.armorStandManager == null) {
            throw new IllegalStateException("Unlimited nametag mode is not enabled");
        }
        if (this.previewingNametag) {
            this.armorStandManager.destroy(this);
            this.sendMessage(TAB.getInstance().getConfiguration().translation.getString("preview-off"), true);
        }
        else {
            this.armorStandManager.spawn(this);
            this.sendMessage(TAB.getInstance().getConfiguration().translation.getString("preview-on"), true);
        }
        this.previewingNametag = !this.previewingNametag;
    }
    
    @Override
    public boolean isPreviewingNametag() {
        return this.previewingNametag;
    }
    
    @Override
    public boolean isStaff() {
        return this.hasPermission("tab.staff");
    }
    
    @Override
    public Channel getChannel() {
        return this.channel;
    }
    
    @Override
    public void unregisterTeam() {
        if (this.teamName == null) {
            return;
        }
        for (final TabPlayer viewer : TAB.getInstance().getPlayers()) {
            viewer.sendCustomPacket(new PacketPlayOutScoreboardTeam(this.teamName).setTeamOptions(69), TabFeature.NAMETAGS);
        }
    }
    
    @Override
    public void unregisterTeam(final TabPlayer viewer) {
        viewer.sendCustomPacket(new PacketPlayOutScoreboardTeam(this.teamName).setTeamOptions(69), TabFeature.NAMETAGS);
    }
    
    @Override
    public void registerTeam() {
        final Property tagprefix = this.getProperty("tagprefix");
        final Property tagsuffix = this.getProperty("tagsuffix");
        for (final TabPlayer viewer : TAB.getInstance().getPlayers()) {
            final String currentPrefix = tagprefix.getFormat(viewer);
            final String currentSuffix = tagsuffix.getFormat(viewer);
            PacketAPI.registerScoreboardTeam(viewer, this.teamName, currentPrefix, currentSuffix, this.getTeamVisibility(viewer), this.collision, Arrays.asList(this.getName()), null, TabFeature.NAMETAGS);
        }
    }
    
    @Override
    public void registerTeam(final TabPlayer viewer) {
        final Property tagprefix = this.getProperty("tagprefix");
        final Property tagsuffix = this.getProperty("tagsuffix");
        final String replacedPrefix = tagprefix.getFormat(viewer);
        final String replacedSuffix = tagsuffix.getFormat(viewer);
        PacketAPI.registerScoreboardTeam(viewer, this.teamName, replacedPrefix, replacedSuffix, this.getTeamVisibility(viewer), this.collision, Arrays.asList(this.getName()), null, TabFeature.NAMETAGS);
    }
    
    @Override
    public void updateTeam() {
        if (this.teamName == null) {
            return;
        }
        final String newName = TAB.getInstance().getFeatureManager().getNameTagFeature().sorting.getTeamName(this);
        if (this.teamName.equals(newName)) {
            this.updateTeamData();
        }
        else {
            this.unregisterTeam();
            this.teamName = newName;
            this.registerTeam();
        }
    }
    
    @Override
    public void updateTeamData() {
        final Property tagprefix = this.getProperty("tagprefix");
        final Property tagsuffix = this.getProperty("tagsuffix");
        for (final TabPlayer viewer : TAB.getInstance().getPlayers()) {
            final String currentPrefix = tagprefix.getFormat(viewer);
            final String currentSuffix = tagsuffix.getFormat(viewer);
            final boolean visible = this.getTeamVisibility(viewer);
            viewer.sendCustomPacket(new PacketPlayOutScoreboardTeam(this.teamName, currentPrefix, currentSuffix, visible ? "always" : "never", this.collision ? "always" : "never", 69), TabFeature.NAMETAGS);
        }
    }
    
    private void updateTeamData(final TabPlayer viewer) {
        final Property tagprefix = this.getProperty("tagprefix");
        final Property tagsuffix = this.getProperty("tagsuffix");
        final boolean visible = this.getTeamVisibility(viewer);
        final String currentPrefix = tagprefix.getFormat(viewer);
        final String currentSuffix = tagsuffix.getFormat(viewer);
        viewer.sendCustomPacket(new PacketPlayOutScoreboardTeam(this.teamName, currentPrefix, currentSuffix, visible ? "always" : "never", this.collision ? "always" : "never", 69), TabFeature.NAMETAGS);
    }
    
    @Override
    public boolean isLoaded() {
        return this.onJoinFinished;
    }
    
    @Override
    public void markAsLoaded() {
        this.onJoinFinished = true;
    }
    
    @Override
    public boolean hasBossbarVisible() {
        return this.bossbarVisible;
    }
    
    @Override
    public void setBossbarVisible(final boolean visible) {
        this.bossbarVisible = visible;
    }
    
    @Override
    public Set<BossBar> getActiveBossBars() {
        return this.activeBossBars;
    }
    
    @Override
    public void setProperty(final String identifier, final String rawValue) {
        this.setProperty(identifier, rawValue, null);
    }
    
    @Override
    public void loadPropertyFromConfig(final String property) {
        this.loadPropertyFromConfig(property, "");
    }
    
    @Override
    public void loadPropertyFromConfig(final String property, final String ifNotSet) {
        final String playerGroupFromConfig = this.permissionGroup.replace(".", "@#@");
        final String worldGroup = TAB.getInstance().getConfiguration().getWorldGroupOf(this.getWorldName());
        String value;
        if ((value = TAB.getInstance().getConfiguration().config.getString("per-" + TAB.getInstance().getPlatform().getSeparatorType() + "-settings." + worldGroup + ".Users." + this.getName() + "." + property)) != null) {
            this.setProperty(property, value, "Player: " + this.getName() + ", " + TAB.getInstance().getPlatform().getSeparatorType() + ": " + worldGroup);
            return;
        }
        if ((value = TAB.getInstance().getConfiguration().config.getString("per-" + TAB.getInstance().getPlatform().getSeparatorType() + "-settings." + worldGroup + ".Users." + this.getUniqueId().toString() + "." + property)) != null) {
            this.setProperty(property, value, "PlayerUUID: " + this.getName() + ", " + TAB.getInstance().getPlatform().getSeparatorType() + ": " + worldGroup);
            return;
        }
        if ((value = TAB.getInstance().getConfiguration().config.getString("Users." + this.getName() + "." + property)) != null) {
            this.setProperty(property, value, "Player: " + this.getName());
            return;
        }
        if ((value = TAB.getInstance().getConfiguration().config.getString("Users." + this.getUniqueId().toString() + "." + property)) != null) {
            this.setProperty(property, value, "PlayerUUID: " + this.getName());
            return;
        }
        if ((value = TAB.getInstance().getConfiguration().config.getString("per-" + TAB.getInstance().getPlatform().getSeparatorType() + "-settings." + worldGroup + ".Groups." + playerGroupFromConfig + "." + property)) != null) {
            this.setProperty(property, value, "Group: " + this.permissionGroup + ", " + TAB.getInstance().getPlatform().getSeparatorType() + ": " + worldGroup);
            return;
        }
        if ((value = TAB.getInstance().getConfiguration().config.getString("per-" + TAB.getInstance().getPlatform().getSeparatorType() + "-settings." + worldGroup + ".Groups._OTHER_." + property)) != null) {
            this.setProperty(property, value, "Group: _OTHER_," + TAB.getInstance().getPlatform().getSeparatorType() + ": " + worldGroup);
            return;
        }
        if ((value = TAB.getInstance().getConfiguration().config.getString("Groups." + playerGroupFromConfig + "." + property)) != null) {
            this.setProperty(property, value, "Group: " + this.permissionGroup);
            return;
        }
        if ((value = TAB.getInstance().getConfiguration().config.getString("Groups._OTHER_." + property)) != null) {
            this.setProperty(property, value, "Group: _OTHER_");
            return;
        }
        this.setProperty(property, ifNotSet, "None");
    }
    
    @Override
    public ArmorStandManager getArmorStandManager() {
        return this.armorStandManager;
    }
    
    @Override
    public void setArmorStandManager(final ArmorStandManager armorStandManager) {
        this.armorStandManager = armorStandManager;
    }
    
    @Override
    public void setTeamName(final String name) {
        this.teamName = name;
    }
    
    @Override
    public String getTeamName() {
        return this.teamName;
    }
    
    @Override
    public void setTeamNameNote(final String note) {
        this.teamNameNote = note;
    }
    
    @Override
    public String getTeamNameNote() {
        return this.teamNameNote;
    }
    
    @Override
    public void setCollisionRule(final Boolean collision) {
        this.forcedCollision = collision;
    }
    
    @Override
    public Boolean getCollisionRule() {
        return this.forcedCollision;
    }
    
    @Override
    public void setOnBoat(final boolean onBoat) {
        this.onBoat = onBoat;
    }
    
    @Override
    public boolean isOnBoat() {
        return this.onBoat;
    }
    
    @Override
    public void setScoreboardVisible(final boolean visible, final boolean sendToggleMessage) {
        if (this.scoreboardVisible == visible) {
            return;
        }
        this.scoreboardVisible = visible;
        final ScoreboardManager scoreboardManager = (ScoreboardManager)TAB.getInstance().getFeatureManager().getFeature("scoreboard");
        if (scoreboardManager == null) {
            throw new IllegalStateException("Scoreboard feature is not enabled");
        }
        if (visible) {
            scoreboardManager.sendHighestScoreboard(this);
            if (sendToggleMessage) {
                this.sendMessage(scoreboardManager.scoreboard_on, true);
            }
            if (scoreboardManager.remember_toggle_choice) {
                scoreboardManager.sb_off_players.remove(this.getName());
                TAB.getInstance().getConfiguration().playerdata.set("scoreboard-off", scoreboardManager.sb_off_players);
            }
        }
        else {
            scoreboardManager.unregisterScoreboard(this, true);
            if (sendToggleMessage) {
                this.sendMessage(scoreboardManager.scoreboard_off, true);
            }
            if (scoreboardManager.remember_toggle_choice) {
                scoreboardManager.sb_off_players.add(this.getName());
                TAB.getInstance().getConfiguration().playerdata.set("scoreboard-off", scoreboardManager.sb_off_players);
            }
        }
    }
    
    @Override
    public void toggleScoreboard(final boolean sendToggleMessage) {
        this.setScoreboardVisible(!this.scoreboardVisible, sendToggleMessage);
    }
    
    @Override
    public boolean isScoreboardVisible() {
        return this.scoreboardVisible;
    }
    
    @Override
    public void setActiveScoreboard(final Scoreboard board) {
        this.activeScoreboard = board;
    }
    
    @Override
    public Scoreboard getActiveScoreboard() {
        return this.activeScoreboard;
    }
    
    @Override
    public void setGroup(final String permissionGroup, final boolean refreshIfChanged) {
        if (this.permissionGroup.equals(permissionGroup)) {
            return;
        }
        if (permissionGroup != null) {
            this.permissionGroup = permissionGroup;
        }
        else {
            this.permissionGroup = "<null>";
            TAB.getInstance().getErrorManager().oneTimeConsoleError(TAB.getInstance().getPermissionPlugin().getName() + " v" + TAB.getInstance().getPermissionPlugin().getVersion() + " returned null permission group for " + this.getName());
        }
        if (refreshIfChanged) {
            this.forceRefresh();
        }
    }
    
    @Override
    public boolean hasForcedScoreboard() {
        return this.forcedScoreboard != null;
    }
    
    @Override
    public boolean isVanished() {
        return false;
    }
    
    @Override
    public void showBossBar(final BossBar bossbar) {
        final BossBarLine line = (BossBarLine)bossbar;
        line.create(this);
        this.activeBossBars.add(line);
    }
    
    @Override
    public void removeBossBar(final BossBar bossbar) {
        final BossBarLine line = (BossBarLine)bossbar;
        line.remove(this);
        this.activeBossBars.remove(line);
    }
    
    @Override
    public void hideNametag(final UUID viewer) {
        if (this.hiddenNametagFor.add(viewer)) {
            this.updateTeamData(TAB.getInstance().getPlayer(viewer));
        }
    }
    
    @Override
    public void showNametag(final UUID viewer) {
        if (this.hiddenNametagFor.remove(viewer)) {
            this.updateTeamData(TAB.getInstance().getPlayer(viewer));
        }
    }
    
    @Override
    public void updateCollision() {
        if (this.forcedCollision != null) {
            if (this.collision != this.forcedCollision) {
                this.collision = this.forcedCollision;
                this.updateTeamData();
            }
        }
        else {
            final boolean collision = (!this.isDisguised() && TAB.getInstance().getConfiguration().revertedCollision.contains(this.world)) ? (!TAB.getInstance().getConfiguration().collisionRule) : TAB.getInstance().getConfiguration().collisionRule;
            if (this.collision != collision) {
                this.collision = collision;
                this.updateTeamData();
            }
        }
    }
    
    @Override
    public void setAttribute(final String attribute, final String value) {
        this.attributes.put(attribute, value);
    }
    
    @Override
    public void setOtherPluginScoreboard(final String objectiveName) {
        this.otherPluginScoreboard = objectiveName;
    }
    
    @Override
    public String getOtherPluginScoreboard() {
        return this.otherPluginScoreboard;
    }
}
