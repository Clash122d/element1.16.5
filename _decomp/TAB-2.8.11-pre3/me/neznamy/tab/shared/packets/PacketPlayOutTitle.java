// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.packets;

import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.ProtocolVersion;

public class PacketPlayOutTitle extends UniversalPacketPlayOut
{
    public EnumTitleAction action;
    public String text;
    public int fadeIn;
    public int stay;
    public int fadeOut;
    
    private PacketPlayOutTitle(final EnumTitleAction action, final String text, final int fadeIn, final int stay, final int fadeOut) {
        this.action = action;
        this.text = text;
        this.fadeIn = fadeIn;
        this.stay = stay;
        this.fadeOut = fadeOut;
    }
    
    public static PacketPlayOutTitle TITLE(final String text) {
        return new PacketPlayOutTitle(EnumTitleAction.TITLE, text, 0, 0, 0);
    }
    
    public static PacketPlayOutTitle SUBTITLE(final String text) {
        return new PacketPlayOutTitle(EnumTitleAction.SUBTITLE, text, 0, 0, 0);
    }
    
    public static PacketPlayOutTitle ACTIONBAR(final String text) {
        if (ProtocolVersion.SERVER_VERSION.getMinorVersion() < 11) {
            throw new IllegalStateException("Not supported on <1.11");
        }
        return new PacketPlayOutTitle(EnumTitleAction.ACTIONBAR, text, 0, 0, 0);
    }
    
    public static PacketPlayOutTitle TIMES(final int fadeIn, final int stay, final int fadeOut) {
        return new PacketPlayOutTitle(EnumTitleAction.TIMES, null, fadeIn, stay, fadeOut);
    }
    
    public static PacketPlayOutTitle CLEAR() {
        return new PacketPlayOutTitle(EnumTitleAction.CLEAR, null, 0, 0, 0);
    }
    
    public static PacketPlayOutTitle RESET() {
        return new PacketPlayOutTitle(EnumTitleAction.RESET, null, 0, 0, 0);
    }
    
    @Override
    protected Object build(final ProtocolVersion clientVersion) throws Exception {
        return TAB.getInstance().getPacketBuilder().build(this, clientVersion);
    }
    
    public enum EnumTitleAction
    {
        TITLE, 
        SUBTITLE, 
        ACTIONBAR, 
        TIMES, 
        CLEAR, 
        RESET;
    }
}
