// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.transaction;

import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Client;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public final class WrappedPacketInTransaction extends WrappedPacket
{
    private static String[] Vulcan_p;
    
    public WrappedPacketInTransaction(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public int Vulcan_G(final Object[] array) {
        return this.readInt(0);
    }
    
    public void Vulcan_d(final Object[] array) {
        this.writeInt(0, (int)array[0]);
    }
    
    public short Vulcan_g(final Object[] array) {
        return this.readShort(0);
    }
    
    public void Vulcan_o(final Object[] array) {
        this.writeShort(0, (short)(int)array[0]);
    }
    
    public boolean Vulcan_t(final Object[] array) {
        return this.readBoolean(0);
    }
    
    public void Vulcan_y(final Object[] array) {
        this.writeBoolean(0, (boolean)array[0]);
    }
    
    @Override
    public boolean Vulcan_n(final Object[] array) {
        ((Long)array[0]).longValue();
        try {
            if (PacketTypeClasses$Play$Client.TRANSACTION != null) {
                return true;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return false;
    }
    
    public static void Vulcan_f(final String[] vulcan_p) {
        WrappedPacketInTransaction.Vulcan_p = vulcan_p;
    }
    
    public static String[] Vulcan_X() {
        return WrappedPacketInTransaction.Vulcan_p;
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
    
    static {
        if (Vulcan_X() == null) {
            Vulcan_f(new String[3]);
        }
    }
}
