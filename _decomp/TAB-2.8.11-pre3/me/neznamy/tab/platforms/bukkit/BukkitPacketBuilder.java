// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bukkit;

import me.neznamy.tab.shared.packets.PacketPlayOutTitle;
import me.neznamy.tab.shared.packets.EnumChatFormat;
import me.neznamy.tab.shared.packets.PacketPlayOutScoreboardTeam;
import me.neznamy.tab.shared.packets.PacketPlayOutScoreboardScore;
import me.neznamy.tab.shared.packets.PacketPlayOutScoreboardObjective;
import me.neznamy.tab.shared.packets.PacketPlayOutScoreboardDisplayObjective;
import me.neznamy.tab.shared.packets.PacketPlayOutPlayerListHeaderFooter;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import me.neznamy.tab.shared.packets.PacketPlayOutPlayerInfo;
import me.neznamy.tab.shared.packets.PacketPlayOutChat;
import java.util.UUID;
import org.bukkit.World;
import org.bukkit.Location;
import me.neznamy.tab.platforms.bukkit.nms.datawatcher.DataWatcher;
import me.neznamy.tab.shared.features.bossbar.BossBar;
import io.netty.buffer.ByteBuf;
import me.neznamy.tab.shared.TAB;
import us.myles.viaversion.libs.gson.JsonParser;
import us.myles.ViaVersion.api.type.Type;
import io.netty.buffer.Unpooled;
import me.neznamy.tab.shared.packets.IChatBaseComponent;
import org.bukkit.Bukkit;
import me.neznamy.tab.shared.packets.PacketPlayOutBoss;
import me.neznamy.tab.shared.ProtocolVersion;
import java.util.HashMap;
import org.bukkit.entity.EntityType;
import java.util.Map;
import me.neznamy.tab.platforms.bukkit.nms.NMSStorage;
import me.neznamy.tab.shared.packets.PacketBuilder;

public class BukkitPacketBuilder implements PacketBuilder
{
    private NMSStorage nms;
    private Map<EntityType, Integer> entityIds;
    
    public BukkitPacketBuilder(final NMSStorage nms) {
        this.entityIds = new HashMap<EntityType, Integer>();
        this.nms = nms;
        if (ProtocolVersion.SERVER_VERSION.getMinorVersion() >= 13) {
            this.entityIds.put(EntityType.ARMOR_STAND, 1);
            this.entityIds.put(EntityType.WITHER, 83);
        }
        else {
            this.entityIds.put(EntityType.WITHER, 64);
            if (ProtocolVersion.SERVER_VERSION.getMinorVersion() >= 8) {
                this.entityIds.put(EntityType.ARMOR_STAND, 30);
            }
        }
    }
    
    @Override
    public Object build(final PacketPlayOutBoss packet, final ProtocolVersion clientVersion) throws Exception {
        if (this.nms.minorVersion >= 9) {
            return this.buildBossPacket19(packet, clientVersion);
        }
        if (clientVersion.getMinorVersion() >= 9 && Bukkit.getPluginManager().isPluginEnabled("ViaVersion")) {
            return this.buildBossPacketVia(packet, clientVersion);
        }
        return this.buildBossPacketEntity(packet, clientVersion);
    }
    
    private Object buildBossPacket19(final PacketPlayOutBoss packet, final ProtocolVersion clientVersion) throws Exception {
        final Object nmsPacket = this.nms.newPacketPlayOutBoss.newInstance(new Object[0]);
        this.nms.PacketPlayOutBoss_UUID.set(nmsPacket, packet.id);
        this.nms.PacketPlayOutBoss_ACTION.set(nmsPacket, Enum.valueOf((Class<Object>)this.nms.PacketPlayOutBoss_Action, packet.operation.toString()));
        this.nms.PacketPlayOutBoss_PROGRESS.set(nmsPacket, packet.pct);
        this.nms.PacketPlayOutBoss_NAME.set(nmsPacket, (packet.name == null) ? null : this.stringToComponent(IChatBaseComponent.optimizedComponent(packet.name).toString(clientVersion)));
        this.nms.PacketPlayOutBoss_COLOR.set(nmsPacket, (packet.color == null) ? null : Enum.valueOf(this.nms.BarColor, packet.color.toString()));
        this.nms.PacketPlayOutBoss_STYLE.set(nmsPacket, (packet.overlay == null) ? null : Enum.valueOf(this.nms.BarStyle, packet.overlay.toString()));
        this.nms.PacketPlayOutBoss_DARKEN_SKY.set(nmsPacket, packet.darkenScreen);
        this.nms.PacketPlayOutBoss_PLAY_MUSIC.set(nmsPacket, packet.playMusic);
        this.nms.PacketPlayOutBoss_CREATE_FOG.set(nmsPacket, packet.createWorldFog);
        return nmsPacket;
    }
    
