// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.animation;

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

public final class WrappedPacketOutAnimation extends WrappedPacketEntityAbstraction implements SendableWrapper
{
    private static boolean v_1_17;
    private static Constructor packetConstructor;
    private WrappedPacketOutAnimation$EntityAnimationType type;
    private static final long c;
    
    public WrappedPacketOutAnimation(final NMSPacket nmsPacket) {
        final long n = WrappedPacketOutAnimation.c ^ 0x1A27989C5E43L;
        super(nmsPacket, WrappedPacketOutAnimation.v_1_17 ? 6 : 0);
    }
    
    public WrappedPacketOutAnimation(final Entity entity, final WrappedPacketOutAnimation$EntityAnimationType type) {
        final long n = WrappedPacketOutAnimation.c ^ 0x6AC6213F0245L;
        WrappedPacketOutAnimation$EntityAnimationType.Vulcan_x();
        super(WrappedPacketOutAnimation.v_1_17 ? 6 : 0);
        this.entityID = entity.getEntityId();
        this.entity = entity;
        this.type = type;
        if (AbstractCheck.Vulcan_U() == 0) {
            WrappedPacketOutAnimation$EntityAnimationType.Vulcan_E(new String[3]);
        }
    }
    
    public WrappedPacketOutAnimation(final int entityID, final WrappedPacketOutAnimation$EntityAnimationType type) {
        final long n = WrappedPacketOutAnimation.c ^ 0x787E58DA633EL;
        super(WrappedPacketOutAnimation.v_1_17 ? 6 : 0);
        this.entityID = entityID;
        this.entity = null;
        this.type = type;
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final String[] vulcan_x = WrappedPacketOutAnimation$EntityAnimationType.Vulcan_x();
        WrappedPacketOutAnimation.v_1_17 = WrappedPacketOutAnimation.version.Vulcan_i(ServerVersion.v_1_17);
        final String[] array2 = vulcan_x;
        try {
            Label_0090: {
                String[] array3 = null;
                Label_0053: {
                    try {
                        array3 = array2;
                        if (longValue <= 0L) {
                            break Label_0090;
                        }
                        if (array3 != null) {
                            break Label_0090;
                        }
                        final boolean b = WrappedPacketOutAnimation.v_1_17;
                        if (b) {
                            break Label_0053;
                        }
                        break Label_0090;
                    }
                    catch (final NoSuchMethodException ex) {
                        throw a(ex);
                    }
                    try {
                        final boolean b = WrappedPacketOutAnimation.v_1_17;
                        if (!b) {
                            break Label_0090;
                        }
                        WrappedPacketOutAnimation.packetConstructor = PacketTypeClasses$Play$Server.ANIMATION.getConstructor(NMSUtils.packetDataSerializerClass);
                    }
                    catch (final NoSuchMethodException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    if (longValue >= 0L) {
                        if (array3 != null) {
                            WrappedPacketOutAnimation.packetConstructor = PacketTypeClasses$Play$Server.ANIMATION.getConstructor((Class[])new Class[0]);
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
    
    public WrappedPacketOutAnimation$EntityAnimationType Vulcan_Z(final Object[] p0) {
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
        //    10: lstore_2       
        //    11: pop            
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/animation/WrappedPacketOutAnimation.c:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/animation/WrappedPacketOutAnimation$EntityAnimationType.Vulcan_x:()[Ljava/lang/String;
        //    21: astore          4
        //    23: aload_0        
        //    24: aload           4
        //    26: ifnonnull       88
        //    29: getfield        io/github/repooper/packetevents/packetwrappers/play/out/animation/WrappedPacketOutAnimation.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    32: ifnull          87
        //    35: goto            42
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/animation/WrappedPacketOutAnimation.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    41: athrow         
        //    42: aload_0        
        //    43: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/animation/WrappedPacketOutAnimation.v_1_17:Z
        //    46: aload           4
        //    48: ifnonnull       70
        //    51: goto            58
        //    54: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/animation/WrappedPacketOutAnimation.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    57: athrow         
        //    58: ifeq            73
        //    61: goto            68
        //    64: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/animation/WrappedPacketOutAnimation.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    67: athrow         
        //    68: bipush          7
        //    70: goto            74
        //    73: iconst_1       
        //    74: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/animation/WrappedPacketOutAnimation.readInt:(I)I
        //    77: i2b            
        //    78: istore          5
        //    80: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/animation/WrappedPacketOutAnimation$EntityAnimationType.values:()[Lio/github/repooper/packetevents/packetwrappers/play/out/animation/WrappedPacketOutAnimation$EntityAnimationType;
        //    83: iload           5
        //    85: aaload         
        //    86: areturn        
        //    87: aload_0        
        //    88: getfield        io/github/repooper/packetevents/packetwrappers/play/out/animation/WrappedPacketOutAnimation.type:Lio/github/repooper/packetevents/packetwrappers/play/out/animation/WrappedPacketOutAnimation$EntityAnimationType;
        //    91: areturn        
        //    StackMapTable: 00 0B FF 00 26 00 04 07 00 02 07 00 60 04 07 00 29 00 01 07 00 7F 03 4B 07 00 7F FF 00 03 00 04 07 00 02 07 00 60 04 07 00 29 00 02 07 00 02 01 45 07 00 7F 43 07 00 02 FF 00 01 00 04 07 00 02 07 00 60 04 07 00 29 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 04 07 00 02 07 00 60 04 07 00 29 00 02 07 00 02 01 0C 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     35     38     42     Ljava/lang/RuntimeException;
        //  29     51     54     58     Ljava/lang/RuntimeException;
        //  42     61     64     68     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0042:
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
    
    public void Vulcan_Z(final Object[] p0) {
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
        //    14: checkcast       Lio/github/repooper/packetevents/packetwrappers/play/out/animation/WrappedPacketOutAnimation$EntityAnimationType;
        //    17: astore_2       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/animation/WrappedPacketOutAnimation.c:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/animation/WrappedPacketOutAnimation$EntityAnimationType.Vulcan_x:()[Ljava/lang/String;
        //    28: astore          5
        //    30: aload_0        
        //    31: aload           5
        //    33: ifnonnull       101
        //    36: getfield        io/github/repooper/packetevents/packetwrappers/play/out/animation/WrappedPacketOutAnimation.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    39: ifnull          93
        //    42: goto            49
        //    45: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/animation/WrappedPacketOutAnimation.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    48: athrow         
        //    49: aload_0        
        //    50: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/animation/WrappedPacketOutAnimation.v_1_17:Z
        //    53: aload           5
        //    55: ifnonnull       77
        //    58: goto            65
        //    61: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/animation/WrappedPacketOutAnimation.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    64: athrow         
        //    65: ifeq            80
        //    68: goto            75
        //    71: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/animation/WrappedPacketOutAnimation.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    74: athrow         
        //    75: bipush          7
        //    77: goto            81
        //    80: iconst_1       
        //    81: aload_2        
        //    82: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/animation/WrappedPacketOutAnimation$EntityAnimationType.ordinal:()I
        //    85: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/animation/WrappedPacketOutAnimation.writeInt:(II)V
        //    88: aload           5
        //    90: ifnull          105
        //    93: aload_0        
        //    94: goto            101
        //    97: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/animation/WrappedPacketOutAnimation.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   100: athrow         
        //   101: aload_2        
        //   102: putfield        io/github/repooper/packetevents/packetwrappers/play/out/animation/WrappedPacketOutAnimation.type:Lio/github/repooper/packetevents/packetwrappers/play/out/animation/WrappedPacketOutAnimation$EntityAnimationType;
        //   105: return         
        //    StackMapTable: 00 0D FF 00 2D 00 05 07 00 02 07 00 60 07 00 21 04 07 00 29 00 01 07 00 7F 03 4B 07 00 7F FF 00 03 00 05 07 00 02 07 00 60 07 00 21 04 07 00 29 00 02 07 00 02 01 45 07 00 7F 43 07 00 02 FF 00 01 00 05 07 00 02 07 00 60 07 00 21 04 07 00 29 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 05 07 00 02 07 00 60 07 00 21 04 07 00 29 00 02 07 00 02 01 0B 43 07 00 7F 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  30     42     45     49     Ljava/lang/RuntimeException;
        //  36     58     61     65     Ljava/lang/RuntimeException;
        //  49     68     71     75     Ljava/lang/RuntimeException;
        //  81     94     97     101    Ljava/lang/RuntimeException;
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
    public Object asNMSPacket() {
        final long n = WrappedPacketOutAnimation.c ^ 0x78808E322435L;
        final long l = n ^ 0x282046D182C0L;
        final long i = n ^ 0x42E6DDD11BD0L;
        final long j = n ^ 0x656BE4633338L;
        final long k = n ^ 0x58077C294169L;
        final String[] vulcan_x = WrappedPacketOutAnimation$EntityAnimationType.Vulcan_x();
        Object o = null;
        Label_0167: {
            if (WrappedPacketOutAnimation.v_1_17) {
                o = WrappedPacketOutAnimation.packetConstructor.newInstance(NMSUtils.Vulcan_z(new Object[] { PacketEvents.Vulcan_g().Vulcan_v().Vulcan_g(new Object[] { { 0, 0, 0, 0, 0, 0, 0, 0 } }) }));
                if (vulcan_x == null) {
                    break Label_0167;
                }
                int vulcan_U = AbstractCheck.Vulcan_U();
                AbstractCheck.Vulcan_y(++vulcan_U);
            }
            o = WrappedPacketOutAnimation.packetConstructor.newInstance(new Object[0]);
        }
        final WrappedPacketOutAnimation wrappedPacketOutAnimation = new WrappedPacketOutAnimation(new NMSPacket(o));
        wrappedPacketOutAnimation.Vulcan_p(new Object[] { this.Vulcan_M(new Object[] { i }), l });
        wrappedPacketOutAnimation.Vulcan_Z(new Object[] { k, this.Vulcan_Z(new Object[] { j }) });
        return o;
    }
    
    static {
        c = Vulcan_a.a(-4885922347314970877L, -6209582363869745328L, MethodHandles.lookup().lookupClass()).a(190470741053066L);
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
