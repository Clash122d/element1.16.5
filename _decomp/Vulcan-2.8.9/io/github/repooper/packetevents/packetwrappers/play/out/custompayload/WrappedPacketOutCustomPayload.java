// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.custompayload;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.PacketEvents;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketOutCustomPayload extends WrappedPacket implements SendableWrapper
{
    private static Constructor constructor;
    private static Constructor packetDataSerializerConstructor;
    private static int minecraftKeyIndexInClass;
    private static byte constructorMode;
    private String channelName;
    private byte[] data;
    private static String[] Vulcan_v;
    private static final long b;
    
    public WrappedPacketOutCustomPayload(final String channelName, final byte[] data) {
        final long n = WrappedPacketOutCustomPayload.b ^ 0xE99DB9AFCF7L;
        Vulcan_O();
        try {
            this.channelName = channelName;
            this.data = data;
            if (AbstractCheck.Vulcan_U() == 0) {
                Vulcan_d(new String[4]);
            }
        }
        catch (final NullPointerException ex) {
            throw a(ex);
        }
    }
    
    public WrappedPacketOutCustomPayload(final NMSPacket nmsPacket) {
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
        //    12: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.Vulcan_O:()[Ljava/lang/String;
        //    15: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.CUSTOM_PAYLOAD:Ljava/lang/Class;
        //    18: astore          6
        //    20: astore          4
        //    22: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.packetDataSerializerClass:Ljava/lang/Class;
        //    25: iconst_1       
        //    26: anewarray       Ljava/lang/Class;
        //    29: dup            
        //    30: iconst_0       
        //    31: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.byteBufClass:Ljava/lang/Class;
        //    34: aastore        
        //    35: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //    38: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.packetDataSerializerConstructor:Ljava/lang/reflect/Constructor;
        //    41: goto            46
        //    44: astore          7
        //    46: aload           6
        //    48: iconst_2       
        //    49: anewarray       Ljava/lang/Class;
        //    52: dup            
        //    53: iconst_0       
        //    54: ldc             Ljava/lang/String;.class
        //    56: aastore        
        //    57: dup            
        //    58: iconst_1       
        //    59: ldc             [B.class
        //    61: aastore        
        //    62: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //    65: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.constructor:Ljava/lang/reflect/Constructor;
        //    68: iconst_0       
        //    69: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.constructorMode:B
        //    72: goto            267
        //    75: astore          7
        //    77: aload           6
        //    79: iconst_2       
        //    80: anewarray       Ljava/lang/Class;
        //    83: dup            
        //    84: iconst_0       
        //    85: ldc             Ljava/lang/String;.class
        //    87: aastore        
        //    88: dup            
        //    89: iconst_1       
        //    90: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.packetDataSerializerClass:Ljava/lang/Class;
        //    93: aastore        
        //    94: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //    97: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.constructor:Ljava/lang/reflect/Constructor;
        //   100: iconst_1       
        //   101: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.constructorMode:B
        //   104: goto            267
        //   107: astore          8
        //   109: iconst_0       
        //   110: istore          9
        //   112: iload           9
        //   114: aload           6
        //   116: invokevirtual   java/lang/Class.getDeclaredFields:()[Ljava/lang/reflect/Field;
        //   119: arraylength    
        //   120: if_icmpge       218
        //   123: aload           6
        //   125: invokevirtual   java/lang/Class.getDeclaredFields:()[Ljava/lang/reflect/Field;
        //   128: iload           9
        //   130: aaload         
        //   131: astore          10
        //   133: aload           4
        //   135: lload_2        
        //   136: lconst_0       
        //   137: lcmp           
        //   138: iflt            215
        //   141: ifnull          213
        //   144: aload           10
        //   146: invokevirtual   java/lang/reflect/Field.getModifiers:()I
        //   149: invokestatic    java/lang/reflect/Modifier.isStatic:(I)Z
        //   152: aload           4
        //   154: ifnull          249
        //   157: goto            164
        //   160: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   163: athrow         
        //   164: ifne            210
        //   167: goto            174
        //   170: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   173: athrow         
        //   174: iload           9
        //   176: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.minecraftKeyIndexInClass:I
        //   179: lload_2        
        //   180: lconst_0       
        //   181: lcmp           
        //   182: ifle            248
        //   185: aload           4
        //   187: ifnonnull       218
        //   190: goto            197
        //   193: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   196: athrow         
        //   197: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_K:()I
        //   200: istore          5
        //   202: iinc            5, 1
        //   205: iload           5
        //   207: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_y:(I)V
        //   210: iinc            9, 1
        //   213: aload           4
        //   215: ifnonnull       112
        //   218: aload           6
        //   220: iconst_2       
        //   221: anewarray       Ljava/lang/Class;
        //   224: dup            
        //   225: iconst_0       
        //   226: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.minecraftKeyClass:Ljava/lang/Class;
        //   229: aastore        
        //   230: dup            
        //   231: iconst_1       
        //   232: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.packetDataSerializerClass:Ljava/lang/Class;
        //   235: aastore        
        //   236: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //   239: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.constructor:Ljava/lang/reflect/Constructor;
        //   242: lload_2        
        //   243: lconst_0       
        //   244: lcmp           
        //   245: iflt            252
        //   248: iconst_2       
        //   249: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.constructorMode:B
        //   252: goto            267
        //   255: astore          9
        //   257: new             Ljava/lang/IllegalStateException;
        //   260: dup            
        //   261: ldc             "PacketEvents is unable to resolve the PacketPlayOutCustomPayload constructor."
        //   263: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   266: athrow         
        //   267: return         
        //    StackMapTable: 00 14 FF 00 2C 00 06 07 00 02 07 00 60 04 07 00 37 00 07 00 55 00 01 07 00 62 01 5C 07 00 42 FF 00 1F 00 07 07 00 02 07 00 60 04 07 00 37 00 07 00 55 07 00 42 00 01 07 00 42 FD 00 04 07 00 42 01 FF 00 2F 00 0A 07 00 02 07 00 60 04 07 00 37 00 07 00 55 07 00 42 07 00 42 01 07 00 6C 00 01 07 00 1A 43 01 45 07 00 1A 03 52 07 00 1A 03 0C 02 41 07 00 37 FA 00 02 1D 40 01 02 FF 00 02 00 08 07 00 02 07 00 60 04 07 00 37 00 07 00 55 07 00 42 07 00 42 00 01 07 00 42 F9 00 0B
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                             
        //  -----  -----  -----  -----  ---------------------------------
        //  22     41     44     46     Ljava/lang/NullPointerException;
        //  22     41     44     46     Ljava/lang/NoSuchMethodException;
        //  46     72     75     267    Ljava/lang/NoSuchMethodException;
        //  77     104    107    267    Ljava/lang/NoSuchMethodException;
        //  164    190    193    197    Ljava/lang/NullPointerException;
        //  144    167    170    174    Ljava/lang/NullPointerException;
        //  133    157    160    164    Ljava/lang/NullPointerException;
        //  109    252    255    267    Ljava/lang/NoSuchMethodException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0164:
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
    
    public String Vulcan_R(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.b:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: lload_2        
        //    19: dup2           
        //    20: ldc2_w          30265709063884
        //    23: lxor           
        //    24: lstore          4
        //    26: pop2           
        //    27: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.Vulcan_O:()[Ljava/lang/String;
        //    30: astore          6
        //    32: aload_0        
        //    33: aload           6
        //    35: ifnull          128
        //    38: getfield        io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    41: ifnull          127
        //    44: goto            51
        //    47: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    50: athrow         
        //    51: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.constructorMode:B
        //    54: tableswitch {
        //                0: 84
        //                1: 84
        //                2: 94
        //          default: 125
        //        }
        //    80: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    83: athrow         
        //    84: aload_0        
        //    85: iconst_0       
        //    86: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.readString:(I)Ljava/lang/String;
        //    89: areturn        
        //    90: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    93: athrow         
        //    94: aload_0        
        //    95: lload           4
        //    97: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.minecraftKeyIndexInClass:I
        //   100: iconst_2       
        //   101: anewarray       Ljava/lang/Object;
        //   104: dup_x1         
        //   105: swap           
        //   106: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   109: iconst_1       
        //   110: swap           
        //   111: aastore        
        //   112: dup_x2         
        //   113: dup_x2         
        //   114: pop            
        //   115: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   118: iconst_0       
        //   119: swap           
        //   120: aastore        
        //   121: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.Vulcan_V:([Ljava/lang/Object;)Ljava/lang/String;
        //   124: areturn        
        //   125: aconst_null    
        //   126: areturn        
        //   127: aload_0        
        //   128: getfield        io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.channelName:Ljava/lang/String;
        //   131: areturn        
        //    StackMapTable: 00 09 FF 00 2F 00 05 07 00 02 07 00 60 04 04 07 00 37 00 01 07 00 1A 03 5C 07 00 1A 03 45 07 00 1A 03 1E 01 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                            
        //  -----  -----  -----  -----  --------------------------------
        //  32     44     47     51     Ljava/lang/NullPointerException;
        //  38     80     80     84     Ljava/lang/NullPointerException;
        //  51     90     90     94     Ljava/lang/NullPointerException;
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
    
    public void Vulcan_d(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/String;
        //    17: astore_2       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.b:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: lload_3        
        //    26: dup2           
        //    27: ldc2_w          109534378490367
        //    30: lxor           
        //    31: lstore          5
        //    33: pop2           
        //    34: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.Vulcan_O:()[Ljava/lang/String;
        //    37: astore          7
        //    39: aload_0        
        //    40: aload           7
        //    42: ifnull          156
        //    45: getfield        io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    48: ifnull          148
        //    51: goto            58
        //    54: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    57: athrow         
        //    58: lload_3        
        //    59: lconst_0       
        //    60: lcmp           
        //    61: ifle            143
        //    64: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.constructorMode:B
        //    67: tableswitch {
        //                0: 96
        //                1: 96
        //                2: 109
        //          default: 143
        //        }
        //    92: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    95: athrow         
        //    96: aload_0        
        //    97: iconst_0       
        //    98: aload_2        
        //    99: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.writeString:(ILjava/lang/String;)V
        //   102: goto            109
        //   105: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   108: athrow         
        //   109: aload_0        
        //   110: iconst_0       
        //   111: lload           5
        //   113: aload_2        
        //   114: iconst_3       
        //   115: anewarray       Ljava/lang/Object;
        //   118: dup_x1         
        //   119: swap           
        //   120: iconst_2       
        //   121: swap           
        //   122: aastore        
        //   123: dup_x2         
        //   124: dup_x2         
        //   125: pop            
        //   126: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   129: iconst_1       
        //   130: swap           
        //   131: aastore        
        //   132: dup_x1         
        //   133: swap           
        //   134: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   137: iconst_0       
        //   138: swap           
        //   139: aastore        
        //   140: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.Vulcan_A:([Ljava/lang/Object;)V
        //   143: aload           7
        //   145: ifnonnull       160
        //   148: aload_0        
        //   149: goto            156
        //   152: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   155: athrow         
        //   156: aload_2        
        //   157: putfield        io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.channelName:Ljava/lang/String;
        //   160: return         
        //    StackMapTable: 00 0B FF 00 36 00 06 07 00 02 07 00 60 07 00 31 04 04 07 00 37 00 01 07 00 1A 03 61 07 00 1A 03 48 07 00 1A 03 21 04 43 07 00 1A 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                            
        //  -----  -----  -----  -----  --------------------------------
        //  39     51     54     58     Ljava/lang/NullPointerException;
        //  45     92     92     96     Ljava/lang/NullPointerException;
        //  58     102    105    109    Ljava/lang/NullPointerException;
        //  143    149    152    156    Ljava/lang/NullPointerException;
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
    
    public byte[] Vulcan_W(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.b:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: lload_2        
        //    19: dup2           
        //    20: ldc2_w          109890415393372
        //    23: lxor           
        //    24: lstore          4
        //    26: pop2           
        //    27: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.Vulcan_O:()[Ljava/lang/String;
        //    30: astore          6
        //    32: aload_0        
        //    33: aload           6
        //    35: ifnull          151
        //    38: getfield        io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    41: ifnull          150
        //    44: goto            51
        //    47: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    50: athrow         
        //    51: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.constructorMode:B
        //    54: aload           6
        //    56: ifnull          147
        //    59: goto            66
        //    62: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    65: athrow         
        //    66: tableswitch {
        //                0: 96
        //                1: 106
        //                2: 106
        //          default: 146
        //        }
        //    92: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    95: athrow         
        //    96: aload_0        
        //    97: iconst_0       
        //    98: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.readByteArray:(I)[B
        //   101: areturn        
        //   102: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   105: athrow         
        //   106: invokestatic    io/github/repooper/packetevents/PacketEvents.Vulcan_g:()Lio/github/repooper/packetevents/PacketEvents;
        //   109: invokevirtual   io/github/repooper/packetevents/PacketEvents.Vulcan_v:()Lio/github/repooper/packetevents/utils/netty/bytebuf/ByteBufUtil;
        //   112: aload_0        
        //   113: iconst_0       
        //   114: anewarray       Ljava/lang/Object;
        //   117: invokespecial   io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.Vulcan_u:([Ljava/lang/Object;)Ljava/lang/Object;
        //   120: lload           4
        //   122: iconst_2       
        //   123: anewarray       Ljava/lang/Object;
        //   126: dup_x2         
        //   127: dup_x2         
        //   128: pop            
        //   129: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   132: iconst_1       
        //   133: swap           
        //   134: aastore        
        //   135: dup_x1         
        //   136: swap           
        //   137: iconst_0       
        //   138: swap           
        //   139: aastore        
        //   140: invokeinterface io/github/repooper/packetevents/utils/netty/bytebuf/ByteBufUtil.Vulcan_s:([Ljava/lang/Object;)[B
        //   145: areturn        
        //   146: iconst_0       
        //   147: newarray        B
        //   149: areturn        
        //   150: aload_0        
        //   151: getfield        io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.data:[B
        //   154: areturn        
        //    StackMapTable: 00 0C FF 00 2F 00 05 07 00 02 07 00 60 04 04 07 00 37 00 01 07 00 1A 03 4A 07 00 1A 43 01 59 07 00 1A 03 45 07 00 1A 03 27 40 01 02 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                            
        //  -----  -----  -----  -----  --------------------------------
        //  32     44     47     51     Ljava/lang/NullPointerException;
        //  38     59     62     66     Ljava/lang/NullPointerException;
        //  51     92     92     96     Ljava/lang/NullPointerException;
        //  66     102    102    106    Ljava/lang/NullPointerException;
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
        //    14: checkcast       [B
        //    17: astore_2       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.b:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: lload_3        
        //    26: dup2           
        //    27: ldc2_w          30390079096153
        //    30: lxor           
        //    31: lstore          5
        //    33: pop2           
        //    34: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.Vulcan_O:()[Ljava/lang/String;
        //    37: astore          7
        //    39: aload_0        
        //    40: aload           7
        //    42: ifnull          185
        //    45: getfield        io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    48: ifnull          177
        //    51: goto            58
        //    54: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    57: athrow         
        //    58: lload_3        
        //    59: lconst_0       
        //    60: lcmp           
        //    61: iflt            172
        //    64: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.constructorMode:B
        //    67: tableswitch {
        //                0: 96
        //                1: 120
        //                2: 120
        //          default: 172
        //        }
        //    92: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    95: athrow         
        //    96: aload_0        
        //    97: iconst_0       
        //    98: aload_2        
        //    99: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.writeByteArray:(I[B)V
        //   102: aload           7
        //   104: lload_3        
        //   105: lconst_0       
        //   106: lcmp           
        //   107: iflt            174
        //   110: ifnonnull       172
        //   113: goto            120
        //   116: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   119: athrow         
        //   120: invokestatic    io/github/repooper/packetevents/PacketEvents.Vulcan_g:()Lio/github/repooper/packetevents/PacketEvents;
        //   123: invokevirtual   io/github/repooper/packetevents/PacketEvents.Vulcan_v:()Lio/github/repooper/packetevents/utils/netty/bytebuf/ByteBufUtil;
        //   126: aload_0        
        //   127: iconst_0       
        //   128: anewarray       Ljava/lang/Object;
        //   131: invokespecial   io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.Vulcan_u:([Ljava/lang/Object;)Ljava/lang/Object;
        //   134: aload_2        
        //   135: lload           5
        //   137: iconst_3       
        //   138: anewarray       Ljava/lang/Object;
        //   141: dup_x2         
        //   142: dup_x2         
        //   143: pop            
        //   144: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   147: iconst_2       
        //   148: swap           
        //   149: aastore        
        //   150: dup_x1         
        //   151: swap           
        //   152: iconst_1       
        //   153: swap           
        //   154: aastore        
        //   155: dup_x1         
        //   156: swap           
        //   157: iconst_0       
        //   158: swap           
        //   159: aastore        
        //   160: invokeinterface io/github/repooper/packetevents/utils/netty/bytebuf/ByteBufUtil.Vulcan_B:([Ljava/lang/Object;)V
        //   165: goto            172
        //   168: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   171: athrow         
        //   172: aload           7
        //   174: ifnonnull       189
        //   177: aload_0        
        //   178: goto            185
        //   181: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   184: athrow         
        //   185: aload_2        
        //   186: putfield        io/github/repooper/packetevents/packetwrappers/play/out/custompayload/WrappedPacketOutCustomPayload.data:[B
        //   189: return         
        //    StackMapTable: 00 0D FF 00 36 00 06 07 00 02 07 00 60 07 00 36 04 04 07 00 37 00 01 07 00 1A 03 61 07 00 1A 03 53 07 00 1A 03 6F 07 00 1A 03 41 07 00 37 02 43 07 00 1A 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                            
        //  -----  -----  -----  -----  --------------------------------
        //  39     51     54     58     Ljava/lang/NullPointerException;
        //  45     92     92     96     Ljava/lang/NullPointerException;
        //  58     113    116    120    Ljava/lang/NullPointerException;
        //  96     165    168    172    Ljava/lang/NullPointerException;
        //  172    178    181    185    Ljava/lang/NullPointerException;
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
    
    private Object Vulcan_u(final Object[] array) {
        return new WrappedPacket(new NMSPacket(this.readObject(0, NMSUtils.packetDataSerializerClass))).readObject(0, NMSUtils.byteBufClass);
    }
    
    public void Vulcan_q(final Object[] array) {
        final long n = WrappedPacketOutCustomPayload.b ^ (long)array[0];
        Label_0038: {
            try {
                if (this.packet == null) {
                    return;
                }
                final byte b = WrappedPacketOutCustomPayload.constructorMode;
                if (b != 0) {
                    break Label_0038;
                }
                return;
            }
            catch (final NullPointerException ex) {
                throw a(ex);
            }
            try {
                final byte b = WrappedPacketOutCustomPayload.constructorMode;
                if (b != 0) {
                    PacketEvents.Vulcan_g().Vulcan_v().Vulcan_K(new Object[] { this.Vulcan_u(new Object[0]) });
                }
            }
            catch (final NullPointerException ex2) {
                throw a(ex2);
            }
        }
    }
    
    public void Vulcan_i(final Object[] array) {
        final long n = WrappedPacketOutCustomPayload.b ^ (long)array[0];
        Label_0038: {
            try {
                if (this.packet == null) {
                    return;
                }
                final byte b = WrappedPacketOutCustomPayload.constructorMode;
                if (b != 0) {
                    break Label_0038;
                }
                return;
            }
            catch (final NullPointerException ex) {
                throw a(ex);
            }
            try {
                final byte b = WrappedPacketOutCustomPayload.constructorMode;
                if (b != 0) {
                    PacketEvents.Vulcan_g().Vulcan_v().Vulcan_w(new Object[] { this.Vulcan_u(new Object[0]) });
                }
            }
            catch (final NullPointerException ex2) {
                throw a(ex2);
            }
        }
    }
    
    @Override
    public Object asNMSPacket() {
        final long n = WrappedPacketOutCustomPayload.b ^ 0x17EB98DAB448L;
        final long l = n ^ 0x25734B0BDC14L;
        final long i = n ^ 0x5E5012B7E500L;
        final byte[] vulcan_W = this.Vulcan_W(new Object[] { l });
        try {
            switch (WrappedPacketOutCustomPayload.constructorMode) {
                case 0: {
                    return WrappedPacketOutCustomPayload.constructor.newInstance(this.Vulcan_R(new Object[] { i }), vulcan_W);
                }
                case 1: {
                    break;
                }
                case 2: {
                    return WrappedPacketOutCustomPayload.constructor.newInstance(NMSUtils.Vulcan_B(new Object[] { this.Vulcan_R(new Object[] { i }) }), WrappedPacketOutCustomPayload.packetDataSerializerConstructor.newInstance(PacketEvents.Vulcan_g().Vulcan_v().Vulcan_g(new Object[] { vulcan_W })));
                }
                default: {
                    return null;
                }
            }
        }
        catch (final Exception ex) {
            throw a(ex);
        }
        return WrappedPacketOutCustomPayload.constructor.newInstance(this.Vulcan_R(new Object[] { i }), WrappedPacketOutCustomPayload.packetDataSerializerConstructor.newInstance(PacketEvents.Vulcan_g().Vulcan_v().Vulcan_g(new Object[] { vulcan_W })));
    }
    
    public static void Vulcan_d(final String[] vulcan_v) {
        WrappedPacketOutCustomPayload.Vulcan_v = vulcan_v;
    }
    
    public static String[] Vulcan_O() {
        return WrappedPacketOutCustomPayload.Vulcan_v;
    }
    
    static {
        b = Vulcan_a.a(-1055999422800552014L, -5287659778598520300L, MethodHandles.lookup().lookupClass()).a(73380212675865L);
        if (Vulcan_O() == null) {
            Vulcan_d(new String[3]);
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
