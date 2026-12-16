// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.packets;

import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.ProtocolVersion;

public class PacketPlayOutScoreboardDisplayObjective extends UniversalPacketPlayOut
{
    public int slot;
    public String objectiveName;
    
    public PacketPlayOutScoreboardDisplayObjective(final int slot, final String objectiveName) {
        this.slot = slot;
        this.objectiveName = objectiveName;
    }
    
    @Override
    protected Object build(final ProtocolVersion clientVersion) throws Exception {
        return TAB.getInstance().getPacketBuilder().build(this, clientVersion);
    }
    
    @Override
    public String toString() {
        return "PacketPlayOutScoreboardDisplayObjective{slot=" + this.slot + ",objectiveName=" + this.objectiveName + "}";
    }
}
