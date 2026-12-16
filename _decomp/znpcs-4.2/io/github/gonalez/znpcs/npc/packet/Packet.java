// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.npc.packet;

import io.github.gonalez.znpcs.npc.FunctionFactory;
import io.github.gonalez.znpcs.npc.NPCType;
import java.util.Collection;
import io.github.gonalez.znpcs.utility.ReflectionUtils;
import io.github.gonalez.znpcs.utility.Utils;
import com.google.common.collect.ImmutableList;
import io.github.gonalez.znpcs.npc.NPC;
import java.lang.reflect.Method;
import java.util.Collections;
import io.github.gonalez.znpcs.cache.CacheRegistry;
import java.lang.reflect.Constructor;
import org.bukkit.inventory.ItemStack;
import io.github.gonalez.znpcs.npc.ItemSlot;
import com.mojang.authlib.GameProfile;

public interface Packet
{
    int version();
    
    @PacketValue(keyName = "playerPacket")
    Object getPlayerPacket(final Object p0, final GameProfile p1) throws ReflectiveOperationException;
    
    @PacketValue(keyName = "spawnPacket")
    Object getSpawnPacket(final Object p0, final boolean p1) throws ReflectiveOperationException;
    
    Object convertItemStack(final int p0, final ItemSlot p1, final ItemStack p2) throws ReflectiveOperationException;
    
    Object getClickType(final Object p0) throws ReflectiveOperationException;
    
    Object getMetadataPacket(final int p0, final Object p1) throws ReflectiveOperationException;
    
    @PacketValue(keyName = "hologramSpawnPacket", valueType = ValueType.ARGUMENTS)
    Object getHologramSpawnPacket(final Object p0) throws ReflectiveOperationException;
    
    @PacketValue(keyName = "destroyPacket", valueType = ValueType.ARGUMENTS)
    default Object getDestroyPacket(final int entityId) throws ReflectiveOperationException {
        return CacheRegistry.PACKET_PLAY_OUT_ENTITY_DESTROY_CONSTRUCTOR.load().newInstance(CacheRegistry.PACKET_PLAY_OUT_ENTITY_DESTROY_CONSTRUCTOR.load().getParameterTypes()[0].isArray() ? new int[] { entityId } : Integer.valueOf(entityId));
    }
    
    @PacketValue(keyName = "enumSlot", valueType = ValueType.ARGUMENTS)
    default Object getItemSlot(final int slot) {
        return CacheRegistry.ENUM_ITEM_SLOT.getEnumConstants()[slot];
    }
    
    @PacketValue(keyName = "removeTab")
    default Object getTabRemovePacket(final Object nmsEntity) throws ReflectiveOperationException {
        try {
            return CacheRegistry.PACKET_PLAY_OUT_PLAYER_INFO_CONSTRUCTOR.load().newInstance(CacheRegistry.REMOVE_PLAYER_FIELD.load(), Collections.singletonList(nmsEntity));
        }
        catch (final Throwable throwable) {
            final boolean useOldMethod = CacheRegistry.PACKET_PLAY_OUT_PLAYER_INFO_REMOVE_CLASS != null;
            if (useOldMethod) {
                return CacheRegistry.PACKET_PLAY_OUT_PLAYER_INFO_REMOVE_CONSTRUCTOR.load().newInstance(Collections.singletonList(CacheRegistry.GET_UNIQUE_ID_METHOD.load().invoke(nmsEntity, new Object[0])));
            }
            return CacheRegistry.PACKET_PLAY_OUT_PLAYER_INFO_CONSTRUCTOR.load().newInstance(CacheRegistry.REMOVE_PLAYER_FIELD.load(), nmsEntity);
        }
    }
    
    @PacketValue(keyName = "equipPackets")
    ImmutableList<Object> getEquipPackets(final NPC p0) throws ReflectiveOperationException;
    
