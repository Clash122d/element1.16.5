// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.spawnentity;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.Optional;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.utils.vector.Vector3d;
import java.util.UUID;
import io.github.repooper.packetevents.packetwrappers.api.helper.WrappedPacketEntityAbstraction;

public class WrappedPacketOutSpawnEntity extends WrappedPacketEntityAbstraction
{
    private static boolean v_1_9;
    private static boolean v_1_17;
    private static final float rotationFactor = 0.7111111f;
    private UUID uuid;
    private Vector3d position;
    private Vector3d velocity;
    private float pitch;
    private float yaw;
    private static String Vulcan_q;
    private static final long c;
    
    public WrappedPacketOutSpawnEntity(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long longValue = (long)array[0];
        final String vulcan_k = Vulcan_k();
        WrappedPacketOutSpawnEntity.v_1_9 = WrappedPacketOutSpawnEntity.version.Vulcan_i(ServerVersion.v_1_9);
        final String s = vulcan_k;
        int n;
        final int v_1_17 = n = (WrappedPacketOutSpawnEntity.version.Vulcan_i(ServerVersion.v_1_17) ? 1 : 0);
        if (longValue > 0L) {
            WrappedPacketOutSpawnEntity.v_1_17 = (v_1_17 != 0);
            if (s != null) {
                return;
            }
            n = AbstractCheck.Vulcan_U();
        }
        int n2 = n;
        AbstractCheck.Vulcan_y(++n2);
    }
    
