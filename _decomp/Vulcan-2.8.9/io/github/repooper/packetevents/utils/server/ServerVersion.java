// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.server;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.PacketEvents;
import org.bukkit.Bukkit;
import me.frep.vulcan.spigot.check.AbstractCheck;

public enum ServerVersion
{
    public static final ServerVersion v_1_7_10;
    public static final ServerVersion v_1_8;
    public static final ServerVersion v_1_8_3;
    public static final ServerVersion v_1_8_8;
    public static final ServerVersion v_1_9;
    public static final ServerVersion v_1_9_2;
    public static final ServerVersion v_1_9_4;
    public static final ServerVersion v_1_10;
    public static final ServerVersion v_1_10_1;
    public static final ServerVersion v_1_10_2;
    public static final ServerVersion v_1_11;
    public static final ServerVersion v_1_11_2;
    public static final ServerVersion v_1_12;
    public static final ServerVersion v_1_12_1;
    public static final ServerVersion v_1_12_2;
    public static final ServerVersion v_1_13;
    public static final ServerVersion v_1_13_1;
    public static final ServerVersion v_1_13_2;
    public static final ServerVersion v_1_14;
    public static final ServerVersion v_1_14_1;
    public static final ServerVersion v_1_14_2;
    public static final ServerVersion v_1_14_3;
    public static final ServerVersion v_1_14_4;
    public static final ServerVersion v_1_15;
    public static final ServerVersion v_1_15_1;
    public static final ServerVersion v_1_15_2;
    public static final ServerVersion v_1_16;
    public static final ServerVersion v_1_16_1;
    public static final ServerVersion v_1_16_2;
    public static final ServerVersion v_1_16_3;
    public static final ServerVersion v_1_16_4;
    public static final ServerVersion v_1_16_5;
    public static final ServerVersion v_1_17;
    public static final ServerVersion v_1_17_1;
    public static final ServerVersion v_1_18;
    public static final ServerVersion v_1_18_1;
    public static final ServerVersion v_1_18_2;
    public static final ServerVersion v_1_19;
    public static final ServerVersion v_1_19_1;
    public static final ServerVersion v_1_19_2;
    public static final ServerVersion v_1_19_3;
    public static final ServerVersion v_1_19_4;
    public static final ServerVersion v_1_20;
    public static final ServerVersion v_1_20_1;
    public static final ServerVersion v_1_20_2;
    public static final ServerVersion v_1_20_3;
    public static final ServerVersion v_1_20_4;
    public static final ServerVersion v_1_20_5;
    public static final ServerVersion v_1_20_6;
    public static final ServerVersion v_1_21;
    public static final ServerVersion ERROR;
    private static final String NMS_VERSION_SUFFIX;
    private static final String OBC_DIRECTORY;
    private static final ServerVersion[] VALUES;
    public static ServerVersion[] reversedValues;
    private static ServerVersion cachedVersion;
    private final int protocolVersion;
    private static AbstractCheck[] Vulcan_t;
    private static final long a;
    
    private ServerVersion(final String name, final int ordinal, final int protocolVersion) {
        this.protocolVersion = protocolVersion;
    }
    
    private static ServerVersion Vulcan_F() {
        final long n = ServerVersion.a ^ 0x29EDD0BE2216L;
        try {
            if (ServerVersion.reversedValues[0] == null) {
                ServerVersion.reversedValues = Vulcan_W();
            }
        }
        catch (final Exception ex) {
            throw a(ex);
        }
        for (final ServerVersion serverVersion : ServerVersion.reversedValues) {
            final String replace = serverVersion.name().substring(2).replace("_", ".");
            try {
                if (Bukkit.getBukkitVersion().contains(replace)) {
                    return serverVersion;
                }
            }
            catch (final Exception ex2) {
                throw a(ex2);
            }
        }
        ServerVersion serverVersion2 = PacketEvents.Vulcan_g().Vulcan_S().Vulcan_i(new Object[0]);
        Label_0139: {
            try {
                if (serverVersion2 == null) {
                    return ServerVersion.ERROR;
                }
                if (serverVersion2 != ServerVersion.v_1_7_10) {
                    break Label_0139;
                }
            }
            catch (final Exception ex3) {
                throw a(ex3);
            }
            try {
                Class.forName("net.minecraft.util.io.netty.buffer.ByteBuf");
            }
            catch (final Exception ex4) {
                serverVersion2 = ServerVersion.v_1_8_8;
            }
        }
        PacketEvents.Vulcan_g().Vulcan_l().getLogger().warning("[packetevents] Your server software is preventing us from checking the server version. This is what we found: " + Bukkit.getBukkitVersion() + ". We will assume the server version is " + serverVersion2.name() + "...");
        return serverVersion2;
    }
    