    private Object buildBossPacketVia(final PacketPlayOutBoss packet, final ProtocolVersion clientVersion) throws Exception {
        if (clientVersion == ProtocolVersion.UNKNOWN) {
            return null;
        }
        try {
            final ByteBuf buf = Unpooled.buffer();
            Type.VAR_INT.writePrimitive(buf, (clientVersion.getMinorVersion() == 15) ? 13 : 12);
            Type.UUID.write(buf, (Object)packet.id);
            Type.VAR_INT.writePrimitive(buf, packet.operation.ordinal());
            switch (packet.operation) {
                case ADD: {
                    Type.COMPONENT.write(buf, (Object)JsonParser.parseString(IChatBaseComponent.optimizedComponent(packet.name).toString(clientVersion)));
                    Type.FLOAT.writePrimitive(buf, packet.pct);
                    Type.VAR_INT.writePrimitive(buf, packet.color.ordinal());
                    Type.VAR_INT.writePrimitive(buf, packet.overlay.ordinal());
                    Type.BYTE.write(buf, (Object)packet.getFlags());
                }
                case UPDATE_PCT: {
                    Type.FLOAT.writePrimitive(buf, packet.pct);
                    break;
                }
                case UPDATE_NAME: {
                    Type.COMPONENT.write(buf, (Object)JsonParser.parseString(IChatBaseComponent.optimizedComponent(packet.name).toString(clientVersion)));
                    break;
                }
                case UPDATE_STYLE: {
                    Type.VAR_INT.writePrimitive(buf, packet.color.ordinal());
                    Type.VAR_INT.writePrimitive(buf, packet.overlay.ordinal());
                    break;
                }
                case UPDATE_PROPERTIES: {
                    Type.BYTE.write(buf, (Object)packet.getFlags());
                    break;
                }
            }
            return buf;
        }
        catch (final Throwable t) {
            return TAB.getInstance().getErrorManager().printError((Object)null, "Failed to create 1.9 bossbar packet using ViaVersion v" + Bukkit.getPluginManager().getPlugin("ViaVersion").getDescription().getVersion() + ". Is it the latest version?", t);
        }
    }
    
    private Object buildBossPacketEntity(final PacketPlayOutBoss packet, final ProtocolVersion clientVersion) throws Exception {
        if (packet.operation == PacketPlayOutBoss.Action.UPDATE_STYLE) {
            return null;
        }
        final int entityId = ((BossBar)TAB.getInstance().getFeatureManager().getFeature("bossbar")).getLine(packet.id).entityId;
        if (packet.operation == PacketPlayOutBoss.Action.REMOVE) {
            return this.buildEntityDestroyPacket(entityId);
        }
        final DataWatcher w = new DataWatcher();
        if (packet.operation == PacketPlayOutBoss.Action.UPDATE_PCT || packet.operation == PacketPlayOutBoss.Action.ADD) {
            float health = 300.0f * packet.pct;
            if (health == 0.0f) {
                health = 1.0f;
            }
            w.helper().setHealth(health);
        }
        if (packet.operation == PacketPlayOutBoss.Action.UPDATE_NAME || packet.operation == PacketPlayOutBoss.Action.ADD) {
            w.helper().setCustomName(packet.name, clientVersion);
        }
        if (packet.operation == PacketPlayOutBoss.Action.ADD) {
            w.helper().setEntityFlags((byte)32);
            return this.buildEntitySpawnPacket(entityId, null, EntityType.WITHER, new Location((World)null, 0.0, 0.0, 0.0), w);
        }
        return this.buildEntityMetadataPacket(entityId, w);
    }
    