    public Optional Vulcan_q(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.c:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.Vulcan_k:()Ljava/lang/String;
        //    21: astore          4
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.v_1_9:Z
        //    26: ifeq            78
        //    29: aload_0        
        //    30: aload           4
        //    32: ifnull          71
        //    35: goto            42
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    41: athrow         
        //    42: getfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    45: ifnull          70
        //    48: goto            55
        //    51: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    54: athrow         
        //    55: aload_0        
        //    56: iconst_0       
        //    57: ldc             Ljava/util/UUID;.class
        //    59: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //    62: invokestatic    java/util/Optional.of:(Ljava/lang/Object;)Ljava/util/Optional;
        //    65: areturn        
        //    66: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    69: athrow         
        //    70: aload_0        
        //    71: getfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.uuid:Ljava/util/UUID;
        //    74: invokestatic    java/util/Optional.of:(Ljava/lang/Object;)Ljava/util/Optional;
        //    77: areturn        
        //    78: invokestatic    java/util/Optional.empty:()Ljava/util/Optional;
        //    81: areturn        
        //    StackMapTable: 00 08 FF 00 26 00 04 07 00 02 07 00 40 04 07 00 42 00 01 07 00 49 43 07 00 02 48 07 00 49 03 4A 07 00 49 03 40 07 00 02 06
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     35     38     42     Ljava/lang/RuntimeException;
        //  29     48     51     55     Ljava/lang/RuntimeException;
        //  42     66     66     70     Ljava/lang/RuntimeException;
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
    
    public void Vulcan_P(final Object[] p0) {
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
        //    14: checkcast       Ljava/util/UUID;
        //    17: astore_2       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.c:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.Vulcan_k:()Ljava/lang/String;
        //    28: astore          5
        //    30: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.v_1_9:Z
        //    33: ifeq            98
        //    36: aload_0        
        //    37: aload           5
        //    39: ifnull          94
        //    42: goto            49
        //    45: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    48: athrow         
        //    49: lload_3        
        //    50: lconst_0       
        //    51: lcmp           
        //    52: iflt            87
        //    55: getfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    58: ifnull          86
        //    61: goto            68
        //    64: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    67: athrow         
        //    68: aload_0        
        //    69: iconst_0       
        //    70: aload_2        
        //    71: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.writeObject:(ILjava/lang/Object;)V
        //    74: aload           5
        //    76: ifnonnull       98
        //    79: goto            86
        //    82: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    85: athrow         
        //    86: aload_0        
        //    87: goto            94
        //    90: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    93: athrow         
        //    94: aload_2        
        //    95: putfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.uuid:Ljava/util/UUID;
        //    98: return         
        //    StackMapTable: 00 0A FF 00 2D 00 05 07 00 02 07 00 40 07 00 55 04 07 00 42 00 01 07 00 49 43 07 00 02 4E 07 00 49 03 4D 07 00 49 03 40 07 00 02 42 07 00 49 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  30     42     45     49     Ljava/lang/RuntimeException;
        //  36     61     64     68     Ljava/lang/RuntimeException;
        //  49     79     82     86     Ljava/lang/RuntimeException;
        //  68     87     90     94     Ljava/lang/RuntimeException;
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
    
    public Vector3d Vulcan_e(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.c:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.Vulcan_k:()Ljava/lang/String;
        //    21: astore          4
        //    23: aload_0        
        //    24: aload           4
        //    26: ifnull          230
        //    29: getfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    32: ifnull          229
        //    35: goto            42
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    41: athrow         
        //    42: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.v_1_9:Z
        //    45: aload           4
        //    47: ifnull          184
        //    50: goto            57
        //    53: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    56: athrow         
        //    57: lload_2        
        //    58: lconst_0       
        //    59: lcmp           
        //    60: ifle            177
        //    63: ifeq            172
        //    66: goto            73
        //    69: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    72: athrow         
        //    73: aload_0        
        //    74: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.v_1_17:Z
        //    77: aload           4
        //    79: ifnull          100
        //    82: goto            89
        //    85: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    88: athrow         
        //    89: ifeq            103
        //    92: goto            99
        //    95: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    98: athrow         
        //    99: iconst_1       
        //   100: goto            104
        //   103: iconst_0       
        //   104: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.readDouble:(I)D
        //   107: dstore          5
        //   109: aload_0        
        //   110: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.v_1_17:Z
        //   113: aload           4
        //   115: ifnull          129
        //   118: ifeq            132
        //   121: goto            128
        //   124: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   127: athrow         
        //   128: iconst_2       
        //   129: goto            133
        //   132: iconst_1       
        //   133: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.readDouble:(I)D
        //   136: dstore          7
        //   138: aload_0        
        //   139: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.v_1_17:Z
        //   142: aload           4
        //   144: ifnull          158
        //   147: ifeq            161
        //   150: goto            157
        //   153: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   156: athrow         
        //   157: iconst_3       
        //   158: goto            162
        //   161: iconst_2       
        //   162: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.readDouble:(I)D
        //   165: dstore          9
        //   167: aload           4
        //   169: ifnonnull       215
        //   172: aload_0        
        //   173: iconst_1       
        //   174: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.readInt:(I)I
        //   177: goto            184
        //   180: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   183: athrow         
        //   184: i2d            
        //   185: ldc2_w          32.0
        //   188: ddiv           
        //   189: dstore          5
        //   191: aload_0        
        //   192: iconst_2       
        //   193: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.readInt:(I)I
        //   196: i2d            
        //   197: ldc2_w          32.0
        //   200: ddiv           
        //   201: dstore          7
        //   203: aload_0        
        //   204: iconst_3       
        //   205: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.readInt:(I)I
        //   208: i2d            
        //   209: ldc2_w          32.0
        //   212: ddiv           
        //   213: dstore          9
        //   215: new             Lio/github/repooper/packetevents/utils/vector/Vector3d;
        //   218: dup            
        //   219: dload           5
        //   221: dload           7
        //   223: dload           9
        //   225: invokespecial   io/github/repooper/packetevents/utils/vector/Vector3d.<init>:(DDD)V
        //   228: areturn        
        //   229: aload_0        
        //   230: getfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.position:Lio/github/repooper/packetevents/utils/vector/Vector3d;
        //   233: areturn        
        //    StackMapTable: 00 1E FF 00 26 00 04 07 00 02 07 00 40 04 07 00 42 00 01 07 00 49 03 4A 07 00 49 43 01 4B 07 00 49 03 4B 07 00 49 FF 00 03 00 04 07 00 02 07 00 40 04 07 00 42 00 02 07 00 02 01 45 07 00 49 43 07 00 02 FF 00 00 00 04 07 00 02 07 00 40 04 07 00 42 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 04 07 00 02 07 00 40 04 07 00 42 00 02 07 00 02 01 FF 00 13 00 05 07 00 02 07 00 40 04 07 00 42 03 00 01 07 00 49 43 07 00 02 FF 00 00 00 05 07 00 02 07 00 40 04 07 00 42 03 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 05 07 00 02 07 00 40 04 07 00 42 03 00 02 07 00 02 01 FF 00 13 00 06 07 00 02 07 00 40 04 07 00 42 03 03 00 01 07 00 49 43 07 00 02 FF 00 00 00 06 07 00 02 07 00 40 04 07 00 42 03 03 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 06 07 00 02 07 00 40 04 07 00 42 03 03 00 02 07 00 02 01 F9 00 09 44 01 42 07 00 49 43 01 FE 00 1E 03 03 03 F8 00 0D 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     35     38     42     Ljava/lang/RuntimeException;
        //  29     50     53     57     Ljava/lang/RuntimeException;
        //  42     66     69     73     Ljava/lang/RuntimeException;
        //  57     82     85     89     Ljava/lang/RuntimeException;
        //  73     92     95     99     Ljava/lang/RuntimeException;
        //  109    121    124    128    Ljava/lang/RuntimeException;
        //  138    150    153    157    Ljava/lang/RuntimeException;
        //  167    177    180    184    Ljava/lang/RuntimeException;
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
    
    public void Vulcan_V(final Object[] p0) {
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
        //    14: checkcast       Lio/github/repooper/packetevents/utils/vector/Vector3d;
        //    17: astore_2       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.c:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: lload_3        
        //    26: dup2           
        //    27: ldc2_w          130485516748380
        //    30: lxor           
        //    31: lstore          5
        //    33: pop2           
        //    34: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.Vulcan_k:()Ljava/lang/String;
        //    37: astore          7
        //    39: aload_0        
        //    40: aload           7
        //    42: ifnull          334
        //    45: getfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    48: ifnull          326
        //    51: goto            58
        //    54: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    57: athrow         
        //    58: lload_3        
        //    59: lconst_0       
        //    60: lcmp           
        //    61: ifle            314
        //    64: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.v_1_9:Z
        //    67: ifeq            188
        //    70: goto            77
        //    73: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    76: athrow         
        //    77: aload_0        
        //    78: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.v_1_17:Z
        //    81: aload           7
        //    83: ifnull          104
        //    86: goto            93
        //    89: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    92: athrow         
        //    93: ifeq            107
        //    96: goto            103
        //    99: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   102: athrow         
        //   103: iconst_1       
        //   104: goto            108
        //   107: iconst_0       
        //   108: aload_2        
        //   109: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.x:D
        //   112: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.writeDouble:(ID)V
        //   115: aload_0        
        //   116: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.v_1_17:Z
        //   119: aload           7
        //   121: ifnull          135
        //   124: ifeq            138
        //   127: goto            134
        //   130: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   133: athrow         
        //   134: iconst_2       
        //   135: goto            139
        //   138: iconst_1       
        //   139: aload_2        
        //   140: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.y:D
        //   143: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.writeDouble:(ID)V
        //   146: aload_0        
        //   147: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.v_1_17:Z
        //   150: aload           7
        //   152: ifnull          166
        //   155: ifeq            169
        //   158: goto            165
        //   161: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   164: athrow         
        //   165: iconst_3       
        //   166: goto            170
        //   169: iconst_2       
        //   170: aload_2        
        //   171: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.z:D
        //   174: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.writeDouble:(ID)V
        //   177: aload           7
        //   179: lload_3        
        //   180: lconst_0       
        //   181: lcmp           
        //   182: ifle            316
        //   185: ifnonnull       338
        //   188: aload_0        
        //   189: iconst_1       
        //   190: aload_2        
        //   191: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.x:D
        //   194: ldc2_w          32.0
        //   197: dmul           
        //   198: lload           5
        //   200: dup2_x2        
        //   201: pop2           
        //   202: iconst_2       
        //   203: anewarray       Ljava/lang/Object;
        //   206: dup_x2         
        //   207: dup_x2         
        //   208: pop            
        //   209: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   212: iconst_1       
        //   213: swap           
        //   214: aastore        
        //   215: dup_x2         
        //   216: dup_x2         
        //   217: pop            
        //   218: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   221: iconst_0       
        //   222: swap           
        //   223: aastore        
        //   224: invokestatic    io/github/repooper/packetevents/utils/math/MathUtils.Vulcan_c:([Ljava/lang/Object;)I
        //   227: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.writeInt:(II)V
        //   230: aload_0        
        //   231: iconst_2       
        //   232: aload_2        
        //   233: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.y:D
        //   236: ldc2_w          32.0
        //   239: dmul           
        //   240: lload           5
        //   242: dup2_x2        
        //   243: pop2           
        //   244: iconst_2       
        //   245: anewarray       Ljava/lang/Object;
        //   248: dup_x2         
        //   249: dup_x2         
        //   250: pop            
        //   251: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   254: iconst_1       
        //   255: swap           
        //   256: aastore        
        //   257: dup_x2         
        //   258: dup_x2         
        //   259: pop            
        //   260: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   263: iconst_0       
        //   264: swap           
        //   265: aastore        
        //   266: invokestatic    io/github/repooper/packetevents/utils/math/MathUtils.Vulcan_c:([Ljava/lang/Object;)I
        //   269: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.writeInt:(II)V
        //   272: aload_0        
        //   273: iconst_3       
        //   274: aload_2        
        //   275: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.z:D
        //   278: ldc2_w          32.0
        //   281: dmul           
        //   282: lload           5
        //   284: dup2_x2        
        //   285: pop2           
        //   286: iconst_2       
        //   287: anewarray       Ljava/lang/Object;
        //   290: dup_x2         
        //   291: dup_x2         
        //   292: pop            
        //   293: invokestatic    java/lang/Double.valueOf:(D)Ljava/lang/Double;
        //   296: iconst_1       
        //   297: swap           
        //   298: aastore        
        //   299: dup_x2         
        //   300: dup_x2         
        //   301: pop            
        //   302: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   305: iconst_0       
        //   306: swap           
        //   307: aastore        
        //   308: invokestatic    io/github/repooper/packetevents/utils/math/MathUtils.Vulcan_c:([Ljava/lang/Object;)I
        //   311: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.writeInt:(II)V
        //   314: aload           7
        //   316: ifnonnull       338
        //   319: goto            326
        //   322: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   325: athrow         
        //   326: aload_0        
        //   327: goto            334
        //   330: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   333: athrow         
        //   334: aload_2        
        //   335: putfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.position:Lio/github/repooper/packetevents/utils/vector/Vector3d;
        //   338: return         
        //    StackMapTable: 00 1D FF 00 36 00 06 07 00 02 07 00 40 07 00 78 04 04 07 00 42 00 01 07 00 49 03 4E 07 00 49 03 4B 07 00 49 FF 00 03 00 06 07 00 02 07 00 40 07 00 78 04 04 07 00 42 00 02 07 00 02 01 45 07 00 49 43 07 00 02 FF 00 00 00 06 07 00 02 07 00 40 07 00 78 04 04 07 00 42 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 06 07 00 02 07 00 40 07 00 78 04 04 07 00 42 00 02 07 00 02 01 55 07 00 49 43 07 00 02 FF 00 00 00 06 07 00 02 07 00 40 07 00 78 04 04 07 00 42 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 06 07 00 02 07 00 40 07 00 78 04 04 07 00 42 00 02 07 00 02 01 55 07 00 49 43 07 00 02 FF 00 00 00 06 07 00 02 07 00 40 07 00 78 04 04 07 00 42 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 06 07 00 02 07 00 40 07 00 78 04 04 07 00 42 00 02 07 00 02 01 11 FB 00 7D 41 07 00 42 45 07 00 49 03 43 07 00 49 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  39     51     54     58     Ljava/lang/RuntimeException;
        //  45     70     73     77     Ljava/lang/RuntimeException;
        //  58     86     89     93     Ljava/lang/RuntimeException;
        //  77     96     99     103    Ljava/lang/RuntimeException;
        //  108    127    130    134    Ljava/lang/RuntimeException;
        //  139    158    161    165    Ljava/lang/RuntimeException;
        //  170    319    322    326    Ljava/lang/RuntimeException;
        //  188    327    330    334    Ljava/lang/RuntimeException;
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
    
    public Vector3d Vulcan_M(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.c:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.Vulcan_k:()Ljava/lang/String;
        //    21: astore          4
        //    23: aload_0        
        //    24: aload           4
        //    26: ifnull          173
        //    29: getfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    32: ifnull          172
        //    35: goto            42
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    41: athrow         
        //    42: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.v_1_9:Z
        //    45: aload           4
        //    47: ifnull          126
        //    50: goto            57
        //    53: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    56: athrow         
        //    57: ifeq            114
        //    60: goto            67
        //    63: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    66: athrow         
        //    67: aload_0        
        //    68: iconst_1       
        //    69: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.readInt:(I)I
        //    72: i2d            
        //    73: ldc2_w          8000.0
        //    76: ddiv           
        //    77: dstore          5
        //    79: aload_0        
        //    80: iconst_2       
        //    81: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.readInt:(I)I
        //    84: i2d            
        //    85: ldc2_w          8000.0
        //    88: ddiv           
        //    89: dstore          7
        //    91: aload_0        
        //    92: iconst_3       
        //    93: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.readInt:(I)I
        //    96: lload_2        
        //    97: lconst_0       
        //    98: lcmp           
        //    99: ifle            119
        //   102: i2d            
        //   103: ldc2_w          8000.0
        //   106: ddiv           
        //   107: dstore          9
        //   109: aload           4
        //   111: ifnonnull       158
        //   114: aload_0        
        //   115: iconst_4       
        //   116: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.readInt:(I)I
        //   119: goto            126
        //   122: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   125: athrow         
        //   126: i2d            
        //   127: ldc2_w          8000.0
        //   130: ddiv           
        //   131: dstore          5
        //   133: aload_0        
        //   134: iconst_5       
        //   135: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.readInt:(I)I
        //   138: i2d            
        //   139: ldc2_w          8000.0
        //   142: ddiv           
        //   143: dstore          7
        //   145: aload_0        
        //   146: bipush          6
        //   148: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.readInt:(I)I
        //   151: i2d            
        //   152: ldc2_w          8000.0
        //   155: ddiv           
        //   156: dstore          9
        //   158: new             Lio/github/repooper/packetevents/utils/vector/Vector3d;
        //   161: dup            
        //   162: dload           5
        //   164: dload           7
        //   166: dload           9
        //   168: invokespecial   io/github/repooper/packetevents/utils/vector/Vector3d.<init>:(DDD)V
        //   171: areturn        
        //   172: aload_0        
        //   173: getfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.velocity:Lio/github/repooper/packetevents/utils/vector/Vector3d;
        //   176: areturn        
        //    StackMapTable: 00 0D FF 00 26 00 04 07 00 02 07 00 40 04 07 00 42 00 01 07 00 49 03 4A 07 00 49 43 01 45 07 00 49 03 2E 44 01 42 07 00 49 43 01 FE 00 1F 03 03 03 F8 00 0D 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     35     38     42     Ljava/lang/RuntimeException;
        //  29     50     53     57     Ljava/lang/RuntimeException;
        //  42     60     63     67     Ljava/lang/RuntimeException;
        //  109    119    122    126    Ljava/lang/RuntimeException;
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
    
    public void Vulcan_Q(final Object[] p0) {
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
        //    14: checkcast       Lio/github/repooper/packetevents/utils/vector/Vector3d;
        //    17: astore_2       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.c:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.Vulcan_k:()Ljava/lang/String;
        //    28: astore          5
        //    30: aload_0        
        //    31: aload           5
        //    33: ifnull          181
        //    36: getfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    39: ifnull          173
        //    42: goto            49
        //    45: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    48: athrow         
        //    49: aload_2        
        //    50: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.x:D
        //    53: ldc2_w          8000.0
        //    56: dmul           
        //    57: d2i            
        //    58: istore          6
        //    60: aload_2        
        //    61: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.y:D
        //    64: ldc2_w          8000.0
        //    67: dmul           
        //    68: d2i            
        //    69: istore          7
        //    71: aload_2        
        //    72: getfield        io/github/repooper/packetevents/utils/vector/Vector3d.z:D
        //    75: ldc2_w          8000.0
        //    78: dmul           
        //    79: d2i            
        //    80: istore          8
        //    82: aload           5
        //    84: ifnull          160
        //    87: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.v_1_9:Z
        //    90: ifeq            139
        //    93: goto            100
        //    96: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    99: athrow         
        //   100: aload_0        
        //   101: iconst_1       
        //   102: iload           6
        //   104: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.writeInt:(II)V
        //   107: aload_0        
        //   108: iconst_2       
        //   109: iload           7
        //   111: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.writeInt:(II)V
        //   114: aload_0        
        //   115: iconst_3       
        //   116: iload           8
        //   118: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.writeInt:(II)V
        //   121: aload           5
        //   123: lload_3        
        //   124: lconst_0       
        //   125: lcmp           
        //   126: ifle            170
        //   129: ifnonnull       168
        //   132: goto            139
        //   135: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   138: athrow         
        //   139: aload_0        
        //   140: iconst_4       
        //   141: iload           6
        //   143: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.writeInt:(II)V
        //   146: aload_0        
        //   147: iconst_5       
        //   148: iload           7
        //   150: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.writeInt:(II)V
        //   153: goto            160
        //   156: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   159: athrow         
        //   160: aload_0        
        //   161: bipush          6
        //   163: iload           8
        //   165: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.writeInt:(II)V
        //   168: aload           5
        //   170: ifnonnull       185
        //   173: aload_0        
        //   174: goto            181
        //   177: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   180: athrow         
        //   181: aload_2        
        //   182: putfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.velocity:Lio/github/repooper/packetevents/utils/vector/Vector3d;
        //   185: return         
        //    StackMapTable: 00 0E FF 00 2D 00 05 07 00 02 07 00 40 07 00 78 04 07 00 42 00 01 07 00 49 03 FF 00 2E 00 08 07 00 02 07 00 40 07 00 78 04 07 00 42 01 01 01 00 01 07 00 49 03 62 07 00 49 03 50 07 00 49 03 07 41 07 00 42 F8 00 02 43 07 00 49 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  30     42     45     49     Ljava/lang/RuntimeException;
        //  82     93     96     100    Ljava/lang/RuntimeException;
        //  87     132    135    139    Ljava/lang/RuntimeException;
        //  100    153    156    160    Ljava/lang/RuntimeException;
        //  168    174    177    181    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0100:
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
    
    public float Vulcan_X(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.c:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.Vulcan_k:()Ljava/lang/String;
        //    21: astore          4
        //    23: aload_0        
        //    24: aload           4
        //    26: ifnull          108
        //    29: getfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    32: ifnull          107
        //    35: goto            42
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    41: athrow         
        //    42: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.v_1_9:Z
        //    45: aload           4
        //    47: ifnull          98
        //    50: goto            57
        //    53: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    56: athrow         
        //    57: ifne            86
        //    60: goto            67
        //    63: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    66: athrow         
        //    67: aload_0        
        //    68: bipush          7
        //    70: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.readInt:(I)I
        //    73: lload_2        
        //    74: lconst_0       
        //    75: lcmp           
        //    76: ifle            91
        //    79: istore          5
        //    81: aload           4
        //    83: ifnonnull       100
        //    86: aload_0        
        //    87: iconst_4       
        //    88: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.readInt:(I)I
        //    91: goto            98
        //    94: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    97: athrow         
        //    98: istore          5
        //   100: iload           5
        //   102: i2f            
        //   103: ldc             0.7111111
        //   105: fdiv           
        //   106: freturn        
        //   107: aload_0        
        //   108: getfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.pitch:F
        //   111: freturn        
        //    StackMapTable: 00 0D FF 00 26 00 04 07 00 02 07 00 40 04 07 00 42 00 01 07 00 49 03 4A 07 00 49 43 01 45 07 00 49 03 12 44 01 42 07 00 49 43 01 FC 00 01 01 FA 00 06 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     35     38     42     Ljava/lang/RuntimeException;
        //  29     50     53     57     Ljava/lang/RuntimeException;
        //  42     60     63     67     Ljava/lang/RuntimeException;
        //  81     91     94     98     Ljava/lang/RuntimeException;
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
        //    10: lstore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Float;
        //    17: invokevirtual   java/lang/Float.floatValue:()F
        //    20: fstore          4
        //    22: pop            
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.c:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: lload_2        
        //    30: dup2           
        //    31: ldc2_w          136169022907026
        //    34: lxor           
        //    35: lstore          5
        //    37: pop2           
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.Vulcan_k:()Ljava/lang/String;
        //    41: astore          7
        //    43: aload_0        
        //    44: aload           7
        //    46: ifnull          190
        //    49: getfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    52: ifnull          182
        //    55: goto            62
        //    58: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    61: athrow         
        //    62: lload_2        
        //    63: lconst_0       
        //    64: lcmp           
        //    65: iflt            170
        //    68: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.v_1_9:Z
        //    71: ifne            132
        //    74: goto            81
        //    77: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    80: athrow         
        //    81: aload_0        
        //    82: bipush          7
        //    84: fload           4
        //    86: ldc             0.7111111
        //    88: fmul           
        //    89: lload           5
        //    91: dup2_x1        
        //    92: pop2           
        //    93: iconst_2       
        //    94: anewarray       Ljava/lang/Object;
        //    97: dup_x1         
        //    98: swap           
        //    99: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //   102: iconst_1       
        //   103: swap           
        //   104: aastore        
        //   105: dup_x2         
        //   106: dup_x2         
        //   107: pop            
        //   108: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   111: iconst_0       
        //   112: swap           
        //   113: aastore        
        //   114: invokestatic    io/github/repooper/packetevents/utils/math/MathUtils.Vulcan_f:([Ljava/lang/Object;)I
        //   117: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.writeInt:(II)V
        //   120: aload           7
        //   122: ifnonnull       195
        //   125: goto            132
        //   128: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   131: athrow         
        //   132: aload_0        
        //   133: iconst_4       
        //   134: fload           4
        //   136: ldc             0.7111111
        //   138: fmul           
        //   139: lload           5
        //   141: dup2_x1        
        //   142: pop2           
        //   143: iconst_2       
        //   144: anewarray       Ljava/lang/Object;
        //   147: dup_x1         
        //   148: swap           
        //   149: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //   152: iconst_1       
        //   153: swap           
        //   154: aastore        
        //   155: dup_x2         
        //   156: dup_x2         
        //   157: pop            
        //   158: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   161: iconst_0       
        //   162: swap           
        //   163: aastore        
        //   164: invokestatic    io/github/repooper/packetevents/utils/math/MathUtils.Vulcan_f:([Ljava/lang/Object;)I
        //   167: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.writeInt:(II)V
        //   170: aload           7
        //   172: ifnonnull       195
        //   175: goto            182
        //   178: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   181: athrow         
        //   182: aload_0        
        //   183: goto            190
        //   186: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   189: athrow         
        //   190: fload           4
        //   192: putfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.pitch:F
        //   195: return         
        //    StackMapTable: 00 0C FF 00 3A 00 06 07 00 02 07 00 40 04 02 04 07 00 42 00 01 07 00 49 03 4E 07 00 49 03 6E 07 00 49 03 25 47 07 00 49 03 43 07 00 49 43 07 00 02 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  43     55     58     62     Ljava/lang/RuntimeException;
        //  49     74     77     81     Ljava/lang/RuntimeException;
        //  62     125    128    132    Ljava/lang/RuntimeException;
        //  81     175    178    182    Ljava/lang/RuntimeException;
        //  132    183    186    190    Ljava/lang/RuntimeException;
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
    
    public float Vulcan_Q(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.c:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.Vulcan_k:()Ljava/lang/String;
        //    21: astore          4
        //    23: aload_0        
        //    24: aload           4
        //    26: ifnull          108
        //    29: getfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    32: ifnull          107
        //    35: goto            42
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    41: athrow         
        //    42: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.v_1_9:Z
        //    45: aload           4
        //    47: ifnull          98
        //    50: goto            57
        //    53: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    56: athrow         
        //    57: ifne            86
        //    60: goto            67
        //    63: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    66: athrow         
        //    67: aload_0        
        //    68: bipush          8
        //    70: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.readInt:(I)I
        //    73: lload_2        
        //    74: lconst_0       
        //    75: lcmp           
        //    76: ifle            91
        //    79: istore          5
        //    81: aload           4
        //    83: ifnonnull       100
        //    86: aload_0        
        //    87: iconst_5       
        //    88: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.readInt:(I)I
        //    91: goto            98
        //    94: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    97: athrow         
        //    98: istore          5
        //   100: iload           5
        //   102: i2f            
        //   103: ldc             0.7111111
        //   105: fdiv           
        //   106: freturn        
        //   107: aload_0        
        //   108: getfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.yaw:F
        //   111: freturn        
        //    StackMapTable: 00 0D FF 00 26 00 04 07 00 02 07 00 40 04 07 00 42 00 01 07 00 49 03 4A 07 00 49 43 01 45 07 00 49 03 12 44 01 42 07 00 49 43 01 FC 00 01 01 FA 00 06 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  23     35     38     42     Ljava/lang/RuntimeException;
        //  29     50     53     57     Ljava/lang/RuntimeException;
        //  42     60     63     67     Ljava/lang/RuntimeException;
        //  81     91     94     98     Ljava/lang/RuntimeException;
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
    
    public void Vulcan_b(final Object[] p0) {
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
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.c:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: lload_2        
        //    30: dup2           
        //    31: ldc2_w          14637949559931
        //    34: lxor           
        //    35: lstore          5
        //    37: pop2           
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.Vulcan_k:()Ljava/lang/String;
        //    41: astore          7
        //    43: aload_0        
        //    44: aload           7
        //    46: ifnull          202
        //    49: getfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    52: ifnull          194
        //    55: goto            62
        //    58: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    61: athrow         
        //    62: lload_2        
        //    63: lconst_0       
        //    64: lcmp           
        //    65: iflt            176
        //    68: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.v_1_9:Z
        //    71: ifne            138
        //    74: goto            81
        //    77: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    80: athrow         
        //    81: aload_0        
        //    82: bipush          8
        //    84: fload           4
        //    86: ldc             0.7111111
        //    88: fmul           
        //    89: lload           5
        //    91: dup2_x1        
        //    92: pop2           
        //    93: iconst_2       
        //    94: anewarray       Ljava/lang/Object;
        //    97: dup_x1         
        //    98: swap           
        //    99: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //   102: iconst_1       
        //   103: swap           
        //   104: aastore        
        //   105: dup_x2         
        //   106: dup_x2         
        //   107: pop            
        //   108: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   111: iconst_0       
        //   112: swap           
        //   113: aastore        
        //   114: invokestatic    io/github/repooper/packetevents/utils/math/MathUtils.Vulcan_f:([Ljava/lang/Object;)I
        //   117: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.writeInt:(II)V
        //   120: lload_2        
        //   121: lconst_0       
        //   122: lcmp           
        //   123: iflt            207
        //   126: aload           7
        //   128: ifnonnull       207
        //   131: goto            138
        //   134: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   137: athrow         
        //   138: aload_0        
        //   139: iconst_5       
        //   140: fload           4
        //   142: ldc             0.7111111
        //   144: fmul           
        //   145: lload           5
        //   147: dup2_x1        
        //   148: pop2           
        //   149: iconst_2       
        //   150: anewarray       Ljava/lang/Object;
        //   153: dup_x1         
        //   154: swap           
        //   155: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //   158: iconst_1       
        //   159: swap           
        //   160: aastore        
        //   161: dup_x2         
        //   162: dup_x2         
        //   163: pop            
        //   164: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   167: iconst_0       
        //   168: swap           
        //   169: aastore        
        //   170: invokestatic    io/github/repooper/packetevents/utils/math/MathUtils.Vulcan_f:([Ljava/lang/Object;)I
        //   173: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.writeInt:(II)V
        //   176: lload_2        
        //   177: lconst_0       
        //   178: lcmp           
        //   179: iflt            207
        //   182: aload           7
        //   184: ifnonnull       207
        //   187: goto            194
        //   190: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   193: athrow         
        //   194: aload_0        
        //   195: goto            202
        //   198: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   201: athrow         
        //   202: fload           4
        //   204: putfield        io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.yaw:F
        //   207: lload_2        
        //   208: lconst_0       
        //   209: lcmp           
        //   210: ifle            224
        //   213: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_K:()I
        //   216: ifeq            231
        //   219: ldc             "ohn4Vc"
        //   221: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.Vulcan_K:(Ljava/lang/String;)V
        //   224: goto            231
        //   227: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/spawnentity/WrappedPacketOutSpawnEntity.b:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   230: athrow         
        //   231: return         
        //    StackMapTable: 00 0F FF 00 3A 00 06 07 00 02 07 00 40 04 02 04 07 00 42 00 01 07 00 49 03 4E 07 00 49 03 74 07 00 49 03 25 4D 07 00 49 03 43 07 00 49 43 07 00 02 04 10 42 07 00 49 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  43     55     58     62     Ljava/lang/RuntimeException;
        //  49     74     77     81     Ljava/lang/RuntimeException;
        //  62     131    134    138    Ljava/lang/RuntimeException;
        //  81     187    190    194    Ljava/lang/RuntimeException;
        //  138    195    198    202    Ljava/lang/RuntimeException;
        //  207    224    227    231    Ljava/lang/RuntimeException;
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
    
    public static void Vulcan_K(final String vulcan_q) {
        WrappedPacketOutSpawnEntity.Vulcan_q = vulcan_q;
    }
    
    public static String Vulcan_k() {
        return WrappedPacketOutSpawnEntity.Vulcan_q;
    }
    
    static {
        c = Vulcan_a.a(-3993708299376783675L, 2052545492700479085L, MethodHandles.lookup().lookupClass()).a(16860089841279L);
        if (Vulcan_k() == null) {
            Vulcan_K("oUaAJc");
        }
    }
    
    private static RuntimeException b(final RuntimeException ex) {
        return ex;
    }
}
