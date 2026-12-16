// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features.scoreboard.lines;

import me.neznamy.tab.shared.packets.PacketPlayOutScoreboardTeam;
import me.neznamy.tab.shared.packets.EnumChatFormat;
import java.util.Collection;
import me.neznamy.tab.shared.PacketAPI;
import java.util.Arrays;
import me.neznamy.tab.shared.packets.UniversalPacketPlayOut;
import me.neznamy.tab.shared.packets.PacketPlayOutScoreboardScore;
import me.neznamy.tab.shared.cpu.TabFeature;
import me.neznamy.tab.api.TabPlayer;
import java.util.ArrayList;
import java.util.List;
import me.neznamy.tab.shared.features.interfaces.Refreshable;

public abstract class ScoreboardLine implements Refreshable
{
    protected List<String> usedPlaceholders;
    protected String teamName;
    protected String playerName;
    
    public ScoreboardLine(final int lineNumber) {
        this.usedPlaceholders = new ArrayList<String>();
        this.teamName = "TAB-SB-TM-" + lineNumber;
        this.playerName = getPlayerName(lineNumber);
    }
    
    public abstract void register(final TabPlayer p0);
    
    public abstract void unregister(final TabPlayer p0);
    
    @Override
    public List<String> getUsedPlaceholders() {
        return this.usedPlaceholders;
    }
    
    protected String[] split(final String string, final int firstElementMaxLength) {
        if (string.length() <= firstElementMaxLength) {
            return new String[] { string, "" };
        }
        int splitIndex = firstElementMaxLength;
        if (string.charAt(splitIndex - 1) == '§') {
            --splitIndex;
        }
        return new String[] { string.substring(0, splitIndex), string.substring(splitIndex, string.length()) };
    }
    
    protected String getPlayerName() {
        return this.playerName;
    }
    
    @Override
    public TabFeature getFeatureType() {
        return TabFeature.SCOREBOARD;
    }
    
    protected static String getPlayerName(final int lineNumber) {
        String id = lineNumber + "";
        if (id.length() == 1) {
            id = "0" + id;
        }
        final char c = '§';
        return c + String.valueOf(id.charAt(0)) + c + String.valueOf(id.charAt(1)) + c + "r";
    }
    
    protected void addLine(final TabPlayer p, final String team, final String fakeplayer, final String prefix, final String suffix, final int value) {
        p.sendCustomPacket(new PacketPlayOutScoreboardScore(PacketPlayOutScoreboardScore.Action.CHANGE, "TAB-Scoreboard", fakeplayer, value), TabFeature.SCOREBOARD);
        PacketAPI.registerScoreboardTeam(p, team, prefix, suffix, false, false, Arrays.asList(fakeplayer), null, TabFeature.SCOREBOARD);
    }
    
    protected void removeLine(final TabPlayer p, final String fakeplayer, final String teamName) {
        p.sendCustomPacket(new PacketPlayOutScoreboardScore(PacketPlayOutScoreboardScore.Action.REMOVE, "TAB-Scoreboard", fakeplayer, 0), TabFeature.SCOREBOARD);
        p.sendCustomPacket(new PacketPlayOutScoreboardTeam(teamName).setTeamOptions(69), TabFeature.SCOREBOARD);
    }
}