    @Override
    public Object build(final PacketPlayOutChat packet, final ProtocolVersion clientVersion) throws Exception {
        final Object nmsPacket = this.nms.newPacketPlayOutChat.newInstance(new Object[0]);
        this.nms.PacketPlayOutChat_MESSAGE.set(nmsPacket, this.stringToComponent(packet.message.toString(clientVersion)));
        if (this.nms.minorVersion >= 12) {
            this.nms.PacketPlayOutChat_POSITION.set(nmsPacket, Enum.valueOf((Class<Object>)this.nms.ChatMessageType, packet.type.toString()));
        }
        else if (this.nms.minorVersion >= 8) {
            this.nms.PacketPlayOutChat_POSITION.set(nmsPacket, (byte)packet.type.ordinal());
        }
        if (this.nms.minorVersion >= 16) {
            this.nms.PacketPlayOutChat_SENDER.set(nmsPacket, UUID.randomUUID());
        }
        return nmsPacket;
    }
    
    @Override
    public Object build(final PacketPlayOutPlayerInfo packet, final ProtocolVersion clientVersion) throws Exception {
        if (this.nms.minorVersion < 8) {
            return null;
        }
        final Object nmsPacket = this.nms.newPacketPlayOutPlayerInfo.newInstance(new Object[0]);
        this.nms.PacketPlayOutPlayerInfo_ACTION.set(nmsPacket, Enum.valueOf((Class<Object>)this.nms.EnumPlayerInfoAction, packet.action.toString()));
        final List<Object> items = new ArrayList<Object>();
        for (final PacketPlayOutPlayerInfo.PlayerInfoData data : packet.entries) {
            final Object profile = this.nms.newGameProfile.newInstance(data.uniqueId, data.name);
            if (data.skin != null) {
                this.nms.PropertyMap_putAll.invoke(this.nms.GameProfile_PROPERTIES.get(profile), data.skin);
            }
            if (this.nms.newPlayerInfoData.getParameterCount() == 5) {
                items.add(this.nms.newPlayerInfoData.newInstance(this.nms.newPacketPlayOutPlayerInfo.newInstance(new Object[0]), profile, data.latency, (data.gameMode == null) ? null : Enum.valueOf(this.nms.EnumGamemode, data.gameMode.toString()), (data.displayName == null) ? null : this.stringToComponent(data.displayName.toString(clientVersion))));
            }
            else {
                items.add(this.nms.newPlayerInfoData.newInstance(profile, data.latency, (data.gameMode == null) ? null : Enum.valueOf(this.nms.EnumGamemode, data.gameMode.toString()), (data.displayName == null) ? null : this.stringToComponent(data.displayName.toString(clientVersion))));
            }
        }
        this.nms.PacketPlayOutPlayerInfo_PLAYERS.set(nmsPacket, items);
        return nmsPacket;
    }
    
    @Override
    public Object build(final PacketPlayOutPlayerListHeaderFooter packet, final ProtocolVersion clientVersion) throws Exception {
        final Object nmsPacket = this.nms.newPacketPlayOutPlayerListHeaderFooter.newInstance(new Object[0]);
        this.nms.PacketPlayOutPlayerListHeaderFooter_HEADER.set(nmsPacket, this.stringToComponent(packet.header.toString(clientVersion, true)));
        this.nms.PacketPlayOutPlayerListHeaderFooter_FOOTER.set(nmsPacket, this.stringToComponent(packet.footer.toString(clientVersion, true)));
        return nmsPacket;
    }
    
