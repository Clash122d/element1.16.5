// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features.scoreboard;

import me.neznamy.tab.shared.packets.PacketPlayOutScoreboardObjective;
import me.neznamy.tab.shared.packets.PacketPlayOutScoreboardDisplayObjective;
import me.neznamy.tab.shared.cpu.UsageType;
import me.neznamy.tab.shared.cpu.TabFeature;
import me.neznamy.tab.api.TabPlayer;
import java.util.Iterator;
import me.neznamy.tab.shared.features.interfaces.Feature;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.features.interfaces.DisplayObjectivePacketListener;
import me.neznamy.tab.shared.features.interfaces.ObjectivePacketListener;
import me.neznamy.tab.shared.features.interfaces.CommandListener;
import me.neznamy.tab.shared.features.interfaces.WorldChangeListener;
import me.neznamy.tab.shared.features.interfaces.QuitEventListener;
import me.neznamy.tab.shared.features.interfaces.JoinEventListener;
import me.neznamy.tab.shared.features.interfaces.Loadable;

public class ScoreboardManager implements Loadable, JoinEventListener, QuitEventListener, WorldChangeListener, CommandListener, ObjectivePacketListener, DisplayObjectivePacketListener
{
    public static final String ObjectiveName = "TAB-Scoreboard";
    public static final int DisplaySlot = 1;
    public TAB tab;
    private String toggleCommand;
    private List<String> disabledWorlds;
    private String defaultScoreboard;
    private Map<String, String> perWorld;
    private Map<String, Scoreboard> scoreboards;
    public boolean useNumbers;
    public boolean remember_toggle_choice;
    public List<String> sb_off_players;
    public List<me.neznamy.tab.api.Scoreboard> APIscoreboards;
    public boolean permToToggle;
    public int staticNumber;
    private boolean hiddenByDefault;
    public String scoreboard_on;
    public String scoreboard_off;
    public me.neznamy.tab.api.Scoreboard announcement;
    
    public ScoreboardManager(final TAB tab) {
        this.scoreboards = new HashMap<String, Scoreboard>();
        this.sb_off_players = new ArrayList<String>();
        this.APIscoreboards = new ArrayList<me.neznamy.tab.api.Scoreboard>();
        this.tab = tab;
        this.toggleCommand = tab.getConfiguration().premiumconfig.getString("scoreboard.toggle-command", "/sb");
        this.useNumbers = tab.getConfiguration().premiumconfig.getBoolean("scoreboard.use-numbers", false);
        this.permToToggle = tab.getConfiguration().premiumconfig.getBoolean("scoreboard.permission-required-to-toggle", false);
        this.disabledWorlds = tab.getConfiguration().premiumconfig.getStringList("scoreboard.disable-in-worlds", Arrays.asList("disabledworld"));
        this.defaultScoreboard = tab.getConfiguration().premiumconfig.getString("scoreboard.default-scoreboard", "MyDefaultScoreboard");
        this.perWorld = tab.getConfiguration().premiumconfig.getConfigurationSection("scoreboard.per-world");
        this.remember_toggle_choice = tab.getConfiguration().premiumconfig.getBoolean("scoreboard.remember-toggle-choice", false);
        this.hiddenByDefault = tab.getConfiguration().premiumconfig.getBoolean("scoreboard.hidden-by-default", false);
        this.scoreboard_on = tab.getConfiguration().premiumconfig.getString("scoreboard-on", "&2Scorebord enabled");
        this.scoreboard_off = tab.getConfiguration().premiumconfig.getString("scoreboard-off", "&7Scoreboard disabled");
        if (this.remember_toggle_choice) {
            this.sb_off_players = tab.getConfiguration().getPlayerData("scoreboard-off");
        }
        this.staticNumber = tab.getConfiguration().premiumconfig.getInt("scoreboard.static-number", 0);
        for (final Object scoreboard : tab.getConfiguration().premiumconfig.getConfigurationSection("scoreboards").keySet()) {
            final String condition = tab.getConfiguration().premiumconfig.getString("scoreboards." + scoreboard + ".display-condition");
            final String childBoard = tab.getConfiguration().premiumconfig.getString("scoreboards." + scoreboard + ".if-condition-not-met");
            String title = tab.getConfiguration().premiumconfig.getString("scoreboards." + scoreboard + ".title");
            if (title == null) {
                title = "<Title not defined>";
                tab.getErrorManager().missingAttribute("Scoreboard", scoreboard, "title");
            }
            List<String> lines = tab.getConfiguration().premiumconfig.getStringList("scoreboards." + scoreboard + ".lines");
            if (lines == null) {
                lines = new ArrayList<String>();
                tab.getErrorManager().missingAttribute("Scoreboard", scoreboard, "lines");
            }
            final Scoreboard sb = new Scoreboard(this, scoreboard + "", title, lines, condition, childBoard);
            this.scoreboards.put(scoreboard + "", sb);
            tab.getFeatureManager().registerFeature("scoreboard-" + scoreboard, sb);
        }
        this.checkForMisconfiguration();
    }
    
