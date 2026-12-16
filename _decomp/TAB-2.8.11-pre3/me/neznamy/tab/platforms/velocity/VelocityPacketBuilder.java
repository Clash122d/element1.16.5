// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.velocity;

import java.lang.reflect.Field;
import me.neznamy.tab.shared.packets.PacketPlayOutTitle;
import com.velocitypowered.proxy.protocol.packet.Team;
import me.neznamy.tab.shared.packets.EnumChatFormat;
import me.neznamy.tab.shared.packets.PacketPlayOutScoreboardTeam;
import com.velocitypowered.proxy.protocol.packet.ScoreboardScore;
import me.neznamy.tab.shared.packets.PacketPlayOutScoreboardScore;
import com.velocitypowered.proxy.protocol.packet.ScoreboardObjective;
import me.neznamy.tab.shared.packets.PacketPlayOutScoreboardObjective;
import com.velocitypowered.proxy.protocol.packet.ScoreboardDisplay;
import me.neznamy.tab.shared.packets.PacketPlayOutScoreboardDisplayObjective;
import me.neznamy.tab.shared.packets.PacketPlayOutPlayerListHeaderFooter;
import java.util.Iterator;
import java.util.List;
import net.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import net.kyori.adventure.text.Component;
import java.util.ArrayList;
import me.neznamy.tab.shared.packets.PacketPlayOutPlayerInfo;
import me.neznamy.tab.shared.packets.PacketPlayOutChat;
import me.neznamy.tab.shared.packets.IChatBaseComponent;
import java.util.UUID;
import me.neznamy.tab.shared.ProtocolVersion;
import me.neznamy.tab.shared.packets.PacketPlayOutBoss;
import me.neznamy.tab.shared.packets.PacketBuilder;

public class VelocityPacketBuilder implements PacketBuilder
{
    @Override
    public Object build(final PacketPlayOutBoss packet, final ProtocolVersion clientVersion) throws Exception {
        if (clientVersion.getMinorVersion() < 9) {
            return null;
        }
        final Object velocityPacket = Class.forName("com.velocitypowered.proxy.protocol.packet.BossBar").getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
        velocityPacket.getClass().getMethod("setUuid", UUID.class).invoke(velocityPacket, packet.id);
        velocityPacket.getClass().getMethod("setAction", Integer.TYPE).invoke(velocityPacket, packet.operation.ordinal());
        velocityPacket.getClass().getMethod("setPercent", Float.TYPE).invoke(velocityPacket, packet.pct);
        velocityPacket.getClass().getMethod("setName", String.class).invoke(velocityPacket, (packet.name == null) ? null : IChatBaseComponent.optimizedComponent(packet.name).toString(clientVersion));
        velocityPacket.getClass().getMethod("setColor", Integer.TYPE).invoke(velocityPacket, (packet.color == null) ? 0 : packet.color.ordinal());
        velocityPacket.getClass().getMethod("setOverlay", Integer.TYPE).invoke(velocityPacket, (packet.overlay == null) ? 0 : packet.overlay.ordinal());
        velocityPacket.getClass().getMethod("setFlags", Short.TYPE).invoke(velocityPacket, packet.getFlags());
        return velocityPacket;
    }
    
    @Override
    public Object build(final PacketPlayOutChat packet, final ProtocolVersion clientVersion) throws Exception {
        return Class.forName("com.velocitypowered.proxy.protocol.packet.Chat").getConstructor(String.class, Byte.TYPE, UUID.class).newInstance(packet.message.toString(clientVersion), (byte)packet.type.ordinal(), UUID.randomUUID());
    }
    
    @Override
    public Object build(final PacketPlayOutPlayerInfo packet, final ProtocolVersion clientVersion) throws Exception {
        final List<Object> items = new ArrayList<Object>();
        for (final PacketPlayOutPlayerInfo.PlayerInfoData data : packet.entries) {
            final Object item = Class.forName("com.velocitypowered.proxy.protocol.packet.PlayerListItem$Item").getConstructor(UUID.class).newInstance(data.uniqueId);
            item.getClass().getMethod("setDisplayName", Component.class).invoke(item, (data.displayName == null) ? null : GsonComponentSerializer.gson().deserialize((Object)data.displayName.toString(clientVersion)));
            if (data.gameMode != null) {
                item.getClass().getMethod("setGameMode", Integer.TYPE).invoke(item, data.gameMode.ordinal() - 1);
            }
            item.getClass().getMethod("setLatency", Integer.TYPE).invoke(item, data.latency);
            item.getClass().getMethod("setProperties", List.class).invoke(item, data.skin);
            item.getClass().getMethod("setName", String.class).invoke(item, data.name);
            items.add(item);
        }
        return Class.forName("com.velocitypowered.proxy.protocol.packet.PlayerListItem").getConstructor(Integer.TYPE, List.class).newInstance(packet.action.ordinal(), items);
    }
    
