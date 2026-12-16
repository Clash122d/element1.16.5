// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.mount;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.PacketEvents;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Server;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import me.frep.vulcan.spigot.check.AbstractCheck;
import org.bukkit.entity.Entity;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.api.helper.WrappedPacketEntityAbstraction;

public class WrappedPacketOutMount extends WrappedPacketEntityAbstraction implements SendableWrapper
{
    private static boolean v_1_17;
    private static Constructor packetConstructor;
    private int[] passengerIDs;
    private static String[] Vulcan_V;
    private static final long c;
    
    public WrappedPacketOutMount(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutMount(final int i, final int[] passengerIDs) {
        final long l = WrappedPacketOutMount.c ^ 0x564843B028B4L ^ 0x5EDD34F226BFL;
        this.Vulcan_p(new Object[] { i, l });
        this.passengerIDs = passengerIDs;
    }
    
    public WrappedPacketOutMount(final Entity entity, final int[] passengerIDs) {
        final long n = WrappedPacketOutMount.c ^ 0x1B2076F809F1L ^ 0x7C671ABD305BL;
        final int n2 = (int)(n >>> 32);
        final long n3 = n << 32 >>> 32;
        this.Vulcan_W(entity, n2, n3);
        Vulcan__();
        this.passengerIDs = passengerIDs;
        try {
            if (AbstractCheck.Vulcan_K() != 0) {
                Vulcan_Q(new String[4]);
            }
        }
        catch (final RuntimeException ex) {
            throw a((Exception)ex);
        }
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final String[] vulcan__ = Vulcan__();
        WrappedPacketOutMount.v_1_17 = WrappedPacketOutMount.version.Vulcan_i(ServerVersion.v_1_17);
        final String[] array2 = vulcan__;
        try {
            Label_0090: {
                String[] array3 = null;
                Label_0053: {
                    try {
                        array3 = array2;
                        if (longValue < 0L) {
                            break Label_0090;
                        }
                        if (array3 == null) {
                            break Label_0090;
                        }
                        final boolean b = WrappedPacketOutMount.v_1_17;
                        if (b) {
                            break Label_0053;
                        }
                        break Label_0090;
                    }
                    catch (final NoSuchMethodException ex) {
                        throw a(ex);
                    }
                    try {
                        final boolean b = WrappedPacketOutMount.v_1_17;
                        if (!b) {
                            break Label_0090;
                        }
                        WrappedPacketOutMount.packetConstructor = PacketTypeClasses$Play$Server.MOUNT.getConstructor(NMSUtils.packetDataSerializerClass);
                    }
                    catch (final NoSuchMethodException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    if (longValue >= 0L) {
                        if (array3 == null) {
                            WrappedPacketOutMount.packetConstructor = PacketTypeClasses$Play$Server.MOUNT.getConstructor((Class[])new Class[0]);
                        }
                    }
                }
                catch (final NoSuchMethodException ex3) {
                    throw a(ex3);
                }
            }
        }
        catch (final NoSuchMethodException ex4) {
            ex4.printStackTrace();
        }
    }
    
    public int[] Vulcan_i(final Object[] array) {
        final long n = WrappedPacketOutMount.c ^ (long)array[0];
        final String[] vulcan__ = Vulcan__();
        Label_0042: {
            try {
                final WrappedPacketOutMount wrappedPacketOutMount = this;
                if (vulcan__ == null) {
                    return wrappedPacketOutMount.passengerIDs;
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0042;
                }
                break Label_0042;
            }
            catch (final RuntimeException ex) {
                throw a((Exception)ex);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    return this.readIntArray(0);
                }
            }
            catch (final RuntimeException ex2) {
                throw a((Exception)ex2);
            }
        }
        final WrappedPacketOutMount wrappedPacketOutMount = this;
        return wrappedPacketOutMount.passengerIDs;
    }
    
    public void Vulcan_x(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Long;
        //     7: invokevirtual   java/lang/Long.longValue:()J
        //    10: lstore_3       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       [I
        //    17: astore_2       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/mount/WrappedPacketOutMount.c:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mount/WrappedPacketOutMount.Vulcan__:()[Ljava/lang/String;
        //    28: astore          5
        //    30: aload_0        
        //    31: aload           5
        //    33: ifnull          75
        //    36: getfield        io/github/repooper/packetevents/packetwrappers/play/out/mount/WrappedPacketOutMount.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    39: ifnull          67
        //    42: goto            49
        //    45: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mount/WrappedPacketOutMount.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    48: athrow         
        //    49: aload_0        
        //    50: iconst_0       
        //    51: aload_2        
        //    52: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/mount/WrappedPacketOutMount.writeIntArray:(I[I)V
        //    55: aload           5
        //    57: ifnonnull       79
        //    60: goto            67
        //    63: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mount/WrappedPacketOutMount.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    66: athrow         
        //    67: aload_0        
        //    68: goto            75
        //    71: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mount/WrappedPacketOutMount.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    74: athrow         
        //    75: aload_2        
        //    76: putfield        io/github/repooper/packetevents/packetwrappers/play/out/mount/WrappedPacketOutMount.passengerIDs:[I
        //    79: return         
        //    StackMapTable: 00 07 FF 00 2D 00 05 07 00 02 07 00 6C 07 00 50 04 07 00 51 00 01 07 00 35 03 4D 07 00 35 03 43 07 00 35 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  30     42     45     49     Ljava/lang/RuntimeException;
        //  36     60     63     67     Ljava/lang/RuntimeException;
        //  49     68     71     75     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0049:
        //     at com.strobel.decompiler.ast.Error.expressionLinkedFromMultipleLocations(Error.java:27)
        //     at com.strobel.decompiler.ast.AstOptimizer.mergeDisparateObjectInitializations(AstOptimizer.java:2604)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:235)
        //     at com.strobel.decompiler.ast.AstOptimizer.optimize(AstOptimizer.java:42)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:206)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public boolean Vulcan_n(final Object[] array) {
        ((Long)array[0]).longValue();
        return WrappedPacketOutMount.version.Vulcan_E(ServerVersion.v_1_8_8);
    }
    
    @Override
    public Object asNMSPacket() {
        final long n = WrappedPacketOutMount.c ^ 0x20B531938CCBL;
        final long l = n ^ 0x282046D182C0L;
        final long i = n ^ 0x42E6DDD11BD0L;
        final long j = n ^ 0x110650F462E8L;
        final long k = n ^ 0x6E91B612D8CBL;
        final String[] vulcan__ = Vulcan__();
        Object o = null;
        Label_0171: {
            if (WrappedPacketOutMount.v_1_17) {
                o = WrappedPacketOutMount.packetConstructor.newInstance(NMSUtils.Vulcan_z(new Object[] { PacketEvents.Vulcan_g().Vulcan_v().Vulcan_g(new Object[] { { 0, 0, 0, 0, 0, 0, 0, 0 } }) }));
                if (vulcan__ != null) {
                    break Label_0171;
                }
                int vulcan_K = AbstractCheck.Vulcan_K();
                AbstractCheck.Vulcan_y(++vulcan_K);
            }
            o = WrappedPacketOutMount.packetConstructor.newInstance(new Object[0]);
        }
        final WrappedPacketOutMount wrappedPacketOutMount = new WrappedPacketOutMount(new NMSPacket(o));
        wrappedPacketOutMount.Vulcan_p(new Object[] { this.Vulcan_M(new Object[] { i }), l });
        wrappedPacketOutMount.Vulcan_x(new Object[] { k, this.Vulcan_i(new Object[] { j }) });
        return o;
    }
    
    public static void Vulcan_Q(final String[] vulcan_V) {
        WrappedPacketOutMount.Vulcan_V = vulcan_V;
    }
    
    public static String[] Vulcan__() {
        return WrappedPacketOutMount.Vulcan_V;
    }
    
    static {
        c = Vulcan_a.a(-1385953767176157565L, 5560917773073596437L, MethodHandles.lookup().lookupClass()).a(43169477140284L);
        if (Vulcan__() == null) {
            Vulcan_Q(new String[1]);
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
