// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.vehiclemove;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.vector.Vector3d;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketInVehicleMove extends WrappedPacket
{
    private static int[] Vulcan_v;
    private static final long b;
    
    public WrappedPacketInVehicleMove(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public Vector3d Vulcan_b(final Object[] array) {
        final long n = WrappedPacketInVehicleMove.b ^ (long)array[0];
        Vulcan_t();
        Vector3d vector3d;
        try {
            vector3d = new Vector3d(this.readDouble(0), this.readDouble(1), this.readDouble(2));
            if (AbstractCheck.Vulcan_K() != 0) {
                Vulcan_X(new int[5]);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return vector3d;
    }
    
    public void Vulcan_Z(final Object[] array) {
        final Vector3d vector3d = (Vector3d)array[0];
        final long n = WrappedPacketInVehicleMove.b ^ (long)array[1];
        this.writeDouble(0, vector3d.x);
        final int[] vulcan_t = Vulcan_t();
        this.writeDouble(1, vector3d.y);
        final int[] array2 = vulcan_t;
        this.writeDouble(2, vector3d.z);
        if (array2 == null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
    }
    
    @Deprecated
    public double Vulcan_F(final Object[] array) {
        return this.readDouble(0);
    }
    
    @Deprecated
    public void Vulcan_V(final Object[] array) {
        this.writeDouble(0, (double)array[0]);
    }
    
    @Deprecated
    public double Vulcan_a(final Object[] array) {
        return this.readDouble(1);
    }
    
    @Deprecated
    public void Vulcan_C(final Object[] array) {
        this.writeDouble(1, (double)array[0]);
    }
    
    @Deprecated
    public double Vulcan_m(final Object[] array) {
        return this.readDouble(2);
    }
    
    @Deprecated
    public void Vulcan_y(final Object[] array) {
        this.writeDouble(2, (double)array[0]);
    }
    
    public float Vulcan_l(final Object[] array) {
        return this.readFloat(0);
    }
    
    public void Vulcan_Q(final Object[] array) {
        this.writeFloat(0, (float)array[0]);
    }
    
    public float Vulcan_m(final Object[] array) {
        return this.readFloat(1);
    }
    
    @Override
    public void Vulcan_c(final Object[] array) {
        this.writeFloat(1, (float)array[0]);
    }
    
    public static void Vulcan_X(final int[] vulcan_v) {
        WrappedPacketInVehicleMove.Vulcan_v = vulcan_v;
    }
    
    public static int[] Vulcan_t() {
        return WrappedPacketInVehicleMove.Vulcan_v;
    }
    
    static {
        b = Vulcan_a.a(-5866375156084635888L, -7097677283205637776L, MethodHandles.lookup().lookupClass()).a(53566419996044L);
        if (Vulcan_t() == null) {
            Vulcan_X(new int[2]);
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
