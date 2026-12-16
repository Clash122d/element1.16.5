// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.packetwrappers.play.out.playerinfo;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.PacketEvents;
import java.util.List;
import io.github.repooper.packetevents.utils.gameprofile.WrappedGameProfile;
import io.github.repooper.packetevents.utils.player.GameMode;
import io.github.repooper.packetevents.utils.gameprofile.GameProfileUtil;
import io.github.repooper.packetevents.utils.enums.EnumUtil;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import io.github.repooper.packetevents.utils.reflection.SubclassUtil;
import io.github.repooper.packetevents.packettype.PacketTypeClasses$Play$Server;
import io.github.repooper.packetevents.utils.server.ServerVersion;
import io.github.repooper.packetevents.packetwrappers.NMSPacket;
import java.lang.reflect.Constructor;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import io.github.repooper.packetevents.packetwrappers.WrappedPacket;

public class WrappedPacketOutPlayerInfo extends WrappedPacket implements SendableWrapper
{
    private static boolean v_1_7_10;
    private static boolean v_1_17;
    private static Class enumPlayerInfoActionClass;
    private static Constructor packetConstructor;
    private static Constructor playerInfoDataConstructor;
    private static byte constructorMode;
    private WrappedPacketOutPlayerInfo$PlayerInfoAction action;
    private WrappedPacketOutPlayerInfo$PlayerInfo[] playerInfoArray;
    private static final long b;
    
    public WrappedPacketOutPlayerInfo(final NMSPacket nmsPacket) {
        super(nmsPacket);
        this.playerInfoArray = new WrappedPacketOutPlayerInfo$PlayerInfo[0];
    }
    
    public WrappedPacketOutPlayerInfo(final WrappedPacketOutPlayerInfo$PlayerInfoAction action, final WrappedPacketOutPlayerInfo$PlayerInfo[] playerInfoArray) {
        this.playerInfoArray = new WrappedPacketOutPlayerInfo$PlayerInfo[0];
        this.action = action;
        this.playerInfoArray = playerInfoArray;
    }
    
    @Override
    protected void Vulcan_a(final Object[] array) {
        final long longValue;
        final long n = longValue = (long)array[0];
        final long l = longValue ^ 0xD3684CF7602L;
        final long i = longValue ^ 0x99BE6547CF3L;
        final int vulcan_o = WrappedPacketOutPlayerInfo$PlayerInfo.Vulcan_o();
        WrappedPacketOutPlayerInfo.v_1_7_10 = WrappedPacketOutPlayerInfo.version.Vulcan_S(ServerVersion.v_1_8);
        final int n2 = vulcan_o;
        WrappedPacketOutPlayerInfo.v_1_17 = WrappedPacketOutPlayerInfo.version.Vulcan_i(ServerVersion.v_1_17);
        final Class vulcan_e = SubclassUtil.Vulcan_e(new Object[] { l, PacketTypeClasses$Play$Server.PLAYER_INFO, "EnumPlayerInfoAction" });
        while (true) {
            if (n2 != 0) {
                WrappedPacketOutPlayerInfo.enumPlayerInfoActionClass = vulcan_e;
                try {
                    int v_1_17;
                    final boolean b = (v_1_17 = (WrappedPacketOutPlayerInfo.v_1_17 ? 1 : 0)) != 0;
                    Label_0160: {
                        Label_0137: {
                            if (n < 0L) {
                                break Label_0137;
                            }
                            Label_0140: {
                                if (!b) {
                                    break Label_0140;
                                }
                                try {
                                    final Class player_INFO = PacketTypeClasses$Play$Server.PLAYER_INFO;
                                    if (n >= 0L) {
                                        WrappedPacketOutPlayerInfo.packetConstructor = player_INFO.getConstructor(NMSUtils.packetDataSerializerClass);
                                        v_1_17 = n2;
                                        if (v_1_17 != 0) {
                                            break Label_0160;
                                        }
                                        final Class player_INFO2 = PacketTypeClasses$Play$Server.PLAYER_INFO;
                                    }
                                }
                                catch (final NoSuchMethodException ex) {
                                    throw a(ex);
                                }
                            }
                        }
                        WrappedPacketOutPlayerInfo.packetConstructor = vulcan_e.getConstructor((Class[])new Class[0]);
                    }
                }
                catch (final NoSuchMethodException ex2) {
                    ex2.printStackTrace();
                }
                final Class vulcan_J = SubclassUtil.Vulcan_J(new Object[] { i, PacketTypeClasses$Play$Server.PLAYER_INFO, "PlayerInfoData" });
                Class clazz;
                int n3;
                try {
                    clazz = vulcan_J;
                    n3 = n2;
                    if (n > 0L) {
                        if (n3 != 0) {
                            if (clazz == null) {
                                return;
                            }
                        }
                    }
                }
                catch (final NoSuchMethodException ex3) {
                    throw a(ex3);
                }
                try {
                    final Class[] parameterTypes = new Class[n3];
                    parameterTypes[0] = NMSUtils.gameProfileClass;
                    parameterTypes[1] = Integer.TYPE;
                    parameterTypes[2] = NMSUtils.enumGameModeClass;
                    parameterTypes[3] = NMSUtils.iChatBaseComponentClass;
                    WrappedPacketOutPlayerInfo.playerInfoDataConstructor = clazz.getConstructor((Class[])parameterTypes);
                }
                catch (final NoSuchMethodException ex4) {
                    try {
                        WrappedPacketOutPlayerInfo.playerInfoDataConstructor = vulcan_J.getConstructor(PacketTypeClasses$Play$Server.PLAYER_INFO, NMSUtils.gameProfileClass, Integer.TYPE, NMSUtils.enumGameModeClass, NMSUtils.iChatBaseComponentClass);
                        WrappedPacketOutPlayerInfo.constructorMode = 1;
                    }
                    catch (final NoSuchMethodException ex5) {
                        ex4.printStackTrace();
                        ex5.printStackTrace();
                    }
                }
                return;
            }
            continue;
        }
    }
    
