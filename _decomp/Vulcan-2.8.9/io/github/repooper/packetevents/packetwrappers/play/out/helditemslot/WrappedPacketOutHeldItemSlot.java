// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.helditemslot;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Server;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketOutHeldItemSlot extends WrappedPacket implements SendableWrapper
{
    private static Constructor packetConstructor;
    private int slot;
    private static int[] Vulcan_M;
    private static final long b;
    
    public WrappedPacketOutHeldItemSlot(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutHeldItemSlot(final int slot) {
        final long n = WrappedPacketOutHeldItemSlot.b ^ 0x7727D7F31EEL;
        Vulcan_f();
        this.slot = slot;
        try {
            if (AbstractCheck.Vulcan_U() == 0) {
                Vulcan_m(new int[2]);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        ((Long)array[0]).longValue();
        try {
            WrappedPacketOutHeldItemSlot.packetConstructor = PacketTypeClasses$Play$Server.HELD_ITEM_SLOT.getConstructor(Integer.TYPE);
        }
        catch (final NoSuchMethodException ex) {
            ex.printStackTrace();
        }
    }
    
    public int Vulcan_Y(final Object[] array) {
        final long n = WrappedPacketOutHeldItemSlot.b ^ (long)array[0];
        final int[] vulcan_f = Vulcan_f();
        Label_0042: {
            try {
                final WrappedPacketOutHeldItemSlot wrappedPacketOutHeldItemSlot = this;
                if (vulcan_f == null) {
                    return wrappedPacketOutHeldItemSlot.readInt(0);
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket == null) {
                    break Label_0042;
                }
                break Label_0042;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket == null) {
                    return this.slot;
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutHeldItemSlot wrappedPacketOutHeldItemSlot = this;
        return wrappedPacketOutHeldItemSlot.readInt(0);
    }
    
    @Override
    public Object asNMSPacket() {
        final long n = WrappedPacketOutHeldItemSlot.b ^ 0x3F83ECD0224AL;
        final int[] vulcan_f = Vulcan_f();
        final Object instance = WrappedPacketOutHeldItemSlot.packetConstructor.newInstance(this.slot);
        if (vulcan_f == null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
        return instance;
    }
    
    public static void Vulcan_m(final int[] vulcan_M) {
        WrappedPacketOutHeldItemSlot.Vulcan_M = vulcan_M;
    }
    
    public static int[] Vulcan_f() {
        return WrappedPacketOutHeldItemSlot.Vulcan_M;
    }
    
    static {
        b = Vulcan_a.a(-947365614439202646L, -7804902735506310528L, MethodHandles.lookup().lookupClass()).a(207395825635090L);
        if (Vulcan_f() == null) {
            Vulcan_m(new int[3]);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