    @Override
    public Object build(final PacketPlayOutScoreboardDisplayObjective packet, final ProtocolVersion clientVersion) throws Exception {
        final Object nmsPacket = this.nms.newPacketPlayOutScoreboardDisplayObjective.newInstance(new Object[0]);
        this.nms.PacketPlayOutScoreboardDisplayObjective_POSITION.set(nmsPacket, packet.slot);
        this.nms.PacketPlayOutScoreboardDisplayObjective_OBJECTIVENAME.set(nmsPacket, packet.objectiveName);
        return nmsPacket;
    }
    
    @Override
    public Object build(final PacketPlayOutScoreboardObjective packet, final ProtocolVersion clientVersion) throws Exception {
        String displayName = packet.displayName;
        if (clientVersion.getMinorVersion() < 13) {
            displayName = this.cutTo(displayName, 32);
        }
        final Object nmsPacket = this.nms.newPacketPlayOutScoreboardObjective.newInstance(new Object[0]);
        this.nms.PacketPlayOutScoreboardObjective_OBJECTIVENAME.set(nmsPacket, packet.objectiveName);
        if (this.nms.minorVersion >= 13) {
            this.nms.PacketPlayOutScoreboardObjective_DISPLAYNAME.set(nmsPacket, this.stringToComponent(IChatBaseComponent.optimizedComponent(displayName).toString(clientVersion)));
        }
        else {
            this.nms.PacketPlayOutScoreboardObjective_DISPLAYNAME.set(nmsPacket, displayName);
        }
        if (this.nms.PacketPlayOutScoreboardObjective_RENDERTYPE != null && packet.renderType != null) {
            if (this.nms.minorVersion >= 8) {
                this.nms.PacketPlayOutScoreboardObjective_RENDERTYPE.set(nmsPacket, Enum.valueOf((Class<Object>)this.nms.EnumScoreboardHealthDisplay, packet.renderType.toString()));
            }
            else {
                this.nms.PacketPlayOutScoreboardObjective_RENDERTYPE.set(nmsPacket, packet.renderType.ordinal());
            }
        }
        this.nms.PacketPlayOutScoreboardObjective_METHOD.set(nmsPacket, packet.method);
        return nmsPacket;
    }
    
    @Override
    public Object build(final PacketPlayOutScoreboardScore packet, final ProtocolVersion clientVersion) throws Exception {
        if (this.nms.minorVersion >= 13) {
            return this.nms.newPacketPlayOutScoreboardScore_1_13.newInstance(Enum.valueOf((Class<Object>)this.nms.EnumScoreboardAction, packet.action.toString()), packet.objectiveName, packet.player, packet.score);
        }
        if (packet.action == PacketPlayOutScoreboardScore.Action.REMOVE) {
            return this.nms.newPacketPlayOutScoreboardScore_String.newInstance(packet.player);
        }
        final Object nmsPacket = this.nms.newPacketPlayOutScoreboardScore0.newInstance(new Object[0]);
        this.nms.PacketPlayOutScoreboardScore_PLAYER.set(nmsPacket, packet.player);
        this.nms.PacketPlayOutScoreboardScore_OBJECTIVENAME.set(nmsPacket, packet.objectiveName);
        this.nms.PacketPlayOutScoreboardScore_SCORE.set(nmsPacket, packet.score);
        if (this.nms.minorVersion >= 8) {
            this.nms.PacketPlayOutScoreboardScore_ACTION.set(nmsPacket, Enum.valueOf((Class<Object>)this.nms.EnumScoreboardAction, packet.action.toString()));
        }
        else {
            this.nms.PacketPlayOutScoreboardScore_ACTION.set(nmsPacket, packet.action.ordinal());
        }
        return nmsPacket;
    }
    
