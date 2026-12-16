// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bungee;

import net.md_5.bungee.protocol.packet.Title;
import me.neznamy.tab.shared.packets.PacketPlayOutTitle;
import net.md_5.bungee.protocol.packet.Team;
import me.neznamy.tab.shared.packets.EnumChatFormat;
import me.neznamy.tab.shared.packets.PacketPlayOutScoreboardTeam;
import net.md_5.bungee.protocol.packet.ScoreboardScore;
import me.neznamy.tab.shared.packets.PacketPlayOutScoreboardScore;
import net.md_5.bungee.protocol.packet.ScoreboardObjective;
import me.neznamy.tab.shared.packets.PacketPlayOutScoreboardObjective;
import net.md_5.bungee.protocol.packet.ScoreboardDisplay;
import me.neznamy.tab.shared.packets.PacketPlayOutScoreboardDisplayObjective;
import net.md_5.bungee.protocol.packet.PlayerListHeaderFooter;
import me.neznamy.tab.shared.packets.PacketPlayOutPlayerListHeaderFooter;
import java.util.Iterator;
import java.util.List;
import net.md_5.bungee.protocol.packet.PlayerListItem;
import java.util.ArrayList;
import me.neznamy.tab.shared.packets.PacketPlayOutPlayerInfo;
import net.md_5.bungee.protocol.packet.Chat;
import me.neznamy.tab.shared.packets.PacketPlayOutChat;
import me.neznamy.tab.shared.packets.IChatBaseComponent;
import net.md_5.bungee.protocol.packet.BossBar;
import me.neznamy.tab.shared.ProtocolVersion;
import me.neznamy.tab.shared.packets.PacketPlayOutBoss;
import me.neznamy.tab.shared.packets.PacketBuilder;

public class BungeePacketBuilder implements PacketBuilder
{
    @Override
    public Object build(final PacketPlayOutBoss packet, final ProtocolVersion clientVersion) {
        if (clientVersion.getMinorVersion() < 9) {
            return null;
        }
        final BossBar bungeePacket = new BossBar(packet.id, packet.operation.ordinal());
        bungeePacket.setHealth(packet.pct);
        bungeePacket.setTitle((packet.name == null) ? null : IChatBaseComponent.optimizedComponent(packet.name).toString(clientVersion));
        bungeePacket.setColor((packet.color == null) ? 0 : packet.color.ordinal());
        bungeePacket.setDivision((packet.overlay == null) ? 0 : packet.overlay.ordinal());
        bungeePacket.setFlags(packet.getFlags());
        return bungeePacket;
    }
    
    @Override
    public Object build(final PacketPlayOutChat packet, final ProtocolVersion clientVersion) {
        return new Chat(packet.message.toString(clientVersion), (byte)packet.type.ordinal());
    }
    
    @Override
    public Object build(final PacketPlayOutPlayerInfo packet, final ProtocolVersion clientVersion) {
        final List<PlayerListItem.Item> items = new ArrayList<PlayerListItem.Item>();
        for (final PacketPlayOutPlayerInfo.PlayerInfoData data : packet.entries) {
            final PlayerListItem.Item item = new PlayerListItem.Item();
            if (data.displayName != null) {
                if (clientVersion.getNetworkId() >= ProtocolVersion.v1_8.getNetworkId()) {
                    item.setDisplayName(data.displayName.toString(clientVersion));
                }
                else {
                    item.setDisplayName(data.displayName.toLegacyText());
                }
            }
            else if (clientVersion.getNetworkId() < ProtocolVersion.v1_8.getNetworkId()) {
                item.setDisplayName(data.name);
            }
            if (data.gameMode != null) {
                item.setGamemode(data.gameMode.ordinal() - 1);
            }
            item.setPing(data.latency);
            if (data.skin != null) {
                item.setProperties((String[][])data.skin);
            }
            else {
                item.setProperties(new String[0][0]);
            }
            item.setUsername(data.name);
            item.setUuid(data.uniqueId);
            items.add(item);
        }
        final PlayerListItem bungeePacket = new PlayerListItem();
        bungeePacket.setAction(PlayerListItem.Action.valueOf(packet.action.toString().replace("GAME_MODE", "GAMEMODE")));
        bungeePacket.setItems((PlayerListItem.Item[])items.toArray(new PlayerListItem.Item[0]));
        return bungeePacket;
    }
    
    @Override
    public Object build(final PacketPlayOutPlayerListHeaderFooter packet, final ProtocolVersion clientVersion) {
        return new PlayerListHeaderFooter(packet.header.toString(clientVersion, true), packet.footer.toString(clientVersion, true));
    }
    
