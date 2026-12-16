// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features.scoreboard.lines;

import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.packets.UniversalPacketPlayOut;
import me.neznamy.tab.shared.cpu.TabFeature;
import me.neznamy.tab.shared.packets.PacketPlayOutScoreboardTeam;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.features.scoreboard.Scoreboard;

public class CustomLine extends ScoreboardLine
{
    private Scoreboard parent;
    private String prefix;
    private String name;
    private String suffix;
    private int score;
    
    public CustomLine(final Scoreboard parent, final int lineNumber, final String prefix, final String name, final String suffix, final int score) {
        super(lineNumber);
        this.parent = parent;
        this.prefix = prefix;
        this.name = name;
        this.suffix = suffix;
        this.score = score;
        this.refreshUsedPlaceholders();
    }
    
    @Override
    public void refresh(final TabPlayer refreshed, final boolean force) {
        final String oldName = refreshed.getProperty(this.teamName + "-name").get();
        final boolean prefix = refreshed.getProperty(this.teamName + "-prefix").update();
        final boolean name = refreshed.getProperty(this.teamName + "-name").update();
        final boolean suffix = refreshed.getProperty(this.teamName + "-suffix").update();
        if (prefix || name || suffix) {
            if (name) {
                this.removeLine(refreshed, oldName, this.teamName);
                this.addLine(refreshed, this.teamName, refreshed.getProperty(this.teamName + "-name").get(), refreshed.getProperty(this.teamName + "-prefix").get(), refreshed.getProperty(this.teamName + "-suffix").get(), this.score);
            }
            else {
                refreshed.sendCustomPacket(new PacketPlayOutScoreboardTeam(this.teamName, refreshed.getProperty(this.teamName + "-prefix").get(), refreshed.getProperty(this.teamName + "-suffix").get(), "always", "always", 69), TabFeature.SCOREBOARD);
            }
        }
    }
    
    @Override
    public void refreshUsedPlaceholders() {
        this.usedPlaceholders = TAB.getInstance().getPlaceholderManager().getUsedPlaceholderIdentifiersRecursive(this.prefix, this.name, this.suffix);
    }
    
    @Override
    public void register(final TabPlayer p) {
        p.setProperty(this.teamName + "-prefix", this.prefix);
        p.setProperty(this.teamName + "-name", this.name);
        p.setProperty(this.teamName + "-suffix", this.suffix);
        this.addLine(p, this.teamName, p.getProperty(this.teamName + "-name").get(), p.getProperty(this.teamName + "-prefix").get(), p.getProperty(this.teamName + "-suffix").get(), this.score);
    }
    
    @Override
    public void unregister(final TabPlayer p) {
        if (this.parent.players.contains(p)) {
            this.removeLine(p, p.getProperty(this.teamName + "-name").get(), this.teamName);
        }
    }
}
