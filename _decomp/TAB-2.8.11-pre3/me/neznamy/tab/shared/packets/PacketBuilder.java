// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.packets;

import me.neznamy.tab.shared.ProtocolVersion;

public interface PacketBuilder
{
    Object build(final PacketPlayOutBoss p0, final ProtocolVersion p1) throws Exception;
    
    Object build(final PacketPlayOutChat p0, final ProtocolVersion p1) throws Exception;
    
    Object build(final PacketPlayOutPlayerInfo p0, final ProtocolVersion p1) throws Exception;
    
    Object build(final PacketPlayOutPlayerListHeaderFooter p0, final ProtocolVersion p1) throws Exception;
    
    Object build(final PacketPlayOutScoreboardDisplayObjective p0, final ProtocolVersion p1) throws Exception;
    
    Object build(final PacketPlayOutScoreboardObjective p0, final ProtocolVersion p1) throws Exception;
    
    Object build(final PacketPlayOutScoreboardScore p0, final ProtocolVersion p1) throws Exception;
    
    Object build(final PacketPlayOutScoreboardTeam p0, final ProtocolVersion p1) throws Exception;
    
    Object build(final PacketPlayOutTitle p0, final ProtocolVersion p1) throws Exception;
    
    default String cutTo(final String string, final int length) {
        if (string == null) {
            return "";
        }
        final String legacyText = IChatBaseComponent.fromColoredText(string).toLegacyText();
        if (legacyText.length() <= length) {
            return legacyText;
        }
        if (legacyText.charAt(length - 1) == '§') {
            return legacyText.substring(0, length - 1);
        }
        return legacyText.substring(0, length);
    }
    
    default String jsonOrCut(final String text, final ProtocolVersion clientVersion, final int length) {
        if (text == null) {
            return null;
        }
        if (clientVersion.getMinorVersion() >= 13) {
            return IChatBaseComponent.optimizedComponent(text).toString(clientVersion);
        }
        return this.cutTo(text, length);
    }
    
    PacketPlayOutPlayerInfo readPlayerInfo(final Object p0, final ProtocolVersion p1) throws Exception;
    
    PacketPlayOutScoreboardObjective readObjective(final Object p0, final ProtocolVersion p1) throws Exception;
    
    PacketPlayOutScoreboardDisplayObjective readDisplayObjective(final Object p0, final ProtocolVersion p1) throws Exception;
    
    PacketPlayOutPlayerListHeaderFooter readHeaderFooter(final Object p0, final ProtocolVersion p1) throws Exception;
}
