// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.packets;

import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.ProtocolVersion;

public class PacketPlayOutScoreboardScore extends UniversalPacketPlayOut
{
    public Action action;
    public String objectiveName;
    public String player;
    public int score;
    
    public PacketPlayOutScoreboardScore(final Action action, final String objectiveName, final String player, final int score) {
        this.action = action;
        this.objectiveName = objectiveName;
        this.player = player;
        this.score = score;
    }
    
    @Override
    protected Object build(final ProtocolVersion clientVersion) throws Exception {
        return TAB.getInstance().getPacketBuilder().build(this, clientVersion);
    }
    
    @Override
    public String toString() {
        return "PacketPlayOutScoreboardScore{action=" + this.action + ",objectiveName=" + this.objectiveName + ",player=" + this.player + ",score=" + this.score + "}";
    }
    
    public enum Action
    {
        CHANGE, 
        REMOVE;
    }
}