    @Override
    public Object build(final PacketPlayOutPlayerListHeaderFooter packet, final ProtocolVersion clientVersion) throws Exception {
        return Class.forName("com.velocitypowered.proxy.protocol.packet.HeaderAndFooter").getConstructor(String.class, String.class).newInstance(packet.header.toString(clientVersion, true), packet.footer.toString(clientVersion, true));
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
        return new Team(packet.name, (byte)packet.method, this.jsonOrCut(packet.name, clientVersion, 16), this.jsonOrCut(packet.playerPrefix, clientVersion, 16), this.jsonOrCut(packet.playerSuffix, clientVersion, 16), packet.nametagVisibility, packet.collisionRule, color, (byte)packet.options, packet.players.toArray(new String[0]));
    }
    
    @Override
    public Object build(final PacketPlayOutTitle packet, final ProtocolVersion clientVersion) throws Exception {
        final Object velocityPacket = Class.forName("com.velocitypowered.proxy.protocol.packet.TitlePacket").getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
        int actionId = packet.action.ordinal();
        if (clientVersion.getNetworkId() <= ProtocolVersion.v1_10_2.getNetworkId() && actionId >= 2) {
            --actionId;
        }
        velocityPacket.getClass().getMethod("setAction", Integer.TYPE).invoke(velocityPacket, actionId);
        velocityPacket.getClass().getMethod("setComponent", String.class).invoke(velocityPacket, IChatBaseComponent.optimizedComponent(packet.text).toString(clientVersion));
        velocityPacket.getClass().getMethod("setFadeIn", Integer.TYPE).invoke(velocityPacket, packet.fadeIn);
        velocityPacket.getClass().getMethod("setStay", Integer.TYPE).invoke(velocityPacket, packet.stay);
        velocityPacket.getClass().getMethod("setFadeOut", Integer.TYPE).invoke(velocityPacket, packet.fadeOut);
        return velocityPacket;
    }
    
    @Override
    public PacketPlayOutPlayerInfo readPlayerInfo(final Object packet, final ProtocolVersion clientVersion) throws Exception {
        final List<PacketPlayOutPlayerInfo.PlayerInfoData> listData = new ArrayList<PacketPlayOutPlayerInfo.PlayerInfoData>();
        for (final Object item : (List)packet.getClass().getMethod("getItems", (Class<?>[])new Class[0]).invoke(packet, new Object[0])) {
            final Component displayNameComponent = (Component)item.getClass().getMethod("getDisplayName", (Class<?>[])new Class[0]).invoke(item, new Object[0]);
            final String displayName = (displayNameComponent == null) ? null : ((String)GsonComponentSerializer.gson().serialize(displayNameComponent));
            listData.add(new PacketPlayOutPlayerInfo.PlayerInfoData((String)item.getClass().getMethod("getName", (Class<?>[])new Class[0]).invoke(item, new Object[0]), (UUID)item.getClass().getMethod("getUuid", (Class<?>[])new Class[0]).invoke(item, new Object[0]), item.getClass().getMethod("getProperties", (Class<?>[])new Class[0]).invoke(item, new Object[0]), (int)item.getClass().getMethod("getLatency", (Class<?>[])new Class[0]).invoke(item, new Object[0]), PacketPlayOutPlayerInfo.EnumGamemode.values()[(int)item.getClass().getMethod("getGameMode", (Class<?>[])new Class[0]).invoke(item, new Object[0]) + 1], (displayName == null) ? null : IChatBaseComponent.fromString(displayName)));
        }
        return new PacketPlayOutPlayerInfo(PacketPlayOutPlayerInfo.EnumPlayerInfoAction.values()[(int)packet.getClass().getMethod("getAction", (Class<?>[])new Class[0]).invoke(packet, new Object[0])], listData);
    }
    
    @Override
    public PacketPlayOutScoreboardObjective readObjective(final Object bungeePacket, final ProtocolVersion clientVersion) throws Exception {
        final ScoreboardObjective packet = (ScoreboardObjective)bungeePacket;
        String title;
        if (clientVersion.getMinorVersion() >= 13) {
            title = ((packet.value == null) ? null : IChatBaseComponent.fromString(packet.value).toLegacyText());
        }
        else {
            title = packet.value;
        }
        final PacketPlayOutScoreboardObjective.EnumScoreboardHealthDisplay renderType = (packet.type == null) ? null : PacketPlayOutScoreboardObjective.EnumScoreboardHealthDisplay.valueOf(packet.type.toString().toUpperCase());
        return new PacketPlayOutScoreboardObjective(packet.action, packet.name, title, renderType);
    }
    
    @Override
    public PacketPlayOutScoreboardDisplayObjective readDisplayObjective(final Object bungeePacket, final ProtocolVersion clientVersion) throws Exception {
        return new PacketPlayOutScoreboardDisplayObjective(((ScoreboardDisplay)bungeePacket).position, ((ScoreboardDisplay)bungeePacket).name);
    }
    
    @Override
    public PacketPlayOutPlayerListHeaderFooter readHeaderFooter(final Object packet, final ProtocolVersion clientVersion) throws Exception {
        final Field f1 = packet.getClass().getDeclaredField("header");
        f1.setAccessible(true);
        final IChatBaseComponent header = IChatBaseComponent.fromString((String)f1.get(packet));
        final Field f2 = packet.getClass().getDeclaredField("footer");
        f2.setAccessible(true);
        final IChatBaseComponent footer = IChatBaseComponent.fromString((String)f2.get(packet));
        return new PacketPlayOutPlayerListHeaderFooter(header, footer);
    }
}