    @Override
    public Object build(final PacketPlayOutScoreboardTeam packet, final ProtocolVersion clientVersion) throws Exception {
        String prefix = packet.playerPrefix;
        String suffix = packet.playerSuffix;
        if (clientVersion.getMinorVersion() < 13) {
            prefix = this.cutTo(prefix, 16);
            suffix = this.cutTo(suffix, 16);
        }
        final Object nmsPacket = this.nms.newPacketPlayOutScoreboardTeam.newInstance(new Object[0]);
        this.nms.PacketPlayOutScoreboardTeam_NAME.set(nmsPacket, packet.name);
        if (this.nms.minorVersion >= 13) {
            this.nms.PacketPlayOutScoreboardTeam_DISPLAYNAME.set(nmsPacket, this.stringToComponent(IChatBaseComponent.optimizedComponent(packet.name).toString(clientVersion)));
            if (prefix != null && prefix.length() > 0) {
                this.nms.PacketPlayOutScoreboardTeam_PREFIX.set(nmsPacket, this.stringToComponent(IChatBaseComponent.optimizedComponent(prefix).toString(clientVersion)));
            }
            if (suffix != null && suffix.length() > 0) {
                this.nms.PacketPlayOutScoreboardTeam_SUFFIX.set(nmsPacket, this.stringToComponent(IChatBaseComponent.optimizedComponent(suffix).toString(clientVersion)));
            }
            final EnumChatFormat format = (packet.color != null) ? packet.color : EnumChatFormat.lastColorsOf(prefix);
            this.nms.PacketPlayOutScoreboardTeam_CHATFORMAT.set(nmsPacket, Enum.valueOf((Class<Object>)this.nms.EnumChatFormat, format.toString()));
        }
        else {
            this.nms.PacketPlayOutScoreboardTeam_DISPLAYNAME.set(nmsPacket, packet.name);
            this.nms.PacketPlayOutScoreboardTeam_PREFIX.set(nmsPacket, prefix);
            this.nms.PacketPlayOutScoreboardTeam_SUFFIX.set(nmsPacket, suffix);
        }
        if (this.nms.PacketPlayOutScoreboardTeam_VISIBILITY != null) {
            this.nms.PacketPlayOutScoreboardTeam_VISIBILITY.set(nmsPacket, packet.nametagVisibility);
        }
        if (this.nms.PacketPlayOutScoreboardTeam_COLLISION != null) {
            this.nms.PacketPlayOutScoreboardTeam_COLLISION.set(nmsPacket, packet.collisionRule);
        }
        this.nms.PacketPlayOutScoreboardTeam_PLAYERS.set(nmsPacket, packet.players);
        this.nms.PacketPlayOutScoreboardTeam_ACTION.set(nmsPacket, packet.method);
        this.nms.PacketPlayOutScoreboardTeam_SIGNATURE.set(nmsPacket, packet.options);
        return nmsPacket;
    }
    
    @Override
    public Object build(final PacketPlayOutTitle packet, final ProtocolVersion clientVersion) throws Exception {
        if (this.nms.minorVersion < 8) {
            return null;
        }
        return this.nms.newPacketPlayOutTitle.newInstance(Enum.valueOf((Class<Object>)this.nms.EnumTitleAction, packet.action.toString()), (packet.text == null) ? null : this.stringToComponent(IChatBaseComponent.optimizedComponent(packet.text).toString(clientVersion)), packet.fadeIn, packet.stay, packet.fadeOut);
    }
    
    public Object buildEntityDestroyPacket(final int... ids) throws Exception {
        return this.nms.newPacketPlayOutEntityDestroy.newInstance(ids);
    }
    
    public Object buildEntityMetadataPacket(final int entityId, final DataWatcher dataWatcher) throws Exception {
        return this.nms.newPacketPlayOutEntityMetadata.newInstance(entityId, dataWatcher.toNMS(), true);
    }
    
