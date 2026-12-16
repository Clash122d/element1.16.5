// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.worldparticles;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.Optional;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.reflection.Reflection;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import java.lang.reflect.Method;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketOutWorldParticles extends WrappedPacket
{
    private static Class particleEnumClass;
    private static Class particleParamClass;
    private static Method particleParamGetNameMethod;
    private String particleName;
    private boolean longDistance;
    private float x;
    private float y;
    private float z;
    private float offsetX;
    private float offsetY;
    private float offsetZ;
    private float particleData;
    private int particleCount;
    private int[] data;
    private static int Vulcan_Y;
    private static final long b;
    
    public WrappedPacketOutWorldParticles(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long l = (long)array[0] ^ 0x5B4C258CAA46L;
        final int vulcan_n = Vulcan_n();
        Label_0067: {
            try {
                if (vulcan_n != 0) {
                    break Label_0067;
                }
                if (!WrappedPacketOutWorldParticles.version.Vulcan_E(ServerVersion.v_1_7_10)) {
                    return;
                }
            }
            catch (final ClassNotFoundException ex) {
                throw a(ex);
            }
            try {
                WrappedPacketOutWorldParticles.particleEnumClass = NMSUtils.Vulcan_N(new Object[] { "EnumParticle" });
            }
            catch (final ClassNotFoundException ex2) {
                Class clazz2 = null;
                Label_0134: {
                    Label_0107: {
                        Class clazz;
                        try {
                            WrappedPacketOutWorldParticles.particleParamClass = NMSUtils.Vulcan_o(new Object[] { "ParticleParam" });
                            clazz = (clazz2 = WrappedPacketOutWorldParticles.particleParamClass);
                            if (vulcan_n != 0) {
                                break Label_0134;
                            }
                            if (clazz == null) {
                                break Label_0107;
                            }
                            break Label_0107;
                        }
                        catch (final ClassNotFoundException ex3) {
                            throw a(ex3);
                        }
                        try {
                            if (clazz == null) {
                                WrappedPacketOutWorldParticles.particleParamClass = NMSUtils.Vulcan_R(new Object[] { "core.particles.ParticleParam" });
                            }
                        }
                        catch (final ClassNotFoundException ex4) {
                            throw a(ex4);
                        }
                    }
                    clazz2 = WrappedPacketOutWorldParticles.particleParamClass;
                }
                WrappedPacketOutWorldParticles.particleParamGetNameMethod = Reflection.Vulcan_M(new Object[] { l, clazz2, String.class, 0 });
            }
        }
    }
    
    protected String Vulcan_X(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.b:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.Vulcan_n:()I
        //    21: istore          4
        //    23: aload_0        
        //    24: iload           4
        //    26: ifne            176
        //    29: getfield        io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    32: ifnull          175
        //    35: goto            42
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    41: athrow         
        //    42: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    45: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_12_1:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    48: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_E:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    51: lload_2        
        //    52: lconst_0       
        //    53: lcmp           
        //    54: iflt            143
        //    57: iload           4
        //    59: ifne            143
        //    62: goto            69
        //    65: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    68: athrow         
        //    69: ifeq            122
        //    72: goto            79
        //    75: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    78: athrow         
        //    79: aload_0        
        //    80: iconst_0       
        //    81: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.particleParamClass:Ljava/lang/Class;
        //    84: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //    87: astore          5
        //    89: aconst_null    
        //    90: astore          6
        //    92: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.particleParamGetNameMethod:Ljava/lang/reflect/Method;
        //    95: aload           5
        //    97: iconst_0       
        //    98: anewarray       Ljava/lang/Object;
        //   101: invokevirtual   java/lang/reflect/Method.invoke:(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
        //   104: checkcast       Ljava/lang/String;
        //   107: astore          6
        //   109: goto            119
        //   112: astore          7
        //   114: aload           7
        //   116: invokevirtual   java/lang/ReflectiveOperationException.printStackTrace:()V
        //   119: aload           6
        //   121: areturn        
        //   122: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   125: iload           4
        //   127: ifne            161
        //   130: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_7_10:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   133: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_E:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //   136: goto            143
        //   139: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   142: athrow         
        //   143: ifeq            169
        //   146: aload_0        
        //   147: iconst_0       
        //   148: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.particleEnumClass:Ljava/lang/Class;
        //   151: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.readEnumConstant:(ILjava/lang/Class;)Ljava/lang/Enum;
        //   154: goto            161
        //   157: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   160: athrow         
        //   161: astore          5
        //   163: aload           5
        //   165: invokevirtual   java/lang/Enum.name:()Ljava/lang/String;
        //   168: areturn        
        //   169: aload_0        
        //   170: iconst_0       
        //   171: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.readString:(I)Ljava/lang/String;
        //   174: areturn        
        //   175: aload_0        
        //   176: getfield        io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.particleName:Ljava/lang/String;
        //   179: areturn        
        //    StackMapTable: 00 10 FF 00 26 00 04 07 00 02 07 00 40 04 01 00 01 07 00 75 03 56 07 00 75 43 01 45 07 00 75 03 FF 00 20 00 06 07 00 02 07 00 40 04 01 07 00 48 07 00 60 00 01 07 00 8C 06 F9 00 02 50 07 00 75 43 01 4D 07 00 75 43 07 00 96 07 05 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                         
        //  -----  -----  -----  -----  ---------------------------------------------
        //  42     72     75     79     Ljava/lang/IllegalAccessException;
        //  29     62     65     69     Ljava/lang/IllegalAccessException;
        //  23     35     38     42     Ljava/lang/IllegalAccessException;
        //  92     109    112    119    Ljava/lang/IllegalAccessException;
        //  92     109    112    119    Ljava/lang/reflect/InvocationTargetException;
        //  122    136    139    143    Ljava/lang/IllegalAccessException;
        //  143    154    157    161    Ljava/lang/IllegalAccessException;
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
    
    public float Vulcan_R(final Object[] array) {
        final long n = WrappedPacketOutWorldParticles.b ^ (long)array[0];
        final int vulcan_v = Vulcan_v();
        Label_0042: {
            try {
                final WrappedPacketOutWorldParticles wrappedPacketOutWorldParticles = this;
                if (vulcan_v == 0) {
                    return wrappedPacketOutWorldParticles.x;
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0042;
                }
                break Label_0042;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    return this.readFloat(0);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutWorldParticles wrappedPacketOutWorldParticles = this;
        return wrappedPacketOutWorldParticles.x;
    }
    
    public void Vulcan_p(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/Float;
        //    17: invokevirtual   java/lang/Float.floatValue:()F
        //    20: fstore_2       
        //    21: pop            
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.b:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.Vulcan_v:()I
        //    31: istore          5
        //    33: aload_0        
        //    34: iload           5
        //    36: ifeq            78
        //    39: getfield        io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    42: ifnull          70
        //    45: goto            52
        //    48: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    51: athrow         
        //    52: aload_0        
        //    53: iconst_0       
        //    54: fload_2        
        //    55: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.writeFloat:(IF)V
        //    58: iload           5
        //    60: ifne            82
        //    63: goto            70
        //    66: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    69: athrow         
        //    70: aload_0        
        //    71: goto            78
        //    74: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    77: athrow         
        //    78: fload_2        
        //    79: putfield        io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.x:F
        //    82: return         
        //    StackMapTable: 00 07 FF 00 30 00 05 07 00 02 07 00 40 02 04 01 00 01 07 00 A3 03 4D 07 00 A3 03 43 07 00 A3 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  33     45     48     52     Ljava/lang/RuntimeException;
        //  39     63     66     70     Ljava/lang/RuntimeException;
        //  52     71     74     78     Ljava/lang/RuntimeException;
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
    
    public float Vulcan_A(final Object[] array) {
        final long n = WrappedPacketOutWorldParticles.b ^ (long)array[0];
        final int vulcan_n = Vulcan_n();
        Label_0042: {
            try {
                final WrappedPacketOutWorldParticles wrappedPacketOutWorldParticles = this;
                if (vulcan_n != 0) {
                    return wrappedPacketOutWorldParticles.y;
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0042;
                }
                break Label_0042;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    return this.readFloat(1);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutWorldParticles wrappedPacketOutWorldParticles = this;
        return wrappedPacketOutWorldParticles.y;
    }
    
    public void Vulcan_v(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/Float;
        //    17: invokevirtual   java/lang/Float.floatValue:()F
        //    20: fstore_2       
        //    21: pop            
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.b:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.Vulcan_v:()I
        //    31: istore          5
        //    33: aload_0        
        //    34: iload           5
        //    36: ifeq            78
        //    39: getfield        io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    42: ifnull          70
        //    45: goto            52
        //    48: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    51: athrow         
        //    52: aload_0        
        //    53: iconst_1       
        //    54: fload_2        
        //    55: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.writeFloat:(IF)V
        //    58: iload           5
        //    60: ifne            82
        //    63: goto            70
        //    66: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    69: athrow         
        //    70: aload_0        
        //    71: goto            78
        //    74: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    77: athrow         
        //    78: fload_2        
        //    79: putfield        io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.y:F
        //    82: return         
        //    StackMapTable: 00 07 FF 00 30 00 05 07 00 02 07 00 40 02 04 01 00 01 07 00 A3 03 4D 07 00 A3 03 43 07 00 A3 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  33     45     48     52     Ljava/lang/RuntimeException;
        //  39     63     66     70     Ljava/lang/RuntimeException;
        //  52     71     74     78     Ljava/lang/RuntimeException;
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
    
    public float Vulcan_Q(final Object[] array) {
        final long n = WrappedPacketOutWorldParticles.b ^ (long)array[0];
        final int vulcan_v = Vulcan_v();
        Label_0042: {
            try {
                final WrappedPacketOutWorldParticles wrappedPacketOutWorldParticles = this;
                if (vulcan_v == 0) {
                    return wrappedPacketOutWorldParticles.z;
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0042;
                }
                break Label_0042;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    return this.readFloat(2);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutWorldParticles wrappedPacketOutWorldParticles = this;
        return wrappedPacketOutWorldParticles.z;
    }
    
    public void Vulcan_l(final Object[] p0) {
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
        //    10: fstore          4
        //    12: dup            
        //    13: iconst_1       
        //    14: aaload         
        //    15: checkcast       Ljava/lang/Long;
        //    18: invokevirtual   java/lang/Long.longValue:()J
        //    21: lstore_2       
        //    22: pop            
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.b:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.Vulcan_n:()I
        //    32: istore          5
        //    34: aload_0        
        //    35: iload           5
        //    37: ifne            80
        //    40: getfield        io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    43: ifnull          72
        //    46: goto            53
        //    49: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    52: athrow         
        //    53: aload_0        
        //    54: iconst_2       
        //    55: fload           4
        //    57: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.writeFloat:(IF)V
        //    60: iload           5
        //    62: ifeq            85
        //    65: goto            72
        //    68: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    71: athrow         
        //    72: aload_0        
        //    73: goto            80
        //    76: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    79: athrow         
        //    80: fload           4
        //    82: putfield        io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.z:F
        //    85: return         
        //    StackMapTable: 00 07 FF 00 31 00 05 07 00 02 07 00 40 04 02 01 00 01 07 00 A3 03 4E 07 00 A3 03 43 07 00 A3 43 07 00 02 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  34     46     49     53     Ljava/lang/RuntimeException;
        //  40     65     68     72     Ljava/lang/RuntimeException;
        //  53     73     76     80     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0053:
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
    
    public float Vulcan_H(final Object[] array) {
        final long n = WrappedPacketOutWorldParticles.b ^ (long)array[0];
        final int vulcan_n = Vulcan_n();
        Label_0042: {
            try {
                final WrappedPacketOutWorldParticles wrappedPacketOutWorldParticles = this;
                if (vulcan_n != 0) {
                    return wrappedPacketOutWorldParticles.offsetX;
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0042;
                }
                break Label_0042;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    return this.readFloat(3);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutWorldParticles wrappedPacketOutWorldParticles = this;
        return wrappedPacketOutWorldParticles.offsetX;
    }
    
    public void Vulcan_C(final Object[] p0) {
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
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.b:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.Vulcan_v:()I
        //    31: istore          5
        //    33: aload_0        
        //    34: iload           5
        //    36: ifeq            78
        //    39: getfield        io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    42: ifnull          70
        //    45: goto            52
        //    48: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    51: athrow         
        //    52: aload_0        
        //    53: iconst_3       
        //    54: fload_2        
        //    55: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.writeFloat:(IF)V
        //    58: iload           5
        //    60: ifne            82
        //    63: goto            70
        //    66: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    69: athrow         
        //    70: aload_0        
        //    71: goto            78
        //    74: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    77: athrow         
        //    78: fload_2        
        //    79: putfield        io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.offsetX:F
        //    82: return         
        //    StackMapTable: 00 07 FF 00 30 00 05 07 00 02 07 00 40 02 04 01 00 01 07 00 A3 03 4D 07 00 A3 03 43 07 00 A3 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  33     45     48     52     Ljava/lang/RuntimeException;
        //  39     63     66     70     Ljava/lang/RuntimeException;
        //  52     71     74     78     Ljava/lang/RuntimeException;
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
    
    public float Vulcan_v(final Object[] array) {
        final long n = WrappedPacketOutWorldParticles.b ^ (long)array[0];
        final int vulcan_n = Vulcan_n();
        Label_0042: {
            try {
                final WrappedPacketOutWorldParticles wrappedPacketOutWorldParticles = this;
                if (vulcan_n != 0) {
                    return wrappedPacketOutWorldParticles.offsetY;
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0042;
                }
                break Label_0042;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    return this.readFloat(4);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutWorldParticles wrappedPacketOutWorldParticles = this;
        return wrappedPacketOutWorldParticles.offsetY;
    }
    
    public void Vulcan_h(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/Float;
        //    17: invokevirtual   java/lang/Float.floatValue:()F
        //    20: fstore_2       
        //    21: pop            
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.b:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.Vulcan_v:()I
        //    31: istore          5
        //    33: aload_0        
        //    34: iload           5
        //    36: ifeq            78
        //    39: getfield        io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    42: ifnull          70
        //    45: goto            52
        //    48: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    51: athrow         
        //    52: aload_0        
        //    53: iconst_4       
        //    54: fload_2        
        //    55: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.writeFloat:(IF)V
        //    58: iload           5
        //    60: ifne            82
        //    63: goto            70
        //    66: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    69: athrow         
        //    70: aload_0        
        //    71: goto            78
        //    74: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    77: athrow         
        //    78: fload_2        
        //    79: putfield        io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.offsetY:F
        //    82: return         
        //    StackMapTable: 00 07 FF 00 30 00 05 07 00 02 07 00 40 02 04 01 00 01 07 00 A3 03 4D 07 00 A3 03 43 07 00 A3 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  33     45     48     52     Ljava/lang/RuntimeException;
        //  39     63     66     70     Ljava/lang/RuntimeException;
        //  52     71     74     78     Ljava/lang/RuntimeException;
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
    
    public float Vulcan_r(final Object[] array) {
        final long n = WrappedPacketOutWorldParticles.b ^ (long)array[0];
        final int vulcan_n = Vulcan_n();
        Label_0042: {
            try {
                final WrappedPacketOutWorldParticles wrappedPacketOutWorldParticles = this;
                if (vulcan_n != 0) {
                    return wrappedPacketOutWorldParticles.offsetZ;
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0042;
                }
                break Label_0042;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    return this.readFloat(5);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutWorldParticles wrappedPacketOutWorldParticles = this;
        return wrappedPacketOutWorldParticles.offsetZ;
    }
    
    public void Vulcan_N(final Object[] p0) {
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
        //    10: fstore          4
        //    12: dup            
        //    13: iconst_1       
        //    14: aaload         
        //    15: checkcast       Ljava/lang/Long;
        //    18: invokevirtual   java/lang/Long.longValue:()J
        //    21: lstore_2       
        //    22: pop            
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.b:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.Vulcan_n:()I
        //    32: istore          5
        //    34: aload_0        
        //    35: iload           5
        //    37: ifne            80
        //    40: getfield        io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    43: ifnull          72
        //    46: goto            53
        //    49: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    52: athrow         
        //    53: aload_0        
        //    54: iconst_5       
        //    55: fload           4
        //    57: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.writeFloat:(IF)V
        //    60: iload           5
        //    62: ifeq            85
        //    65: goto            72
        //    68: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    71: athrow         
        //    72: aload_0        
        //    73: goto            80
        //    76: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    79: athrow         
        //    80: fload           4
        //    82: putfield        io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.offsetZ:F
        //    85: return         
        //    StackMapTable: 00 07 FF 00 31 00 05 07 00 02 07 00 40 04 02 01 00 01 07 00 A3 03 4E 07 00 A3 03 43 07 00 A3 43 07 00 02 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  34     46     49     53     Ljava/lang/RuntimeException;
        //  40     65     68     72     Ljava/lang/RuntimeException;
        //  53     73     76     80     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0053:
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
    
    public float Vulcan_p(final Object[] array) {
        final long n = WrappedPacketOutWorldParticles.b ^ (long)array[0];
        final int vulcan_v = Vulcan_v();
        Label_0042: {
            try {
                final WrappedPacketOutWorldParticles wrappedPacketOutWorldParticles = this;
                if (vulcan_v == 0) {
                    return wrappedPacketOutWorldParticles.particleData;
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0042;
                }
                break Label_0042;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    return this.readFloat(6);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutWorldParticles wrappedPacketOutWorldParticles = this;
        return wrappedPacketOutWorldParticles.particleData;
    }
    
    @Override
    public void Vulcan_c(final Object[] p0) {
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
        //    10: fstore          4
        //    12: dup            
        //    13: iconst_1       
        //    14: aaload         
        //    15: checkcast       Ljava/lang/Long;
        //    18: invokevirtual   java/lang/Long.longValue:()J
        //    21: lstore_2       
        //    22: pop            
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.b:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.Vulcan_v:()I
        //    32: istore          5
        //    34: aload_0        
        //    35: iload           5
        //    37: ifeq            87
        //    40: getfield        io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    43: ifnull          79
        //    46: goto            53
        //    49: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    52: athrow         
        //    53: aload_0        
        //    54: bipush          6
        //    56: fload           4
        //    58: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.writeFloat:(IF)V
        //    61: iload           5
        //    63: lload_2        
        //    64: lconst_0       
        //    65: lcmp           
        //    66: iflt            95
        //    69: ifne            92
        //    72: goto            79
        //    75: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    78: athrow         
        //    79: aload_0        
        //    80: goto            87
        //    83: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    86: athrow         
        //    87: fload           4
        //    89: putfield        io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.particleData:F
        //    92: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //    95: lload_2        
        //    96: lconst_0       
        //    97: lcmp           
        //    98: iflt            109
        //   101: ifne            119
        //   104: iinc            5, 1
        //   107: iload           5
        //   109: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.Vulcan_k:(I)V
        //   112: goto            119
        //   115: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   118: athrow         
        //   119: return         
        //    StackMapTable: 00 0B FF 00 31 00 05 07 00 02 07 00 40 04 02 01 00 01 07 00 A3 03 55 07 00 A3 03 43 07 00 A3 43 07 00 02 04 42 01 4D 01 45 07 00 A3 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  34     46     49     53     Ljava/lang/RuntimeException;
        //  40     72     75     79     Ljava/lang/RuntimeException;
        //  53     80     83     87     Ljava/lang/RuntimeException;
        //  92     112    115    119    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0053:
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
    
    public int Vulcan_k(final Object[] array) {
        final long n = WrappedPacketOutWorldParticles.b ^ (long)array[0];
        final int vulcan_v = Vulcan_v();
        Label_0042: {
            try {
                final WrappedPacketOutWorldParticles wrappedPacketOutWorldParticles = this;
                if (vulcan_v == 0) {
                    return wrappedPacketOutWorldParticles.particleCount;
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0042;
                }
                break Label_0042;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    return this.readInt(0);
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        final WrappedPacketOutWorldParticles wrappedPacketOutWorldParticles = this;
        return wrappedPacketOutWorldParticles.particleCount;
    }
    
    public void Vulcan_G(final Object[] array) {
        final long longValue = (long)array[0];
        final int intValue = (int)array[1];
        final long n = WrappedPacketOutWorldParticles.b ^ longValue;
        final int vulcan_n = Vulcan_n();
        WrappedPacketOutWorldParticles wrappedPacketOutWorldParticles = null;
        Label_0084: {
            Label_0083: {
                Label_0052: {
                    try {
                        wrappedPacketOutWorldParticles = this;
                        if (vulcan_n != 0) {
                            break Label_0084;
                        }
                        final NMSPacket nmsPacket = this.packet;
                        if (nmsPacket != null) {
                            break Label_0052;
                        }
                        break Label_0083;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        final NMSPacket nmsPacket = this.packet;
                        if (nmsPacket == null) {
                            break Label_0083;
                        }
                        this.writeInt(0, intValue);
                        if (vulcan_n == 0) {
                            return;
                        }
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                int vulcan_U = AbstractCheck.Vulcan_U();
                AbstractCheck.Vulcan_y(++vulcan_U);
            }
            wrappedPacketOutWorldParticles = this;
        }
        wrappedPacketOutWorldParticles.particleCount = intValue;
    }
    
    public Optional Vulcan_u(final Object[] array) {
        final long n = WrappedPacketOutWorldParticles.b ^ (long)array[0];
        final int vulcan_v = Vulcan_v();
        try {
            if (WrappedPacketOutWorldParticles.version.Vulcan_S(ServerVersion.v_1_8)) {
                return Optional.empty();
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        Label_0062: {
            try {
                final WrappedPacketOutWorldParticles wrappedPacketOutWorldParticles = this;
                if (vulcan_v == 0) {
                    return Optional.of(wrappedPacketOutWorldParticles.data);
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0062;
                }
                break Label_0062;
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    return Optional.of(this.readIntArray(0));
                }
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
        }
        final WrappedPacketOutWorldParticles wrappedPacketOutWorldParticles = this;
        return Optional.of(wrappedPacketOutWorldParticles.data);
    }
    
    public void Vulcan_b(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       [I
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_3       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.b:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.Vulcan_n:()I
        //    28: istore          5
        //    30: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    33: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_8:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    36: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_S:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    39: ifeq            47
        //    42: return         
        //    43: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    46: athrow         
        //    47: aload_0        
        //    48: iload           5
        //    50: ifne            92
        //    53: getfield        io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    56: ifnull          84
        //    59: goto            66
        //    62: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    65: athrow         
        //    66: aload_0        
        //    67: iconst_0       
        //    68: aload_2        
        //    69: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.writeIntArray:(I[I)V
        //    72: iload           5
        //    74: ifeq            96
        //    77: goto            84
        //    80: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    83: athrow         
        //    84: aload_0        
        //    85: goto            92
        //    88: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    91: athrow         
        //    92: aload_2        
        //    93: putfield        io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.data:[I
        //    96: return         
        //    StackMapTable: 00 09 FF 00 2B 00 05 07 00 02 07 00 40 07 01 00 04 01 00 01 07 00 A3 03 4E 07 00 A3 03 4D 07 00 A3 03 43 07 00 A3 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  30     43     43     47     Ljava/lang/RuntimeException;
        //  47     59     62     66     Ljava/lang/RuntimeException;
        //  53     77     80     84     Ljava/lang/RuntimeException;
        //  66     85     88     92     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0066:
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
    
    public Optional Vulcan_P(final Object[] array) {
        final long n = WrappedPacketOutWorldParticles.b ^ (long)array[0];
        final int vulcan_n = Vulcan_n();
        try {
            if (WrappedPacketOutWorldParticles.version.Vulcan_S(ServerVersion.v_1_8)) {
                return Optional.empty();
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        Label_0062: {
            try {
                final WrappedPacketOutWorldParticles wrappedPacketOutWorldParticles = this;
                if (vulcan_n != 0) {
                    return Optional.of(wrappedPacketOutWorldParticles.longDistance);
                }
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    break Label_0062;
                }
                break Label_0062;
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
            try {
                final NMSPacket nmsPacket = this.packet;
                if (nmsPacket != null) {
                    return Optional.of(this.readBoolean(0));
                }
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
        }
        final WrappedPacketOutWorldParticles wrappedPacketOutWorldParticles = this;
        return Optional.of(wrappedPacketOutWorldParticles.longDistance);
    }
    
    public void Vulcan_P(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Boolean;
        //     7: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //    10: istore          4
        //    12: dup            
        //    13: iconst_1       
        //    14: aaload         
        //    15: checkcast       Ljava/lang/Long;
        //    18: invokevirtual   java/lang/Long.longValue:()J
        //    21: lstore_2       
        //    22: pop            
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.b:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.Vulcan_v:()I
        //    32: istore          5
        //    34: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    37: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_8:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    40: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_S:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    43: ifeq            51
        //    46: return         
        //    47: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    50: athrow         
        //    51: aload_0        
        //    52: iload           5
        //    54: lload_2        
        //    55: lconst_0       
        //    56: lcmp           
        //    57: ifle            105
        //    60: ifeq            103
        //    63: getfield        io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    66: ifnull          95
        //    69: goto            76
        //    72: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    75: athrow         
        //    76: aload_0        
        //    77: iconst_0       
        //    78: iload           4
        //    80: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.writeBoolean:(IZ)V
        //    83: iload           5
        //    85: ifne            108
        //    88: goto            95
        //    91: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    94: athrow         
        //    95: aload_0        
        //    96: goto            103
        //    99: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   102: athrow         
        //   103: iload           4
        //   105: putfield        io/github/repooper/packetevents/packetwrappers/play/out/worldparticles/WrappedPacketOutWorldParticles.longDistance:Z
        //   108: return         
        //    StackMapTable: 00 0A FF 00 2F 00 05 07 00 02 07 00 40 04 01 01 00 01 07 00 A3 03 54 07 00 A3 03 4E 07 00 A3 03 43 07 00 A3 43 07 00 02 FF 00 01 00 05 07 00 02 07 00 40 04 01 01 00 02 07 00 02 01 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  34     47     47     51     Ljava/lang/RuntimeException;
        //  51     69     72     76     Ljava/lang/RuntimeException;
        //  63     88     91     95     Ljava/lang/RuntimeException;
        //  76     96     99     103    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0076:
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
    
    public static void Vulcan_k(final int vulcan_Y) {
        WrappedPacketOutWorldParticles.Vulcan_Y = vulcan_Y;
    }
    
    public static int Vulcan_n() {
        return WrappedPacketOutWorldParticles.Vulcan_Y;
    }
    
    public static int Vulcan_v() {
        final int vulcan_n = Vulcan_n();
        try {
            if (vulcan_n == 0) {
                return 126;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return 0;
    }
    
    static {
        b = Vulcan_a.a(-6911506819588041059L, -1336004519680850835L, MethodHandles.lookup().lookupClass()).a(202257768941371L);
        if (Vulcan_v() == 0) {
            Vulcan_k(28);
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
