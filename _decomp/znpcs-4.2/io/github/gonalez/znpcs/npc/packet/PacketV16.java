// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.npc.packet;

import java.util.Iterator;
import java.util.List;
import io.github.gonalez.znpcs.cache.CacheRegistry;
import java.lang.reflect.Constructor;
import com.mojang.datafixers.util.Pair;
import org.bukkit.inventory.ItemStack;
import java.util.Map;
import com.google.common.collect.Lists;
import io.github.gonalez.znpcs.npc.ItemSlot;
import com.google.common.collect.ImmutableList;
import io.github.gonalez.znpcs.npc.NPC;

public class PacketV16 extends PacketV9
{
    @Override
    public int version() {
        return 16;
    }
    
    @Override
    public ImmutableList<Object> getEquipPackets(final NPC npc) throws ReflectiveOperationException {
        final List<Pair<?, ?>> pairs = Lists.newArrayListWithCapacity(ItemSlot.values().length);
        for (final Map.Entry<ItemSlot, ItemStack> entry : npc.getNpcPojo().getNpcEquip().entrySet()) {
            pairs.add((Pair<?, ?>)new Pair(this.getItemSlot(entry.getKey().getSlot()), this.convertItemStack(npc.getEntityID(), entry.getKey(), entry.getValue())));
        }
        return (ImmutableList<Object>)ImmutableList.of(CacheRegistry.PACKET_PLAY_OUT_ENTITY_EQUIPMENT_CONSTRUCTOR_V1.load().newInstance(npc.getEntityID(), pairs));
    }
}