    @PacketValue(keyName = "scoreboardPackets")
    default ImmutableList<Object> updateScoreboard(final NPC npc) throws ReflectiveOperationException {
        final ImmutableList.Builder<Object> builder = (ImmutableList.Builder<Object>)ImmutableList.builder();
        final boolean isVersion17 = Utils.BUKKIT_VERSION > 16;
        final boolean isVersion18 = Utils.BUKKIT_VERSION > 8;
        Object scoreboardTeamPacket = isVersion17 ? CacheRegistry.SCOREBOARD_TEAM_CONSTRUCTOR.load().newInstance(null, npc.getGameProfile().getName()) : CacheRegistry.PACKET_PLAY_OUT_SCOREBOARD_TEAM_CONSTRUCTOR_OLD.load().newInstance(new Object[0]);
        if (!isVersion17) {
            Utils.setValue(scoreboardTeamPacket, "a", npc.getGameProfile().getName());
            Utils.setValue(scoreboardTeamPacket, isVersion18 ? "i" : "h", 1);
        }
        builder.add(isVersion17 ? CacheRegistry.PACKET_PLAY_OUT_SCOREBOARD_TEAM_CREATE_V1.load().invoke(null, scoreboardTeamPacket) : scoreboardTeamPacket);
        if (isVersion17) {
            scoreboardTeamPacket = CacheRegistry.SCOREBOARD_TEAM_CONSTRUCTOR.load().newInstance(null, npc.getGameProfile().getName());
            if (Utils.BUKKIT_VERSION > 17) {
                Utils.setValue(scoreboardTeamPacket, "d", npc.getGameProfile().getName());
                ReflectionUtils.findFieldForClassAndSet(scoreboardTeamPacket, CacheRegistry.ENUM_TAG_VISIBILITY, CacheRegistry.ENUM_TAG_VISIBILITY_NEVER_FIELD.load());
                Utils.setValue(scoreboardTeamPacket, "m", CacheRegistry.ENUM_CHAT_FORMAT_FIND.load().invoke(null, "DARK_GRAY"));
            }
            else {
                Utils.setValue(scoreboardTeamPacket, "e", npc.getGameProfile().getName());
                Utils.setValue(scoreboardTeamPacket, "l", CacheRegistry.ENUM_TAG_VISIBILITY_NEVER_FIELD.load());
            }
        }
        else {
            scoreboardTeamPacket = CacheRegistry.PACKET_PLAY_OUT_SCOREBOARD_TEAM_CONSTRUCTOR_OLD.load().newInstance(new Object[0]);
            Utils.setValue(scoreboardTeamPacket, "a", npc.getGameProfile().getName());
            Utils.setValue(scoreboardTeamPacket, "e", "never");
            Utils.setValue(scoreboardTeamPacket, isVersion18 ? "i" : "h", 0);
        }
        final Collection<String> collection = (Collection<String>)(isVersion17 ? CacheRegistry.SCOREBOARD_PLAYER_LIST.load().invoke(scoreboardTeamPacket, new Object[0]) : Utils.getValue(scoreboardTeamPacket, isVersion18 ? "h" : "g"));
        if (npc.getNpcPojo().getNpcType() == NPCType.PLAYER) {
            collection.add(npc.getGameProfile().getName());
        }
        else {
            collection.add(npc.getUUID().toString());
        }
        if (this.allowGlowColor() && FunctionFactory.isTrue(npc, "glow")) {
            this.updateGlowPacket(npc, scoreboardTeamPacket);
        }
        builder.add(isVersion17 ? CacheRegistry.PACKET_PLAY_OUT_SCOREBOARD_TEAM_CREATE.load().invoke(null, scoreboardTeamPacket, Boolean.TRUE) : scoreboardTeamPacket);
        return (ImmutableList<Object>)builder.build();
    }
    
    void updateGlowPacket(final NPC p0, final Object p1) throws ReflectiveOperationException;
    
    boolean allowGlowColor();
    
    default void update(final PacketCache packetCache) throws ReflectiveOperationException {
        packetCache.flushCache("scoreboardPackets");
    }
}
