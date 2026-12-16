// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.flying;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.vector.Vector3d;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketInFlying extends WrappedPacket
{
    private static String Vulcan_k;
    private static final long b;
    
    public WrappedPacketInFlying(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    @Deprecated
    public double Vulcan_J(final Object[] array) {
        return this.readDouble(0);
    }
    
    @Deprecated
    @Override
    public void Vulcan_c(final Object[] array) {
        this.writeDouble(0, (double)array[0]);
    }
    
    @Deprecated
    public double Vulcan_X(final Object[] array) {
        return this.readDouble(1);
    }
    
    @Deprecated
    public void Vulcan_s(final Object[] array) {
        this.writeDouble(1, (double)array[0]);
    }
    
    @Deprecated
    public double Vulcan__(final Object[] array) {
        return this.readDouble(2);
    }
    
    @Deprecated
    public void Vulcan_G(final Object[] array) {
        this.writeDouble(2, (double)array[0]);
    }
    
    @Deprecated
    public boolean Vulcan_z(final Object[] array) {
        return this.readBoolean(1);
    }
    
    @Deprecated
    public void Vulcan_n(final Object[] array) {
        this.writeBoolean(1, (boolean)array[0]);
    }
    
    @Deprecated
    public boolean Vulcan_M(final Object[] array) {
        return this.readBoolean(2);
    }
    
    @Deprecated
    public void Vulcan_K(final Object[] array) {
        this.writeBoolean(2, (boolean)array[0]);
    }
    
    @Deprecated
    public boolean Vulcan_l(final Object[] array) {
        return this.readBoolean(1);
    }
    
    @Deprecated
    public void Vulcan_X(final Object[] array) {
        this.writeBoolean(1, (boolean)array[0]);
    }
    
    @Deprecated
    public boolean Vulcan_B(final Object[] array) {
        return this.readBoolean(2);
    }
    
    @Deprecated
    public void Vulcan_r(final Object[] array) {
        this.writeBoolean(2, (boolean)array[0]);
    }
    
    public Vector3d Vulcan_T(final Object[] array) {
        final long n = WrappedPacketInFlying.b ^ (long)array[0];
        Vulcan_f();
        Vector3d vector3d;
        try {
            vector3d = new Vector3d(this.readDouble(0), this.readDouble(1), this.readDouble(2));
            if (AbstractCheck.Vulcan_U() == 0) {
                Vulcan_k("ctrRqc");
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return vector3d;
    }
    
    public void Vulcan_x(final Object[] array) {
        final Vector3d vector3d = (Vector3d)array[0];
        final long n = WrappedPacketInFlying.b ^ (long)array[1];
        final String vulcan_f = Vulcan_f();
        this.writeDouble(0, vector3d.x);
        final String s = vulcan_f;
        this.writeDouble(1, vector3d.y);
        this.writeDouble(2, vector3d.z);
        if (s == null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
    }
    
    public float Vulcan_L(final Object[] array) {
        return this.readFloat(0);
    }
    
    public void Vulcan_f(final Object[] array) {
        this.writeFloat(0, (float)array[0]);
    }
    
    public float Vulcan_d(final Object[] array) {
        return this.readFloat(1);
    }
    
    public void Vulcan_v(final Object[] array) {
        this.writeFloat(1, (float)array[0]);
    }
    
    public boolean Vulcan_j(final Object[] array) {
        return this.readBoolean(0);
    }
    
    public void Vulcan_d(final Object[] array) {
        this.writeBoolean(0, (boolean)array[0]);
    }
    
    public boolean Vulcan_m(final Object[] array) {
        return this.readBoolean(1);
    }
    
    public void Vulcan_b(final Object[] array) {
        this.writeBoolean(1, (boolean)array[0]);
    }
    
    public boolean Vulcan_E(final Object[] array) {
        return this.readBoolean(2);
    }
    
    public void Vulcan_R(final Object[] array) {
        this.writeBoolean(2, (boolean)array[0]);
    }
    
    public static void Vulcan_k(final String vulcan_k) {
        WrappedPacketInFlying.Vulcan_k = vulcan_k;
    }
    
    public static String Vulcan_f() {
        return WrappedPacketInFlying.Vulcan_k;
    }
    
    static {
        b = Vulcan_a.a(-2819533144674945666L, 3151419704671606722L, MethodHandles.lookup().lookupClass()).a(133972857789251L);
        if (Vulcan_f() == null) {
            Vulcan_k("hJx9cb");
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