    private void checkForMisconfiguration() {
        if (!this.defaultScoreboard.equalsIgnoreCase("NONE") && !this.scoreboards.containsKey(this.defaultScoreboard)) {
            this.tab.getErrorManager().startupWarn("Unknown scoreboard &e\"" + this.defaultScoreboard + "\"&c set as default scoreboard.");
            this.defaultScoreboard = "NONE";
        }
        for (final Map.Entry<String, String> entry : this.perWorld.entrySet()) {
            if (!this.scoreboards.containsKey(entry.getValue())) {
                this.tab.getErrorManager().startupWarn("Unknown scoreboard &e\"" + entry.getValue() + "\"&c set as per-world scoreboard in world &e\"" + entry.getKey() + "\"&c.");
            }
        }
        for (final Scoreboard scoreboard : this.scoreboards.values()) {
            if (scoreboard.getChildScoreboard() != null && !this.scoreboards.containsKey(scoreboard.getChildScoreboard())) {
                this.tab.getErrorManager().startupWarn("Unknown scoreboard &e\"" + scoreboard.getChildScoreboard() + "\"&c set as if-condition-not-met of scoreboard &e\"" + scoreboard.getName() + "\"&c.");
            }
        }
    }
    
    @Override
    public void load() {
        for (final TabPlayer p : this.tab.getPlayers()) {
            this.onJoin(p);
        }
        this.tab.getCPUManager().startRepeatingMeasuredTask(1000, "refreshing scoreboard conditions", TabFeature.SCOREBOARD, UsageType.REPEATING_TASK, new Runnable() {
            @Override
            public void run() {
                for (final TabPlayer p : ScoreboardManager.this.tab.getPlayers()) {
                    if (p.isLoaded() && !p.hasForcedScoreboard() && p.isScoreboardVisible() && ScoreboardManager.this.announcement == null) {
                        if (p.getOtherPluginScoreboard() != null) {
                            continue;
                        }
                        final me.neznamy.tab.api.Scoreboard board = p.getActiveScoreboard();
                        final String current = (board == null) ? "null" : board.getName();
                        final String highest = ScoreboardManager.this.detectHighestScoreboard(p);
                        if (current.equals(highest)) {
                            continue;
                        }
                        if (p.getActiveScoreboard() != null) {
                            p.getActiveScoreboard().unregister(p);
                        }
                        ScoreboardManager.this.sendHighestScoreboard(p);
                    }
                }
            }
        });
    }
    
    @Override
    public void unload() {
        for (final Scoreboard board : this.scoreboards.values()) {
            board.unregister();
        }
        for (final TabPlayer p : this.tab.getPlayers()) {
            p.setActiveScoreboard(null);
        }
        this.scoreboards.clear();
    }
    
