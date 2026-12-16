// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.packets;

import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.ProtocolVersion;

public abstract class UniversalPacketPlayOut
{
    protected abstract Object build(final ProtocolVersion p0) throws Exception;
    
    public Object create(final ProtocolVersion clientVersion) {
        try {
            return this.build(clientVersion);
        }
        catch (final Exception e) {
            return TAB.getInstance().getErrorManager().printError((Object)null, "An error occurred when creating " + this.getClass().getSimpleName(), e);
        }
    }
}