    public static ServerVersion Vulcan_V() {
        final long n = ServerVersion.a ^ 0x631EADF70980L;
        try {
            if (ServerVersion.cachedVersion == null) {
                ServerVersion.cachedVersion = Vulcan_F();
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return ServerVersion.cachedVersion;
    }
    
    private static ServerVersion[] Vulcan_W() {
        final long n = ServerVersion.a ^ 0x13344B57B676L;
        final ServerVersion[] values = values();
        ServerVersion serverVersion;
        for (int n2 = 0, i = values.length - 1; i > n2; values[i--] = values[n2], values[n2++] = serverVersion) {
            serverVersion = values[i];
        }
        return values;
    }
    
    public static String Vulcan_W() {
        return ServerVersion.NMS_VERSION_SUFFIX;
    }
    
    public static String Vulcan_p() {
        return "net.minecraft.server." + Vulcan_W();
    }
    
    public static String Vulcan_Q() {
        return ServerVersion.OBC_DIRECTORY;
    }
    
    public static ServerVersion Vulcan_M() {
        return ServerVersion.reversedValues[1];
    }
    
    public static ServerVersion Vulcan_S() {
        return values()[0];
    }
    
    public int Vulcan_o() {
        return this.protocolVersion;
    }
    
    public boolean Vulcan_E(final ServerVersion p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          83125976405289
        //     6: lxor           
        //     7: lstore_2       
        //     8: aload_1        
        //     9: getfield        io/github/repooper/packetevents/utils/server/ServerVersion.protocolVersion:I
        //    12: aload_0        
        //    13: getfield        io/github/repooper/packetevents/utils/server/ServerVersion.protocolVersion:I
        //    16: if_icmpne       31
        //    19: aload_0        
        //    20: aload_1        
        //    21: if_acmpne       59
        //    24: goto            31
        //    27: invokestatic    io/github/repooper/packetevents/utils/server/ServerVersion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    30: athrow         
        //    31: aload_0        
        //    32: getfield        io/github/repooper/packetevents/utils/server/ServerVersion.protocolVersion:I
        //    35: aload_1        
        //    36: getfield        io/github/repooper/packetevents/utils/server/ServerVersion.protocolVersion:I
        //    39: if_icmple       57
        //    42: goto            49
        //    45: invokestatic    io/github/repooper/packetevents/utils/server/ServerVersion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    48: athrow         
        //    49: iconst_1       
        //    50: goto            58
        //    53: invokestatic    io/github/repooper/packetevents/utils/server/ServerVersion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    56: athrow         
        //    57: iconst_0       
        //    58: ireturn        
        //    59: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.reversedValues:[Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    62: astore          4
        //    64: aload           4
        //    66: arraylength    
        //    67: istore          5
        //    69: iconst_0       
        //    70: istore          6
        //    72: iload           6
        //    74: iload           5
        //    76: if_icmpge       116
        //    79: aload           4
        //    81: iload           6
        //    83: aaload         
        //    84: astore          7
        //    86: aload           7
        //    88: aload_1        
        //    89: if_acmpne       98
        //    92: iconst_0       
        //    93: ireturn        
        //    94: invokestatic    io/github/repooper/packetevents/utils/server/ServerVersion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    97: athrow         
        //    98: aload           7
        //   100: aload_0        
        //   101: if_acmpne       110
        //   104: iconst_1       
        //   105: ireturn        
        //   106: invokestatic    io/github/repooper/packetevents/utils/server/ServerVersion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   109: athrow         
        //   110: iinc            6, 1
        //   113: goto            72
        //   116: iconst_0       
        //   117: ireturn        
        //    StackMapTable: 00 0E FF 00 1B 00 03 07 00 02 07 00 02 04 00 01 07 00 CC 03 4D 07 00 CC 03 43 07 00 CC 03 40 01 00 FE 00 0C 07 00 4C 01 01 FF 00 15 00 07 07 00 02 07 00 02 04 07 00 4C 01 01 07 00 02 00 01 07 00 CC 03 47 07 00 CC 03 FA 00 05
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  8      24     27     31     Ljava/lang/RuntimeException;
        //  19     42     45     49     Ljava/lang/RuntimeException;
        //  31     53     53     57     Ljava/lang/RuntimeException;
        //  86     94     94     98     Ljava/lang/RuntimeException;
        //  98     106    106    110    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0031:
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
    
    public boolean Vulcan_S(final ServerVersion p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          27702296668305
        //     6: lxor           
        //     7: lstore_2       
        //     8: aload_1        
        //     9: getfield        io/github/repooper/packetevents/utils/server/ServerVersion.protocolVersion:I
        //    12: aload_0        
        //    13: getfield        io/github/repooper/packetevents/utils/server/ServerVersion.protocolVersion:I
        //    16: if_icmpne       31
        //    19: aload_0        
        //    20: aload_1        
        //    21: if_acmpne       59
        //    24: goto            31
        //    27: invokestatic    io/github/repooper/packetevents/utils/server/ServerVersion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    30: athrow         
        //    31: aload_0        
        //    32: getfield        io/github/repooper/packetevents/utils/server/ServerVersion.protocolVersion:I
        //    35: aload_1        
        //    36: getfield        io/github/repooper/packetevents/utils/server/ServerVersion.protocolVersion:I
        //    39: if_icmpge       57
        //    42: goto            49
        //    45: invokestatic    io/github/repooper/packetevents/utils/server/ServerVersion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    48: athrow         
        //    49: iconst_1       
        //    50: goto            58
        //    53: invokestatic    io/github/repooper/packetevents/utils/server/ServerVersion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    56: athrow         
        //    57: iconst_0       
        //    58: ireturn        
        //    59: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.VALUES:[Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //    62: astore          4
        //    64: aload           4
        //    66: arraylength    
        //    67: istore          5
        //    69: iconst_0       
        //    70: istore          6
        //    72: iload           6
        //    74: iload           5
        //    76: if_icmpge       116
        //    79: aload           4
        //    81: iload           6
        //    83: aaload         
        //    84: astore          7
        //    86: aload           7
        //    88: aload_0        
        //    89: if_acmpne       98
        //    92: iconst_1       
        //    93: ireturn        
        //    94: invokestatic    io/github/repooper/packetevents/utils/server/ServerVersion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    97: athrow         
        //    98: aload           7
        //   100: aload_1        
        //   101: if_acmpne       110
        //   104: iconst_0       
        //   105: ireturn        
        //   106: invokestatic    io/github/repooper/packetevents/utils/server/ServerVersion.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   109: athrow         
        //   110: iinc            6, 1
        //   113: goto            72
        //   116: iconst_0       
        //   117: ireturn        
        //    StackMapTable: 00 0E FF 00 1B 00 03 07 00 02 07 00 02 04 00 01 07 00 CC 03 4D 07 00 CC 03 43 07 00 CC 03 40 01 00 FE 00 0C 07 00 4C 01 01 FF 00 15 00 07 07 00 02 07 00 02 04 07 00 4C 01 01 07 00 02 00 01 07 00 CC 03 47 07 00 CC 03 FA 00 05
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  8      24     27     31     Ljava/lang/RuntimeException;
        //  19     42     45     49     Ljava/lang/RuntimeException;
        //  31     53     53     57     Ljava/lang/RuntimeException;
        //  86     94     94     98     Ljava/lang/RuntimeException;
        //  98     106    106    110    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0031:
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
    
    public boolean Vulcan_i(final ServerVersion serverVersion) {
        final long n = ServerVersion.a ^ 0x377315528A61L;
        Label_0028: {
            try {
                if (this == serverVersion) {
                    break Label_0028;
                }
                final ServerVersion serverVersion2 = this;
                final ServerVersion serverVersion3 = serverVersion;
                final boolean b = serverVersion2.Vulcan_E(serverVersion3);
                if (b) {
                    break Label_0028;
                }
                return false;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final ServerVersion serverVersion2 = this;
                final ServerVersion serverVersion3 = serverVersion;
                final boolean b = serverVersion2.Vulcan_E(serverVersion3);
                if (b) {
                    return true;
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        return false;
    }
    
    public boolean Vulcan_D(final ServerVersion serverVersion) {
        final long n = ServerVersion.a ^ 0x2AB6BCB72ECBL;
        final AbstractCheck[] vulcan_p = Vulcan_p();
        boolean vulcan_S = false;
        Label_0057: {
            Label_0061: {
                Label_0039: {
                    ServerVersion serverVersion2 = null;
                    ServerVersion serverVersion3 = null;
                    Label_0030: {
                        try {
                            serverVersion2 = this;
                            serverVersion3 = serverVersion;
                            if (vulcan_p == null) {
                                break Label_0039;
                            }
                            if (this != serverVersion) {
                                break Label_0030;
                            }
                            break Label_0057;
                        }
                        catch (final RuntimeException ex) {
                            throw a(ex);
                        }
                        try {
                            if (this == serverVersion) {
                                break Label_0057;
                            }
                            serverVersion2 = this;
                            serverVersion3 = serverVersion;
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    try {
                        vulcan_S = serverVersion2.Vulcan_S(serverVersion3);
                        if (vulcan_p == null) {
                            return vulcan_S;
                        }
                        if (!vulcan_S) {
                            break Label_0061;
                        }
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                }
                break Label_0057;
            }
            return vulcan_S;
        }
        return vulcan_S;
    }
    
    @Deprecated
    public boolean Vulcan_q(final ServerVersion serverVersion) {
        return this.Vulcan_E(serverVersion);
    }
    
    @Deprecated
    public boolean Vulcan_w(final ServerVersion serverVersion) {
        return this.Vulcan_i(serverVersion);
    }
    
    @Deprecated
    public boolean Vulcan_M(final ServerVersion serverVersion) {
        return this.Vulcan_S(serverVersion);
    }
    
    @Deprecated
    public boolean Vulcan_X(final ServerVersion serverVersion) {
        return this.Vulcan_D(serverVersion);
    }
    
    static {
        a = Vulcan_a.a(-1711575881901603496L, 2127946230784472223L, MethodHandles.lookup().lookupClass()).a(192079217031622L);
        v_1_7_10 = new ServerVersion("v_1_7_10", 0, 5);
        final AbstractCheck[] array = new AbstractCheck[4];
        v_1_8 = new ServerVersion("v_1_8", 1, 47);
        v_1_8_3 = new ServerVersion("v_1_8_3", 2, 47);
        Vulcan_B(array);
        v_1_8_8 = new ServerVersion("v_1_8_8", 3, 47);
        v_1_9 = new ServerVersion("v_1_9", 4, 107);
        v_1_9_2 = new ServerVersion("v_1_9_2", 5, 109);
        v_1_9_4 = new ServerVersion("v_1_9_4", 6, 110);
        v_1_10 = new ServerVersion("v_1_10", 7, 210);
        v_1_10_1 = new ServerVersion("v_1_10_1", 8, 210);
        v_1_10_2 = new ServerVersion("v_1_10_2", 9, 210);
        v_1_11 = new ServerVersion("v_1_11", 10, 315);
        v_1_11_2 = new ServerVersion("v_1_11_2", 11, 316);
        v_1_12 = new ServerVersion("v_1_12", 12, 335);
        v_1_12_1 = new ServerVersion("v_1_12_1", 13, 338);
        v_1_12_2 = new ServerVersion("v_1_12_2", 14, 340);
        v_1_13 = new ServerVersion("v_1_13", 15, 393);
        v_1_13_1 = new ServerVersion("v_1_13_1", 16, 401);
        v_1_13_2 = new ServerVersion("v_1_13_2", 17, 404);
        v_1_14 = new ServerVersion("v_1_14", 18, 477);
        v_1_14_1 = new ServerVersion("v_1_14_1", 19, 480);
        v_1_14_2 = new ServerVersion("v_1_14_2", 20, 485);
        v_1_14_3 = new ServerVersion("v_1_14_3", 21, 490);
        v_1_14_4 = new ServerVersion("v_1_14_4", 22, 498);
        v_1_15 = new ServerVersion("v_1_15", 23, 573);
        v_1_15_1 = new ServerVersion("v_1_15_1", 24, 575);
        v_1_15_2 = new ServerVersion("v_1_15_2", 25, 578);
        v_1_16 = new ServerVersion("v_1_16", 26, 735);
        v_1_16_1 = new ServerVersion("v_1_16_1", 27, 736);
        v_1_16_2 = new ServerVersion("v_1_16_2", 28, 751);
        v_1_16_3 = new ServerVersion("v_1_16_3", 29, 753);
        v_1_16_4 = new ServerVersion("v_1_16_4", 30, 754);
        v_1_16_5 = new ServerVersion("v_1_16_5", 31, 754);
        v_1_17 = new ServerVersion("v_1_17", 32, 755);
        v_1_17_1 = new ServerVersion("v_1_17_1", 33, 756);
        v_1_18 = new ServerVersion("v_1_18", 34, 757);
        v_1_18_1 = new ServerVersion("v_1_18_1", 35, 757);
        v_1_18_2 = new ServerVersion("v_1_18_2", 36, 758);
        v_1_19 = new ServerVersion("v_1_19", 37, 759);
        v_1_19_1 = new ServerVersion("v_1_19_1", 38, 760);
        v_1_19_2 = new ServerVersion("v_1_19_2", 39, 760);
        v_1_19_3 = new ServerVersion("v_1_19_3", 40, 761);
        v_1_19_4 = new ServerVersion("v_1_19_4", 41, 762);
        v_1_20 = new ServerVersion("v_1_20", 42, 763);
        v_1_20_1 = new ServerVersion("v_1_20_1", 43, 763);
        v_1_20_2 = new ServerVersion("v_1_20_2", 44, 764);
        v_1_20_3 = new ServerVersion("v_1_20_3", 45, 765);
        v_1_20_4 = new ServerVersion("v_1_20_4", 46, 765);
        v_1_20_5 = new ServerVersion("v_1_20_5", 47, 766);
        v_1_20_6 = new ServerVersion("v_1_20_6", 48, 766);
        v_1_21 = new ServerVersion("v_1_21", 49, 767);
        ERROR = new ServerVersion("ERROR", 50, -1);
        final String name = Bukkit.getServer().getClass().getPackage().getName();
        String str;
        try {
            str = name.replace(".", ",").split(",")[3];
        }
        catch (final Exception ex) {
            str = "";
        }
        NMS_VERSION_SUFFIX = str + ".";
        OBC_DIRECTORY = name + ".";
        VALUES = values();
        ServerVersion.reversedValues = new ServerVersion[ServerVersion.VALUES.length];
    }
    
    public static void Vulcan_B(final AbstractCheck[] vulcan_t) {
        ServerVersion.Vulcan_t = vulcan_t;
    }
    
    public static AbstractCheck[] Vulcan_p() {
        return ServerVersion.Vulcan_t;
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
