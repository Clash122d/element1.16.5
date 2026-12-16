// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.entityheadrotation;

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

public class WrappedPacketOutEntityHeadRotation extends WrappedPacketEntityAbstraction implements SendableWrapper
{
    private static boolean v_1_17;
    private static Constructor packetConstructor;
    private static final float ROTATION_FACTOR = 0.7111111f;
    private float yaw;
    private static String[] Vulcan_P;
    private static final long c;
    
    public WrappedPacketOutEntityHeadRotation(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutEntityHeadRotation(final int entityID, final float yaw) {
        this.entityID = entityID;
        this.yaw = yaw;
    }
    
    public WrappedPacketOutEntityHeadRotation(final Entity entity, final float yaw) {
        final long n = WrappedPacketOutEntityHeadRotation.c ^ 0x78C784F99283L;
        Vulcan_m();
        this.entityID = entity.getEntityId();
        try {
            this.entity = entity;
            this.yaw = yaw;
            if (AbstractCheck.Vulcan_K() != 0) {
                Vulcan_G(new String[1]);
            }
        }
        catch (final RuntimeException ex) {
            throw a((Exception)ex);
        }
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final String[] vulcan_m = Vulcan_m();
        WrappedPacketOutEntityHeadRotation.v_1_17 = WrappedPacketOutEntityHeadRotation.version.Vulcan_i(ServerVersion.v_1_17);
        final String[] array2 = vulcan_m;
        try {
            Label_0090: {
                String[] array3 = null;
                Label_0053: {
                    try {
                        array3 = array2;
                        if (longValue <= 0L) {
                            break Label_0090;
                        }
                        if (array3 == null) {
                            break Label_0090;
                        }
                        final boolean b = WrappedPacketOutEntityHeadRotation.v_1_17;
                        if (b) {
                            break Label_0053;
                        }
                        break Label_0090;
                    }
                    catch (final NoSuchMethodException ex) {
                        throw a(ex);
                    }
                    try {
                        final boolean b = WrappedPacketOutEntityHeadRotation.v_1_17;
                        if (!b) {
                            break Label_0090;
                        }
                        WrappedPacketOutEntityHeadRotation.packetConstructor = PacketTypeClasses$Play$Server.ENTITY_HEAD_ROTATION.getConstructor(NMSUtils.packetDataSerializerClass);
                    }
                    catch (final NoSuchMethodException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    if (longValue >= 0L) {
                        if (array3 == null) {
                            WrappedPacketOutEntityHeadRotation.packetConstructor = PacketTypeClasses$Play$Server.ENTITY_HEAD_ROTATION.getConstructor((Class[])new Class[0]);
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
    
    public float Vulcan_k(final Object[] array) {
        final long n = WrappedPacketOutEntityHeadRotation.c ^ (long)array[0];
        final String[] vulcan_m = Vulcan_m();
        Label_0042: {
            try {
                final WrappedPacketOutEntityHeadRotation wrappedPacketOutEntityHeadRotation = this;
                if (vulcan_m == null) {
                    return wrappedPacketOutEntityHeadRotation.yaw;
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
                    return this.readByte(0) / 0.7111111f;
                }
            }
            catch (final RuntimeException ex2) {
                throw a((Exception)ex2);
            }
        }
        final WrappedPacketOutEntityHeadRotation wrappedPacketOutEntityHeadRotation = this;
        return wrappedPacketOutEntityHeadRotation.yaw;
    }
    
    public void Vulcan_i(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Float;
        //     7: invokevirtual   java/lang/Float.floatValue:()F
        //    10: fstore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Long;
        //    17: invokevirtual   java/lang/Long.longValue:()J
        //    20: lstore_3       
        //    21: pop            
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityheadrotation/WrappedPacketOutEntityHeadRotation.c:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityheadrotation/WrappedPacketOutEntityHeadRotation.Vulcan_m:()[Ljava/lang/String;
        //    31: astore          5
        //    33: aload_0        
        //    34: aload           5
        //    36: ifnull          83
        //    39: getfield        io/github/repooper/packetevents/packetwrappers/play/out/entityheadrotation/WrappedPacketOutEntityHeadRotation.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    42: ifnull          75
        //    45: goto            52
        //    48: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityheadrotation/WrappedPacketOutEntityHeadRotation.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    51: athrow         
        //    52: aload_0        
        //    53: iconst_0       
        //    54: fload_2        
        //    55: ldc             0.7111111
        //    57: fmul           
        //    58: f2i            
        //    59: i2b            
        //    60: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityheadrotation/WrappedPacketOutEntityHeadRotation.writeByte:(IB)V
        //    63: aload           5
        //    65: ifnonnull       87
        //    68: goto            75
        //    71: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityheadrotation/WrappedPacketOutEntityHeadRotation.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    74: athrow         
        //    75: aload_0        
        //    76: goto            83
        //    79: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityheadrotation/WrappedPacketOutEntityHeadRotation.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    82: athrow         
        //    83: fload_2        
        //    84: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entityheadrotation/WrappedPacketOutEntityHeadRotation.yaw:F
        //    87: return         
        //    StackMapTable: 00 07 FF 00 30 00 05 07 00 02 07 00 60 02 04 07 00 42 00 01 07 00 24 03 52 07 00 24 03 43 07 00 24 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  33     45     48     52     Ljava/lang/RuntimeException;
        //  39     68     71     75     Ljava/lang/RuntimeException;
        //  52     76     79     83     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0052:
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
    public Object asNMSPacket() {
        final long n = WrappedPacketOutEntityHeadRotation.c ^ 0x2AE8D9930DECL;
        final long l = n ^ 0x282046D182C0L;
        final long i = n ^ 0x63740CF9F5EDL;
        final long j = n ^ 0x42E6DDD11BD0L;
        final long k = n ^ 0x5939F5C76E89L;
        final String[] vulcan_m = Vulcan_m();
        Object o = null;
        Label_0140: {
            if (WrappedPacketOutEntityHeadRotation.v_1_17) {
                o = WrappedPacketOutEntityHeadRotation.packetConstructor.newInstance(NMSUtils.Vulcan_z(new Object[] { PacketEvents.Vulcan_g().Vulcan_v().Vulcan_g(new Object[] { { 0, 0 } }) }));
                if (vulcan_m != null) {
                    break Label_0140;
                }
                int vulcan_U = AbstractCheck.Vulcan_U();
                AbstractCheck.Vulcan_y(++vulcan_U);
            }
            o = WrappedPacketOutEntityHeadRotation.packetConstructor.newInstance(new Object[0]);
        }
        final WrappedPacketOutEntityHeadRotation wrappedPacketOutEntityHeadRotation = new WrappedPacketOutEntityHeadRotation(new NMSPacket(o));
        wrappedPacketOutEntityHeadRotation.Vulcan_p(new Object[] { this.Vulcan_M(new Object[] { j }), l });
        wrappedPacketOutEntityHeadRotation.Vulcan_i(new Object[] { this.Vulcan_k(new Object[] { i }), k });
        return o;
    }
    
    public static void Vulcan_G(final String[] vulcan_P) {
        WrappedPacketOutEntityHeadRotation.Vulcan_P = vulcan_P;
    }
    
    public static String[] Vulcan_m() {
        return WrappedPacketOutEntityHeadRotation.Vulcan_P;
    }
    
    static {
        c = Vulcan_a.a(-4080831797053376849L, -8788655171346101937L, MethodHandles.lookup().lookupClass()).a(22176570838665L);
        if (Vulcan_m() == null) {
            Vulcan_G(new String[2]);
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