    public Object buildEntitySpawnPacket(final int entityId, final UUID uuid, final EntityType entityType, final Location loc, final DataWatcher dataWatcher) throws Exception {
        final Object nmsPacket = this.nms.newPacketPlayOutSpawnEntityLiving.newInstance(new Object[0]);
        this.nms.PacketPlayOutSpawnEntityLiving_ENTITYID.set(nmsPacket, entityId);
        this.nms.PacketPlayOutSpawnEntityLiving_ENTITYTYPE.set(nmsPacket, this.entityIds.get(entityType));
        this.nms.PacketPlayOutSpawnEntityLiving_YAW.set(nmsPacket, (byte)(loc.getYaw() * 256.0f / 360.0f));
        this.nms.PacketPlayOutSpawnEntityLiving_PITCH.set(nmsPacket, (byte)(loc.getPitch() * 256.0f / 360.0f));
        if (this.nms.PacketPlayOutSpawnEntityLiving_DATAWATCHER != null) {
            this.nms.PacketPlayOutSpawnEntityLiving_DATAWATCHER.set(nmsPacket, dataWatcher.toNMS());
        }
        if (ProtocolVersion.SERVER_VERSION.getMinorVersion() >= 9) {
            this.nms.PacketPlayOutSpawnEntityLiving_UUID.set(nmsPacket, uuid);
            this.nms.PacketPlayOutSpawnEntityLiving_X.set(nmsPacket, loc.getX());
            this.nms.PacketPlayOutSpawnEntityLiving_Y.set(nmsPacket, loc.getY());
            this.nms.PacketPlayOutSpawnEntityLiving_Z.set(nmsPacket, loc.getZ());
        }
        else {
            this.nms.PacketPlayOutSpawnEntityLiving_X.set(nmsPacket, this.floor(loc.getX() * 32.0));
            this.nms.PacketPlayOutSpawnEntityLiving_Y.set(nmsPacket, this.floor(loc.getY() * 32.0));
            this.nms.PacketPlayOutSpawnEntityLiving_Z.set(nmsPacket, this.floor(loc.getZ() * 32.0));
        }
        return nmsPacket;
    }
    
    public Object buildEntityTeleportPacket(final int entityId, final Location location) throws Exception {
        final Object nmsPacket = this.nms.newPacketPlayOutEntityTeleport.newInstance(new Object[0]);
        this.nms.PacketPlayOutEntityTeleport_ENTITYID.set(nmsPacket, entityId);
        if (ProtocolVersion.SERVER_VERSION.getMinorVersion() >= 9) {
            this.nms.PacketPlayOutEntityTeleport_X.set(nmsPacket, location.getX());
            this.nms.PacketPlayOutEntityTeleport_Y.set(nmsPacket, location.getY());
            this.nms.PacketPlayOutEntityTeleport_Z.set(nmsPacket, location.getZ());
        }
        else {
            this.nms.PacketPlayOutEntityTeleport_X.set(nmsPacket, this.floor(location.getX() * 32.0));
            this.nms.PacketPlayOutEntityTeleport_Y.set(nmsPacket, this.floor(location.getY() * 32.0));
            this.nms.PacketPlayOutEntityTeleport_Z.set(nmsPacket, this.floor(location.getZ() * 32.0));
        }
        this.nms.PacketPlayOutEntityTeleport_YAW.set(nmsPacket, (byte)(location.getYaw() / 360.0f * 256.0f));
        this.nms.PacketPlayOutEntityTeleport_PITCH.set(nmsPacket, (byte)(location.getPitch() / 360.0f * 256.0f));
        return nmsPacket;
    }
    
    @Override
    public PacketPlayOutPlayerInfo readPlayerInfo(final Object nmsPacket, final ProtocolVersion clientVersion) throws Exception {
        if (this.nms.minorVersion < 8) {
            return null;
        }
        final PacketPlayOutPlayerInfo.EnumPlayerInfoAction action = PacketPlayOutPlayerInfo.EnumPlayerInfoAction.valueOf(this.nms.PacketPlayOutPlayerInfo_ACTION.get(nmsPacket).toString());
        final List<PacketPlayOutPlayerInfo.PlayerInfoData> listData = new ArrayList<PacketPlayOutPlayerInfo.PlayerInfoData>();
        for (final Object nmsData : (List)this.nms.PacketPlayOutPlayerInfo_PLAYERS.get(nmsPacket)) {
            final Object nmsGamemode = this.nms.PlayerInfoData_GAMEMODE.get(nmsData);
            final PacketPlayOutPlayerInfo.EnumGamemode gamemode = (nmsGamemode == null) ? null : PacketPlayOutPlayerInfo.EnumGamemode.valueOf(nmsGamemode.toString());
            final Object profile = this.nms.PlayerInfoData_PROFILE.get(nmsData);
            final Object nmsComponent = this.nms.PlayerInfoData_LISTNAME.get(nmsData);
            final IChatBaseComponent listName = IChatBaseComponent.fromString(this.componentToString(nmsComponent));
            listData.add(new PacketPlayOutPlayerInfo.PlayerInfoData((String)this.nms.GameProfile_NAME.get(profile), (UUID)this.nms.GameProfile_ID.get(profile), this.nms.GameProfile_PROPERTIES.get(profile), this.nms.PlayerInfoData_PING.getInt(nmsData), gamemode, listName));
        }
        return new PacketPlayOutPlayerInfo(action, listData);
    }
    
