// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features.scoreboard;

import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.packets.UniversalPacketPlayOut;
import me.neznamy.tab.shared.cpu.TabFeature;
import java.util.Iterator;
import me.neznamy.tab.shared.PacketAPI;
import me.neznamy.tab.shared.packets.PacketPlayOutScoreboardObjective;
import me.neznamy.tab.shared.features.scoreboard.lines.NumberedStaticLine;
import me.neznamy.tab.shared.features.scoreboard.lines.All0StaticLine;
import me.neznamy.tab.shared.features.scoreboard.lines.All0StableDynamicLine;
import me.neznamy.tab.shared.features.scoreboard.lines.NumberedStableDynamicLine;
import me.neznamy.tab.shared.features.scoreboard.lines.CustomLine;
import me.neznamy.tab.shared.features.interfaces.Feature;
import java.util.HashSet;
import java.util.ArrayList;
import me.neznamy.tab.api.TabPlayer;
import java.util.Set;
import me.neznamy.tab.shared.features.scoreboard.lines.ScoreboardLine;
import java.util.List;
import me.neznamy.tab.shared.placeholders.conditions.Condition;
import me.neznamy.tab.shared.features.interfaces.Refreshable;

public class Scoreboard implements me.neznamy.tab.api.Scoreboard, Refreshable
{
    public ScoreboardManager manager;
    private String name;
    private String title;
    private Condition displayCondition;
    private String childBoard;
    public List<ScoreboardLine> lines;
    public Set<TabPlayer> players;
    private List<String> usedPlaceholders;
    
    public Scoreboard(final ScoreboardManager manager, final String name, final String title, final List<String> lines, final String displayCondition, final String childBoard) {
        this(manager, name, title, lines);
        this.displayCondition = Condition.getCondition(displayCondition);
        this.childBoard = childBoard;
        this.refreshUsedPlaceholders();
    }
    
    public Scoreboard(final ScoreboardManager manager, final String name, final String title, final List<String> lines) {
        this.lines = new ArrayList<ScoreboardLine>();
        this.players = new HashSet<TabPlayer>();
        this.manager = manager;
        this.name = name;
        this.title = title;
        for (int i = 0; i < lines.size(); ++i) {
            final ScoreboardLine score = this.registerLine(i + 1, lines.get(i));
            this.lines.add(score);
            manager.tab.getFeatureManager().registerFeature("scoreboard-score-" + name + "-" + i, score);
        }
    }
    
    private ScoreboardLine registerLine(final int lineNumber, final String text) {
        if (text.startsWith("Custom|")) {
            final String[] elements = text.split("\\|");
            return new CustomLine(this, lineNumber, elements[1], elements[2], elements[3], Integer.parseInt(elements[4]));
        }
        if (text.contains("%")) {
            if (this.manager.useNumbers) {
                return new NumberedStableDynamicLine(this, lineNumber, text);
            }
            return new All0StableDynamicLine(this, lineNumber, text);
        }
        else {
            if (!this.manager.useNumbers) {
                return new All0StaticLine(this, lineNumber, text);
            }
            if (text.length() > 26) {
                return new NumberedStaticLine(this, lineNumber, text);
            }
            return new NumberedStableDynamicLine(this, lineNumber, text);
        }
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    public boolean isConditionMet(final TabPlayer p) {
        return this.displayCondition == null || this.displayCondition.isMet(p);
    }
    
    public String getChildScoreboard() {
        return this.childBoard;
    }
    
    @Override
    public Set<TabPlayer> getRegisteredUsers() {
        return this.players;
    }
    
    @Override
    public void register(final TabPlayer p) {
        if (this.players.contains(p)) {
            return;
        }
        p.setProperty("scoreboard-title", this.title);
        PacketAPI.registerScoreboardObjective(p, "TAB-Scoreboard", p.getProperty("scoreboard-title").get(), 1, PacketPlayOutScoreboardObjective.EnumScoreboardHealthDisplay.INTEGER, this.getFeatureType());
        for (final ScoreboardLine s : this.lines) {
            s.register(p);
        }
        this.players.add(p);
        p.setActiveScoreboard(this);
    }
    
    public void unregister() {
        for (final TabPlayer all : this.players.toArray(new TabPlayer[0])) {
            this.unregister(all);
        }
        this.players.clear();
        this.lines.clear();
    }
    
    @Override
    public void unregister(final TabPlayer p) {
        if (!this.players.contains(p)) {
            return;
        }
        p.sendCustomPacket(new PacketPlayOutScoreboardObjective("TAB-Scoreboard"), TabFeature.SCOREBOARD);
        for (final ScoreboardLine s : this.lines) {
            s.unregister(p);
        }
        this.players.remove(p);
        p.setActiveScoreboard(null);
    }
    
    @Override
    public void refresh(final TabPlayer refreshed, final boolean force) {
        if (refreshed.getProperty("scoreboard-title") == null) {
            return;
        }
        refreshed.sendCustomPacket(new PacketPlayOutScoreboardObjective(2, "TAB-Scoreboard", refreshed.getProperty("scoreboard-title").updateAndGet(), PacketPlayOutScoreboardObjective.EnumScoreboardHealthDisplay.INTEGER), TabFeature.SCOREBOARD);
    }
    
    @Override
    public List<String> getUsedPlaceholders() {
        return this.usedPlaceholders;
    }
    
    @Override
    public void refreshUsedPlaceholders() {
        this.usedPlaceholders = TAB.getInstance().getPlaceholderManager().getUsedPlaceholderIdentifiersRecursive(this.title);
    }
    
    @Override
    public TabFeature getFeatureType() {
        return TabFeature.SCOREBOARD;
    }
}
