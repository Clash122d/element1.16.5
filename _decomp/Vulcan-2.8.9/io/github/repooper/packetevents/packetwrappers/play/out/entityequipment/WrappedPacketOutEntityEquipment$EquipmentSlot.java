// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.entityequipment;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import ac.vulcan.anticheat.Vulcan_Qh;

public enum WrappedPacketOutEntityEquipment$EquipmentSlot
{
    public static final WrappedPacketOutEntityEquipment$EquipmentSlot MAINHAND;
    public static final WrappedPacketOutEntityEquipment$EquipmentSlot OFFHAND;
    public static final WrappedPacketOutEntityEquipment$EquipmentSlot BOOTS;
    public static final WrappedPacketOutEntityEquipment$EquipmentSlot LEGGINGS;
    public static final WrappedPacketOutEntityEquipment$EquipmentSlot CHESTPLATE;
    public static final WrappedPacketOutEntityEquipment$EquipmentSlot HELMET;
    public byte id;
    private static final WrappedPacketOutEntityEquipment$EquipmentSlot[] $VALUES;
    private static String Vulcan_a;
    private static final long a;
    
    private WrappedPacketOutEntityEquipment$EquipmentSlot(final String name, final int ordinal) {
    }
    
    @Vulcan_Qh
    public static WrappedPacketOutEntityEquipment$EquipmentSlot Vulcan_b(final byte b) {
        final long n = WrappedPacketOutEntityEquipment$EquipmentSlot.a ^ 0x1A253239425EL;
        final WrappedPacketOutEntityEquipment$EquipmentSlot[] values = values();
        final String vulcan_u = Vulcan_u();
        final int length = values.length;
        int i = 0;
        final String s = vulcan_u;
        while (i < length) {
            final WrappedPacketOutEntityEquipment$EquipmentSlot wrappedPacketOutEntityEquipment$EquipmentSlot = values[i];
            Label_0069: {
                Label_0066: {
                    try {
                        if (s != null) {
                            break Label_0069;
                        }
                        final WrappedPacketOutEntityEquipment$EquipmentSlot wrappedPacketOutEntityEquipment$EquipmentSlot2 = wrappedPacketOutEntityEquipment$EquipmentSlot;
                        final byte b2 = wrappedPacketOutEntityEquipment$EquipmentSlot2.id;
                        final byte b3 = b;
                        if (b2 == b3) {
                            return wrappedPacketOutEntityEquipment$EquipmentSlot;
                        }
                        break Label_0066;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        final WrappedPacketOutEntityEquipment$EquipmentSlot wrappedPacketOutEntityEquipment$EquipmentSlot2 = wrappedPacketOutEntityEquipment$EquipmentSlot;
                        final byte b2 = wrappedPacketOutEntityEquipment$EquipmentSlot2.id;
                        final byte b3 = b;
                        if (b2 == b3) {
                            return wrappedPacketOutEntityEquipment$EquipmentSlot;
                        }
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                ++i;
            }
            if (s != null) {
                break;
            }
        }
        return null;
    }
    
    public byte Vulcan_n() {
        return this.id;
    }
    
    static {
        a = me.frep.vulcan.spigot.Vulcan_a.a(6991279612092827201L, 5828264301704720361L, MethodHandles.lookup().lookupClass()).a(246559582155831L);
        MAINHAND = new WrappedPacketOutEntityEquipment$EquipmentSlot("MAINHAND", 0);
        OFFHAND = new WrappedPacketOutEntityEquipment$EquipmentSlot("OFFHAND", 1);
        final String s = null;
        BOOTS = new WrappedPacketOutEntityEquipment$EquipmentSlot("BOOTS", 2);
        LEGGINGS = new WrappedPacketOutEntityEquipment$EquipmentSlot("LEGGINGS", 3);
        CHESTPLATE = new WrappedPacketOutEntityEquipment$EquipmentSlot("CHESTPLATE", 4);
        HELMET = new WrappedPacketOutEntityEquipment$EquipmentSlot("HELMET", 5);
        $VALUES = new WrappedPacketOutEntityEquipment$EquipmentSlot[] { WrappedPacketOutEntityEquipment$EquipmentSlot.MAINHAND, WrappedPacketOutEntityEquipment$EquipmentSlot.OFFHAND, WrappedPacketOutEntityEquipment$EquipmentSlot.BOOTS, WrappedPacketOutEntityEquipment$EquipmentSlot.LEGGINGS, WrappedPacketOutEntityEquipment$EquipmentSlot.CHESTPLATE, WrappedPacketOutEntityEquipment$EquipmentSlot.HELMET };
        Vulcan_X(s);
    }
    
    public static void Vulcan_X(final String vulcan_a) {
        WrappedPacketOutEntityEquipment$EquipmentSlot.Vulcan_a = vulcan_a;
    }
    
    public static String Vulcan_u() {
        return WrappedPacketOutEntityEquipment$EquipmentSlot.Vulcan_a;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