    @Override
    public void onJoin(final TabPlayer p) {
        p.setScoreboardVisible(!this.sb_off_players.contains(p.getName()) && !this.hiddenByDefault, false);
    }
    
    public void sendHighestScoreboard(final TabPlayer p) {
        if (this.isDisabledWorld(this.disabledWorlds, p.getWorldName()) || !p.isScoreboardVisible()) {
            return;
        }
        final String scoreboard = this.detectHighestScoreboard(p);
        if (scoreboard != null) {
            final Scoreboard board = this.scoreboards.get(scoreboard);
            if (board != null) {
                p.setActiveScoreboard(board);
                board.register(p);
            }
        }
    }
    
    @Override
    public void onQuit(final TabPlayer p) {
        this.unregisterScoreboard(p, false);
    }
    
    public void unregisterScoreboard(final TabPlayer p, final boolean sendUnregisterPacket) {
        if (p.getActiveScoreboard() != null) {
            if (sendUnregisterPacket) {
                p.getActiveScoreboard().unregister(p);
            }
            else {
                p.getActiveScoreboard().getRegisteredUsers().remove(p);
            }
            p.setActiveScoreboard(null);
        }
    }
    
    @Override
    public void onWorldChange(final TabPlayer p, final String from, final String to) {
        this.unregisterScoreboard(p, true);
        this.sendHighestScoreboard(p);
    }
    
    public String detectHighestScoreboard(final TabPlayer p) {
        String scoreboard = this.perWorld.get(p.getWorldName());
        if (scoreboard == null) {
            if (this.defaultScoreboard.equalsIgnoreCase("NONE")) {
                return "null";
            }
            scoreboard = this.defaultScoreboard;
        }
        Scoreboard board = this.scoreboards.get(scoreboard);
        while (board != null && !board.isConditionMet(p)) {
            board = this.scoreboards.get(board.getChildScoreboard());
            if (board == null) {
                return "null";
            }
            scoreboard = board.getName();
        }
        return scoreboard;
    }
    
    @Override
    public boolean onCommand(final TabPlayer sender, final String message) {
        if (this.isDisabledWorld(this.disabledWorlds, sender.getWorldName())) {
            return false;
        }
        if (message.equals(this.toggleCommand) || message.startsWith(this.toggleCommand + " ")) {
            this.tab.command.execute(sender, message.replace(this.toggleCommand, "scoreboard").split(" "));
            return true;
        }
        return false;
    }
    
    public Map<String, Scoreboard> getScoreboards() {
        return this.scoreboards;
    }
    
    @Override
    public TabFeature getFeatureType() {
        return TabFeature.SCOREBOARD;
    }
    
    @Override
    public boolean onPacketSend(final TabPlayer receiver, final PacketPlayOutScoreboardDisplayObjective packet) {
        if (packet.slot == 1 && !packet.objectiveName.equals("TAB-Scoreboard")) {
            receiver.setOtherPluginScoreboard(packet.objectiveName);
            if (receiver.getActiveScoreboard() != null) {
                this.tab.getCPUManager().runMeasuredTask("send packets", TabFeature.SCOREBOARD, UsageType.ANTI_OVERRIDE, () -> receiver.getActiveScoreboard().unregister(receiver));
            }
        }
        return false;
    }
    
    @Override
    public void onPacketSend(final TabPlayer receiver, final PacketPlayOutScoreboardObjective packet) {
        if (packet.method == 1 && receiver.getOtherPluginScoreboard() != null && receiver.getOtherPluginScoreboard().equals(packet.objectiveName)) {
            receiver.setOtherPluginScoreboard(null);
            this.tab.getCPUManager().runMeasuredTask("send packets", TabFeature.SCOREBOARD, UsageType.ANTI_OVERRIDE, () -> this.sendHighestScoreboard(receiver));
        }
    }
}
