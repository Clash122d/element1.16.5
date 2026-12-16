// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.player;

import java.util.IdentityHashMap;
import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import ac.vulcan.anticheat.Vulcan_sl;
import java.util.Map;

public enum ClientVersion
{
    public static final ClientVersion v_1_7_10;
    public static final ClientVersion v_1_8;
    public static final ClientVersion v_1_9;
    public static final ClientVersion v_1_9_1;
    public static final ClientVersion v_1_9_2;
    public static final ClientVersion v_1_9_3;
    public static final ClientVersion v_1_10;
    public static final ClientVersion v_1_11;
    public static final ClientVersion v_1_11_1;
    public static final ClientVersion v_1_12;
    public static final ClientVersion v_1_12_1;
    public static final ClientVersion v_1_12_2;
    public static final ClientVersion v_1_13;
    public static final ClientVersion v_1_13_1;
    public static final ClientVersion v_1_13_2;
    public static final ClientVersion v_1_14;
    public static final ClientVersion v_1_14_1;
    public static final ClientVersion v_1_14_2;
    public static final ClientVersion v_1_14_3;
    public static final ClientVersion v_1_14_4;
    public static final ClientVersion v_1_15;
    public static final ClientVersion v_1_15_1;
    public static final ClientVersion v_1_15_2;
    public static final ClientVersion v_1_16;
    public static final ClientVersion v_1_16_1;
    public static final ClientVersion v_1_16_2;
    public static final ClientVersion v_1_16_3;
    public static final ClientVersion v_1_16_4;
    public static final ClientVersion v_1_17;
    public static final ClientVersion v_1_17_1;
    public static final ClientVersion v_1_18;
    public static final ClientVersion v_1_18_2;
    public static final ClientVersion v_1_19;
    public static final ClientVersion v_1_19_1;
    public static final ClientVersion v_1_19_3;
    public static final ClientVersion v_1_19_4;
    public static final ClientVersion v_1_20;
    public static final ClientVersion v_1_20_2;
    public static final ClientVersion v_1_20_3;
    public static final ClientVersion v_1_20_5;
    public static final ClientVersion v_1_21;
    public static final ClientVersion LOWER_THAN_SUPPORTED_VERSIONS;
    public static final ClientVersion HIGHER_THAN_SUPPORTED_VERSIONS;
    public static final ClientVersion ANY_PRE_RELEASE_VERSION;
    public static final ClientVersion TEMP_UNRESOLVED;
    @Deprecated
    public static final ClientVersion UNRESOLVED;
    public static final ClientVersion UNKNOWN;
    private static final int LOWEST_SUPPORTED_PROTOCOL_VERSION;
    private static final int HIGHEST_SUPPORTED_PROTOCOL_VERSION;
    private static final Map CLIENT_VERSION_CACHE;
    private static final int[] CLIENT_VERSIONS;
    private int protocolVersion;
    private static final long a;
    
    private ClientVersion(final String name, final int ordinal, final int protocolVersion) {
        this.protocolVersion = protocolVersion;
    }
    
