// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.in.blockplace;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.utils.player.Direction;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.utils.vector.Vector3i;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

final class WrappedPacketInBlockPlace_1_9 extends WrappedPacket
{
    private Object movingObjPos;
    private static final long b;
    
    public WrappedPacketInBlockPlace_1_9(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public Vector3i Vulcan_U(final Object[] array) {
        final long n = WrappedPacketInBlockPlace_1_9.b ^ (long)array[0];
        final long l = n ^ 0xDB0CBAEB663L;
        final int[] vulcan_T = WrappedPacketInBlockPlace.Vulcan_T();
        Label_0105: {
            Object o = null;
            Label_0083: {
                Label_0050: {
                    Class clazz;
                    try {
                        clazz = (Class)(o = NMSUtils.movingObjectPositionBlockClass);
                        if (vulcan_T != null) {
                            break Label_0105;
                        }
                        if (clazz == null) {
                            break Label_0050;
                        }
                        break Label_0083;
                    }
                    catch (final RuntimeException ex) {
                        throw a(ex);
                    }
                    try {
                        if (clazz == null) {
                            return this.Vulcan_Q(new Object[] { l, 0 });
                        }
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    final WrappedPacket wrappedPacket = this;
                    o = this;
                    if (n > 0L) {
                        if (vulcan_T != null) {
                            return wrappedPacket.Vulcan_Q(new Object[] { l, 0 });
                        }
                        o = this.movingObjPos;
                    }
                }
                catch (final RuntimeException ex3) {
                    throw a(ex3);
                }
            }
            try {
                if (o == null) {
                    this.movingObjPos = this.readObject(0, NMSUtils.movingObjectPositionBlockClass);
                }
            }
            catch (final RuntimeException ex4) {
                throw a(ex4);
            }
        }
        final WrappedPacket wrappedPacket = new WrappedPacket(new NMSPacket(this.movingObjPos));
        return wrappedPacket.Vulcan_Q(new Object[] { l, 0 });
    }
    
    public void Vulcan_E(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lio/github/repooper/packetevents/utils/vector/Vector3i;
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore_2       
        //    19: pop            
        //    20: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/blockplace/WrappedPacketInBlockPlace_1_9.b:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: lload_2        
        //    27: dup2           
        //    28: ldc2_w          76493214878921
        //    31: lxor           
        //    32: lstore          5
        //    34: pop2           
        //    35: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/blockplace/WrappedPacketInBlockPlace.Vulcan_T:()[I
        //    38: astore          7
        //    40: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.movingObjectPositionBlockClass:Ljava/lang/Class;
        //    43: aload           7
        //    45: ifnonnull       128
        //    48: ifnonnull       105
        //    51: goto            58
        //    54: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/blockplace/WrappedPacketInBlockPlace_1_9.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    57: athrow         
        //    58: aload_0        
        //    59: lload           5
        //    61: iconst_0       
        //    62: aload           4
        //    64: iconst_3       
        //    65: anewarray       Ljava/lang/Object;
        //    68: dup_x1         
        //    69: swap           
        //    70: iconst_2       
        //    71: swap           
        //    72: aastore        
        //    73: dup_x1         
        //    74: swap           
        //    75: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    78: iconst_1       
        //    79: swap           
        //    80: aastore        
        //    81: dup_x2         
        //    82: dup_x2         
        //    83: pop            
        //    84: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    87: iconst_0       
        //    88: swap           
        //    89: aastore        
        //    90: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/blockplace/WrappedPacketInBlockPlace_1_9.Vulcan_I:([Ljava/lang/Object;)V
        //    93: aload           7
        //    95: ifnull          206
        //    98: goto            105
        //   101: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/blockplace/WrappedPacketInBlockPlace_1_9.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   104: athrow         
        //   105: aload_0        
        //   106: aload           7
        //   108: ifnonnull       168
        //   111: goto            118
        //   114: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/blockplace/WrappedPacketInBlockPlace_1_9.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   117: athrow         
        //   118: getfield        io/github/repooper/packetevents/packetwrappers/play/in/blockplace/WrappedPacketInBlockPlace_1_9.movingObjPos:Ljava/lang/Object;
        //   121: goto            128
        //   124: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/blockplace/WrappedPacketInBlockPlace_1_9.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   127: athrow         
        //   128: ifnonnull       150
        //   131: aload_0        
        //   132: aload_0        
        //   133: iconst_0       
        //   134: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.movingObjectPositionBlockClass:Ljava/lang/Class;
        //   137: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/blockplace/WrappedPacketInBlockPlace_1_9.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //   140: putfield        io/github/repooper/packetevents/packetwrappers/play/in/blockplace/WrappedPacketInBlockPlace_1_9.movingObjPos:Ljava/lang/Object;
        //   143: goto            150
        //   146: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/blockplace/WrappedPacketInBlockPlace_1_9.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   149: athrow         
        //   150: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   153: dup            
        //   154: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   157: dup            
        //   158: aload_0        
        //   159: getfield        io/github/repooper/packetevents/packetwrappers/play/in/blockplace/WrappedPacketInBlockPlace_1_9.movingObjPos:Ljava/lang/Object;
        //   162: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   165: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   168: astore          8
        //   170: aload           8
        //   172: lload           5
        //   174: iconst_0       
        //   175: aload           4
        //   177: iconst_3       
        //   178: anewarray       Ljava/lang/Object;
        //   181: dup_x1         
        //   182: swap           
        //   183: iconst_2       
        //   184: swap           
        //   185: aastore        
        //   186: dup_x1         
        //   187: swap           
        //   188: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   191: iconst_1       
        //   192: swap           
        //   193: aastore        
        //   194: dup_x2         
        //   195: dup_x2         
        //   196: pop            
        //   197: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   200: iconst_0       
        //   201: swap           
        //   202: aastore        
        //   203: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.Vulcan_I:([Ljava/lang/Object;)V
        //   206: return         
        //    StackMapTable: 00 0C FF 00 36 00 06 07 00 02 07 00 29 04 07 00 4D 04 07 00 2B 00 01 07 00 11 03 6A 07 00 11 03 48 07 00 11 43 07 00 02 45 07 00 11 43 07 00 31 51 07 00 11 03 51 07 00 04 25
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  40     51     54     58     Ljava/lang/RuntimeException;
        //  48     98     101    105    Ljava/lang/RuntimeException;
        //  58     111    114    118    Ljava/lang/RuntimeException;
        //  105    121    124    128    Ljava/lang/RuntimeException;
        //  128    143    146    150    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0058:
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
    
    public Direction Vulcan_M(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/blockplace/WrappedPacketInBlockPlace_1_9.b:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/blockplace/WrappedPacketInBlockPlace.Vulcan_T:()[I
        //    21: astore          4
        //    23: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.movingObjectPositionBlockClass:Ljava/lang/Class;
        //    26: aload           4
        //    28: ifnonnull       85
        //    31: ifnonnull       62
        //    34: goto            41
        //    37: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/blockplace/WrappedPacketInBlockPlace_1_9.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    40: athrow         
        //    41: aload_0        
        //    42: iconst_0       
        //    43: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.enumDirectionClass:Ljava/lang/Class;
        //    46: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/blockplace/WrappedPacketInBlockPlace_1_9.readEnumConstant:(ILjava/lang/Class;)Ljava/lang/Enum;
        //    49: astore          5
        //    51: lload_2        
        //    52: lconst_0       
        //    53: lcmp           
        //    54: ifle            62
        //    57: aload           4
        //    59: ifnull          138
        //    62: aload_0        
        //    63: aload           4
        //    65: ifnonnull       125
        //    68: goto            75
        //    71: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/blockplace/WrappedPacketInBlockPlace_1_9.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    74: athrow         
        //    75: getfield        io/github/repooper/packetevents/packetwrappers/play/in/blockplace/WrappedPacketInBlockPlace_1_9.movingObjPos:Ljava/lang/Object;
        //    78: goto            85
        //    81: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/blockplace/WrappedPacketInBlockPlace_1_9.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    84: athrow         
        //    85: ifnonnull       107
        //    88: aload_0        
        //    89: aload_0        
        //    90: iconst_0       
        //    91: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.movingObjectPositionBlockClass:Ljava/lang/Class;
        //    94: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/blockplace/WrappedPacketInBlockPlace_1_9.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //    97: putfield        io/github/repooper/packetevents/packetwrappers/play/in/blockplace/WrappedPacketInBlockPlace_1_9.movingObjPos:Ljava/lang/Object;
        //   100: goto            107
        //   103: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/blockplace/WrappedPacketInBlockPlace_1_9.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   106: athrow         
        //   107: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   110: dup            
        //   111: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   114: dup            
        //   115: aload_0        
        //   116: getfield        io/github/repooper/packetevents/packetwrappers/play/in/blockplace/WrappedPacketInBlockPlace_1_9.movingObjPos:Ljava/lang/Object;
        //   119: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   122: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   125: astore          6
        //   127: aload           6
        //   129: iconst_0       
        //   130: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.enumDirectionClass:Ljava/lang/Class;
        //   133: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.readEnumConstant:(ILjava/lang/Class;)Ljava/lang/Enum;
        //   136: astore          5
        //   138: invokestatic    io/github/repooper/packetevents/utils/player/Direction.values:()[Lio/github/repooper/packetevents/utils/player/Direction;
        //   141: aload           5
        //   143: invokevirtual   java/lang/Enum.ordinal:()I
        //   146: aaload         
        //   147: areturn        
        //    StackMapTable: 00 0B FF 00 25 00 04 07 00 02 07 00 29 04 07 00 2B 00 01 07 00 11 03 14 48 07 00 11 43 07 00 02 45 07 00 11 43 07 00 31 51 07 00 11 03 51 07 00 04 FC 00 0C 07 00 5F
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     34     37     41     Ljava/lang/RuntimeException;
        //  51     68     71     75     Ljava/lang/RuntimeException;
        //  62     78     81     85     Ljava/lang/RuntimeException;
        //  85     100    103    107    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0062:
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
    
    public void Vulcan_X(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lio/github/repooper/packetevents/utils/player/Direction;
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Long;
        //    14: invokevirtual   java/lang/Long.longValue:()J
        //    17: lstore_3       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/packetwrappers/play/in/blockplace/WrappedPacketInBlockPlace_1_9.b:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/blockplace/WrappedPacketInBlockPlace.Vulcan_T:()[I
        //    28: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.enumDirectionClass:Ljava/lang/Class;
        //    31: aload_2        
        //    32: invokevirtual   io/github/repooper/packetevents/utils/player/Direction.ordinal:()I
        //    35: iconst_2       
        //    36: anewarray       Ljava/lang/Object;
        //    39: dup_x1         
        //    40: swap           
        //    41: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    44: iconst_1       
        //    45: swap           
        //    46: aastore        
        //    47: dup_x1         
        //    48: swap           
        //    49: iconst_0       
        //    50: swap           
        //    51: aastore        
        //    52: invokestatic    io/github/repooper/packetevents/utils/enums/EnumUtil.Vulcan_d:([Ljava/lang/Object;)Ljava/lang/Enum;
        //    55: astore          6
        //    57: astore          5
        //    59: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.movingObjectPositionBlockClass:Ljava/lang/Class;
        //    62: aload           5
        //    64: ifnonnull       119
        //    67: ifnonnull       96
        //    70: goto            77
        //    73: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/blockplace/WrappedPacketInBlockPlace_1_9.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    76: athrow         
        //    77: aload_0        
        //    78: iconst_0       
        //    79: aload           6
        //    81: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/blockplace/WrappedPacketInBlockPlace_1_9.writeEnumConstant:(ILjava/lang/Enum;)V
        //    84: aload           5
        //    86: ifnull          169
        //    89: goto            96
        //    92: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/blockplace/WrappedPacketInBlockPlace_1_9.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    95: athrow         
        //    96: aload_0        
        //    97: aload           5
        //    99: ifnonnull       159
        //   102: goto            109
        //   105: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/blockplace/WrappedPacketInBlockPlace_1_9.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   108: athrow         
        //   109: getfield        io/github/repooper/packetevents/packetwrappers/play/in/blockplace/WrappedPacketInBlockPlace_1_9.movingObjPos:Ljava/lang/Object;
        //   112: goto            119
        //   115: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/blockplace/WrappedPacketInBlockPlace_1_9.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   118: athrow         
        //   119: ifnonnull       141
        //   122: aload_0        
        //   123: aload_0        
        //   124: iconst_0       
        //   125: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.movingObjectPositionBlockClass:Ljava/lang/Class;
        //   128: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/in/blockplace/WrappedPacketInBlockPlace_1_9.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //   131: putfield        io/github/repooper/packetevents/packetwrappers/play/in/blockplace/WrappedPacketInBlockPlace_1_9.movingObjPos:Ljava/lang/Object;
        //   134: goto            141
        //   137: invokestatic    io/github/repooper/packetevents/packetwrappers/play/in/blockplace/WrappedPacketInBlockPlace_1_9.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   140: athrow         
        //   141: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   144: dup            
        //   145: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   148: dup            
        //   149: aload_0        
        //   150: getfield        io/github/repooper/packetevents/packetwrappers/play/in/blockplace/WrappedPacketInBlockPlace_1_9.movingObjPos:Ljava/lang/Object;
        //   153: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   156: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   159: astore          7
        //   161: aload           7
        //   163: iconst_0       
        //   164: aload           6
        //   166: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.writeEnumConstant:(ILjava/lang/Enum;)V
        //   169: return         
        //    StackMapTable: 00 0C FF 00 49 00 06 07 00 02 07 00 29 07 00 61 04 07 00 2B 07 00 5F 00 01 07 00 11 03 4E 07 00 11 03 48 07 00 11 43 07 00 02 45 07 00 11 43 07 00 31 51 07 00 11 03 51 07 00 04 09
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  59     70     73     77     Ljava/lang/RuntimeException;
        //  67     89     92     96     Ljava/lang/RuntimeException;
        //  77     102    105    109    Ljava/lang/RuntimeException;
        //  96     112    115    119    Ljava/lang/RuntimeException;
        //  119    134    137    141    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0077:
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
    
    static {
        b = Vulcan_a.a(5592022445046380586L, -5529043835907086774L, MethodHandles.lookup().lookupClass()).a(11911279124078L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
