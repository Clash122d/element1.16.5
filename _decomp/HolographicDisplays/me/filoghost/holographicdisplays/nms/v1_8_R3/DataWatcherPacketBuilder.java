// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.nms.v1_8_R3;

import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftItemStack;
import org.bukkit.inventory.ItemStack;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Strings;

abstract class DataWatcherPacketBuilder<T>
{
    private static final int MAX_CUSTOM_NAME_LENGTH = 5000;
    private final PacketByteBuffer packetByteBuffer;
    
    DataWatcherPacketBuilder(final PacketByteBuffer packetByteBuffer) {
        this.packetByteBuffer = packetByteBuffer;
    }
    
    DataWatcherPacketBuilder<T> setInvisible() {
        this.packetByteBuffer.writeDataWatcherEntry(DataWatcherKey.ENTITY_STATUS, (Byte)32);
        return this;
    }
    
    DataWatcherPacketBuilder<T> setArmorStandMarker() {
        this.setInvisible();
        this.packetByteBuffer.writeDataWatcherEntry(DataWatcherKey.ARMOR_STAND_STATUS, (Byte)27);
        return this;
    }
    
    DataWatcherPacketBuilder<T> setCustomName(String customName) {
        if (customName == null) {
            customName = "";
        }
        this.packetByteBuffer.writeDataWatcherEntry(DataWatcherKey.CUSTOM_NAME, Strings.truncate(customName, 5000));
        this.packetByteBuffer.writeDataWatcherEntry(DataWatcherKey.CUSTOM_NAME_VISIBILITY, (byte)(Strings.isEmpty(customName) ? 0 : 1));
        return this;
    }
    
    DataWatcherPacketBuilder<T> setItemStack(final ItemStack itemStack) {
        this.packetByteBuffer.writeDataWatcherEntry(DataWatcherKey.ITEM_STACK, CraftItemStack.asNMSCopy(itemStack));
        return this;
    }
    
    DataWatcherPacketBuilder<T> setSlimeSmall() {
        this.packetByteBuffer.writeDataWatcherEntry(DataWatcherKey.SLIME_SIZE, (Byte)1);
        return this;
    }
    
    T build() {
        this.packetByteBuffer.writeDataWatcherEntriesEnd();
        return this.createPacket(this.packetByteBuffer);
    }
    
    abstract T createPacket(final PacketByteBuffer p0);
}
