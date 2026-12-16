// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared;

import me.neznamy.tab.shared.packets.PacketPlayOutScoreboardDisplayObjective;
import me.neznamy.tab.shared.packets.PacketPlayOutScoreboardObjective;
import me.neznamy.tab.shared.packets.UniversalPacketPlayOut;
import me.neznamy.tab.shared.packets.PacketPlayOutScoreboardTeam;
import me.neznamy.tab.shared.cpu.TabFeature;
import me.neznamy.tab.shared.packets.EnumChatFormat;
import java.util.Collection;
import me.neznamy.tab.api.TabPlayer;

public class PacketAPI
{
    public static synchronized void registerScoreboardTeam(final TabPlayer to, final String teamName, final String prefix, final String suffix, final boolean enumNameTagVisibility, final boolean enumTeamPush, final Collection<String> players, final EnumChatFormat color, final TabFeature feature) {
        if (to.getVersion().getMinorVersion() >= 8 && (boolean)TAB.getInstance().getConfiguration().getSecretOption("unregister-before-register", true) && TAB.getInstance().getPlatform().getSeparatorType().equals("world")) {
            to.sendCustomPacket(new PacketPlayOutScoreboardTeam(teamName).setTeamOptions(69), feature);
        }
        to.sendCustomPacket(new PacketPlayOutScoreboardTeam(teamName, prefix, suffix, enumNameTagVisibility ? "always" : "never", enumTeamPush ? "always" : "never", players, 69).setColor(color), feature);
    }
    
    public static synchronized void registerScoreboardObjective(final TabPlayer to, final String objectiveName, final String title, final int position, final PacketPlayOutScoreboardObjective.EnumScoreboardHealthDisplay displayType, final TabFeature feature) {
        if (to.getVersion().getMinorVersion() >= 8 && (boolean)TAB.getInstance().getConfiguration().getSecretOption("unregister-before-register", true) && TAB.getInstance().getPlatform().getSeparatorType().equals("world")) {
            to.sendCustomPacket(new PacketPlayOutScoreboardObjective(objectiveName), feature);
        }
        to.sendCustomPacket(new PacketPlayOutScoreboardObjective(0, objectiveName, title, displayType), feature);
        to.sendCustomPacket(new PacketPlayOutScoreboardDisplayObjective(position, objectiveName), feature);
    }
}
