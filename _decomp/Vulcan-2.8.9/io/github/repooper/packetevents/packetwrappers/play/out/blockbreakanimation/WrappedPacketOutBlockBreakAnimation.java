// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.blockbreakanimation;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Server;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import me.frep.vulcan.spigot.check.AbstractCheck;
import org.bukkit.entity.Entity;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.utils.vector.Vector3i;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.api.helper.WrappedPacketEntityAbstraction;

public class WrappedPacketOutBlockBreakAnimation extends WrappedPacketEntityAbstraction implements SendableWrapper
{
    private static Constructor packetConstructor;
    private static boolean v_1_7_10;
    private Vector3i blockPosition;
    private int destroyStage;
    private static int[] Vulcan__;
    private static final long c;
    
    public WrappedPacketOutBlockBreakAnimation(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutBlockBreakAnimation(final int entityID, final Vector3i blockPosition, final int destroyStage) {
        this.entityID = entityID;
        this.blockPosition = blockPosition;
        this.destroyStage = destroyStage;
    }
    
    public WrappedPacketOutBlockBreakAnimation(final Entity entity, final Vector3i blockPosition, final int destroyStage) {
        final long n = WrappedPacketOutBlockBreakAnimation.c ^ 0x69F566C0BC31L;
        Vulcan_t();
        this.entityID = entity.getEntityId();
        this.entity = entity;
        this.blockPosition = blockPosition;
        try {
            this.destroyStage = destroyStage;
            if (AbstractCheck.Vulcan_U() == 0) {
                Vulcan_v(new int[5]);
            }
        }
        catch (final RuntimeException ex) {
            throw a((Exception)ex);
        }
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        ((Long)array[0]).longValue();
        WrappedPacketOutBlockBreakAnimation.v_1_7_10 = WrappedPacketOutBlockBreakAnimation.version.Vulcan_S(ServerVersion.v_1_8);
        try {
            WrappedPacketOutBlockBreakAnimation.packetConstructor = PacketTypeClasses$Play$Server.BLOCK_BREAK_ANIMATION.getConstructor(Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE);
        }
        catch (final NoSuchMethodException ex) {
            try {
                WrappedPacketOutBlockBreakAnimation.packetConstructor = PacketTypeClasses$Play$Server.BLOCK_BREAK_ANIMATION.getConstructor(Integer.TYPE, NMSUtils.blockPosClass, Integer.TYPE);
            }
            catch (final NoSuchMethodException ex2) {
                ex2.printStackTrace();
            }
        }
    }
    
    public Vector3i Vulcan_O(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.c:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: lload_2        
        //    19: dup2           
        //    20: ldc2_w          119133710138968
        //    23: lxor           
        //    24: lstore          4
        //    26: pop2           
        //    27: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.Vulcan_t:()[I
        //    30: astore          6
        //    32: aload_0        
        //    33: aload           6
        //    35: ifnonnull       148
        //    38: getfield        io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    41: ifnull          147
        //    44: goto            51
        //    47: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    50: athrow         
        //    51: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.v_1_7_10:Z
        //    54: aload           6
        //    56: ifnonnull       88
        //    59: goto            66
        //    62: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    65: athrow         
        //    66: ifeq            118
        //    69: goto            76
        //    72: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    75: athrow         
        //    76: aload_0        
        //    77: iconst_1       
        //    78: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.readInt:(I)I
        //    81: goto            88
        //    84: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    87: athrow         
        //    88: istore          7
        //    90: aload_0        
        //    91: iconst_2       
        //    92: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.readInt:(I)I
        //    95: istore          8
        //    97: aload_0        
        //    98: iconst_3       
        //    99: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.readInt:(I)I
        //   102: istore          9
        //   104: new             Lio/github/repooper/packetevents/utils/vector/Vector3i;
        //   107: dup            
        //   108: iload           7
        //   110: iload           8
        //   112: iload           9
        //   114: invokespecial   io/github/repooper/packetevents/utils/vector/Vector3i.<init>:(III)V
        //   117: areturn        
        //   118: aload_0        
        //   119: lload           4
        //   121: iconst_0       
        //   122: iconst_2       
        //   123: anewarray       Ljava/lang/Object;
        //   126: dup_x1         
        //   127: swap           
        //   128: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   131: iconst_1       
        //   132: swap           
        //   133: aastore        
        //   134: dup_x2         
        //   135: dup_x2         
        //   136: pop            
        //   137: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   140: iconst_0       
        //   141: swap           
        //   142: aastore        
        //   143: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.Vulcan_Q:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/vector/Vector3i;
        //   146: areturn        
        //   147: aload_0        
        //   148: getfield        io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.blockPosition:Lio/github/repooper/packetevents/utils/vector/Vector3i;
        //   151: areturn        
        //    StackMapTable: 00 0B FF 00 2F 00 05 07 00 02 07 00 75 04 04 07 00 43 00 01 07 00 25 03 4A 07 00 25 43 01 45 07 00 25 03 47 07 00 25 43 01 1D 1C 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  32     44     47     51     Ljava/lang/RuntimeException;
        //  38     59     62     66     Ljava/lang/RuntimeException;
        //  51     69     72     76     Ljava/lang/RuntimeException;
        //  66     81     84     88     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0051:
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
    
    public void Vulcan_D(final Object[] p0) {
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
        //    14: checkcast       Lio/github/repooper/packetevents/utils/vector/Vector3i;
        //    17: astore_2       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.c:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: lload_3        
        //    26: dup2           
        //    27: ldc2_w          3686792483596
        //    30: lxor           
        //    31: lstore          5
        //    33: pop2           
        //    34: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.Vulcan_t:()[I
        //    37: astore          7
        //    39: aload_0        
        //    40: aload           7
        //    42: ifnonnull       170
        //    45: getfield        io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    48: ifnull          162
        //    51: goto            58
        //    54: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    57: athrow         
        //    58: lload_3        
        //    59: lconst_0       
        //    60: lcmp           
        //    61: ifle            150
        //    64: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.v_1_7_10:Z
        //    67: ifeq            116
        //    70: goto            77
        //    73: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    76: athrow         
        //    77: aload_0        
        //    78: iconst_1       
        //    79: aload_2        
        //    80: getfield        io/github/repooper/packetevents/utils/vector/Vector3i.x:I
        //    83: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.writeInt:(II)V
        //    86: aload_0        
        //    87: iconst_2       
        //    88: aload_2        
        //    89: getfield        io/github/repooper/packetevents/utils/vector/Vector3i.y:I
        //    92: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.writeInt:(II)V
        //    95: aload_0        
        //    96: iconst_3       
        //    97: aload_2        
        //    98: getfield        io/github/repooper/packetevents/utils/vector/Vector3i.z:I
        //   101: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.writeInt:(II)V
        //   104: aload           7
        //   106: ifnull          174
        //   109: goto            116
        //   112: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   115: athrow         
        //   116: aload_0        
        //   117: lload           5
        //   119: iconst_0       
        //   120: aload_2        
        //   121: iconst_3       
        //   122: anewarray       Ljava/lang/Object;
        //   125: dup_x1         
        //   126: swap           
        //   127: iconst_2       
        //   128: swap           
        //   129: aastore        
        //   130: dup_x1         
        //   131: swap           
        //   132: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   135: iconst_1       
        //   136: swap           
        //   137: aastore        
        //   138: dup_x2         
        //   139: dup_x2         
        //   140: pop            
        //   141: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   144: iconst_0       
        //   145: swap           
        //   146: aastore        
        //   147: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.Vulcan_I:([Ljava/lang/Object;)V
        //   150: aload           7
        //   152: ifnull          174
        //   155: goto            162
        //   158: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   161: athrow         
        //   162: aload_0        
        //   163: goto            170
        //   166: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   169: athrow         
        //   170: aload_2        
        //   171: putfield        io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.blockPosition:Lio/github/repooper/packetevents/utils/vector/Vector3i;
        //   174: return         
        //    StackMapTable: 00 0C FF 00 36 00 06 07 00 02 07 00 75 07 00 42 04 04 07 00 43 00 01 07 00 25 03 4E 07 00 25 03 62 07 00 25 03 21 47 07 00 25 03 43 07 00 25 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  39     51     54     58     Ljava/lang/RuntimeException;
        //  45     70     73     77     Ljava/lang/RuntimeException;
        //  58     109    112    116    Ljava/lang/RuntimeException;
        //  77     155    158    162    Ljava/lang/RuntimeException;
        //  116    163    166    170    Ljava/lang/RuntimeException;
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
    
    public int Vulcan_o(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.c:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.Vulcan_t:()[I
        //    21: astore          4
        //    23: aload_0        
        //    24: aload           4
        //    26: ifnonnull       82
        //    29: getfield        io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    32: ifnull          81
        //    35: goto            42
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    41: athrow         
        //    42: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.v_1_7_10:Z
        //    45: aload           4
        //    47: ifnonnull       68
        //    50: goto            57
        //    53: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    56: athrow         
        //    57: ifeq            71
        //    60: goto            67
        //    63: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    66: athrow         
        //    67: iconst_4       
        //    68: goto            72
        //    71: iconst_1       
        //    72: istore          5
        //    74: aload_0        
        //    75: iload           5
        //    77: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.readInt:(I)I
        //    80: ireturn        
        //    81: aload_0        
        //    82: getfield        io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.destroyStage:I
        //    85: ireturn        
        //    StackMapTable: 00 0B FF 00 26 00 04 07 00 02 07 00 75 04 07 00 43 00 01 07 00 25 03 4A 07 00 25 43 01 45 07 00 25 03 40 01 02 40 01 08 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     35     38     42     Ljava/lang/RuntimeException;
        //  29     50     53     57     Ljava/lang/RuntimeException;
        //  42     60     63     67     Ljava/lang/RuntimeException;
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
    
    public void Vulcan_e(final Object[] p0) {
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
        //    10: istore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Long;
        //    17: invokevirtual   java/lang/Long.longValue:()J
        //    20: lstore_3       
        //    21: pop            
        //    22: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.c:J
        //    25: lload_3        
        //    26: lxor           
        //    27: lstore_3       
        //    28: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.Vulcan_t:()[I
        //    31: astore          5
        //    33: aload_0        
        //    34: aload           5
        //    36: ifnonnull       110
        //    39: getfield        io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    42: ifnull          102
        //    45: goto            52
        //    48: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    51: athrow         
        //    52: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.v_1_7_10:Z
        //    55: aload           5
        //    57: ifnonnull       78
        //    60: goto            67
        //    63: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    66: athrow         
        //    67: ifeq            81
        //    70: goto            77
        //    73: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    76: athrow         
        //    77: iconst_4       
        //    78: goto            82
        //    81: iconst_1       
        //    82: istore          6
        //    84: aload_0        
        //    85: lload_3        
        //    86: lconst_0       
        //    87: lcmp           
        //    88: iflt            103
        //    91: iload           6
        //    93: iload_2        
        //    94: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.writeInt:(II)V
        //    97: aload           5
        //    99: ifnull          114
        //   102: aload_0        
        //   103: goto            110
        //   106: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   109: athrow         
        //   110: iload_2        
        //   111: putfield        io/github/repooper/packetevents/packetwrappers/play/out/blockbreakanimation/WrappedPacketOutBlockBreakAnimation.destroyStage:I
        //   114: return         
        //    StackMapTable: 00 0E FF 00 30 00 05 07 00 02 07 00 75 01 04 07 00 43 00 01 07 00 25 03 4A 07 00 25 43 01 45 07 00 25 03 40 01 02 40 01 13 40 07 00 02 42 07 00 25 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  33     45     48     52     Ljava/lang/RuntimeException;
        //  39     60     63     67     Ljava/lang/RuntimeException;
        //  52     70     73     77     Ljava/lang/RuntimeException;
        //  84     103    106    110    Ljava/lang/RuntimeException;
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
        final long n = WrappedPacketOutBlockBreakAnimation.c ^ 0x479F0A141D89L;
        final long n2 = n ^ 0x42E6DDD11BD0L;
        final long n3 = n ^ 0x194C7F07F0E1L;
        final long l = n ^ 0x3A9CC3315A83L;
        final int[] vulcan_t = Vulcan_t();
        final Vector3i vulcan_O = this.Vulcan_O(new Object[] { l });
        final int[] array = vulcan_t;
        try {
            if (WrappedPacketOutBlockBreakAnimation.v_1_7_10) {
                return WrappedPacketOutBlockBreakAnimation.packetConstructor.newInstance(this.Vulcan_M(new Object[] { n2 }), vulcan_O.x, vulcan_O.y, vulcan_O.z, this.Vulcan_o(new Object[] { n3 }));
            }
        }
        catch (final Exception ex) {
            throw a(ex);
        }
        final Object instance = WrappedPacketOutBlockBreakAnimation.packetConstructor.newInstance(this.Vulcan_M(new Object[] { n2 }), NMSUtils.Vulcan_d(new Object[] { vulcan_O }), this.Vulcan_o(new Object[] { n3 }));
        if (array != null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
        return instance;
    }
    
    public static void Vulcan_v(final int[] vulcan__) {
        WrappedPacketOutBlockBreakAnimation.Vulcan__ = vulcan__;
    }
    
    public static int[] Vulcan_t() {
        return WrappedPacketOutBlockBreakAnimation.Vulcan__;
    }
    
    static {
        c = Vulcan_a.a(9066519697749762697L, 2669211662694063604L, MethodHandles.lookup().lookupClass()).a(130811410959581L);
        if (Vulcan_t() != null) {
            Vulcan_v(new int[3]);
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
