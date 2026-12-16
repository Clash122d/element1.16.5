// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.packets;

import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.ProtocolVersion;

public class PacketPlayOutChat extends UniversalPacketPlayOut
{
    public IChatBaseComponent message;
    public ChatMessageType type;
    
    public PacketPlayOutChat(final String message) {
        this.message = IChatBaseComponent.optimizedComponent(message);
        this.type = ChatMessageType.CHAT;
    }
    
    public PacketPlayOutChat(final String message, final ChatMessageType type) {
        this.message = IChatBaseComponent.optimizedComponent(message);
        this.type = type;
    }
    
    public PacketPlayOutChat(final IChatBaseComponent message) {
        this.message = message;
        this.type = ChatMessageType.CHAT;
    }
    
    public PacketPlayOutChat(final IChatBaseComponent message, final ChatMessageType type) {
        this.message = message;
        this.type = type;
    }
    
    @Override
    protected Object build(final ProtocolVersion clientVersion) throws Exception {
        return TAB.getInstance().getPacketBuilder().build(this, clientVersion);
    }
    
    @Override
    public String toString() {
        return "PacketPlayOutChat{message=" + this.message.toString(ProtocolVersion.SERVER_VERSION) + ",type=" + this.type + "}";
    }
    
    public enum ChatMessageType
    {
        CHAT, 
        SYSTEM, 
        GAME_INFO;
    }
}