    @Override
    public Object build(final PacketPlayOutScoreboardDisplayObjective packet, final ProtocolVersion clientVersion) {
        return new ScoreboardDisplay((byte)packet.slot, packet.objectiveName);
    }
    
    @Override
    public Object build(final PacketPlayOutScoreboardObjective packet, final ProtocolVersion clientVersion) {
        return new ScoreboardObjective(packet.objectiveName, this.jsonOrCut(packet.displayName, clientVersion, 32), (packet.renderType == null) ? null : ScoreboardObjective.HealthDisplay.valueOf(packet.renderType.toString()), (byte)packet.method);
    }
    
    @Override
    public Object build(final PacketPlayOutScoreboardScore packet, final ProtocolVersion clientVersion) {
        return new ScoreboardScore(packet.player, (byte)packet.action.ordinal(), packet.objectiveName, packet.score);
    }
    
    @Override
    public Object build(final PacketPlayOutScoreboardTeam packet, final ProtocolVersion clientVersion) {
        int color = 0;
        if (clientVersion.getMinorVersion() >= 13) {
            color = ((packet.color != null) ? packet.color : EnumChatFormat.lastColorsOf(packet.playerPrefix)).getNetworkId();
        }
        return new Team(packet.name, (byte)packet.method, this.jsonOrCut(packet.name, clientVersion, 16), this.jsonOrCut(packet.playerPrefix, clientVersion, 16), this.jsonOrCut(packet.playerSuffix, clientVersion, 16), packet.nametagVisibility, packet.collisionRule, color, (byte)packet.options, (String[])packet.players.toArray(new String[0]));
    }
    
    @Override
    public Object build(final PacketPlayOutTitle packet, final ProtocolVersion clientVersion) throws Exception {
        final Title bungeePacket = new Title();
        bungeePacket.setAction(Title.Action.valueOf(packet.action.toString()));
        bungeePacket.setText(IChatBaseComponent.optimizedComponent(packet.text).toString(clientVersion));
        bungeePacket.setFadeIn(packet.fadeIn);
        bungeePacket.setStay(packet.stay);
        bungeePacket.setFadeOut(packet.fadeOut);
        return bungeePacket;
    }
    
    @Override
    public PacketPlayOutPlayerInfo readPlayerInfo(final Object bungeePacket, final ProtocolVersion clientVersion) {
        final PlayerListItem item = (PlayerListItem)bungeePacket;
        final List<PacketPlayOutPlayerInfo.PlayerInfoData> listData = new ArrayList<PacketPlayOutPlayerInfo.PlayerInfoData>();
        for (final PlayerListItem.Item i : item.getItems()) {
            listData.add(new PacketPlayOutPlayerInfo.PlayerInfoData(i.getUsername(), i.getUuid(), i.getProperties(), i.getPing(), PacketPlayOutPlayerInfo.EnumGamemode.values()[i.getGamemode() + 1], IChatBaseComponent.fromString(i.getDisplayName())));
        }
        return new PacketPlayOutPlayerInfo(PacketPlayOutPlayerInfo.EnumPlayerInfoAction.valueOf(item.getAction().toString().replace("GAMEMODE", "GAME_MODE")), listData);
    }
    
    @Override
    public PacketPlayOutScoreboardObjective readObjective(final Object bungeePacket, final ProtocolVersion clientVersion) throws Exception {
        final ScoreboardObjective packet = (ScoreboardObjective)bungeePacket;
        String title;
        if (clientVersion.getMinorVersion() >= 13) {
            title = ((packet.getValue() == null) ? null : IChatBaseComponent.fromString(packet.getValue()).toLegacyText());
        }
        else {
            title = packet.getValue();
        }
        final PacketPlayOutScoreboardObjective.EnumScoreboardHealthDisplay renderType = (packet.getType() == null) ? null : PacketPlayOutScoreboardObjective.EnumScoreboardHealthDisplay.valueOf(packet.getType().toString().toUpperCase());
        return new PacketPlayOutScoreboardObjective(packet.getAction(), packet.getName(), title, renderType);
    }
    
    @Override
    public PacketPlayOutScoreboardDisplayObjective readDisplayObjective(final Object bungeePacket, final ProtocolVersion clientVersion) throws Exception {
        return new PacketPlayOutScoreboardDisplayObjective(((ScoreboardDisplay)bungeePacket).getPosition(), ((ScoreboardDisplay)bungeePacket).getName());
    }
    
    @Override
    public PacketPlayOutPlayerListHeaderFooter readHeaderFooter(final Object packet, final ProtocolVersion clientVersion) throws Exception {
        return new PacketPlayOutPlayerListHeaderFooter(IChatBaseComponent.fromString(((PlayerListHeaderFooter)packet).getHeader()), IChatBaseComponent.fromString(((PlayerListHeaderFooter)packet).getFooter()));
    }
}
