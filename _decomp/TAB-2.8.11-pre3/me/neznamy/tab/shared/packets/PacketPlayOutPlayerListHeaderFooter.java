// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.packets;

import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.ProtocolVersion;

public class PacketPlayOutPlayerListHeaderFooter extends UniversalPacketPlayOut
{
    public IChatBaseComponent header;
    public IChatBaseComponent footer;
    
    public PacketPlayOutPlayerListHeaderFooter(final String header, final String footer) {
        this.header = IChatBaseComponent.optimizedComponent(header);
        this.footer = IChatBaseComponent.optimizedComponent(footer);
    }
    
    public PacketPlayOutPlayerListHeaderFooter(final IChatBaseComponent header, final IChatBaseComponent footer) {
        this.header = header;
        this.footer = footer;
    }
    
    @Override
    protected Object build(final ProtocolVersion clientVersion) throws Exception {
        return TAB.getInstance().getPacketBuilder().build(this, clientVersion);
    }
    
    @Override
    public String toString() {
        return "PacketPlayOutPlayerListHeaderFooter{header=" + this.header.toString(ProtocolVersion.SERVER_VERSION) + ",footer=" + this.footer.toString(ProtocolVersion.SERVER_VERSION) + "}";
    }
}