    public WrappedPacketOutPlayerInfo$PlayerInfoAction Vulcan_A(final Object[] p0) {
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
        //    12: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.b:J
        //    15: lload_2        
        //    16: lxor           
        //    17: lstore_2       
        //    18: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo$PlayerInfo.Vulcan_v:()I
        //    21: istore          4
        //    23: aload_0        
        //    24: iload           4
        //    26: ifne            111
        //    29: getfield        io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //    32: ifnull          110
        //    35: goto            42
        //    38: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    41: athrow         
        //    42: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.v_1_7_10:Z
        //    45: iload           4
        //    47: ifne            79
        //    50: goto            57
        //    53: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    56: athrow         
        //    57: ifeq            86
        //    60: goto            67
        //    63: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    66: athrow         
        //    67: aload_0        
        //    68: iconst_0       
        //    69: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.readInt:(I)I
        //    72: goto            79
        //    75: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    78: athrow         
        //    79: istore          5
        //    81: iload           4
        //    83: ifeq            103
        //    86: aload_0        
        //    87: iconst_0       
        //    88: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.enumPlayerInfoActionClass:Ljava/lang/Class;
        //    91: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.readEnumConstant:(ILjava/lang/Class;)Ljava/lang/Enum;
        //    94: astore          6
        //    96: aload           6
        //    98: invokevirtual   java/lang/Enum.ordinal:()I
        //   101: istore          5
        //   103: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo$PlayerInfoAction.values:()[Lio/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo$PlayerInfoAction;
        //   106: iload           5
        //   108: aaload         
        //   109: areturn        
        //   110: aload_0        
        //   111: getfield        io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.action:Lio/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo$PlayerInfoAction;
        //   114: areturn        
        //    StackMapTable: 00 0C FF 00 26 00 04 07 00 02 07 00 71 04 01 00 01 07 00 93 03 4A 07 00 93 43 01 45 07 00 93 03 47 07 00 93 43 01 06 FC 00 10 01 FA 00 06 40 07 00 02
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
    
    public void Vulcan_r(final Object[] array) {
        final WrappedPacketOutPlayerInfo$PlayerInfoAction action = (WrappedPacketOutPlayerInfo$PlayerInfoAction)array[0];
        final long n = WrappedPacketOutPlayerInfo.b ^ (long)array[1];
        final int vulcan_o = WrappedPacketOutPlayerInfo$PlayerInfo.Vulcan_o();
        WrappedPacketOutPlayerInfo wrappedPacketOutPlayerInfo = null;
        Label_0145: {
            try {
                wrappedPacketOutPlayerInfo = this;
                if (vulcan_o == 0) {
                    break Label_0145;
                }
                if (this.packet == null) {
                    break Label_0145;
                }
            }
            catch (final UnsupportedOperationException ex) {
                throw a(ex);
            }
            final int ordinal = action.ordinal();
            Label_0140: {
                Label_0104: {
                    int n2 = 0;
                    Label_0095: {
                        Label_0079: {
                            try {
                                final int n3;
                                n2 = (n3 = vulcan_o);
                                if (n <= 0L) {
                                    break Label_0095;
                                }
                                if (n2 == 0) {
                                    break Label_0079;
                                }
                                final boolean b = WrappedPacketOutPlayerInfo.v_1_7_10;
                                if (b) {
                                    break Label_0079;
                                }
                                break Label_0104;
                            }
                            catch (final UnsupportedOperationException ex2) {
                                throw a(ex2);
                            }
                            try {
                                final boolean b = WrappedPacketOutPlayerInfo.v_1_7_10;
                                if (!b) {
                                    break Label_0104;
                                }
                                this.writeInt(0, ordinal);
                            }
                            catch (final UnsupportedOperationException ex3) {
                                throw a(ex3);
                            }
                        }
                        final int n4;
                        int n3 = n4 = vulcan_o;
                    }
                    if (n < 0L) {
                        break Label_0140;
                    }
                    if (n2 != 0) {
                        break Label_0140;
                    }
                }
                this.writeEnumConstant(0, EnumUtil.Vulcan_d(new Object[] { WrappedPacketOutPlayerInfo.enumPlayerInfoActionClass, action.ordinal() }));
                try {
                    final int n3 = vulcan_o;
                    if (n3 != 0) {
                        return;
                    }
                    wrappedPacketOutPlayerInfo = this;
                }
                catch (final UnsupportedOperationException ex4) {
                    throw a(ex4);
                }
            }
        }
        wrappedPacketOutPlayerInfo.action = action;
    }
    
    public WrappedPacketOutPlayerInfo$PlayerInfo[] Vulcan_K(final Object[] array) {
        final long n2;
        final long n = n2 = (WrappedPacketOutPlayerInfo.b ^ (long)array[0]);
        final long n3 = n2 ^ 0x5FF55B5994B0L;
        final long l = n2 ^ 0x7B608AC8A238L;
        final long i = n2 ^ 0x376AC25824B6L;
        final long j = n2 ^ 0x4E188C877229L;
        final int vulcan_v = WrappedPacketOutPlayerInfo$PlayerInfo.Vulcan_v();
        Label_0425: {
            try {
                final WrappedPacketOutPlayerInfo wrappedPacketOutPlayerInfo = this;
                if (vulcan_v != 0) {
                    return wrappedPacketOutPlayerInfo.playerInfoArray;
                }
                if (this.packet == null) {
                    break Label_0425;
                }
            }
            catch (final UnsupportedOperationException ex) {
                throw a(ex);
            }
            WrappedPacketOutPlayerInfo$PlayerInfo[] array2 = { null };
            WrappedPacketOutPlayerInfo$PlayerInfo[] array3 = null;
            Label_0422: {
                WrappedPacketOutPlayerInfo wrappedPacketOutPlayerInfo2 = null;
                int k = 0;
                Label_0178: {
                    if (WrappedPacketOutPlayerInfo.v_1_7_10) {
                        final String string = this.readString(0);
                        final WrappedGameProfile vulcan_I = GameProfileUtil.Vulcan_I(new Object[] { n3, this.readObject(0, NMSUtils.gameProfileClass) });
                        final GameMode gameMode = GameMode.values()[this.readInt(1)];
                        wrappedPacketOutPlayerInfo2 = this;
                        k = 2;
                        if (n <= 0L) {
                            break Label_0178;
                        }
                        array2[0] = new WrappedPacketOutPlayerInfo$PlayerInfo(string, vulcan_I, gameMode, this.readInt(k));
                        if (vulcan_v == 0) {
                            break Label_0422;
                        }
                    }
                    wrappedPacketOutPlayerInfo2 = this;
                }
                final List vulcan_P = wrappedPacketOutPlayerInfo2.Vulcan_P(new Object[] { k, l });
                array2 = new WrappedPacketOutPlayerInfo$PlayerInfo[vulcan_P.size()];
                int n4 = 0;
            Label_0221:
                while (n4 < vulcan_P.size()) {
                    final WrappedPacket wrappedPacket = new WrappedPacket(new NMSPacket(vulcan_P.get(n4)));
                    final String vulcan_n = wrappedPacket.Vulcan_n(new Object[] { j, 0 });
                    final WrappedGameProfile vulcan_I2 = GameProfileUtil.Vulcan_I(new Object[] { n3, wrappedPacket.readObject(0, NMSUtils.gameProfileClass) });
                    final GameMode vulcan_S = wrappedPacket.Vulcan_S(new Object[] { i, 0 });
                    final int int1 = wrappedPacket.readInt(0);
                    try {
                        do {
                            array3 = array2;
                            final int n5 = vulcan_v;
                            if (n >= 0L && n5 != 0) {
                                return array3;
                            }
                            array3[n5] = new WrappedPacketOutPlayerInfo$PlayerInfo(vulcan_n, vulcan_I2, vulcan_S, int1);
                            ++n4;
                            if (vulcan_v != 0) {
                                continue;
                            }
                            continue Label_0221;
                        } while (n <= 0L);
                    }
                    catch (final UnsupportedOperationException ex2) {
                        throw a(ex2);
                    }
                    break;
                }
            }
            return array3;
        }
        final WrappedPacketOutPlayerInfo wrappedPacketOutPlayerInfo = this;
        return wrappedPacketOutPlayerInfo.playerInfoArray;
    }
    
    public void Vulcan_H(final Object[] p0) {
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
        //    14: checkcast       [Lio/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo$PlayerInfo;
        //    17: astore          4
        //    19: pop            
        //    20: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.b:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: lload_2        
        //    27: dup2           
        //    28: ldc2_w          19626484128159
        //    31: lxor           
        //    32: lstore          5
        //    34: dup2           
        //    35: ldc2_w          59955930204351
        //    38: lxor           
        //    39: lstore          7
        //    41: dup2           
        //    42: ldc2_w          116061644171330
        //    45: lxor           
        //    46: lstore          9
        //    48: dup2           
        //    49: ldc2_w          131680441419703
        //    52: lxor           
        //    53: lstore          11
        //    55: pop2           
        //    56: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo$PlayerInfo.Vulcan_v:()I
        //    59: istore          13
        //    61: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.v_1_7_10:Z
        //    64: iload           13
        //    66: ifne            89
        //    69: ifeq            108
        //    72: goto            79
        //    75: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    78: athrow         
        //    79: aload           4
        //    81: arraylength    
        //    82: goto            89
        //    85: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    88: athrow         
        //    89: iconst_1       
        //    90: if_icmple       108
        //    93: new             Ljava/lang/UnsupportedOperationException;
        //    96: dup            
        //    97: ldc_w           "The player info list size cannot be greater than 1 on 1.7.10 servers!"
        //   100: invokespecial   java/lang/UnsupportedOperationException.<init>:(Ljava/lang/String;)V
        //   103: athrow         
        //   104: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   107: athrow         
        //   108: aload_0        
        //   109: iload           13
        //   111: ifne            778
        //   114: getfield        io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.packet:Lio/github/repooper/packetevents/packetwrappers/NMSPacket;
        //   117: ifnull          770
        //   120: goto            127
        //   123: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   126: athrow         
        //   127: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.v_1_7_10:Z
        //   130: ifeq            292
        //   133: goto            140
        //   136: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   139: athrow         
        //   140: aload           4
        //   142: iconst_0       
        //   143: aaload         
        //   144: astore          14
        //   146: aload_0        
        //   147: iconst_0       
        //   148: aload           14
        //   150: iconst_1       
        //   151: anewarray       Ljava/lang/Object;
        //   154: dup_x1         
        //   155: swap           
        //   156: iconst_0       
        //   157: swap           
        //   158: aastore        
        //   159: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo$PlayerInfo.Vulcan_T:([Ljava/lang/Object;)Ljava/lang/String;
        //   162: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.writeString:(ILjava/lang/String;)V
        //   165: aload           14
        //   167: iconst_1       
        //   168: anewarray       Ljava/lang/Object;
        //   171: dup_x1         
        //   172: swap           
        //   173: iconst_0       
        //   174: swap           
        //   175: aastore        
        //   176: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo$PlayerInfo.Vulcan_C:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/gameprofile/WrappedGameProfile;
        //   179: iconst_0       
        //   180: anewarray       Ljava/lang/Object;
        //   183: invokevirtual   io/github/repooper/packetevents/utils/gameprofile/WrappedGameProfile.Vulcan_b:([Ljava/lang/Object;)Ljava/util/UUID;
        //   186: lload           7
        //   188: dup2_x1        
        //   189: pop2           
        //   190: aload           14
        //   192: iconst_1       
        //   193: anewarray       Ljava/lang/Object;
        //   196: dup_x1         
        //   197: swap           
        //   198: iconst_0       
        //   199: swap           
        //   200: aastore        
        //   201: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo$PlayerInfo.Vulcan_C:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/gameprofile/WrappedGameProfile;
        //   204: iconst_0       
        //   205: anewarray       Ljava/lang/Object;
        //   208: invokevirtual   io/github/repooper/packetevents/utils/gameprofile/WrappedGameProfile.Vulcan_s:([Ljava/lang/Object;)Ljava/lang/String;
        //   211: iconst_3       
        //   212: anewarray       Ljava/lang/Object;
        //   215: dup_x1         
        //   216: swap           
        //   217: iconst_2       
        //   218: swap           
        //   219: aastore        
        //   220: dup_x1         
        //   221: swap           
        //   222: iconst_1       
        //   223: swap           
        //   224: aastore        
        //   225: dup_x2         
        //   226: dup_x2         
        //   227: pop            
        //   228: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   231: iconst_0       
        //   232: swap           
        //   233: aastore        
        //   234: invokestatic    io/github/repooper/packetevents/utils/gameprofile/GameProfileUtil.Vulcan_U:([Ljava/lang/Object;)Ljava/lang/Object;
        //   237: astore          15
        //   239: aload_0        
        //   240: iconst_0       
        //   241: aload           15
        //   243: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.writeObject:(ILjava/lang/Object;)V
        //   246: aload_0        
        //   247: iconst_1       
        //   248: aload           14
        //   250: iconst_1       
        //   251: anewarray       Ljava/lang/Object;
        //   254: dup_x1         
        //   255: swap           
        //   256: iconst_0       
        //   257: swap           
        //   258: aastore        
        //   259: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo$PlayerInfo.Vulcan_w:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/player/GameMode;
        //   262: invokevirtual   io/github/repooper/packetevents/utils/player/GameMode.ordinal:()I
        //   265: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.writeInt:(II)V
        //   268: aload_0        
        //   269: iconst_2       
        //   270: aload           14
        //   272: iconst_1       
        //   273: anewarray       Ljava/lang/Object;
        //   276: dup_x1         
        //   277: swap           
        //   278: iconst_0       
        //   279: swap           
        //   280: aastore        
        //   281: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo$PlayerInfo.Vulcan_c:([Ljava/lang/Object;)I
        //   284: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.writeInt:(II)V
        //   287: iload           13
        //   289: ifeq            783
        //   292: new             Ljava/util/ArrayList;
        //   295: dup            
        //   296: invokespecial   java/util/ArrayList.<init>:()V
        //   299: astore          14
        //   301: aload           4
        //   303: astore          15
        //   305: aload           15
        //   307: arraylength    
        //   308: istore          16
        //   310: iconst_0       
        //   311: istore          17
        //   313: iload           17
        //   315: iload           16
        //   317: if_icmpge       724
        //   320: aload           15
        //   322: iload           17
        //   324: aaload         
        //   325: astore          18
        //   327: aload           18
        //   329: iconst_1       
        //   330: anewarray       Ljava/lang/Object;
        //   333: dup_x1         
        //   334: swap           
        //   335: iconst_0       
        //   336: swap           
        //   337: aastore        
        //   338: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo$PlayerInfo.Vulcan_T:([Ljava/lang/Object;)Ljava/lang/String;
        //   341: lload           5
        //   343: iconst_2       
        //   344: anewarray       Ljava/lang/Object;
        //   347: dup_x2         
        //   348: dup_x2         
        //   349: pop            
        //   350: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   353: iconst_1       
        //   354: swap           
        //   355: aastore        
        //   356: dup_x1         
        //   357: swap           
        //   358: iconst_0       
        //   359: swap           
        //   360: aastore        
        //   361: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_Q:([Ljava/lang/Object;)Ljava/lang/String;
        //   364: lload           11
        //   366: iconst_2       
        //   367: anewarray       Ljava/lang/Object;
        //   370: dup_x2         
        //   371: dup_x2         
        //   372: pop            
        //   373: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   376: iconst_1       
        //   377: swap           
        //   378: aastore        
        //   379: dup_x1         
        //   380: swap           
        //   381: iconst_0       
        //   382: swap           
        //   383: aastore        
        //   384: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_W:([Ljava/lang/Object;)Ljava/lang/Object;
        //   387: astore          19
        //   389: aload           18
        //   391: iconst_1       
        //   392: anewarray       Ljava/lang/Object;
        //   395: dup_x1         
        //   396: swap           
        //   397: iconst_0       
        //   398: swap           
        //   399: aastore        
        //   400: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo$PlayerInfo.Vulcan_C:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/gameprofile/WrappedGameProfile;
        //   403: iconst_0       
        //   404: anewarray       Ljava/lang/Object;
        //   407: invokevirtual   io/github/repooper/packetevents/utils/gameprofile/WrappedGameProfile.Vulcan_b:([Ljava/lang/Object;)Ljava/util/UUID;
        //   410: lload           7
        //   412: dup2_x1        
        //   413: pop2           
        //   414: aload           18
        //   416: iconst_1       
        //   417: anewarray       Ljava/lang/Object;
        //   420: dup_x1         
        //   421: swap           
        //   422: iconst_0       
        //   423: swap           
        //   424: aastore        
        //   425: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo$PlayerInfo.Vulcan_C:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/gameprofile/WrappedGameProfile;
        //   428: iconst_0       
        //   429: anewarray       Ljava/lang/Object;
        //   432: invokevirtual   io/github/repooper/packetevents/utils/gameprofile/WrappedGameProfile.Vulcan_s:([Ljava/lang/Object;)Ljava/lang/String;
        //   435: iconst_3       
        //   436: anewarray       Ljava/lang/Object;
        //   439: dup_x1         
        //   440: swap           
        //   441: iconst_2       
        //   442: swap           
        //   443: aastore        
        //   444: dup_x1         
        //   445: swap           
        //   446: iconst_1       
        //   447: swap           
        //   448: aastore        
        //   449: dup_x2         
        //   450: dup_x2         
        //   451: pop            
        //   452: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   455: iconst_0       
        //   456: swap           
        //   457: aastore        
        //   458: invokestatic    io/github/repooper/packetevents/utils/gameprofile/GameProfileUtil.Vulcan_U:([Ljava/lang/Object;)Ljava/lang/Object;
        //   461: astore          20
        //   463: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.enumGameModeClass:Ljava/lang/Class;
        //   466: aload           18
        //   468: iconst_1       
        //   469: anewarray       Ljava/lang/Object;
        //   472: dup_x1         
        //   473: swap           
        //   474: iconst_0       
        //   475: swap           
        //   476: aastore        
        //   477: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo$PlayerInfo.Vulcan_w:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/player/GameMode;
        //   480: invokevirtual   io/github/repooper/packetevents/utils/player/GameMode.ordinal:()I
        //   483: iconst_2       
        //   484: anewarray       Ljava/lang/Object;
        //   487: dup_x1         
        //   488: swap           
        //   489: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   492: iconst_1       
        //   493: swap           
        //   494: aastore        
        //   495: dup_x1         
        //   496: swap           
        //   497: iconst_0       
        //   498: swap           
        //   499: aastore        
        //   500: invokestatic    io/github/repooper/packetevents/utils/enums/EnumUtil.Vulcan_d:([Ljava/lang/Object;)Ljava/lang/Enum;
        //   503: astore          21
        //   505: aload           18
        //   507: iconst_1       
        //   508: anewarray       Ljava/lang/Object;
        //   511: dup_x1         
        //   512: swap           
        //   513: iconst_0       
        //   514: swap           
        //   515: aastore        
        //   516: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo$PlayerInfo.Vulcan_c:([Ljava/lang/Object;)I
        //   519: istore          22
        //   521: iload           13
        //   523: lload_2        
        //   524: lconst_0       
        //   525: lcmp           
        //   526: ifle            767
        //   529: ifne            765
        //   532: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.constructorMode:B
        //   535: iload           13
        //   537: lload_2        
        //   538: lconst_0       
        //   539: lcmp           
        //   540: ifle            634
        //   543: ifne            632
        //   546: goto            553
        //   549: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   552: athrow         
        //   553: lload_2        
        //   554: lconst_0       
        //   555: lcmp           
        //   556: ifle            625
        //   559: ifne            622
        //   562: goto            569
        //   565: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   568: athrow         
        //   569: aload           14
        //   571: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.playerInfoDataConstructor:Ljava/lang/reflect/Constructor;
        //   574: iconst_4       
        //   575: anewarray       Ljava/lang/Object;
        //   578: dup            
        //   579: iconst_0       
        //   580: aload           20
        //   582: aastore        
        //   583: dup            
        //   584: iconst_1       
        //   585: iload           22
        //   587: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   590: aastore        
        //   591: dup            
        //   592: iconst_2       
        //   593: aload           21
        //   595: aastore        
        //   596: dup            
        //   597: iconst_3       
        //   598: aload           19
        //   600: aastore        
        //   601: invokevirtual   java/lang/reflect/Constructor.newInstance:([Ljava/lang/Object;)Ljava/lang/Object;
        //   604: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   609: pop            
        //   610: iload           13
        //   612: ifeq            706
        //   615: goto            622
        //   618: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   621: athrow         
        //   622: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.constructorMode:B
        //   625: goto            632
        //   628: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   631: athrow         
        //   632: iload           13
        //   634: lload_2        
        //   635: lconst_0       
        //   636: lcmp           
        //   637: iflt            644
        //   640: ifne            705
        //   643: iconst_1       
        //   644: if_icmpne       706
        //   647: goto            654
        //   650: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   653: athrow         
        //   654: aload           14
        //   656: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.playerInfoDataConstructor:Ljava/lang/reflect/Constructor;
        //   659: iconst_5       
        //   660: anewarray       Ljava/lang/Object;
        //   663: dup            
        //   664: iconst_0       
        //   665: aconst_null    
        //   666: aastore        
        //   667: dup            
        //   668: iconst_1       
        //   669: aload           20
        //   671: aastore        
        //   672: dup            
        //   673: iconst_2       
        //   674: iload           22
        //   676: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   679: aastore        
        //   680: dup            
        //   681: iconst_3       
        //   682: aload           21
        //   684: aastore        
        //   685: dup            
        //   686: iconst_4       
        //   687: aload           19
        //   689: aastore        
        //   690: invokevirtual   java/lang/reflect/Constructor.newInstance:([Ljava/lang/Object;)Ljava/lang/Object;
        //   693: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   698: goto            705
        //   701: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   704: athrow         
        //   705: pop            
        //   706: goto            716
        //   709: astore          23
        //   711: aload           23
        //   713: invokevirtual   java/lang/ReflectiveOperationException.printStackTrace:()V
        //   716: iinc            17, 1
        //   719: iload           13
        //   721: ifeq            313
        //   724: aload_0        
        //   725: iconst_0       
        //   726: aload           14
        //   728: lload           9
        //   730: iconst_3       
        //   731: anewarray       Ljava/lang/Object;
        //   734: dup_x2         
        //   735: dup_x2         
        //   736: pop            
        //   737: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   740: iconst_2       
        //   741: swap           
        //   742: aastore        
        //   743: dup_x1         
        //   744: swap           
        //   745: iconst_1       
        //   746: swap           
        //   747: aastore        
        //   748: dup_x1         
        //   749: swap           
        //   750: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   753: iconst_0       
        //   754: swap           
        //   755: aastore        
        //   756: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.Vulcan_J:([Ljava/lang/Object;)V
        //   759: lload_2        
        //   760: lconst_0       
        //   761: lcmp           
        //   762: iflt            765
        //   765: iload           13
        //   767: ifeq            783
        //   770: aload_0        
        //   771: goto            778
        //   774: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   777: athrow         
        //   778: aload           4
        //   780: putfield        io/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo.playerInfoArray:[Lio/github/repooper/packetevents/packetwrappers/play/out/playerinfo/WrappedPacketOutPlayerInfo$PlayerInfo;
        //   783: return         
        //    StackMapTable: 00 25 FF 00 4B 00 09 07 00 02 07 00 71 04 07 00 E3 04 04 04 04 01 00 01 07 01 05 03 45 07 01 05 43 01 4E 07 01 05 03 4E 07 01 05 03 48 07 01 05 03 FB 00 97 FF 00 14 00 0D 07 00 02 07 00 71 04 07 00 E3 04 04 04 04 01 07 01 39 07 00 E3 01 01 00 00 FF 00 EB 00 12 07 00 02 07 00 71 04 07 00 E3 04 04 04 04 01 07 01 39 07 00 E3 01 01 07 00 1D 07 00 56 07 00 56 07 00 A6 01 00 01 07 01 05 43 01 4B 07 01 05 03 70 07 01 05 03 42 01 42 07 01 05 43 01 FF 00 01 00 12 07 00 02 07 00 71 04 07 00 E3 04 04 04 04 01 07 01 39 07 00 E3 01 01 07 00 1D 07 00 56 07 00 56 07 00 A6 01 00 02 01 01 FF 00 09 00 12 07 00 02 07 00 71 04 07 00 E3 04 04 04 04 01 07 01 39 07 00 E3 01 01 07 00 1D 07 00 56 07 00 56 07 00 A6 01 00 02 01 01 45 07 01 05 03 6E 07 01 05 43 01 00 42 07 01 4B 06 FF 00 07 00 0D 07 00 02 07 00 71 04 07 00 E3 04 04 04 04 01 07 01 39 07 00 E3 01 01 00 00 28 41 01 FF 00 02 00 09 07 00 02 07 00 71 04 07 00 E3 04 04 04 04 01 00 00 43 07 01 05 43 07 00 02 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                         
        //  -----  -----  -----  -----  ---------------------------------------------
        //  643    698    701    705    Ljava/lang/InstantiationException;
        //  632    647    650    654    Ljava/lang/InstantiationException;
        //  569    625    628    632    Ljava/lang/InstantiationException;
        //  553    615    618    622    Ljava/lang/InstantiationException;
        //  532    562    565    569    Ljava/lang/InstantiationException;
        //  521    546    549    553    Ljava/lang/InstantiationException;
        //  114    133    136    140    Ljava/lang/InstantiationException;
        //  108    120    123    127    Ljava/lang/InstantiationException;
        //  89     104    104    108    Ljava/lang/InstantiationException;
        //  69     82     85     89     Ljava/lang/InstantiationException;
        //  61     72     75     79     Ljava/lang/InstantiationException;
        //  521    706    709    716    Ljava/lang/InstantiationException;
        //  521    706    709    716    Ljava/lang/IllegalAccessException;
        //  521    706    709    716    Ljava/lang/reflect/InvocationTargetException;
        //  765    771    774    778    Ljava/lang/InstantiationException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0553:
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
        final long n = WrappedPacketOutPlayerInfo.b ^ 0x3CA53EA1EE0AL;
        final long l = n ^ 0x16B31DAA8AFAL;
        final long i = n ^ 0x5005E8B6CE46L;
        final long j = n ^ 0x4E6CD33A05CBL;
        final long k = n ^ 0x1D27C1E094EDL;
        final int vulcan_v = WrappedPacketOutPlayerInfo$PlayerInfo.Vulcan_v();
        Object o = null;
        Label_0171: {
            if (WrappedPacketOutPlayerInfo.v_1_17) {
                o = WrappedPacketOutPlayerInfo.packetConstructor.newInstance(NMSUtils.Vulcan_z(new Object[] { PacketEvents.Vulcan_g().Vulcan_v().Vulcan_g(new Object[] { { 0, 0, 0, 0, 0, 0, 0, 0 } }) }));
                if (vulcan_v == 0) {
                    break Label_0171;
                }
                int vulcan_K = AbstractCheck.Vulcan_K();
                AbstractCheck.Vulcan_y(++vulcan_K);
            }
            o = WrappedPacketOutPlayerInfo.packetConstructor.newInstance(new Object[0]);
        }
        final WrappedPacketOutPlayerInfo wrappedPacketOutPlayerInfo = new WrappedPacketOutPlayerInfo(new NMSPacket(o));
        final WrappedPacketOutPlayerInfo$PlayerInfo[] vulcan_K2 = this.Vulcan_K(new Object[] { l });
        Label_0227: {
            WrappedPacketOutPlayerInfo$PlayerInfo[] array;
            try {
                final Object o2;
                array = (WrappedPacketOutPlayerInfo$PlayerInfo[])(o2 = vulcan_K2);
                if (vulcan_v != 0) {
                    return o2;
                }
                final int n2 = array.length;
                if (n2 != 0) {
                    break Label_0227;
                }
                break Label_0227;
            }
            catch (final Exception ex) {
                throw a(ex);
            }
            try {
                final int n2 = array.length;
                if (n2 != 0) {
                    wrappedPacketOutPlayerInfo.Vulcan_H(new Object[] { i, vulcan_K2 });
                }
            }
            catch (final Exception ex2) {
                throw a(ex2);
            }
        }
        wrappedPacketOutPlayerInfo.Vulcan_r(new Object[] { this.Vulcan_A(new Object[] { k }), j });
        return o;
    }
    
    @Override
    public boolean Vulcan_n(final Object[] array) {
        ((Long)array[0]).longValue();
        return WrappedPacketOutPlayerInfo.version.Vulcan_D(ServerVersion.v_1_19_2);
    }
    
    static {
        b = Vulcan_a.a(6497442495410962598L, -7779367103270697794L, MethodHandles.lookup().lookupClass()).a(243283663791054L);
        WrappedPacketOutPlayerInfo.constructorMode = 0;
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
