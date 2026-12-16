// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.npc.packet;

import io.github.gonalez.znpcs.utility.Utils;
import java.util.Iterator;
import java.lang.reflect.Constructor;
import java.util.Map;
import com.google.common.collect.ImmutableList;
import io.github.gonalez.znpcs.npc.NPC;
import io.github.gonalez.znpcs.cache.CacheRegistry;
import java.lang.reflect.Method;
import org.bukkit.inventory.ItemStack;
import io.github.gonalez.znpcs.npc.ItemSlot;

public class PacketV9 extends PacketV8
{
    @Override
    public int version() {
        return 9;
    }
    
    @Override
    public Object convertItemStack(final int entityId, final ItemSlot itemSlot, final ItemStack itemStack) throws ReflectiveOperationException {
        return CacheRegistry.AS_NMS_COPY_METHOD.load().invoke(CacheRegistry.CRAFT_ITEM_STACK_CLASS, itemStack);
    }
    
    @Override
    public ImmutableList<Object> getEquipPackets(final NPC npc) throws ReflectiveOperationException {
        final ImmutableList.Builder<Object> builder = (ImmutableList.Builder<Object>)ImmutableList.builder();
        for (final Map.Entry<ItemSlot, ItemStack> stackEntry : npc.getNpcPojo().getNpcEquip().entrySet()) {
            builder.add(CacheRegistry.PACKET_PLAY_OUT_ENTITY_EQUIPMENT_CONSTRUCTOR_NEWEST_OLD.load().newInstance(npc.getEntityID(), this.getItemSlot(stackEntry.getKey().getSlot()), this.convertItemStack(npc.getEntityID(), stackEntry.getKey(), stackEntry.getValue())));
        }
        return (ImmutableList<Object>)builder.build();
    }
    
    @Override
    public void updateGlowPacket(final NPC npc, final Object packet) throws ReflectiveOperationException {
        final Object enumChatString = CacheRegistry.ENUM_CHAT_TO_STRING_METHOD.load().invoke(npc.getGlowColor(), new Object[0]);
        if (Utils.BUKKIT_VERSION > 12) {
            Utils.setValue(packet, npc.getGlowColor(), CacheRegistry.ENUM_CHAT_CLASS);
            Utils.setValue(packet, "c", CacheRegistry.I_CHAT_BASE_COMPONENT_A_CONSTRUCTOR.load().newInstance(enumChatString));
        }
        else {
            Utils.setValue(packet, "g", CacheRegistry.GET_ENUM_CHAT_ID_METHOD.load().invoke(npc.getGlowColor(), new Object[0]));
            Utils.setValue(packet, "c", enumChatString);
        }
    }
    
    @Override
    public boolean allowGlowColor() {
        return true;
    }
}
