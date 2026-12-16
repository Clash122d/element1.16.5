// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.mapchunk;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.BitSet;
import java.util.Optional;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketOutMapChunk extends WrappedPacket
{
    private static boolean v_1_8_x;
    private static boolean v_1_17;
    private static boolean v_1_18;
    private static Class chunkMapClass;
    private static Class chunkPacketDataClass;
    private Constructor chunkMapConstructor;
    private Object nmsChunkMap;
    private static int[] Vulcan_P;
    private static final long b;
    
    public WrappedPacketOutMapChunk(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    @Override
    protected void Vulcan_a(final Object[] p0) {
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
        //    12: lload_2        
        //    13: dup2           
        //    14: ldc2_w          54673878488012
        //    17: lxor           
        //    18: lstore          4
        //    20: pop2           
        //    21: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.Vulcan_b:()[I
        //    24: astore          6
        //    26: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    29: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_7_10:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    32: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_E:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    35: aload           6
        //    37: ifnull          66
        //    40: ifeq            85
        //    43: goto            50
        //    46: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    49: athrow         
        //    50: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    53: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_9:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    56: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_S:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    59: goto            66
        //    62: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    65: athrow         
        //    66: aload           6
        //    68: ifnull          82
        //    71: ifeq            85
        //    74: goto            81
        //    77: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    80: athrow         
        //    81: iconst_1       
        //    82: goto            86
        //    85: iconst_0       
        //    86: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.v_1_8_x:Z
        //    89: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    92: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_17:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    95: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    98: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.v_1_17:Z
        //   101: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   104: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_18:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   107: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //   110: lload_2        
        //   111: lconst_0       
        //   112: lcmp           
        //   113: iflt            127
        //   116: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.v_1_18:Z
        //   119: aload           6
        //   121: ifnull          220
        //   124: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.v_1_8_x:Z
        //   127: ifeq            203
        //   130: goto            137
        //   133: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   136: athrow         
        //   137: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.MAP_CHUNK:Ljava/lang/Class;
        //   140: iconst_0       
        //   141: lload           4
        //   143: iconst_3       
        //   144: anewarray       Ljava/lang/Object;
        //   147: dup_x2         
        //   148: dup_x2         
        //   149: pop            
        //   150: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   153: iconst_2       
        //   154: swap           
        //   155: aastore        
        //   156: dup_x1         
        //   157: swap           
        //   158: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   161: iconst_1       
        //   162: swap           
        //   163: aastore        
        //   164: dup_x1         
        //   165: swap           
        //   166: iconst_0       
        //   167: swap           
        //   168: aastore        
        //   169: invokestatic    io/github/repooper/packetevents/utils/reflection/SubclassUtil.Vulcan_c:([Ljava/lang/Object;)Ljava/lang/Class;
        //   172: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.chunkMapClass:Ljava/lang/Class;
        //   175: aload_0        
        //   176: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.chunkMapClass:Ljava/lang/Class;
        //   179: iconst_0       
        //   180: anewarray       Ljava/lang/Class;
        //   183: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //   186: putfield        io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.chunkMapConstructor:Ljava/lang/reflect/Constructor;
        //   189: goto            203
        //   192: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   195: athrow         
        //   196: astore          7
        //   198: aload           7
        //   200: invokevirtual   java/lang/NoSuchMethodException.printStackTrace:()V
        //   203: ldc             "net.minecraft.network.protocol.game.ClientboundLevelChunkPacketData"
        //   205: iconst_1       
        //   206: anewarray       Ljava/lang/Object;
        //   209: dup_x1         
        //   210: swap           
        //   211: iconst_0       
        //   212: swap           
        //   213: aastore        
        //   214: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_K:([Ljava/lang/Object;)Ljava/lang/Class;
        //   217: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.chunkPacketDataClass:Ljava/lang/Class;
        //   220: return         
        //    StackMapTable: 00 10 FF 00 2E 00 05 07 00 02 07 00 39 04 04 07 00 3A 00 01 07 00 1C 03 4B 07 00 1C 43 01 4A 07 00 1C 03 40 01 02 40 01 68 01 45 07 00 1C 03 76 07 00 1E 43 07 00 1C 06 10
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  86     130    133    137    Ljava/lang/NoSuchMethodException;
        //  66     74     77     81     Ljava/lang/NoSuchMethodException;
        //  40     59     62     66     Ljava/lang/NoSuchMethodException;
        //  26     43     46     50     Ljava/lang/NoSuchMethodException;
        //  175    189    196    203    Ljava/lang/NoSuchMethodException;
        //  124    192    192    196    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0127:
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
    
    public int Vulcan_w(final Object[] array) {
        final long n = WrappedPacketOutMapChunk.b ^ (long)array[0];
        final int[] vulcan_b = Vulcan_b();
        Label_0064: {
            Label_0045: {
                int n2;
                try {
                    final int v_1_17;
                    n2 = (v_1_17 = (WrappedPacketOutMapChunk.v_1_17 ? 1 : 0));
                    if (vulcan_b == null) {
                        break Label_0045;
                    }
                    if (n2 == 0) {
                        break Label_0064;
                    }
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                final boolean v_1_18;
                int v_1_17 = (v_1_18 = WrappedPacketOutMapChunk.v_1_18) ? 1 : 0;
                try {
                    if (vulcan_b == null) {
                        return this.readInt(v_1_17);
                    }
                    if (n2 != 0) {
                        break Label_0064;
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            int v_1_17 = 1;
            return this.readInt(v_1_17);
        }
        int v_1_17 = 0;
        return this.readInt(v_1_17);
    }
    
    public void Vulcan_V(final Object[] array) {
        final int intValue = (int)array[0];
        final long n = WrappedPacketOutMapChunk.b ^ (long)array[1];
        final int[] vulcan_b = Vulcan_b();
        int v_1_17 = 0;
        Label_0075: {
            Label_0074: {
                Label_0071: {
                    Label_0055: {
                        int n2;
                        try {
                            n2 = (v_1_17 = (WrappedPacketOutMapChunk.v_1_17 ? 1 : 0));
                            if (vulcan_b == null) {
                                break Label_0055;
                            }
                            if (n2 == 0) {
                                break Label_0074;
                            }
                        }
                        catch (final RuntimeException ex) {
                            throw a(ex);
                        }
                        final boolean v_1_18;
                        v_1_17 = ((v_1_18 = WrappedPacketOutMapChunk.v_1_18) ? 1 : 0);
                        try {
                            if (vulcan_b == null) {
                                break Label_0071;
                            }
                            if (n2 != 0) {
                                break Label_0074;
                            }
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    v_1_17 = 1;
                }
                break Label_0075;
            }
            v_1_17 = 0;
        }
        this.writeInt(v_1_17, intValue);
    }
    
    public int Vulcan_A(final Object[] array) {
        final long n = WrappedPacketOutMapChunk.b ^ (long)array[0];
        final int[] vulcan_b = Vulcan_b();
        Label_0064: {
            Label_0045: {
                int n2;
                try {
                    final int v_1_17;
                    n2 = (v_1_17 = (WrappedPacketOutMapChunk.v_1_17 ? 1 : 0));
                    if (vulcan_b == null) {
                        break Label_0045;
                    }
                    if (n2 == 0) {
                        break Label_0064;
                    }
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                final boolean v_1_18;
                int v_1_17 = (v_1_18 = WrappedPacketOutMapChunk.v_1_18) ? 1 : 0;
                try {
                    if (vulcan_b == null) {
                        return this.readInt(v_1_17);
                    }
                    if (n2 != 0) {
                        break Label_0064;
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            int v_1_17 = 2;
            return this.readInt(v_1_17);
        }
        int v_1_17 = 1;
        return this.readInt(v_1_17);
    }
    
    public void Vulcan_L(final Object[] array) {
        final long longValue = (long)array[0];
        final int intValue = (int)array[1];
        final long n = WrappedPacketOutMapChunk.b ^ longValue;
        final int[] vulcan_b = Vulcan_b();
        int v_1_17 = 0;
        Label_0076: {
            Label_0075: {
                Label_0072: {
                    Label_0056: {
                        int n2;
                        try {
                            n2 = (v_1_17 = (WrappedPacketOutMapChunk.v_1_17 ? 1 : 0));
                            if (vulcan_b == null) {
                                break Label_0056;
                            }
                            if (n2 == 0) {
                                break Label_0075;
                            }
                        }
                        catch (final RuntimeException ex) {
                            throw a(ex);
                        }
                        final boolean v_1_18;
                        v_1_17 = ((v_1_18 = WrappedPacketOutMapChunk.v_1_18) ? 1 : 0);
                        try {
                            if (vulcan_b == null) {
                                break Label_0072;
                            }
                            if (n2 != 0) {
                                break Label_0075;
                            }
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    v_1_17 = 2;
                }
                break Label_0076;
            }
            v_1_17 = 1;
        }
        this.writeInt(v_1_17, intValue);
    }
    
    public Optional Vulcan_L(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.b:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.Vulcan_b:()[I
        //    21: astore          4
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.v_1_18:Z
        //    26: aload           4
        //    28: ifnull          52
        //    31: ifeq            49
        //    34: goto            41
        //    37: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    40: athrow         
        //    41: invokestatic    java/util/Optional.empty:()Ljava/util/Optional;
        //    44: areturn        
        //    45: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    48: athrow         
        //    49: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.v_1_17:Z
        //    52: aload           4
        //    54: lload_2        
        //    55: lconst_0       
        //    56: lcmp           
        //    57: ifle            93
        //    60: ifnull          91
        //    63: ifeq            88
        //    66: goto            73
        //    69: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    72: athrow         
        //    73: aload_0        
        //    74: iconst_0       
        //    75: ldc             Ljava/util/BitSet;.class
        //    77: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //    80: invokestatic    java/util/Optional.of:(Ljava/lang/Object;)Ljava/util/Optional;
        //    83: areturn        
        //    84: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    87: athrow         
        //    88: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.v_1_8_x:Z
        //    91: aload           4
        //    93: ifnull          192
        //    96: ifeq            191
        //    99: goto            106
        //   102: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   105: athrow         
        //   106: aload_0        
        //   107: aload           4
        //   109: ifnull          169
        //   112: goto            119
        //   115: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   118: athrow         
        //   119: getfield        io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.nmsChunkMap:Ljava/lang/Object;
        //   122: ifnonnull       151
        //   125: goto            132
        //   128: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   131: athrow         
        //   132: aload_0        
        //   133: aload_0        
        //   134: iconst_0       
        //   135: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.chunkMapClass:Ljava/lang/Class;
        //   138: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //   141: putfield        io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.nmsChunkMap:Ljava/lang/Object;
        //   144: goto            151
        //   147: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   150: athrow         
        //   151: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   154: dup            
        //   155: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   158: dup            
        //   159: aload_0        
        //   160: getfield        io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.nmsChunkMap:Ljava/lang/Object;
        //   163: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   166: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   169: astore          5
        //   171: iconst_1       
        //   172: newarray        J
        //   174: dup            
        //   175: iconst_0       
        //   176: aload           5
        //   178: iconst_0       
        //   179: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.readInt:(I)I
        //   182: i2l            
        //   183: lastore        
        //   184: invokestatic    java/util/BitSet.valueOf:([J)Ljava/util/BitSet;
        //   187: invokestatic    java/util/Optional.of:(Ljava/lang/Object;)Ljava/util/Optional;
        //   190: areturn        
        //   191: iconst_1       
        //   192: newarray        J
        //   194: dup            
        //   195: iconst_0       
        //   196: aload_0        
        //   197: iconst_2       
        //   198: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.readInt:(I)I
        //   201: i2l            
        //   202: lastore        
        //   203: invokestatic    java/util/BitSet.valueOf:([J)Ljava/util/BitSet;
        //   206: invokestatic    java/util/Optional.of:(Ljava/lang/Object;)Ljava/util/Optional;
        //   209: areturn        
        //    StackMapTable: 00 16 FF 00 25 00 04 07 00 02 07 00 39 04 07 00 3A 00 01 07 00 1E 03 43 07 00 1E 03 42 01 50 07 00 1E 03 4A 07 00 1E 03 42 01 FF 00 01 00 04 07 00 02 07 00 39 04 07 00 3A 00 02 01 07 00 3A 48 07 00 1E 03 48 07 00 1E 43 07 00 02 48 07 00 1E 03 4E 07 00 1E 03 51 07 00 04 15 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     34     37     41     Ljava/lang/RuntimeException;
        //  31     45     45     49     Ljava/lang/RuntimeException;
        //  52     66     69     73     Ljava/lang/RuntimeException;
        //  63     84     84     88     Ljava/lang/RuntimeException;
        //  91     99     102    106    Ljava/lang/RuntimeException;
        //  96     112    115    119    Ljava/lang/RuntimeException;
        //  106    125    128    132    Ljava/lang/RuntimeException;
        //  119    144    147    151    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0106:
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
    
    public void Vulcan_i(final Object[] array) {
        final long longValue = (long)array[0];
        final BitSet set = (BitSet)array[1];
        final long n = WrappedPacketOutMapChunk.b ^ longValue ^ 0x6524D2DC045AL;
        final int i = (int)(n >>> 32);
        final int j = (int)(n << 32 >>> 40);
        final int n2 = (int)(n << 56 >>> 56);
        final int[] vulcan_b = Vulcan_b();
        Label_0088: {
            boolean v_1_18 = false;
            Label_0085: {
                try {
                    v_1_18 = WrappedPacketOutMapChunk.v_1_18;
                    if (vulcan_b == null) {
                        break Label_0088;
                    }
                    if (!v_1_18) {
                        break Label_0085;
                    }
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                return;
            }
            final boolean v_1_19 = WrappedPacketOutMapChunk.v_1_17;
            try {
                if (v_1_18) {
                    this.writeObject(0, set);
                    return;
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        this.Vulcan_j(new Object[] { i, j, (int)(byte)n2, (int)set.toLongArray()[0] });
    }
    
    @Deprecated
    public void Vulcan_j(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Integer;
        //     7: invokevirtual   java/lang/Integer.intValue:()I
        //    10: istore_3       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Integer;
        //    17: invokevirtual   java/lang/Integer.intValue:()I
        //    20: istore          4
        //    22: dup            
        //    23: iconst_2       
        //    24: aaload         
        //    25: checkcast       Ljava/lang/Integer;
        //    28: invokevirtual   java/lang/Integer.intValue:()I
        //    31: istore          5
        //    33: dup            
        //    34: iconst_3       
        //    35: aaload         
        //    36: checkcast       Ljava/lang/Integer;
        //    39: invokevirtual   java/lang/Integer.intValue:()I
        //    42: istore_2       
        //    43: pop            
        //    44: iload_3        
        //    45: i2l            
        //    46: bipush          32
        //    48: lshl           
        //    49: iload           4
        //    51: i2l            
        //    52: bipush          40
        //    54: lshl           
        //    55: bipush          32
        //    57: lushr          
        //    58: lor            
        //    59: iload           5
        //    61: i2l            
        //    62: bipush          56
        //    64: lshl           
        //    65: bipush          56
        //    67: lushr          
        //    68: lor            
        //    69: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.b:J
        //    72: lxor           
        //    73: lstore          6
        //    75: lload           6
        //    77: dup2           
        //    78: ldc2_w          52482868353373
        //    81: lxor           
        //    82: lstore          8
        //    84: pop2           
        //    85: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.Vulcan_b:()[I
        //    88: astore          10
        //    90: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.v_1_18:Z
        //    93: aload           10
        //    95: ifnull          112
        //    98: ifeq            109
        //   101: goto            108
        //   104: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   107: athrow         
        //   108: return         
        //   109: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.v_1_17:Z
        //   112: iload           5
        //   114: ifgt            156
        //   117: aload           10
        //   119: ifnull          156
        //   122: ifeq            153
        //   125: goto            132
        //   128: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   131: athrow         
        //   132: aload_0        
        //   133: iconst_0       
        //   134: iconst_1       
        //   135: newarray        J
        //   137: dup            
        //   138: iconst_0       
        //   139: iload_2        
        //   140: i2l            
        //   141: lastore        
        //   142: invokestatic    java/util/BitSet.valueOf:([J)Ljava/util/BitSet;
        //   145: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.writeObject:(ILjava/lang/Object;)V
        //   148: return         
        //   149: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   152: athrow         
        //   153: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.v_1_8_x:Z
        //   156: ifeq            296
        //   159: aload_0        
        //   160: aload           10
        //   162: ifnull          232
        //   165: goto            172
        //   168: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   171: athrow         
        //   172: getfield        io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.nmsChunkMap:Ljava/lang/Object;
        //   175: ifnonnull       214
        //   178: goto            185
        //   181: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   184: athrow         
        //   185: aload_0        
        //   186: aload_0        
        //   187: getfield        io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.chunkMapConstructor:Ljava/lang/reflect/Constructor;
        //   190: iconst_0       
        //   191: anewarray       Ljava/lang/Object;
        //   194: invokevirtual   java/lang/reflect/Constructor.newInstance:([Ljava/lang/Object;)Ljava/lang/Object;
        //   197: putfield        io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.nmsChunkMap:Ljava/lang/Object;
        //   200: goto            214
        //   203: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   206: athrow         
        //   207: astore          11
        //   209: aload           11
        //   211: invokevirtual   java/lang/ReflectiveOperationException.printStackTrace:()V
        //   214: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   217: dup            
        //   218: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   221: dup            
        //   222: aload_0        
        //   223: getfield        io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.nmsChunkMap:Ljava/lang/Object;
        //   226: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   229: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   232: astore          11
        //   234: aload           11
        //   236: iconst_0       
        //   237: iload_2        
        //   238: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.writeInt:(II)V
        //   241: aload_0        
        //   242: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.chunkMapClass:Ljava/lang/Class;
        //   245: lload           8
        //   247: iconst_0       
        //   248: aload_0        
        //   249: getfield        io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.nmsChunkMap:Ljava/lang/Object;
        //   252: iconst_4       
        //   253: anewarray       Ljava/lang/Object;
        //   256: dup_x1         
        //   257: swap           
        //   258: iconst_3       
        //   259: swap           
        //   260: aastore        
        //   261: dup_x1         
        //   262: swap           
        //   263: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   266: iconst_2       
        //   267: swap           
        //   268: aastore        
        //   269: dup_x2         
        //   270: dup_x2         
        //   271: pop            
        //   272: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   275: iconst_1       
        //   276: swap           
        //   277: aastore        
        //   278: dup_x1         
        //   279: swap           
        //   280: iconst_0       
        //   281: swap           
        //   282: aastore        
        //   283: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.Vulcan_u:([Ljava/lang/Object;)V
        //   286: iload           5
        //   288: ifgt            302
        //   291: aload           10
        //   293: ifnonnull       309
        //   296: aload_0        
        //   297: iconst_2       
        //   298: iload_2        
        //   299: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.writeInt:(II)V
        //   302: goto            309
        //   305: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   308: athrow         
        //   309: return         
        //    StackMapTable: 00 15 FF 00 68 00 09 07 00 02 07 00 39 01 01 01 01 04 04 07 00 3A 00 01 07 00 BD 03 00 42 01 4F 07 00 BD 03 50 07 00 BD 03 42 01 4B 07 00 BD 43 07 00 02 48 07 00 BD 03 51 07 00 1E 43 07 00 CB 06 51 07 00 04 3F 05 42 07 00 BD 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                         
        //  -----  -----  -----  -----  ---------------------------------------------
        //  159    178    181    185    Ljava/lang/InstantiationException;
        //  156    165    168    172    Ljava/lang/InstantiationException;
        //  122    149    149    153    Ljava/lang/InstantiationException;
        //  112    125    128    132    Ljava/lang/InstantiationException;
        //  90     101    104    108    Ljava/lang/InstantiationException;
        //  185    200    207    214    Ljava/lang/InstantiationException;
        //  185    200    207    214    Ljava/lang/IllegalAccessException;
        //  185    200    207    214    Ljava/lang/reflect/InvocationTargetException;
        //  172    203    203    207    Ljava/lang/RuntimeException;
        //  234    302    305    309    Ljava/lang/InstantiationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0172:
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
    
    public Optional Vulcan_d(final Object[] array) {
        final long n = WrappedPacketOutMapChunk.b ^ (long)array[0];
        final int[] vulcan_b = Vulcan_b();
        Label_0041: {
            boolean b;
            try {
                final boolean b2;
                b = (b2 = WrappedPacketOutMapChunk.v_1_17);
                if (vulcan_b == null) {
                    return Optional.of(b2);
                }
                if (b) {
                    break Label_0041;
                }
                break Label_0041;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                if (b) {
                    return Optional.empty();
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        boolean b2 = this.readBoolean(0);
        return Optional.of(b2);
    }
    
    public void Vulcan_N(final Object[] array) {
        final boolean booleanValue = (boolean)array[0];
        final long n = WrappedPacketOutMapChunk.b ^ (long)array[1];
        final int[] vulcan_b = Vulcan_b();
        Label_0056: {
            try {
                if (vulcan_b == null) {
                    return;
                }
                final boolean b = WrappedPacketOutMapChunk.v_1_17;
                if (b) {
                    return;
                }
                break Label_0056;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final boolean b = WrappedPacketOutMapChunk.v_1_17;
                if (b) {
                    return;
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        this.writeBoolean(0, booleanValue);
    }
    
    public byte[] Vulcan_l(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.b:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.Vulcan_b:()[I
        //    21: astore          4
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.v_1_8_x:Z
        //    26: aload           4
        //    28: ifnull          116
        //    31: ifeq            113
        //    34: goto            41
        //    37: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    40: athrow         
        //    41: aload_0        
        //    42: aload           4
        //    44: ifnull          104
        //    47: goto            54
        //    50: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    53: athrow         
        //    54: getfield        io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.nmsChunkMap:Ljava/lang/Object;
        //    57: ifnonnull       86
        //    60: goto            67
        //    63: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    66: athrow         
        //    67: aload_0        
        //    68: aload_0        
        //    69: iconst_0       
        //    70: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.chunkMapClass:Ljava/lang/Class;
        //    73: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //    76: putfield        io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.nmsChunkMap:Ljava/lang/Object;
        //    79: goto            86
        //    82: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    85: athrow         
        //    86: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //    89: dup            
        //    90: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    93: dup            
        //    94: aload_0        
        //    95: getfield        io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.nmsChunkMap:Ljava/lang/Object;
        //    98: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   101: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   104: astore          5
        //   106: aload           5
        //   108: iconst_0       
        //   109: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.readByteArray:(I)[B
        //   112: areturn        
        //   113: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.v_1_18:Z
        //   116: ifeq            150
        //   119: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   122: dup            
        //   123: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   126: dup            
        //   127: aload_0        
        //   128: iconst_0       
        //   129: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.chunkPacketDataClass:Ljava/lang/Class;
        //   132: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //   135: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   138: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   141: iconst_0       
        //   142: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.readByteArray:(I)[B
        //   145: areturn        
        //   146: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   149: athrow         
        //   150: aload_0        
        //   151: iconst_0       
        //   152: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.readByteArray:(I)[B
        //   155: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_K:()I
        //   158: lload_2        
        //   159: lconst_0       
        //   160: lcmp           
        //   161: iflt            168
        //   164: ifeq            180
        //   167: iconst_1       
        //   168: newarray        I
        //   170: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.Vulcan_y:([I)V
        //   173: goto            180
        //   176: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   179: athrow         
        //   180: areturn        
        //    StackMapTable: 00 10 FF 00 25 00 04 07 00 02 07 00 39 04 07 00 3A 00 01 07 00 1E 03 48 07 00 1E 43 07 00 02 48 07 00 1E 03 4E 07 00 1E 03 51 07 00 04 08 42 01 5D 07 00 1E 03 FF 00 11 00 04 07 00 02 07 00 39 04 07 00 3A 00 02 07 00 F0 01 47 07 00 1E 43 07 00 F0
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     34     37     41     Ljava/lang/RuntimeException;
        //  31     47     50     54     Ljava/lang/RuntimeException;
        //  41     60     63     67     Ljava/lang/RuntimeException;
        //  54     79     82     86     Ljava/lang/RuntimeException;
        //  116    146    146    150    Ljava/lang/RuntimeException;
        //  150    173    176    180    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0041:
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
    
    public void Vulcan_g(final Object[] p0) {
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
        //    14: checkcast       [B
        //    17: astore_2       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.b:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: lload_3        
        //    26: dup2           
        //    27: ldc2_w          111057181145015
        //    30: lxor           
        //    31: lstore          5
        //    33: pop2           
        //    34: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.Vulcan_b:()[I
        //    37: astore          7
        //    39: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.v_1_8_x:Z
        //    42: aload           7
        //    44: ifnull          205
        //    47: ifeq            202
        //    50: goto            57
        //    53: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    56: athrow         
        //    57: aload_0        
        //    58: aload           7
        //    60: ifnull          130
        //    63: goto            70
        //    66: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    69: athrow         
        //    70: getfield        io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.nmsChunkMap:Ljava/lang/Object;
        //    73: ifnonnull       112
        //    76: goto            83
        //    79: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    82: athrow         
        //    83: aload_0        
        //    84: aload_0        
        //    85: getfield        io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.chunkMapConstructor:Ljava/lang/reflect/Constructor;
        //    88: iconst_0       
        //    89: anewarray       Ljava/lang/Object;
        //    92: invokevirtual   java/lang/reflect/Constructor.newInstance:([Ljava/lang/Object;)Ljava/lang/Object;
        //    95: putfield        io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.nmsChunkMap:Ljava/lang/Object;
        //    98: goto            112
        //   101: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   104: athrow         
        //   105: astore          9
        //   107: aload           9
        //   109: invokevirtual   java/lang/ReflectiveOperationException.printStackTrace:()V
        //   112: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   115: dup            
        //   116: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   119: dup            
        //   120: aload_0        
        //   121: getfield        io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.nmsChunkMap:Ljava/lang/Object;
        //   124: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   127: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   130: astore          9
        //   132: aload           9
        //   134: iconst_0       
        //   135: aload_2        
        //   136: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.writeByteArray:(I[B)V
        //   139: aload_0        
        //   140: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.chunkMapClass:Ljava/lang/Class;
        //   143: lload           5
        //   145: iconst_0       
        //   146: aload_0        
        //   147: getfield        io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.nmsChunkMap:Ljava/lang/Object;
        //   150: iconst_4       
        //   151: anewarray       Ljava/lang/Object;
        //   154: dup_x1         
        //   155: swap           
        //   156: iconst_3       
        //   157: swap           
        //   158: aastore        
        //   159: dup_x1         
        //   160: swap           
        //   161: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   164: iconst_2       
        //   165: swap           
        //   166: aastore        
        //   167: dup_x2         
        //   168: dup_x2         
        //   169: pop            
        //   170: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   173: iconst_1       
        //   174: swap           
        //   175: aastore        
        //   176: dup_x1         
        //   177: swap           
        //   178: iconst_0       
        //   179: swap           
        //   180: aastore        
        //   181: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.Vulcan_u:([Ljava/lang/Object;)V
        //   184: aload           7
        //   186: ifnonnull       260
        //   189: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //   192: istore          8
        //   194: iinc            8, 1
        //   197: iload           8
        //   199: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_y:(I)V
        //   202: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.v_1_18:Z
        //   205: ifeq            247
        //   208: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   211: dup            
        //   212: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   215: dup            
        //   216: aload_0        
        //   217: iconst_0       
        //   218: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.chunkPacketDataClass:Ljava/lang/Class;
        //   221: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //   224: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   227: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   230: iconst_0       
        //   231: aload_2        
        //   232: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.writeByteArray:(I[B)V
        //   235: aload           7
        //   237: ifnonnull       260
        //   240: goto            247
        //   243: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   246: athrow         
        //   247: aload_0        
        //   248: iconst_0       
        //   249: aload_2        
        //   250: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.writeByteArray:(I[B)V
        //   253: goto            260
        //   256: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/mapchunk/WrappedPacketOutMapChunk.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   259: athrow         
        //   260: return         
        //    StackMapTable: 00 10 FF 00 35 00 06 07 00 02 07 00 39 07 00 F0 04 04 07 00 3A 00 01 07 00 BD 03 48 07 00 BD 43 07 00 02 48 07 00 BD 03 51 07 00 1E 43 07 00 CB 06 51 07 00 04 FB 00 47 42 01 65 07 00 BD 03 48 07 00 BD 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                         
        //  -----  -----  -----  -----  ---------------------------------------------
        //  57     76     79     83     Ljava/lang/InstantiationException;
        //  47     63     66     70     Ljava/lang/InstantiationException;
        //  39     50     53     57     Ljava/lang/InstantiationException;
        //  83     98     105    112    Ljava/lang/InstantiationException;
        //  83     98     105    112    Ljava/lang/IllegalAccessException;
        //  83     98     105    112    Ljava/lang/reflect/InvocationTargetException;
        //  70     101    101    105    Ljava/lang/RuntimeException;
        //  205    240    243    247    Ljava/lang/InstantiationException;
        //  208    253    256    260    Ljava/lang/InstantiationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0057:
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
    
    public static void Vulcan_y(final int[] vulcan_P) {
        WrappedPacketOutMapChunk.Vulcan_P = vulcan_P;
    }
    
    public static int[] Vulcan_b() {
        return WrappedPacketOutMapChunk.Vulcan_P;
    }
    
    static {
        b = Vulcan_a.a(-7743301571149003441L, 65345367106825302L, MethodHandles.lookup().lookupClass()).a(222696269942721L);
        if (Vulcan_b() == null) {
            Vulcan_y(new int[1]);
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