    @Vulcan_sl
    public static ClientVersion Vulcan_H(final int p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          58571008870386
        //     6: lxor           
        //     7: lstore_1       
        //     8: invokestatic    io/github/repooper/packetevents/utils/player/PlayerUtils.Vulcan_g:()Ljava/lang/String;
        //    11: astore_3       
        //    12: iload_0        
        //    13: iconst_m1      
        //    14: aload_3        
        //    15: ifnull          40
        //    18: if_icmpne       36
        //    21: goto            28
        //    24: invokestatic    io/github/repooper/packetevents/utils/player/ClientVersion.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    27: athrow         
        //    28: getstatic       io/github/repooper/packetevents/utils/player/ClientVersion.UNRESOLVED:Lio/github/repooper/packetevents/utils/player/ClientVersion;
        //    31: areturn        
        //    32: invokestatic    io/github/repooper/packetevents/utils/player/ClientVersion.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    35: athrow         
        //    36: iload_0        
        //    37: getstatic       io/github/repooper/packetevents/utils/player/ClientVersion.LOWEST_SUPPORTED_PROTOCOL_VERSION:I
        //    40: aload_3        
        //    41: ifnull          66
        //    44: if_icmpge       62
        //    47: goto            54
        //    50: invokestatic    io/github/repooper/packetevents/utils/player/ClientVersion.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    53: athrow         
        //    54: getstatic       io/github/repooper/packetevents/utils/player/ClientVersion.LOWER_THAN_SUPPORTED_VERSIONS:Lio/github/repooper/packetevents/utils/player/ClientVersion;
        //    57: areturn        
        //    58: invokestatic    io/github/repooper/packetevents/utils/player/ClientVersion.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    61: athrow         
        //    62: iload_0        
        //    63: getstatic       io/github/repooper/packetevents/utils/player/ClientVersion.HIGHEST_SUPPORTED_PROTOCOL_VERSION:I
        //    66: if_icmple       77
        //    69: getstatic       io/github/repooper/packetevents/utils/player/ClientVersion.HIGHER_THAN_SUPPORTED_VERSIONS:Lio/github/repooper/packetevents/utils/player/ClientVersion;
        //    72: areturn        
        //    73: invokestatic    io/github/repooper/packetevents/utils/player/ClientVersion.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    76: athrow         
        //    77: getstatic       io/github/repooper/packetevents/utils/player/ClientVersion.CLIENT_VERSION_CACHE:Ljava/util/Map;
        //    80: iload_0        
        //    81: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //    84: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    89: checkcast       Lio/github/repooper/packetevents/utils/player/ClientVersion;
        //    92: astore          4
        //    94: aload           4
        //    96: aload_3        
        //    97: ifnull          251
        //   100: ifnonnull       249
        //   103: goto            110
        //   106: invokestatic    io/github/repooper/packetevents/utils/player/ClientVersion.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   109: athrow         
        //   110: invokestatic    io/github/repooper/packetevents/utils/player/ClientVersion.values:()[Lio/github/repooper/packetevents/utils/player/ClientVersion;
        //   113: astore          5
        //   115: aload           5
        //   117: arraylength    
        //   118: istore          6
        //   120: iconst_0       
        //   121: istore          7
        //   123: iload           7
        //   125: iload           6
        //   127: if_icmpge       238
        //   130: aload           5
        //   132: iload           7
        //   134: aaload         
        //   135: astore          8
        //   137: aload           8
        //   139: aload_3        
        //   140: ifnull          245
        //   143: getfield        io/github/repooper/packetevents/utils/player/ClientVersion.protocolVersion:I
        //   146: iload_0        
        //   147: aload_3        
        //   148: ifnull          203
        //   151: goto            158
        //   154: invokestatic    io/github/repooper/packetevents/utils/player/ClientVersion.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   157: athrow         
        //   158: if_icmple       179
        //   161: goto            168
        //   164: invokestatic    io/github/repooper/packetevents/utils/player/ClientVersion.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   167: athrow         
        //   168: aload_3        
        //   169: ifnonnull       238
        //   172: goto            179
        //   175: invokestatic    io/github/repooper/packetevents/utils/player/ClientVersion.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   178: athrow         
        //   179: aload           8
        //   181: aload_3        
        //   182: ifnull          230
        //   185: goto            192
        //   188: invokestatic    io/github/repooper/packetevents/utils/player/ClientVersion.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   191: athrow         
        //   192: getfield        io/github/repooper/packetevents/utils/player/ClientVersion.protocolVersion:I
        //   195: iload_0        
        //   196: goto            203
        //   199: invokestatic    io/github/repooper/packetevents/utils/player/ClientVersion.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   202: athrow         
        //   203: if_icmpne       231
        //   206: getstatic       io/github/repooper/packetevents/utils/player/ClientVersion.CLIENT_VERSION_CACHE:Ljava/util/Map;
        //   209: iload_0        
        //   210: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   213: aload           8
        //   215: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   220: pop            
        //   221: aload           8
        //   223: goto            230
        //   226: invokestatic    io/github/repooper/packetevents/utils/player/ClientVersion.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   229: athrow         
        //   230: areturn        
        //   231: iinc            7, 1
        //   234: aload_3        
        //   235: ifnonnull       123
        //   238: getstatic       io/github/repooper/packetevents/utils/player/ClientVersion.UNKNOWN:Lio/github/repooper/packetevents/utils/player/ClientVersion;
        //   241: astore          4
        //   243: aload           4
        //   245: iload_0        
        //   246: putfield        io/github/repooper/packetevents/utils/player/ClientVersion.protocolVersion:I
        //   249: aload           4
        //   251: areturn        
        //    RuntimeInvisibleTypeAnnotations: 00 01 14 00 00 5A 00 00
        //    StackMapTable: 00 20 FF 00 18 00 03 01 04 07 00 68 00 01 07 00 5C 03 43 07 00 5C 03 FF 00 03 00 03 01 04 07 00 68 00 02 01 01 49 07 00 5C 03 43 07 00 5C 03 FF 00 03 00 03 01 04 07 00 68 00 02 01 01 46 07 00 5C 03 FF 00 1C 00 04 01 04 07 00 68 07 00 02 00 01 07 00 5C 03 FE 00 0C 07 00 47 01 01 FF 00 1E 00 08 01 04 07 00 68 07 00 02 07 00 47 01 01 07 00 02 00 01 07 00 5C FF 00 03 00 08 01 04 07 00 68 07 00 02 07 00 47 01 01 07 00 02 00 02 01 01 45 07 00 5C 03 46 07 00 5C 03 48 07 00 5C 43 07 00 02 46 07 00 5C FF 00 03 00 08 01 04 07 00 68 07 00 02 07 00 47 01 01 07 00 02 00 02 01 01 56 07 00 5C 43 07 00 02 00 FA 00 06 46 07 00 02 F8 00 03 41 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  12     21     24     28     Ljava/lang/RuntimeException;
        //  18     32     32     36     Ljava/lang/RuntimeException;
        //  40     47     50     54     Ljava/lang/RuntimeException;
        //  44     58     58     62     Ljava/lang/RuntimeException;
        //  66     73     73     77     Ljava/lang/RuntimeException;
        //  94     103    106    110    Ljava/lang/RuntimeException;
        //  137    151    154    158    Ljava/lang/RuntimeException;
        //  143    161    164    168    Ljava/lang/RuntimeException;
        //  158    172    175    179    Ljava/lang/RuntimeException;
        //  168    185    188    192    Ljava/lang/RuntimeException;
        //  179    196    199    203    Ljava/lang/RuntimeException;
        //  203    223    226    230    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0158:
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
    
    public int Vulcan_W() {
        return this.protocolVersion;
    }
    
    public boolean Vulcan_Z(final ClientVersion clientVersion) {
        final long n = ClientVersion.a ^ 0x7BB9B183ECF2L;
        final String vulcan_g = PlayerUtils.Vulcan_g();
        Label_0125: {
            ClientVersion clientVersion2 = null;
            ClientVersion clientVersion9 = null;
            Label_0114: {
                ClientVersion clientVersion3 = null;
                ClientVersion temp_UNRESOLVED = null;
                Label_0099: {
                    Label_0088: {
                        ClientVersion clientVersion4 = null;
                        ClientVersion clientVersion8 = null;
                        Label_0073: {
                            Label_0062: {
                                ClientVersion clientVersion5 = null;
                                ClientVersion clientVersion7 = null;
                                Label_0044: {
                                    Label_0036: {
                                        try {
                                            clientVersion2 = this;
                                            clientVersion3 = this;
                                            clientVersion4 = this;
                                            clientVersion5 = this;
                                            if (vulcan_g == null) {
                                                break Label_0044;
                                            }
                                            final int n2 = this.protocolVersion;
                                            final ClientVersion clientVersion6 = clientVersion;
                                            final int n3 = clientVersion6.protocolVersion;
                                            if (n2 > n3) {
                                                break Label_0036;
                                            }
                                            return false;
                                        }
                                        catch (final RuntimeException ex) {
                                            throw a(ex);
                                        }
                                        try {
                                            final int n2 = this.protocolVersion;
                                            final ClientVersion clientVersion6 = clientVersion;
                                            final int n3 = clientVersion6.protocolVersion;
                                            if (n2 <= n3) {
                                                return false;
                                            }
                                            clientVersion2 = clientVersion;
                                            clientVersion3 = clientVersion;
                                            clientVersion4 = clientVersion;
                                            clientVersion5 = clientVersion;
                                        }
                                        catch (final RuntimeException ex2) {
                                            throw a(ex2);
                                        }
                                    }
                                    try {
                                        clientVersion7 = (clientVersion8 = (temp_UNRESOLVED = (clientVersion9 = ClientVersion.UNRESOLVED)));
                                        if (vulcan_g == null) {
                                            break Label_0073;
                                        }
                                        if (clientVersion5 != clientVersion7) {
                                            break Label_0062;
                                        }
                                        return false;
                                    }
                                    catch (final RuntimeException ex3) {
                                        throw a(ex3);
                                    }
                                }
                                try {
                                    if (clientVersion5 == clientVersion7) {
                                        return false;
                                    }
                                    clientVersion2 = this;
                                    clientVersion3 = this;
                                    clientVersion4 = this;
                                    temp_UNRESOLVED = (clientVersion8 = (clientVersion9 = ClientVersion.UNRESOLVED));
                                }
                                catch (final RuntimeException ex4) {
                                    throw a(ex4);
                                }
                            }
                            try {
                                if (vulcan_g == null) {
                                    break Label_0099;
                                }
                                if (clientVersion4 != clientVersion8) {
                                    break Label_0088;
                                }
                                return false;
                            }
                            catch (final RuntimeException ex5) {
                                throw a(ex5);
                            }
                        }
                        try {
                            if (clientVersion4 == clientVersion8) {
                                return false;
                            }
                            clientVersion2 = clientVersion;
                            clientVersion3 = clientVersion;
                            clientVersion9 = (temp_UNRESOLVED = ClientVersion.TEMP_UNRESOLVED);
                        }
                        catch (final RuntimeException ex6) {
                            throw a(ex6);
                        }
                    }
                    try {
                        if (vulcan_g == null) {
                            break Label_0125;
                        }
                        if (clientVersion3 != temp_UNRESOLVED) {
                            break Label_0114;
                        }
                        return false;
                    }
                    catch (final RuntimeException ex7) {
                        throw a(ex7);
                    }
                }
                try {
                    if (clientVersion3 == temp_UNRESOLVED) {
                        return false;
                    }
                    clientVersion2 = this;
                    clientVersion9 = ClientVersion.TEMP_UNRESOLVED;
                }
                catch (final RuntimeException ex8) {
                    throw a(ex8);
                }
            }
            try {
                if (clientVersion2 != clientVersion9) {
                    return true;
                }
            }
            catch (final RuntimeException ex9) {
                throw a(ex9);
            }
        }
        return false;
    }
    
    public boolean Vulcan_d(final ClientVersion clientVersion) {
        final long n = ClientVersion.a ^ 0x53E0BBE42CB9L;
        final String vulcan_g = PlayerUtils.Vulcan_g();
        boolean vulcan_Z = false;
        Label_0057: {
            Label_0061: {
                Label_0039: {
                    ClientVersion clientVersion2 = null;
                    ClientVersion clientVersion3 = null;
                    Label_0030: {
                        try {
                            clientVersion2 = this;
                            clientVersion3 = clientVersion;
                            if (vulcan_g == null) {
                                break Label_0039;
                            }
                            if (this != clientVersion) {
                                break Label_0030;
                            }
                            break Label_0057;
                        }
                        catch (final RuntimeException ex) {
                            throw a(ex);
                        }
                        try {
                            if (this == clientVersion) {
                                break Label_0057;
                            }
                            clientVersion2 = this;
                            clientVersion3 = clientVersion;
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    try {
                        vulcan_Z = clientVersion2.Vulcan_Z(clientVersion3);
                        if (vulcan_g == null) {
                            return vulcan_Z;
                        }
                        if (!vulcan_Z) {
                            break Label_0061;
                        }
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                }
                break Label_0057;
            }
            return vulcan_Z;
        }
        return vulcan_Z;
    }
    
    public boolean Vulcan_r(final ClientVersion clientVersion) {
        final long n = ClientVersion.a ^ 0x580F69E13CFEL;
        final String vulcan_g = PlayerUtils.Vulcan_g();
        Label_0125: {
            ClientVersion clientVersion2 = null;
            ClientVersion clientVersion9 = null;
            Label_0114: {
                ClientVersion clientVersion3 = null;
                ClientVersion temp_UNRESOLVED = null;
                Label_0099: {
                    Label_0088: {
                        ClientVersion clientVersion4 = null;
                        ClientVersion clientVersion8 = null;
                        Label_0073: {
                            Label_0062: {
                                ClientVersion clientVersion5 = null;
                                ClientVersion clientVersion7 = null;
                                Label_0044: {
                                    Label_0036: {
                                        try {
                                            clientVersion2 = this;
                                            clientVersion3 = this;
                                            clientVersion4 = this;
                                            clientVersion5 = this;
                                            if (vulcan_g == null) {
                                                break Label_0044;
                                            }
                                            final int n2 = this.protocolVersion;
                                            final ClientVersion clientVersion6 = clientVersion;
                                            final int n3 = clientVersion6.protocolVersion;
                                            if (n2 < n3) {
                                                break Label_0036;
                                            }
                                            return false;
                                        }
                                        catch (final RuntimeException ex) {
                                            throw a(ex);
                                        }
                                        try {
                                            final int n2 = this.protocolVersion;
                                            final ClientVersion clientVersion6 = clientVersion;
                                            final int n3 = clientVersion6.protocolVersion;
                                            if (n2 >= n3) {
                                                return false;
                                            }
                                            clientVersion2 = clientVersion;
                                            clientVersion3 = clientVersion;
                                            clientVersion4 = clientVersion;
                                            clientVersion5 = clientVersion;
                                        }
                                        catch (final RuntimeException ex2) {
                                            throw a(ex2);
                                        }
                                    }
                                    try {
                                        clientVersion7 = (clientVersion8 = (temp_UNRESOLVED = (clientVersion9 = ClientVersion.UNRESOLVED)));
                                        if (vulcan_g == null) {
                                            break Label_0073;
                                        }
                                        if (clientVersion5 != clientVersion7) {
                                            break Label_0062;
                                        }
                                        return false;
                                    }
                                    catch (final RuntimeException ex3) {
                                        throw a(ex3);
                                    }
                                }
                                try {
                                    if (clientVersion5 == clientVersion7) {
                                        return false;
                                    }
                                    clientVersion2 = this;
                                    clientVersion3 = this;
                                    clientVersion4 = this;
                                    temp_UNRESOLVED = (clientVersion8 = (clientVersion9 = ClientVersion.UNRESOLVED));
                                }
                                catch (final RuntimeException ex4) {
                                    throw a(ex4);
                                }
                            }
                            try {
                                if (vulcan_g == null) {
                                    break Label_0099;
                                }
                                if (clientVersion4 != clientVersion8) {
                                    break Label_0088;
                                }
                                return false;
                            }
                            catch (final RuntimeException ex5) {
                                throw a(ex5);
                            }
                        }
                        try {
                            if (clientVersion4 == clientVersion8) {
                                return false;
                            }
                            clientVersion2 = clientVersion;
                            clientVersion3 = clientVersion;
                            clientVersion9 = (temp_UNRESOLVED = ClientVersion.TEMP_UNRESOLVED);
                        }
                        catch (final RuntimeException ex6) {
                            throw a(ex6);
                        }
                    }
                    try {
                        if (vulcan_g == null) {
                            break Label_0125;
                        }
                        if (clientVersion3 != temp_UNRESOLVED) {
                            break Label_0114;
                        }
                        return false;
                    }
                    catch (final RuntimeException ex7) {
                        throw a(ex7);
                    }
                }
                try {
                    if (clientVersion3 == temp_UNRESOLVED) {
                        return false;
                    }
                    clientVersion2 = this;
                    clientVersion9 = ClientVersion.TEMP_UNRESOLVED;
                }
                catch (final RuntimeException ex8) {
                    throw a(ex8);
                }
            }
            try {
                if (clientVersion2 != clientVersion9) {
                    return true;
                }
            }
            catch (final RuntimeException ex9) {
                throw a(ex9);
            }
        }
        return false;
    }
    
    public boolean Vulcan_F(final ClientVersion clientVersion) {
        final long n = ClientVersion.a ^ 0x52EAF0B4D3DFL;
        final String vulcan_g = PlayerUtils.Vulcan_g();
        boolean vulcan_r = false;
        Label_0057: {
            Label_0061: {
                Label_0039: {
                    ClientVersion clientVersion2 = null;
                    ClientVersion clientVersion3 = null;
                    Label_0030: {
                        try {
                            clientVersion2 = this;
                            clientVersion3 = clientVersion;
                            if (vulcan_g == null) {
                                break Label_0039;
                            }
                            if (this != clientVersion) {
                                break Label_0030;
                            }
                            break Label_0057;
                        }
                        catch (final RuntimeException ex) {
                            throw a(ex);
                        }
                        try {
                            if (this == clientVersion) {
                                break Label_0057;
                            }
                            clientVersion2 = this;
                            clientVersion3 = clientVersion;
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    try {
                        vulcan_r = clientVersion2.Vulcan_r(clientVersion3);
                        if (vulcan_g == null) {
                            return vulcan_r;
                        }
                        if (!vulcan_r) {
                            break Label_0061;
                        }
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                }
                break Label_0057;
            }
            return vulcan_r;
        }
        return vulcan_r;
    }
    
    @Deprecated
    public boolean Vulcan_g(final ClientVersion clientVersion) {
        return this.Vulcan_Z(clientVersion);
    }
    
    @Deprecated
    public boolean Vulcan_Q(final ClientVersion clientVersion) {
        return this.Vulcan_d(clientVersion);
    }
    
    @Deprecated
    public boolean Vulcan_q(final ClientVersion clientVersion) {
        return this.Vulcan_r(clientVersion);
    }
    
    @Deprecated
    public boolean Vulcan_B(final ClientVersion clientVersion) {
        return this.Vulcan_F(clientVersion);
    }
    
    public boolean Vulcan_s() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          28889530387948
        //     6: lxor           
        //     7: lstore_1       
        //     8: invokestatic    io/github/repooper/packetevents/utils/player/PlayerUtils.Vulcan_g:()Ljava/lang/String;
        //    11: astore_3       
        //    12: aload_0        
        //    13: getfield        io/github/repooper/packetevents/utils/player/ClientVersion.protocolVersion:I
        //    16: aload_3        
        //    17: ifnull          99
        //    20: getstatic       io/github/repooper/packetevents/utils/player/ClientVersion.LOWEST_SUPPORTED_PROTOCOL_VERSION:I
        //    23: if_icmple       98
        //    26: goto            33
        //    29: invokestatic    io/github/repooper/packetevents/utils/player/ClientVersion.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    32: athrow         
        //    33: aload_0        
        //    34: getfield        io/github/repooper/packetevents/utils/player/ClientVersion.protocolVersion:I
        //    37: aload_3        
        //    38: ifnull          99
        //    41: goto            48
        //    44: invokestatic    io/github/repooper/packetevents/utils/player/ClientVersion.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    47: athrow         
        //    48: getstatic       io/github/repooper/packetevents/utils/player/ClientVersion.HIGHEST_SUPPORTED_PROTOCOL_VERSION:I
        //    51: if_icmpge       98
        //    54: goto            61
        //    57: invokestatic    io/github/repooper/packetevents/utils/player/ClientVersion.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    60: athrow         
        //    61: getstatic       io/github/repooper/packetevents/utils/player/ClientVersion.CLIENT_VERSIONS:[I
        //    64: aload_0        
        //    65: getfield        io/github/repooper/packetevents/utils/player/ClientVersion.protocolVersion:I
        //    68: invokestatic    java/util/Arrays.binarySearch:([II)I
        //    71: aload_3        
        //    72: ifnull          93
        //    75: goto            82
        //    78: invokestatic    io/github/repooper/packetevents/utils/player/ClientVersion.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    81: athrow         
        //    82: ifge            96
        //    85: goto            92
        //    88: invokestatic    io/github/repooper/packetevents/utils/player/ClientVersion.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    91: athrow         
        //    92: iconst_1       
        //    93: goto            97
        //    96: iconst_0       
        //    97: ireturn        
        //    98: iconst_1       
        //    99: ireturn        
        //    StackMapTable: 00 0F FF 00 1D 00 03 07 00 02 04 07 00 68 00 01 07 00 5C 03 4A 07 00 5C 43 01 48 07 00 5C 03 50 07 00 5C 43 01 45 07 00 5C 03 40 01 02 40 01 00 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  12     26     29     33     Ljava/lang/RuntimeException;
        //  20     41     44     48     Ljava/lang/RuntimeException;
        //  33     54     57     61     Ljava/lang/RuntimeException;
        //  48     75     78     82     Ljava/lang/RuntimeException;
        //  61     85     88     92     Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0033:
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
    
    public boolean Vulcan_H() {
        final long n = ClientVersion.a ^ 0x169C28EBF735L;
        final String vulcan_g = PlayerUtils.Vulcan_g();
        Label_0041: {
            ClientVersion clientVersion = null;
            ClientVersion clientVersion3 = null;
            Label_0030: {
                ClientVersion clientVersion2;
                try {
                    clientVersion = this;
                    clientVersion2 = (clientVersion3 = ClientVersion.TEMP_UNRESOLVED);
                    if (vulcan_g == null) {
                        break Label_0041;
                    }
                    if (this != clientVersion2) {
                        break Label_0030;
                    }
                    return false;
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    if (this == clientVersion2) {
                        return false;
                    }
                    clientVersion = this;
                    clientVersion3 = ClientVersion.UNRESOLVED;
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            try {
                if (clientVersion != clientVersion3) {
                    return true;
                }
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
        }
        return false;
    }
    
    static {
        a = Vulcan_a.a(9125955823491192657L, 5768260101049155369L, MethodHandles.lookup().lookupClass()).a(117330144946819L);
        v_1_7_10 = new ClientVersion("v_1_7_10", 0, 5);
        v_1_8 = new ClientVersion("v_1_8", 1, 47);
        v_1_9 = new ClientVersion("v_1_9", 2, 107);
        v_1_9_1 = new ClientVersion("v_1_9_1", 3, 108);
        v_1_9_2 = new ClientVersion("v_1_9_2", 4, 109);
        v_1_9_3 = new ClientVersion("v_1_9_3", 5, 110);
        v_1_10 = new ClientVersion("v_1_10", 6, 210);
        v_1_11 = new ClientVersion("v_1_11", 7, 315);
        v_1_11_1 = new ClientVersion("v_1_11_1", 8, 316);
        v_1_12 = new ClientVersion("v_1_12", 9, 335);
        v_1_12_1 = new ClientVersion("v_1_12_1", 10, 338);
        v_1_12_2 = new ClientVersion("v_1_12_2", 11, 340);
        v_1_13 = new ClientVersion("v_1_13", 12, 393);
        v_1_13_1 = new ClientVersion("v_1_13_1", 13, 401);
        v_1_13_2 = new ClientVersion("v_1_13_2", 14, 404);
        v_1_14 = new ClientVersion("v_1_14", 15, 477);
        v_1_14_1 = new ClientVersion("v_1_14_1", 16, 480);
        v_1_14_2 = new ClientVersion("v_1_14_2", 17, 485);
        v_1_14_3 = new ClientVersion("v_1_14_3", 18, 490);
        v_1_14_4 = new ClientVersion("v_1_14_4", 19, 498);
        v_1_15 = new ClientVersion("v_1_15", 20, 573);
        v_1_15_1 = new ClientVersion("v_1_15_1", 21, 575);
        v_1_15_2 = new ClientVersion("v_1_15_2", 22, 578);
        v_1_16 = new ClientVersion("v_1_16", 23, 735);
        v_1_16_1 = new ClientVersion("v_1_16_1", 24, 736);
        v_1_16_2 = new ClientVersion("v_1_16_2", 25, 751);
        v_1_16_3 = new ClientVersion("v_1_16_3", 26, 753);
        v_1_16_4 = new ClientVersion("v_1_16_4", 27, 754);
        v_1_17 = new ClientVersion("v_1_17", 28, 755);
        v_1_17_1 = new ClientVersion("v_1_17_1", 29, 756);
        v_1_18 = new ClientVersion("v_1_18", 30, 757);
        v_1_18_2 = new ClientVersion("v_1_18_2", 31, 758);
        v_1_19 = new ClientVersion("v_1_19", 32, 759);
        v_1_19_1 = new ClientVersion("v_1_19_1", 33, 760);
        v_1_19_3 = new ClientVersion("v_1_19_3", 34, 761);
        v_1_19_4 = new ClientVersion("v_1_19_4", 35, 762);
        v_1_20 = new ClientVersion("v_1_20", 36, 763);
        v_1_20_2 = new ClientVersion("v_1_20_2", 37, 764);
        v_1_20_3 = new ClientVersion("v_1_20_3", 38, 765);
        v_1_20_5 = new ClientVersion("v_1_20_5", 39, 766);
        v_1_21 = new ClientVersion("v_1_21", 40, 767);
        LOWER_THAN_SUPPORTED_VERSIONS = new ClientVersion("LOWER_THAN_SUPPORTED_VERSIONS", 41, ClientVersion.v_1_7_10.protocolVersion - 1);
        HIGHER_THAN_SUPPORTED_VERSIONS = new ClientVersion("HIGHER_THAN_SUPPORTED_VERSIONS", 42, ClientVersion.v_1_21.protocolVersion + 1);
        ANY_PRE_RELEASE_VERSION = new ClientVersion("ANY_PRE_RELEASE_VERSION", 43, 0);
        TEMP_UNRESOLVED = new ClientVersion("TEMP_UNRESOLVED", 44, -1);
        UNRESOLVED = new ClientVersion("UNRESOLVED", 45, -1);
        UNKNOWN = new ClientVersion("UNKNOWN", 46, -1);
        LOWEST_SUPPORTED_PROTOCOL_VERSION = ClientVersion.LOWER_THAN_SUPPORTED_VERSIONS.protocolVersion + 1;
        HIGHEST_SUPPORTED_PROTOCOL_VERSION = ClientVersion.HIGHER_THAN_SUPPORTED_VERSIONS.protocolVersion - 1;
        CLIENT_VERSION_CACHE = new IdentityHashMap();
        CLIENT_VERSIONS = new int[] { 5, 47, 107, 108, 109, 110, 210, 315, 316, 335, 338, 340, 393, 401, 404, 477, 480, 485, 490, 498, 573, 575, 578, 735, 736, 751, 753, 754, 755, 756, 757, 758, 759, 760, 761, 762, 763, 764, 765, 766, 767 };
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
