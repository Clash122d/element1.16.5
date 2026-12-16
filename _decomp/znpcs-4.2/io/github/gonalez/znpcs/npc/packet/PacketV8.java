// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.npc.packet;

import java.util.Iterator;
import java.util.Map;
import com.google.common.collect.ImmutableList;
import io.github.gonalez.znpcs.npc.NPC;
import org.bukkit.inventory.ItemStack;
import io.github.gonalez.znpcs.npc.ItemSlot;
import org.bukkit.Bukkit;
import java.lang.reflect.Method;
import io.github.gonalez.znpcs.cache.CacheRegistry;
import java.lang.reflect.Constructor;
import io.github.gonalez.znpcs.utility.Utils;
import com.mojang.authlib.GameProfile;

public class PacketV8 implements Packet
{
    @Override
    public int version() {
        return 8;
    }
    
    @Override
    public Object getPlayerPacket(final Object nmsWorld, final GameProfile gameProfile) throws ReflectiveOperationException {
        final Constructor<?> constructor = (Utils.BUKKIT_VERSION > 13) ? CacheRegistry.PLAYER_INTERACT_MANAGER_NEW_CONSTRUCTOR.load() : CacheRegistry.PLAYER_INTERACT_MANAGER_OLD_CONSTRUCTOR.load();
        return CacheRegistry.PLAYER_CONSTRUCTOR_OLD.load().newInstance(CacheRegistry.GET_SERVER_METHOD.load().invoke(Bukkit.getServer(), new Object[0]), nmsWorld, gameProfile, constructor.newInstance(nmsWorld));
    }
    
    @Override
    public Object getSpawnPacket(final Object nmsEntity, final boolean isPlayer) throws ReflectiveOperationException {
        return isPlayer ? CacheRegistry.PACKET_PLAY_OUT_NAMED_ENTITY_CONSTRUCTOR.load().newInstance(nmsEntity) : CacheRegistry.PACKET_PLAY_OUT_SPAWN_ENTITY_CONSTRUCTOR.load().newInstance(nmsEntity);
    }
    
    @Override
    public Object convertItemStack(final int entityId, final ItemSlot itemSlot, final ItemStack itemStack) throws ReflectiveOperationException {
        return CacheRegistry.PACKET_PLAY_OUT_ENTITY_EQUIPMENT_CONSTRUCTOR_OLD.load().newInstance(entityId, itemSlot.getSlotOld(), CacheRegistry.AS_NMS_COPY_METHOD.load().invoke(CacheRegistry.CRAFT_ITEM_STACK_CLASS, itemStack));
    }
    
    @Override
    public Object getClickType(final Object interactPacket) throws ReflectiveOperationException {
        return Utils.getValue(interactPacket, "action");
    }
    
    @Override
    public Object getMetadataPacket(final int entityId, final Object nmsEntity) throws ReflectiveOperationException {
        final Object dataWatcher = CacheRegistry.GET_DATA_WATCHER_METHOD.load().invoke(nmsEntity, new Object[0]);
        try {
            return CacheRegistry.PACKET_PLAY_OUT_ENTITY_META_DATA_CONSTRUCTOR.load().newInstance(entityId, dataWatcher, true);
        }
        catch (final Exception e2) {
            return CacheRegistry.PACKET_PLAY_OUT_ENTITY_META_DATA_CONSTRUCTOR_V1.load().newInstance(entityId, CacheRegistry.GET_DATAWATCHER_B_LIST.load().invoke(dataWatcher, new Object[0]));
        }
    }
    
    @Override
    public Object getHologramSpawnPacket(final Object armorStand) throws ReflectiveOperationException {
        return CacheRegistry.PACKET_PLAY_OUT_SPAWN_ENTITY_CONSTRUCTOR.load().newInstance(armorStand);
    }
    
    @Override
    public ImmutableList<Object> getEquipPackets(final NPC npc) throws ReflectiveOperationException {
        final ImmutableList.Builder<Object> builder = (ImmutableList.Builder<Object>)ImmutableList.builder();
        for (final Map.Entry<ItemSlot, ItemStack> stackEntry : npc.getNpcPojo().getNpcEquip().entrySet()) {
            builder.add(CacheRegistry.PACKET_PLAY_OUT_ENTITY_EQUIPMENT_CONSTRUCTOR_OLD.load().newInstance(npc.getEntityID(), stackEntry.getKey().getSlotOld(), this.convertItemStack(npc.getEntityID(), stackEntry.getKey(), stackEntry.getValue())));
        }
        return (ImmutableList<Object>)builder.build();
    }
    
    @Override
    public void updateGlowPacket(final NPC npc, final Object packet) throws ReflectiveOperationException {
        throw new IllegalStateException("Glow color is not supported for 1.8 version.");
    }
    
    @Override
    public boolean allowGlowColor() {
        return false;
    }
}
