// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.packets;

import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.ProtocolVersion;

public class PacketPlayOutScoreboardObjective extends UniversalPacketPlayOut
{
    public String objectiveName;
    public String displayName;
    public EnumScoreboardHealthDisplay renderType;
    public int method;
    
    public PacketPlayOutScoreboardObjective(final int method, final String objectiveName, final String displayName, final EnumScoreboardHealthDisplay renderType) {
        this.objectiveName = objectiveName;
        this.displayName = displayName;
        this.renderType = renderType;
        this.method = method;
    }
    
    public PacketPlayOutScoreboardObjective(final String objectiveName) {
        this.objectiveName = objectiveName;
        this.displayName = "";
        this.method = 1;
    }
    
    @Override
    protected Object build(final ProtocolVersion clientVersion) throws Exception {
        return TAB.getInstance().getPacketBuilder().build(this, clientVersion);
    }
    
    @Override
    public String toString() {
        return "PacketPlayOutScoreboardObjective{objectiveName=" + this.objectiveName + ",displayName=" + this.displayName + ",renderType=" + this.renderType + ",method=" + this.method + "}";
    }
    
    public enum EnumScoreboardHealthDisplay
    {
        INTEGER, 
        HEARTS;
    }
}
