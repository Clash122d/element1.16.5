// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.entitymetadata;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.utils.google.OptionalUtils;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedWatchableObject extends WrappedPacket
{
    private static int valueIndex;
    private static Class googleOptionalClass;
    private static int[] Vulcan_V;
    private static final long b;
    
    public WrappedWatchableObject(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final int[] vulcan_d = Vulcan_d();
        boolean vulcan_i = false;
        Label_0110: {
            Label_0094: {
                boolean vulcan_E = false;
                int[] array2 = null;
                Label_0078: {
                    Label_0047: {
                        boolean b;
                        try {
                            b = (vulcan_E = (vulcan_i = WrappedWatchableObject.version.Vulcan_i(ServerVersion.v_1_19_3)));
                            array2 = vulcan_d;
                            if (longValue < 0L) {
                                break Label_0094;
                            }
                            if (array2 != null) {
                                break Label_0094;
                            }
                            if (b) {
                                break Label_0047;
                            }
                            break Label_0078;
                        }
                        catch (final ClassNotFoundException ex) {
                            throw a(ex);
                        }
                        try {
                            if (b) {
                                WrappedWatchableObject.valueIndex = 2;
                                final String s = "com.google.common.base.Optional";
                                WrappedWatchableObject.googleOptionalClass = Class.forName(s);
                                return;
                            }
                            break Label_0078;
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    try {
                        final String s = "com.google.common.base.Optional";
                        WrappedWatchableObject.googleOptionalClass = Class.forName(s);
                        return;
                    }
                    catch (final ClassNotFoundException ex3) {
                        ex3.printStackTrace();
                        if (vulcan_d == null) {
                            return;
                        }
                    }
                    try {
                        vulcan_i = (vulcan_E = WrappedWatchableObject.version.Vulcan_E(ServerVersion.v_1_8_8));
                    }
                    catch (final ClassNotFoundException ex4) {
                        throw a(ex4);
                    }
                }
                try {
                    if (array2 != null) {
                        break Label_0110;
                    }
                    if (!vulcan_E) {
                        return;
                    }
                }
                catch (final ClassNotFoundException ex5) {
                    throw a(ex5);
                }
            }
            vulcan_i = true;
        }
        WrappedWatchableObject.valueIndex = (vulcan_i ? 1 : 0);
        try {
            WrappedWatchableObject.googleOptionalClass = Class.forName("com.google.common.base.Optional");
        }
        catch (final ClassNotFoundException ex6) {
            ex6.printStackTrace();
        }
    }
    
    public int Vulcan_q(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitymetadata/WrappedWatchableObject.b:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitymetadata/WrappedWatchableObject.Vulcan_d:()[I
        //    21: astore          4
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitymetadata/WrappedWatchableObject.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    26: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_8_8:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    29: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_E:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    32: aload           4
        //    34: ifnonnull       115
        //    37: ifeq            110
        //    40: goto            47
        //    43: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitymetadata/WrappedWatchableObject.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    46: athrow         
        //    47: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitymetadata/WrappedWatchableObject.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    50: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_19_3:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    53: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_S:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    56: aload           4
        //    58: ifnonnull       115
        //    61: goto            68
        //    64: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitymetadata/WrappedWatchableObject.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    67: athrow         
        //    68: ifeq            110
        //    71: goto            78
        //    74: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitymetadata/WrappedWatchableObject.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    77: athrow         
        //    78: aload_0        
        //    79: iconst_0       
        //    80: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entitymetadata/WrappedWatchableObject.readAnyObject:(I)Ljava/lang/Object;
        //    83: astore          5
        //    85: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //    88: dup            
        //    89: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    92: dup            
        //    93: aload           5
        //    95: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //    98: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   101: astore          6
        //   103: aload           6
        //   105: iconst_0       
        //   106: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.readInt:(I)I
        //   109: ireturn        
        //   110: aload_0        
        //   111: iconst_0       
        //   112: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entitymetadata/WrappedWatchableObject.readInt:(I)I
        //   115: ireturn        
        //    StackMapTable: 00 08 FF 00 2B 00 04 07 00 02 07 00 30 04 07 00 31 00 01 07 00 17 03 50 07 00 17 43 01 45 07 00 17 03 1F 44 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     40     43     47     Ljava/lang/RuntimeException;
        //  37     61     64     68     Ljava/lang/RuntimeException;
        //  47     71     74     78     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0047:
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
    
    public void Vulcan_b(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/Integer;
        //    17: invokevirtual   java/lang/Integer.intValue:()I
        //    20: istore_2       
        //    21: pop            
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitymetadata/WrappedWatchableObject.b:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitymetadata/WrappedWatchableObject.Vulcan_d:()[I
        //    31: astore          5
        //    33: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitymetadata/WrappedWatchableObject.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    36: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_8_8:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    39: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_E:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    42: aload           5
        //    44: ifnonnull       85
        //    47: ifeq            138
        //    50: goto            57
        //    53: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitymetadata/WrappedWatchableObject.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    56: athrow         
        //    57: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitymetadata/WrappedWatchableObject.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    60: aload           5
        //    62: ifnonnull       100
        //    65: goto            72
        //    68: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitymetadata/WrappedWatchableObject.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    71: athrow         
        //    72: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_19_3:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    75: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_S:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    78: goto            85
        //    81: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitymetadata/WrappedWatchableObject.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    84: athrow         
        //    85: ifeq            138
        //    88: aload_0        
        //    89: iconst_0       
        //    90: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entitymetadata/WrappedWatchableObject.readAnyObject:(I)Ljava/lang/Object;
        //    93: goto            100
        //    96: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitymetadata/WrappedWatchableObject.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    99: athrow         
        //   100: astore          6
        //   102: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   105: dup            
        //   106: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   109: dup            
        //   110: aload           6
        //   112: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   115: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   118: astore          7
        //   120: aload           7
        //   122: iconst_0       
        //   123: iload_2        
        //   124: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.writeInt:(II)V
        //   127: lload_3        
        //   128: lconst_0       
        //   129: lcmp           
        //   130: ifle            144
        //   133: aload           5
        //   135: ifnull          151
        //   138: aload_0        
        //   139: iconst_0       
        //   140: iload_2        
        //   141: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entitymetadata/WrappedWatchableObject.writeInt:(II)V
        //   144: goto            151
        //   147: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitymetadata/WrappedWatchableObject.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   150: athrow         
        //   151: return         
        //    StackMapTable: 00 0C FF 00 35 00 05 07 00 02 07 00 30 01 04 07 00 31 00 01 07 00 17 03 4A 07 00 17 43 07 00 27 48 07 00 17 43 01 4A 07 00 17 43 07 00 69 25 05 42 07 00 17 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  33     50     53     57     Ljava/lang/RuntimeException;
        //  47     65     68     72     Ljava/lang/RuntimeException;
        //  57     78     81     85     Ljava/lang/RuntimeException;
        //  85     93     96     100    Ljava/lang/RuntimeException;
        //  120    144    147    151    Ljava/lang/RuntimeException;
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
    
    public boolean Vulcan_K(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitymetadata/WrappedWatchableObject.b:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitymetadata/WrappedWatchableObject.Vulcan_d:()[I
        //    21: astore          4
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entitymetadata/WrappedWatchableObject.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    26: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_19_3:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    29: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_S:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //    32: aload           4
        //    34: ifnonnull       75
        //    37: ifeq            74
        //    40: goto            47
        //    43: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitymetadata/WrappedWatchableObject.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    46: athrow         
        //    47: aload_0        
        //    48: iconst_0       
        //    49: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entitymetadata/WrappedWatchableObject.readBoolean:(I)Z
        //    52: aload           4
        //    54: ifnonnull       75
        //    57: goto            64
        //    60: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitymetadata/WrappedWatchableObject.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    63: athrow         
        //    64: ifeq            78
        //    67: goto            74
        //    70: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entitymetadata/WrappedWatchableObject.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    73: athrow         
        //    74: iconst_1       
        //    75: goto            79
        //    78: iconst_0       
        //    79: ireturn        
        //    StackMapTable: 00 09 FF 00 2B 00 04 07 00 02 07 00 30 04 07 00 31 00 01 07 00 17 03 4C 07 00 17 43 01 45 07 00 17 03 40 01 02 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     40     43     47     Ljava/lang/RuntimeException;
        //  37     57     60     64     Ljava/lang/RuntimeException;
        //  47     67     70     74     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0047:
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
    
    public void Vulcan_G(final Object[] array) {
        final boolean booleanValue = (boolean)array[0];
        final long n = WrappedWatchableObject.b ^ (long)array[1];
        try {
            if (WrappedWatchableObject.version.Vulcan_S(ServerVersion.v_1_19_3)) {
                this.writeBoolean(0, booleanValue);
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    public Object Vulcan_l(final Object[] array) {
        return this.readAnyObject(WrappedWatchableObject.valueIndex);
    }
    
    public void Vulcan_i(final Object[] array) {
        this.writeAnyObject(WrappedWatchableObject.valueIndex, array[0]);
    }
    
    protected Object Vulcan_q(final Object[] array) {
        final long n = WrappedWatchableObject.b ^ (long)array[0];
        final int[] vulcan_d = Vulcan_d();
        final Object vulcan_l = this.Vulcan_l(new Object[0]);
        final Class<?> class1 = vulcan_l.getClass();
        final int[] array2 = vulcan_d;
        Object o = null;
        int[] array3 = null;
        Label_0168: {
            Label_0144: {
                boolean b2 = false;
                Label_0118: {
                    boolean equals = false;
                    Label_0090: {
                        Label_0063: {
                            boolean b;
                            try {
                                b = (equals = (b2 = class1.equals(WrappedWatchableObject.googleOptionalClass)));
                                if (array2 != null) {
                                    break Label_0090;
                                }
                                if (b) {
                                    break Label_0063;
                                }
                                break Label_0063;
                            }
                            catch (final RuntimeException ex) {
                                throw a(ex);
                            }
                            try {
                                if (b) {
                                    return OptionalUtils.Vulcan_D(new Object[] { vulcan_l });
                                }
                            }
                            catch (final RuntimeException ex2) {
                                throw a(ex2);
                            }
                        }
                        b2 = (equals = class1.equals(NMSUtils.iChatBaseComponentClass));
                        try {
                            if (n < 0L || array2 != null) {
                                break Label_0144;
                            }
                            if (equals) {
                                return vulcan_l;
                            }
                            break Label_0118;
                        }
                        catch (final RuntimeException ex3) {
                            throw a(ex3);
                        }
                    }
                    try {
                        if (equals) {
                            return vulcan_l;
                        }
                    }
                    catch (final RuntimeException ex4) {
                        throw a(ex4);
                    }
                    try {
                        final Class<?> clazz = (Class<?>)(o = class1);
                        array3 = array2;
                        if (n < 0L) {
                            break Label_0168;
                        }
                        if (array3 != null) {
                            break Label_0168;
                        }
                        b2 = clazz.equals(NMSUtils.nmsItemStackClass);
                    }
                    catch (final RuntimeException ex5) {
                        throw a(ex5);
                    }
                }
                try {
                    if (b2) {
                        return NMSUtils.Vulcan_k(new Object[] { vulcan_l });
                    }
                }
                catch (final RuntimeException ex6) {
                    throw a(ex6);
                }
            }
            o = vulcan_l;
        }
        if (array3 != null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
        return o;
    }
    
    protected void Vulcan_c(final Object[] array) {
        final Object o = array[0];
    }
    
    static {
        b = Vulcan_a.a(-8122705688039659553L, 1367285161184270223L, MethodHandles.lookup().lookupClass()).a(45226755016506L);
        final int[] array = null;
        WrappedWatchableObject.valueIndex = 2;
        Vulcan_v(array);
    }
    
    public static void Vulcan_v(final int[] vulcan_V) {
        WrappedWatchableObject.Vulcan_V = vulcan_V;
    }
    
    public static int[] Vulcan_d() {
        return WrappedWatchableObject.Vulcan_V;
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
