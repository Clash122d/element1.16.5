// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.steervehicle;

import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketInSteerVehicle extends WrappedPacket
{
    private static String[] Vulcan_K;
    
    public WrappedPacketInSteerVehicle(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public float Vulcan_i(final Object[] array) {
        return this.readFloat(0);
    }
    
    public void Vulcan_h(final Object[] array) {
        this.writeFloat(0, (float)array[0]);
    }
    
    public float Vulcan_C(final Object[] array) {
        return this.readFloat(1);
    }
    
    public void Vulcan_j(final Object[] array) {
        this.writeFloat(1, (float)array[0]);
    }
    
    public boolean Vulcan_o(final Object[] array) {
        return this.readBoolean(0);
    }
    
    public void Vulcan_i(final Object[] array) {
        this.writeBoolean(0, (boolean)array[0]);
    }
    
    public boolean Vulcan_W(final Object[] array) {
        return this.readBoolean(1);
    }
    
    @Override
    public void Vulcan_c(final Object[] array) {
        this.writeBoolean(1, (boolean)array[0]);
    }
    
    public static void Vulcan_L(final String[] vulcan_K) {
        WrappedPacketInSteerVehicle.Vulcan_K = vulcan_K;
    }
    
    public static String[] Vulcan_Q() {
        return WrappedPacketInSteerVehicle.Vulcan_K;
    }
    
    static {
        if (Vulcan_Q() != null) {
            Vulcan_L(new String[3]);
        }
    }
}