    @Override
    public PacketPlayOutScoreboardObjective readObjective(final Object nmsPacket, final ProtocolVersion clientVersion) throws Exception {
        final String objective = (String)this.nms.PacketPlayOutScoreboardObjective_OBJECTIVENAME.get(nmsPacket);
        String displayName;
        if (this.nms.minorVersion >= 13) {
            final Object component = this.nms.PacketPlayOutScoreboardObjective_DISPLAYNAME.get(nmsPacket);
            displayName = ((component == null) ? null : IChatBaseComponent.fromString(this.componentToString(component)).toLegacyText());
        }
        else {
            displayName = (String)this.nms.PacketPlayOutScoreboardObjective_DISPLAYNAME.get(nmsPacket);
        }
        PacketPlayOutScoreboardObjective.EnumScoreboardHealthDisplay renderType = null;
        if (this.nms.PacketPlayOutScoreboardObjective_RENDERTYPE != null) {
            final Object nmsRender = this.nms.PacketPlayOutScoreboardObjective_RENDERTYPE.get(nmsPacket);
            if (nmsRender != null) {
                if (this.nms.minorVersion >= 8) {
                    renderType = PacketPlayOutScoreboardObjective.EnumScoreboardHealthDisplay.valueOf(nmsRender.toString());
                }
                else {
                    renderType = PacketPlayOutScoreboardObjective.EnumScoreboardHealthDisplay.values()[(int)nmsRender];
                }
            }
        }
        final int method = this.nms.PacketPlayOutScoreboardObjective_METHOD.getInt(nmsPacket);
        return new PacketPlayOutScoreboardObjective(method, objective, displayName, renderType);
    }
    
    @Override
    public PacketPlayOutScoreboardDisplayObjective readDisplayObjective(final Object nmsPacket, final ProtocolVersion clientVersion) throws Exception {
        return new PacketPlayOutScoreboardDisplayObjective(this.nms.PacketPlayOutScoreboardDisplayObjective_POSITION.getInt(nmsPacket), (String)this.nms.PacketPlayOutScoreboardDisplayObjective_OBJECTIVENAME.get(nmsPacket));
    }
    
    @Override
    public PacketPlayOutPlayerListHeaderFooter readHeaderFooter(final Object packet, final ProtocolVersion clientVersion) throws Exception {
        return new PacketPlayOutPlayerListHeaderFooter(IChatBaseComponent.fromString(this.componentToString(this.nms.PacketPlayOutPlayerListHeaderFooter_HEADER.get(packet))), IChatBaseComponent.fromString(this.componentToString(this.nms.PacketPlayOutPlayerListHeaderFooter_FOOTER.get(packet))));
    }
    
    private int floor(final double paramDouble) {
        final int i = (int)paramDouble;
        return (paramDouble < i) ? (i - 1) : i;
    }
    
    public Object stringToComponent(final String json) throws Exception {
        if (json == null) {
            return null;
        }
        return this.nms.ChatSerializer_DESERIALIZE.invoke(null, json);
    }
    
    public String componentToString(final Object component) throws Exception {
        if (component == null) {
            return null;
        }
        return (String)this.nms.ChatSerializer_SERIALIZE.invoke(null, component);
    }
}
