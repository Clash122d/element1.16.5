// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.keepalive;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketOutKeepAlive extends WrappedPacket implements SendableWrapper
{
    private static Constructor keepAliveConstructor;
    private static boolean integerMode;
    private long id;
    private static int[] Vulcan_N;
    private static final long b;
    
    public WrappedPacketOutKeepAlive(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutKeepAlive(final long id) {
        final long n = WrappedPacketOutKeepAlive.b ^ 0x15172584082AL;
        Vulcan_h();
        try {
            this.id = id;
            if (AbstractCheck.Vulcan_U() == 0) {
                Vulcan_X(new int[4]);
            }
        }
        catch (final UnsupportedOperationException ex) {
            throw a(ex);
        }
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
        //    14: ldc2_w          96447176516701
        //    17: lxor           
        //    18: lstore          4
        //    20: pop2           
        //    21: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/keepalive/WrappedPacketOutKeepAlive.Vulcan_h:()[I
        //    24: getstatic       io/github/repooper/packetevents/packettype/PacketTypeClasses$Play$Server.KEEP_ALIVE:Ljava/lang/Class;
        //    27: astore          7
        //    29: astore          6
        //    31: aload           7
        //    33: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //    36: iconst_0       
        //    37: lload           4
        //    39: iconst_4       
        //    40: anewarray       Ljava/lang/Object;
        //    43: dup_x2         
        //    44: dup_x2         
        //    45: pop            
        //    46: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    49: iconst_3       
        //    50: swap           
        //    51: aastore        
        //    52: dup_x1         
        //    53: swap           
        //    54: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    57: iconst_2       
        //    58: swap           
        //    59: aastore        
        //    60: dup_x1         
        //    61: swap           
        //    62: iconst_1       
        //    63: swap           
        //    64: aastore        
        //    65: dup_x1         
        //    66: swap           
        //    67: iconst_0       
        //    68: swap           
        //    69: aastore        
        //    70: invokestatic    io/github/repooper/packetevents/utils/reflection/Reflection.Vulcan_Y:([Ljava/lang/Object;)Ljava/lang/reflect/Field;
        //    73: ifnull          84
        //    76: iconst_1       
        //    77: goto            85
        //    80: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/keepalive/WrappedPacketOutKeepAlive.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    83: athrow         
        //    84: iconst_0       
        //    85: lload_2        
        //    86: lconst_0       
        //    87: lcmp           
        //    88: ifle            102
        //    91: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/keepalive/WrappedPacketOutKeepAlive.integerMode:Z
        //    94: aload           6
        //    96: ifnull          173
        //    99: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/keepalive/WrappedPacketOutKeepAlive.integerMode:Z
        //   102: ifeq            155
        //   105: goto            112
        //   108: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/keepalive/WrappedPacketOutKeepAlive.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   111: athrow         
        //   112: aload           7
        //   114: iconst_1       
        //   115: anewarray       Ljava/lang/Class;
        //   118: dup            
        //   119: iconst_0       
        //   120: getstatic       java/lang/Integer.TYPE:Ljava/lang/Class;
        //   123: aastore        
        //   124: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //   127: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/keepalive/WrappedPacketOutKeepAlive.keepAliveConstructor:Ljava/lang/reflect/Constructor;
        //   130: goto            183
        //   133: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/keepalive/WrappedPacketOutKeepAlive.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   136: athrow         
        //   137: astore          8
        //   139: aload           8
        //   141: invokevirtual   java/lang/NoSuchMethodException.printStackTrace:()V
        //   144: lload_2        
        //   145: lconst_0       
        //   146: lcmp           
        //   147: iflt            173
        //   150: aload           6
        //   152: ifnonnull       183
        //   155: aload           7
        //   157: iconst_1       
        //   158: anewarray       Ljava/lang/Class;
        //   161: dup            
        //   162: iconst_0       
        //   163: getstatic       java/lang/Long.TYPE:Ljava/lang/Class;
        //   166: aastore        
        //   167: invokevirtual   java/lang/Class.getConstructor:([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;
        //   170: putstatic       io/github/repooper/packetevents/packetwrappers/play/out/keepalive/WrappedPacketOutKeepAlive.keepAliveConstructor:Ljava/lang/reflect/Constructor;
        //   173: goto            183
        //   176: astore          8
        //   178: aload           8
        //   180: invokevirtual   java/lang/NoSuchMethodException.printStackTrace:()V
        //   183: return         
        //    StackMapTable: 00 0C FF 00 50 00 06 07 00 02 07 00 5B 04 04 07 00 2F 07 00 5D 00 01 07 00 37 03 40 01 50 01 45 07 00 37 03 54 07 00 17 43 07 00 37 11 11 42 07 00 37 06
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  85     105    108    112    Ljava/lang/NoSuchMethodException;
        //  31     80     80     84     Ljava/lang/NoSuchMethodException;
        //  112    130    137    155    Ljava/lang/NoSuchMethodException;
        //  99     133    133    137    Ljava/lang/UnsupportedOperationException;
        //  155    173    176    183    Ljava/lang/NoSuchMethodException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0102:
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
    
    public long Vulcan_v(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/keepalive/WrappedPacketOutKeepAlive.b:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/keepalive/WrappedPacketOutKeepAlive.Vulcan_h:()[I
        //    21: astore          4
        //    23: aload_0        
        //    24: aload           4
        //    26: ifnull          88
        //    29: getfield        io/github/repooper/packetevents/packetwrappers/play/out/keepalive/WrappedPacketOutKeepAlive.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    32: ifnull          87
        //    35: goto            42
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/keepalive/WrappedPacketOutKeepAlive.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    41: athrow         
        //    42: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/keepalive/WrappedPacketOutKeepAlive.integerMode:Z
        //    45: aload           4
        //    47: ifnull          79
        //    50: goto            57
        //    53: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/keepalive/WrappedPacketOutKeepAlive.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    56: athrow         
        //    57: ifeq            81
        //    60: goto            67
        //    63: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/keepalive/WrappedPacketOutKeepAlive.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    66: athrow         
        //    67: aload_0        
        //    68: iconst_0       
        //    69: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/keepalive/WrappedPacketOutKeepAlive.readInt:(I)I
        //    72: goto            79
        //    75: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/keepalive/WrappedPacketOutKeepAlive.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    78: athrow         
        //    79: i2l            
        //    80: lreturn        
        //    81: aload_0        
        //    82: iconst_0       
        //    83: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/keepalive/WrappedPacketOutKeepAlive.readLong:(I)J
        //    86: lreturn        
        //    87: aload_0        
        //    88: getfield        io/github/repooper/packetevents/packetwrappers/play/out/keepalive/WrappedPacketOutKeepAlive.id:J
        //    91: lreturn        
        //    StackMapTable: 00 0B FF 00 26 00 04 07 00 02 07 00 5B 04 07 00 2F 00 01 07 00 17 03 4A 07 00 17 43 01 45 07 00 17 03 47 07 00 17 43 01 01 05 40 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  23     35     38     42     Ljava/lang/UnsupportedOperationException;
        //  29     50     53     57     Ljava/lang/UnsupportedOperationException;
        //  42     60     63     67     Ljava/lang/UnsupportedOperationException;
        //  57     72     75     79     Ljava/lang/UnsupportedOperationException;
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
    
    public void Vulcan_i(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/Long;
        //    17: invokevirtual   java/lang/Long.longValue:()J
        //    20: lstore          4
        //    22: pop            
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/keepalive/WrappedPacketOutKeepAlive.b:J
        //    26: lload           4
        //    28: lxor           
        //    29: lstore          4
        //    31: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/keepalive/WrappedPacketOutKeepAlive.Vulcan_h:()[I
        //    34: astore          6
        //    36: aload_0        
        //    37: getfield        io/github/repooper/packetevents/packetwrappers/play/out/keepalive/WrappedPacketOutKeepAlive.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    40: ifnull          138
        //    43: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/keepalive/WrappedPacketOutKeepAlive.integerMode:Z
        //    46: aload           6
        //    48: lload           4
        //    50: lconst_0       
        //    51: lcmp           
        //    52: ifle            96
        //    55: ifnull          87
        //    58: goto            65
        //    61: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/keepalive/WrappedPacketOutKeepAlive.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    64: athrow         
        //    65: ifeq            138
        //    68: goto            75
        //    71: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/keepalive/WrappedPacketOutKeepAlive.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    74: athrow         
        //    75: lload_2        
        //    76: ldc2_w          -2147483648
        //    79: lcmp           
        //    80: goto            87
        //    83: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/keepalive/WrappedPacketOutKeepAlive.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    86: athrow         
        //    87: lload           4
        //    89: lconst_0       
        //    90: lcmp           
        //    91: ifle            121
        //    94: aload           6
        //    96: ifnull          121
        //    99: iflt            124
        //   102: goto            109
        //   105: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/keepalive/WrappedPacketOutKeepAlive.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   108: athrow         
        //   109: lload_2        
        //   110: ldc2_w          2147483647
        //   113: lcmp           
        //   114: goto            121
        //   117: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/keepalive/WrappedPacketOutKeepAlive.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   120: athrow         
        //   121: ifle            138
        //   124: new             Ljava/lang/UnsupportedOperationException;
        //   127: dup            
        //   128: ldc             "PacketEvents failed to set the Keep Alive ID in WrappedPacketOutKeepAlive. Your server version does not support IDs outside the range of an int primitive type. Your Keep Alive ID seems to be in the range of a long primitive type."
        //   130: invokespecial   java/lang/UnsupportedOperationException.<init>:(Ljava/lang/String;)V
        //   133: athrow         
        //   134: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/keepalive/WrappedPacketOutKeepAlive.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   137: athrow         
        //   138: return         
        //    StackMapTable: 00 0E FF 00 3D 00 05 07 00 02 07 00 5B 04 04 07 00 2F 00 01 07 00 17 43 01 45 07 00 17 03 47 07 00 17 43 01 FF 00 08 00 05 07 00 02 07 00 5B 04 04 07 00 2F 00 02 01 07 00 2F 48 07 00 17 03 47 07 00 17 43 01 02 49 07 00 17 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  36     58     61     65     Ljava/lang/UnsupportedOperationException;
        //  43     68     71     75     Ljava/lang/UnsupportedOperationException;
        //  65     80     83     87     Ljava/lang/UnsupportedOperationException;
        //  87     102    105    109    Ljava/lang/UnsupportedOperationException;
        //  99     114    117    121    Ljava/lang/UnsupportedOperationException;
        //  121    134    134    138    Ljava/lang/UnsupportedOperationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0065:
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
        final long n = WrappedPacketOutKeepAlive.b ^ 0x20D9B5DE58AEL ^ 0x3762C12A62CCL;
        final int[] vulcan_h = Vulcan_h();
        try {
            if (WrappedPacketOutKeepAlive.integerMode) {
                return WrappedPacketOutKeepAlive.keepAliveConstructor.newInstance((int)this.Vulcan_v(new Object[] { n }));
            }
        }
        catch (final Exception ex) {
            throw a(ex);
        }
        final Object instance = WrappedPacketOutKeepAlive.keepAliveConstructor.newInstance(this.Vulcan_v(new Object[] { n }));
        if (vulcan_h == null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
        return instance;
    }
    
    public static void Vulcan_X(final int[] vulcan_N) {
        WrappedPacketOutKeepAlive.Vulcan_N = vulcan_N;
    }
    
    public static int[] Vulcan_h() {
        return WrappedPacketOutKeepAlive.Vulcan_N;
    }
    
    static {
        b = Vulcan_a.a(6861696773283701376L, 4392471441861865744L, MethodHandles.lookup().lookupClass()).a(238688686537151L);
        if (Vulcan_h() == null) {
            Vulcan_X(new int[2]);
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
