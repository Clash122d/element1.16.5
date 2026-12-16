// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.tabcomplete;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.List;
import java.util.Optional;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketOutTabComplete extends WrappedPacket
{
    private static boolean v_1_13;
    private static Class suggestionsClass;
    private int transactionID;
    private String[] matches;
    private static String Vulcan_z;
    private static final long b;
    
    public WrappedPacketOutTabComplete(final NMSPacket nmsPacket) {
        super(nmsPacket);
    }
    
    public WrappedPacketOutTabComplete(final String[] matches) {
        final long n = WrappedPacketOutTabComplete.b ^ 0x714480752396L;
        this.transactionID = -1;
        Vulcan_R();
        this.matches = matches;
        try {
            if (AbstractCheck.Vulcan_K() != 0) {
                Vulcan_i("vBbqzc");
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    public WrappedPacketOutTabComplete(final int transactionID, final String[] matches) {
        final long n = WrappedPacketOutTabComplete.b ^ 0x78E664C05488L;
        final String vulcan_R = Vulcan_R();
        this.transactionID = transactionID;
        final String s = vulcan_R;
        this.matches = matches;
        if (s == null) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        ((Long)array[0]).longValue();
        WrappedPacketOutTabComplete.v_1_13 = WrappedPacketOutTabComplete.version.Vulcan_i(ServerVersion.v_1_13);
        try {
            WrappedPacketOutTabComplete.suggestionsClass = Class.forName("com.mojang.brigadier.suggestion.Suggestions");
        }
        catch (final ClassNotFoundException ex) {}
    }
    
    public Optional Vulcan_W(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/Integer;
        //    17: invokevirtual   java/lang/Integer.intValue:()I
        //    20: istore_3       
        //    21: dup            
        //    22: iconst_2       
        //    23: aaload         
        //    24: checkcast       Ljava/lang/Integer;
        //    27: invokevirtual   java/lang/Integer.intValue:()I
        //    30: istore          4
        //    32: pop            
        //    33: iload_2        
        //    34: i2l            
        //    35: bipush          48
        //    37: lshl           
        //    38: iload_3        
        //    39: i2l            
        //    40: bipush          32
        //    42: lshl           
        //    43: bipush          16
        //    45: lushr          
        //    46: lor            
        //    47: iload           4
        //    49: i2l            
        //    50: bipush          48
        //    52: lshl           
        //    53: bipush          48
        //    55: lushr          
        //    56: lor            
        //    57: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/tabcomplete/WrappedPacketOutTabComplete.b:J
        //    60: lxor           
        //    61: lstore          5
        //    63: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/tabcomplete/WrappedPacketOutTabComplete.Vulcan_R:()Ljava/lang/String;
        //    66: astore          7
        //    68: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/tabcomplete/WrappedPacketOutTabComplete.v_1_13:Z
        //    71: ifeq            127
        //    74: aload_0        
        //    75: aload           7
        //    77: ifnull          117
        //    80: goto            87
        //    83: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/tabcomplete/WrappedPacketOutTabComplete.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    86: athrow         
        //    87: getfield        io/github/repooper/packetevents/packetwrappers/play/out/tabcomplete/WrappedPacketOutTabComplete.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    90: ifnull          116
        //    93: goto            100
        //    96: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/tabcomplete/WrappedPacketOutTabComplete.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    99: athrow         
        //   100: aload_0        
        //   101: iconst_0       
        //   102: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/tabcomplete/WrappedPacketOutTabComplete.readInt:(I)I
        //   105: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   108: invokestatic    java/util/Optional.of:(Ljava/lang/Object;)Ljava/util/Optional;
        //   111: areturn        
        //   112: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/tabcomplete/WrappedPacketOutTabComplete.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   115: athrow         
        //   116: aload_0        
        //   117: getfield        io/github/repooper/packetevents/packetwrappers/play/out/tabcomplete/WrappedPacketOutTabComplete.transactionID:I
        //   120: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   123: invokestatic    java/util/Optional.of:(Ljava/lang/Object;)Ljava/util/Optional;
        //   126: areturn        
        //   127: invokestatic    java/util/Optional.empty:()Ljava/util/Optional;
        //   130: areturn        
        //    StackMapTable: 00 08 FF 00 53 00 07 07 00 02 07 00 64 01 01 01 04 07 00 36 00 01 07 00 18 43 07 00 02 48 07 00 18 03 4B 07 00 18 03 40 07 00 02 09
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  68     80     83     87     Ljava/lang/RuntimeException;
        //  74     93     96     100    Ljava/lang/RuntimeException;
        //  87     112    112    116    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0087:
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
    
    public void Vulcan_W(final Object[] p0) {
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
        //    10: istore          4
        //    12: dup            
        //    13: iconst_1       
        //    14: aaload         
        //    15: checkcast       Ljava/lang/Long;
        //    18: invokevirtual   java/lang/Long.longValue:()J
        //    21: lstore_2       
        //    22: pop            
        //    23: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/tabcomplete/WrappedPacketOutTabComplete.b:J
        //    26: lload_2        
        //    27: lxor           
        //    28: lstore_2       
        //    29: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/tabcomplete/WrappedPacketOutTabComplete.Vulcan_R:()Ljava/lang/String;
        //    32: astore          5
        //    34: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/tabcomplete/WrappedPacketOutTabComplete.v_1_13:Z
        //    37: ifeq            104
        //    40: aload_0        
        //    41: aload           5
        //    43: ifnull          99
        //    46: goto            53
        //    49: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/tabcomplete/WrappedPacketOutTabComplete.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    52: athrow         
        //    53: lload_2        
        //    54: lconst_0       
        //    55: lcmp           
        //    56: ifle            92
        //    59: getfield        io/github/repooper/packetevents/packetwrappers/play/out/tabcomplete/WrappedPacketOutTabComplete.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    62: ifnull          91
        //    65: goto            72
        //    68: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/tabcomplete/WrappedPacketOutTabComplete.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    71: athrow         
        //    72: aload_0        
        //    73: iconst_0       
        //    74: iload           4
        //    76: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/tabcomplete/WrappedPacketOutTabComplete.writeInt:(II)V
        //    79: aload           5
        //    81: ifnonnull       104
        //    84: goto            91
        //    87: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/tabcomplete/WrappedPacketOutTabComplete.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    90: athrow         
        //    91: aload_0        
        //    92: goto            99
        //    95: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/tabcomplete/WrappedPacketOutTabComplete.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    98: athrow         
        //    99: iload           4
        //   101: putfield        io/github/repooper/packetevents/packetwrappers/play/out/tabcomplete/WrappedPacketOutTabComplete.transactionID:I
        //   104: return         
        //    StackMapTable: 00 0A FF 00 31 00 05 07 00 02 07 00 64 04 01 07 00 36 00 01 07 00 18 43 07 00 02 4E 07 00 18 03 4E 07 00 18 03 40 07 00 02 42 07 00 18 43 07 00 02 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  34     46     49     53     Ljava/lang/RuntimeException;
        //  40     65     68     72     Ljava/lang/RuntimeException;
        //  53     84     87     91     Ljava/lang/RuntimeException;
        //  72     92     95     99     Ljava/lang/RuntimeException;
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
    
    public String[] Vulcan_x(final Object[] array) {
        final long n = WrappedPacketOutTabComplete.b ^ (long)array[0];
        final long l = n ^ 0x54DAEA18B158L;
        final String vulcan_R = Vulcan_R();
        Label_0227: {
            Label_0051: {
                try {
                    final WrappedPacketOutTabComplete wrappedPacketOutTabComplete = this;
                    if (vulcan_R == null) {
                        return wrappedPacketOutTabComplete.matches;
                    }
                    final NMSPacket nmsPacket = this.packet;
                    if (nmsPacket != null) {
                        break Label_0051;
                    }
                    break Label_0227;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    final NMSPacket nmsPacket = this.packet;
                    if (nmsPacket == null) {
                        break Label_0227;
                    }
                    if (!WrappedPacketOutTabComplete.v_1_13) {
                        return this.readStringArray(0);
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            final List vulcan_P = new WrappedPacket(new NMSPacket(this.readObject(0, WrappedPacketOutTabComplete.suggestionsClass))).Vulcan_P(new Object[] { 0, l });
            final String[] array2 = new String[vulcan_P.size()];
            int i = 0;
            String[] array3 = null;
        Label_0138:
            while (i < array2.length) {
                final WrappedPacket wrappedPacket = new WrappedPacket(new NMSPacket(vulcan_P.get(i)));
                try {
                    do {
                        if (n > 0L) {
                            array3 = array2;
                            if (vulcan_R == null) {
                                return array3;
                            }
                            array3[i] = wrappedPacket.readString(0);
                            ++i;
                        }
                        if (vulcan_R == null) {
                            continue;
                        }
                        continue Label_0138;
                    } while (n < 0L);
                }
                catch (final RuntimeException ex3) {
                    throw a(ex3);
                }
                break;
            }
            return array3;
        }
        final WrappedPacketOutTabComplete wrappedPacketOutTabComplete = this;
        return wrappedPacketOutTabComplete.matches;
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
        //     4: checkcast       Ljava/lang/Long;
        //     7: invokevirtual   java/lang/Long.longValue:()J
        //    10: lstore_3       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       [Ljava/lang/String;
        //    17: astore_2       
        //    18: pop            
        //    19: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/tabcomplete/WrappedPacketOutTabComplete.b:J
        //    22: lload_3        
        //    23: lxor           
        //    24: lstore_3       
        //    25: lload_3        
        //    26: dup2           
        //    27: ldc2_w          132025456335562
        //    30: lxor           
        //    31: lstore          5
        //    33: pop2           
        //    34: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/tabcomplete/WrappedPacketOutTabComplete.Vulcan_R:()Ljava/lang/String;
        //    37: astore          7
        //    39: aload_0        
        //    40: aload           7
        //    42: ifnull          254
        //    45: getfield        io/github/repooper/packetevents/packetwrappers/play/out/tabcomplete/WrappedPacketOutTabComplete.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    48: ifnull          246
        //    51: goto            58
        //    54: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/tabcomplete/WrappedPacketOutTabComplete.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    57: athrow         
        //    58: lload_3        
        //    59: lconst_0       
        //    60: lcmp           
        //    61: ifle            234
        //    64: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/tabcomplete/WrappedPacketOutTabComplete.v_1_13:Z
        //    67: ifeq            228
        //    70: goto            77
        //    73: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/tabcomplete/WrappedPacketOutTabComplete.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    76: athrow         
        //    77: aload_0        
        //    78: iconst_0       
        //    79: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/tabcomplete/WrappedPacketOutTabComplete.suggestionsClass:Ljava/lang/Class;
        //    82: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/tabcomplete/WrappedPacketOutTabComplete.readObject:(ILjava/lang/Class;)Ljava/lang/Object;
        //    85: astore          8
        //    87: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //    90: dup            
        //    91: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    94: dup            
        //    95: aload           8
        //    97: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   100: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   103: astore          9
        //   105: aload           9
        //   107: iconst_0       
        //   108: lload           5
        //   110: iconst_2       
        //   111: anewarray       Ljava/lang/Object;
        //   114: dup_x2         
        //   115: dup_x2         
        //   116: pop            
        //   117: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   120: iconst_1       
        //   121: swap           
        //   122: aastore        
        //   123: dup_x1         
        //   124: swap           
        //   125: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   128: iconst_0       
        //   129: swap           
        //   130: aastore        
        //   131: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.Vulcan_P:([Ljava/lang/Object;)Ljava/util/List;
        //   134: astore          10
        //   136: iconst_0       
        //   137: istore          11
        //   139: iload           11
        //   141: aload_2        
        //   142: arraylength    
        //   143: if_icmpge       217
        //   146: aload           10
        //   148: iload           11
        //   150: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   155: astore          12
        //   157: new             Lio/github/repooper/packetevents/packetwrappers/WrappedPacket;
        //   160: dup            
        //   161: new             Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   164: dup            
        //   165: aload           12
        //   167: invokespecial   io/github/repooper/packetevents/packetwrappers/NMSPacket.<init>:(Ljava/lang/Object;)V
        //   170: invokespecial   io/github/repooper/packetevents/packetwrappers/WrappedPacket.<init>:(Lio/github/repooper/packetevents/packetwrappers/NMSPacket;)V
        //   173: astore          13
        //   175: aload           13
        //   177: iconst_0       
        //   178: aload_2        
        //   179: iload           11
        //   181: aaload         
        //   182: invokevirtual   io/github/repooper/packetevents/packetwrappers/WrappedPacket.writeString:(ILjava/lang/String;)V
        //   185: iinc            11, 1
        //   188: aload           7
        //   190: lload_3        
        //   191: lconst_0       
        //   192: lcmp           
        //   193: iflt            201
        //   196: ifnull          258
        //   199: aload           7
        //   201: ifnonnull       139
        //   204: lload_3        
        //   205: lconst_0       
        //   206: lcmp           
        //   207: iflt            188
        //   210: goto            217
        //   213: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/tabcomplete/WrappedPacketOutTabComplete.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   216: athrow         
        //   217: aload           7
        //   219: lload_3        
        //   220: lconst_0       
        //   221: lcmp           
        //   222: iflt            236
        //   225: ifnonnull       258
        //   228: aload_0        
        //   229: iconst_0       
        //   230: aload_2        
        //   231: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/tabcomplete/WrappedPacketOutTabComplete.writeStringArray:(I[Ljava/lang/String;)V
        //   234: aload           7
        //   236: ifnonnull       258
        //   239: goto            246
        //   242: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/tabcomplete/WrappedPacketOutTabComplete.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   245: athrow         
        //   246: aload_0        
        //   247: goto            254
        //   250: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/tabcomplete/WrappedPacketOutTabComplete.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   253: athrow         
        //   254: aload_2        
        //   255: putfield        io/github/repooper/packetevents/packetwrappers/play/out/tabcomplete/WrappedPacketOutTabComplete.matches:[Ljava/lang/String;
        //   258: return         
        //    StackMapTable: 00 11 FF 00 36 00 06 07 00 02 07 00 64 07 00 34 04 04 07 00 36 00 01 07 00 18 03 4E 07 00 18 03 FF 00 3D 00 0A 07 00 02 07 00 64 07 00 34 04 04 07 00 36 07 00 94 07 00 04 07 00 9D 01 00 00 FD 00 30 07 00 94 07 00 04 4C 07 00 36 4B 07 00 18 F9 00 03 FF 00 0A 00 06 07 00 02 07 00 64 07 00 34 04 04 07 00 36 00 00 05 41 07 00 36 45 07 00 18 03 43 07 00 18 43 07 00 02 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  39     51     54     58     Ljava/lang/RuntimeException;
        //  45     70     73     77     Ljava/lang/RuntimeException;
        //  175    204    213    217    Ljava/lang/RuntimeException;
        //  217    239    242    246    Ljava/lang/RuntimeException;
        //  228    247    250    254    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0228:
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
    
    public static void Vulcan_i(final String vulcan_z) {
        WrappedPacketOutTabComplete.Vulcan_z = vulcan_z;
    }
    
    public static String Vulcan_R() {
        return WrappedPacketOutTabComplete.Vulcan_z;
    }
    
    static {
        b = Vulcan_a.a(3023002377450479382L, -8707581513583457291L, MethodHandles.lookup().lookupClass()).a(142366839943951L);
        if (Vulcan_R() == null) {
            Vulcan_i("aWSNfb");
        }
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
