// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nms.v1_16_5.network.clientbound;

import java.util.Iterator;
import java.util.List;
import net.minecraft.server.v1_16_R3.PacketPlayOutEntityEquipment;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftItemStack;
import net.minecraft.server.v1_16_R3.EnumItemSlot;
import com.mojang.datafixers.util.Pair;
import java.util.ArrayList;
import net.minecraft.server.v1_16_R3.Packet;
import org.bukkit.inventory.ItemStack;
import org.by1337.blib.world.entity.BEquipmentSlot;
import java.util.Map;
import org.by1337.blib.network.clientbound.entity.PacketSetEquipment;
import org.by1337.blib.nms.v1_16_5.network.PacketImpl165;

public class PacketSetEquipmentImpl165 extends PacketImpl165 implements PacketSetEquipment
{
    private int entityId;
    private Map<BEquipmentSlot, ItemStack> slots;
    
    public PacketSetEquipmentImpl165(final int entityId, final Map<BEquipmentSlot, ItemStack> slots) {
        this.entityId = entityId;
        this.slots = slots;
    }
    
    @Override
    protected net.minecraft.server.v1_16_R3.Packet<?> create() {
        final List<Pair<EnumItemSlot, net.minecraft.server.v1_16_R3.ItemStack>> list = new ArrayList<Pair<EnumItemSlot, net.minecraft.server.v1_16_R3.ItemStack>>();
        for (final Map.Entry<BEquipmentSlot, ItemStack> entry : this.slots.entrySet()) {
            final List<Pair<EnumItemSlot, net.minecraft.server.v1_16_R3.ItemStack>> list2 = list;
            list2.add((Pair<EnumItemSlot, net.minecraft.server.v1_16_R3.ItemStack>)new Pair((Object)switch (entry.getKey()) {
                case MAINHAND -> EnumItemSlot.MAINHAND;
                case OFFHAND -> EnumItemSlot.OFFHAND;
                case FEET -> EnumItemSlot.FEET;
                case LEGS -> EnumItemSlot.LEGS;
                case CHEST -> EnumItemSlot.CHEST;
                case HEAD -> EnumItemSlot.HEAD;
                default -> throw new IncompatibleClassChangeError();
            }, (Object)CraftItemStack.asNMSCopy((ItemStack)entry.getValue())));
        }
        return (net.minecraft.server.v1_16_R3.Packet<?>)new PacketPlayOutEntityEquipment(this.entityId, (List)list);
    }
    
    @Override
    public int getEntityId() {
        return this.entityId;
    }
    
    @Override
    public void setEntityId(final int entityId) {
        this.entityId = entityId;
    }
    
    @Override
    public Map<BEquipmentSlot, ItemStack> getSlots() {
        return this.slots;
    }
    
    @Override
    public void setSlots(final Map<BEquipmentSlot, ItemStack> slots) {
        this.slots = slots;
    }
}
