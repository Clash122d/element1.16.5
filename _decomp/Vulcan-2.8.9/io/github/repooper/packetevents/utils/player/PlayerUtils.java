// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.player;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import ac.vulcan.anticheat.Vulcan_Qh;
import io.github.repooper.packetevents.utils.geyser.GeyserUtils;
import io.github.repooper.packetevents.utils.gameprofile.GameProfileUtil;
import io.github.repooper.packetevents.utils.gameprofile.WrappedGameProfile;
import io.github.repooper.packetevents.PacketEvents;
import io.github.repooper.packetevents.packetwrappers.api.SendableWrapper;
import ac.vulcan.anticheat.Vulcan_sl;
import java.util.UUID;
import org.bukkit.entity.Player;
import io.github.repooper.packetevents.utils.nms.NMSUtils;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public final class PlayerUtils
{
    public final Map loginTime;
    public final Map playerPingMap;
    public final Map playerSmoothedPingMap;
    public final Map clientVersionsMap;
    public final Map keepAliveMap;
    public final Map channels;
    public final Map tempClientVersionMap;
    private static String Vulcan_j;
    private static final long a;
    
    public PlayerUtils() {
        final long n = PlayerUtils.a ^ 0x1A13947C9675L;
        this.loginTime = new ConcurrentHashMap();
        this.playerPingMap = new ConcurrentHashMap();
        final String vulcan_g = Vulcan_g();
        this.playerSmoothedPingMap = new ConcurrentHashMap();
        this.clientVersionsMap = new ConcurrentHashMap();
        final String s = vulcan_g;
        this.keepAliveMap = new ConcurrentHashMap();
        this.channels = new ConcurrentHashMap();
        this.tempClientVersionMap = new ConcurrentHashMap();
        if (s == null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
    }
    
    @Deprecated
    public int Vulcan_D(final Object[] array) {
        return NMSUtils.Vulcan_J(new Object[] { array[1], PlayerUtils.a ^ (long)array[0] ^ 0xE8AFEABD99CL });
    }
    
    public int Vulcan_s(final Object[] array) {
        return this.Vulcan_r(new Object[] { PlayerUtils.a ^ (long)array[0] ^ 0x3F2E9C9E8F90L, ((Player)array[1]).getUniqueId() });
    }
    
    @Deprecated
    public int Vulcan_o(final Object[] array) {
        return this.Vulcan_k(new Object[] { PlayerUtils.a ^ (long)array[1] ^ 0x1353CFBFC1D6L, ((Player)array[0]).getUniqueId() });
    }
    
    @Deprecated
    public int Vulcan_r(final Object[] array) {
        final long longValue = (long)array[0];
        final UUID uuid = (UUID)array[1];
        final long n = PlayerUtils.a ^ longValue;
        final String vulcan_g = Vulcan_g();
        final Integer n2 = this.playerPingMap.get(uuid);
        final String s = vulcan_g;
        Integer n3 = null;
        Label_0099: {
            try {
                n3 = n2;
                if (s == null) {
                    return n3;
                }
                if (n3 != null) {
                    break Label_0099;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            final Long n4 = this.loginTime.get(uuid);
            try {
                if (n4 == null) {
                    return 0;
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
            return (int)(System.currentTimeMillis() - n4);
        }
        return n3;
    }
    
    @Deprecated
    public int Vulcan_k(final Object[] array) {
        final long longValue = (long)array[0];
        final UUID uuid = (UUID)array[1];
        final long n = PlayerUtils.a ^ longValue;
        final String vulcan_g = Vulcan_g();
        final Integer n2 = this.playerSmoothedPingMap.get(uuid);
        final String s = vulcan_g;
        Integer n3 = null;
        Label_0102: {
            try {
                n3 = n2;
                if (s == null) {
                    return n3;
                }
                if (n3 != null) {
                    break Label_0102;
                }
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            final Long n4 = this.loginTime.get(uuid);
            try {
                if (n4 == null) {
                    return 0;
                }
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
            return (int)(System.currentTimeMillis() - n4);
        }
        return n3;
    }
    
    @Vulcan_sl
    public ClientVersion Vulcan_w(@Vulcan_sl final Player p0, final long p1) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: lload_2        
        //     4: lxor           
        //     5: lstore_2       
        //     6: lload_2        
        //     7: dup2           
        //     8: ldc2_w          31212622170372
        //    11: lxor           
        //    12: lstore          4
        //    14: dup2           
        //    15: ldc2_w          140678406207795
        //    18: lxor           
        //    19: lstore          6
        //    21: dup2           
        //    22: ldc2_w          115446245996550
        //    25: lxor           
        //    26: lstore          8
        //    28: pop2           
        //    29: invokestatic    io/github/repooper/packetevents/utils/player/PlayerUtils.Vulcan_g:()Ljava/lang/String;
        //    32: astore          10
        //    34: aload_1        
        //    35: invokeinterface org/bukkit/entity/Player.getAddress:()Ljava/net/InetSocketAddress;
        //    40: aload           10
        //    42: ifnull          78
        //    45: ifnonnull       63
        //    48: goto            55
        //    51: invokestatic    io/github/repooper/packetevents/utils/player/PlayerUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    54: athrow         
        //    55: getstatic       io/github/repooper/packetevents/utils/player/ClientVersion.UNKNOWN:Lio/github/repooper/packetevents/utils/player/ClientVersion;
        //    58: areturn        
        //    59: invokestatic    io/github/repooper/packetevents/utils/player/PlayerUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    62: athrow         
        //    63: aload_0        
        //    64: getfield        io/github/repooper/packetevents/utils/player/PlayerUtils.clientVersionsMap:Ljava/util/Map;
        //    67: aload_1        
        //    68: invokeinterface org/bukkit/entity/Player.getAddress:()Ljava/net/InetSocketAddress;
        //    73: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    78: checkcast       Lio/github/repooper/packetevents/utils/player/ClientVersion;
        //    81: astore          11
        //    83: aload           11
        //    85: aload           10
        //    87: lload_2        
        //    88: lconst_0       
        //    89: lcmp           
        //    90: ifle            110
        //    93: ifnull          108
        //    96: ifnull          126
        //    99: goto            106
        //   102: invokestatic    io/github/repooper/packetevents/utils/player/PlayerUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   105: athrow         
        //   106: aload           11
        //   108: aload           10
        //   110: ifnull          395
        //   113: invokevirtual   io/github/repooper/packetevents/utils/player/ClientVersion.Vulcan_H:()Z
        //   116: ifne            393
        //   119: goto            126
        //   122: invokestatic    io/github/repooper/packetevents/utils/player/PlayerUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   125: athrow         
        //   126: lload           8
        //   128: iconst_1       
        //   129: anewarray       Ljava/lang/Object;
        //   132: dup_x2         
        //   133: dup_x2         
        //   134: pop            
        //   135: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   138: iconst_0       
        //   139: swap           
        //   140: aastore        
        //   141: lload_2        
        //   142: lconst_0       
        //   143: lcmp           
        //   144: ifle            218
        //   147: invokestatic    io/github/repooper/packetevents/utils/versionlookup/VersionLookupUtils.Vulcan_x:([Ljava/lang/Object;)Z
        //   150: aload           10
        //   152: ifnull          196
        //   155: goto            162
        //   158: invokestatic    io/github/repooper/packetevents/utils/player/PlayerUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   161: athrow         
        //   162: ifeq            228
        //   165: goto            172
        //   168: invokestatic    io/github/repooper/packetevents/utils/player/PlayerUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   171: athrow         
        //   172: aload_1        
        //   173: lload           6
        //   175: iconst_2       
        //   176: anewarray       Ljava/lang/Object;
        //   179: dup_x2         
        //   180: dup_x2         
        //   181: pop            
        //   182: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   185: iconst_1       
        //   186: swap           
        //   187: aastore        
        //   188: dup_x1         
        //   189: swap           
        //   190: iconst_0       
        //   191: swap           
        //   192: aastore        
        //   193: invokestatic    io/github/repooper/packetevents/utils/versionlookup/VersionLookupUtils.Vulcan_E:([Ljava/lang/Object;)I
        //   196: invokestatic    io/github/repooper/packetevents/utils/player/ClientVersion.Vulcan_H:(I)Lio/github/repooper/packetevents/utils/player/ClientVersion;
        //   199: astore          11
        //   201: aload_0        
        //   202: getfield        io/github/repooper/packetevents/utils/player/PlayerUtils.clientVersionsMap:Ljava/util/Map;
        //   205: aload_1        
        //   206: invokeinterface org/bukkit/entity/Player.getAddress:()Ljava/net/InetSocketAddress;
        //   211: aload           11
        //   213: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   218: pop            
        //   219: goto            393
        //   222: astore          12
        //   224: getstatic       io/github/repooper/packetevents/utils/player/ClientVersion.TEMP_UNRESOLVED:Lio/github/repooper/packetevents/utils/player/ClientVersion;
        //   227: areturn        
        //   228: aload_0        
        //   229: getfield        io/github/repooper/packetevents/utils/player/PlayerUtils.tempClientVersionMap:Ljava/util/Map;
        //   232: aload_1        
        //   233: invokeinterface org/bukkit/entity/Player.getAddress:()Ljava/net/InetSocketAddress;
        //   238: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   243: checkcast       Lio/github/repooper/packetevents/utils/player/ClientVersion;
        //   246: astore          11
        //   248: aload           11
        //   250: aload           10
        //   252: ifnull          392
        //   255: ifnonnull       375
        //   258: goto            265
        //   261: invokestatic    io/github/repooper/packetevents/utils/player/PlayerUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   264: athrow         
        //   265: invokestatic    io/github/repooper/packetevents/PacketEvents.Vulcan_g:()Lio/github/repooper/packetevents/PacketEvents;
        //   268: invokevirtual   io/github/repooper/packetevents/PacketEvents.Vulcan_m:()Lio/github/repooper/packetevents/utils/server/ServerUtils;
        //   271: iconst_0       
        //   272: anewarray       Ljava/lang/Object;
        //   275: invokevirtual   io/github/repooper/packetevents/utils/server/ServerUtils.Vulcan_G:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   278: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_8:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   281: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_S:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //   284: aload           10
        //   286: ifnull          366
        //   289: goto            296
        //   292: invokestatic    io/github/repooper/packetevents/utils/player/PlayerUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   295: athrow         
        //   296: ifeq            343
        //   299: goto            306
        //   302: invokestatic    io/github/repooper/packetevents/utils/player/PlayerUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   305: athrow         
        //   306: aload_1        
        //   307: lload           4
        //   309: iconst_2       
        //   310: anewarray       Ljava/lang/Object;
        //   313: dup_x2         
        //   314: dup_x2         
        //   315: pop            
        //   316: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   319: iconst_1       
        //   320: swap           
        //   321: aastore        
        //   322: dup_x1         
        //   323: swap           
        //   324: iconst_0       
        //   325: swap           
        //   326: aastore        
        //   327: invokestatic    io/github/repooper/packetevents/utils/versionlookup/v_1_7_10/SpigotVersionLookup_1_7.Vulcan_h:([Ljava/lang/Object;)I
        //   330: lload_2        
        //   331: lconst_0       
        //   332: lcmp           
        //   333: iflt            359
        //   336: istore          12
        //   338: aload           10
        //   340: ifnonnull       368
        //   343: invokestatic    io/github/repooper/packetevents/PacketEvents.Vulcan_g:()Lio/github/repooper/packetevents/PacketEvents;
        //   346: invokevirtual   io/github/repooper/packetevents/PacketEvents.Vulcan_m:()Lio/github/repooper/packetevents/utils/server/ServerUtils;
        //   349: iconst_0       
        //   350: anewarray       Ljava/lang/Object;
        //   353: invokevirtual   io/github/repooper/packetevents/utils/server/ServerUtils.Vulcan_G:([Ljava/lang/Object;)Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   356: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_o:()I
        //   359: goto            366
        //   362: invokestatic    io/github/repooper/packetevents/utils/player/PlayerUtils.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   365: athrow         
        //   366: istore          12
        //   368: iload           12
        //   370: invokestatic    io/github/repooper/packetevents/utils/player/ClientVersion.Vulcan_H:(I)Lio/github/repooper/packetevents/utils/player/ClientVersion;
        //   373: astore          11
        //   375: aload_0        
        //   376: getfield        io/github/repooper/packetevents/utils/player/PlayerUtils.clientVersionsMap:Ljava/util/Map;
        //   379: aload_1        
        //   380: invokeinterface org/bukkit/entity/Player.getAddress:()Ljava/net/InetSocketAddress;
        //   385: aload           11
        //   387: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   392: pop            
        //   393: aload           11
        //   395: areturn        
        //    RuntimeInvisibleTypeAnnotations: 00 02 14 00 00 7C 00 00 16 00 00 00 7C 00 00
        //    StackMapTable: 00 22 FF 00 33 00 07 07 00 02 07 00 45 04 04 04 04 07 00 3A 00 01 07 00 7E 03 43 07 00 7E 03 4E 07 00 04 FF 00 17 00 08 07 00 02 07 00 45 04 04 04 04 07 00 3A 07 00 8A 00 01 07 00 7E 03 41 07 00 8A FF 00 01 00 08 07 00 02 07 00 45 04 04 04 04 07 00 3A 07 00 8A 00 02 07 00 8A 07 00 3A 4B 07 00 7E 03 5F 07 00 7E 43 01 45 07 00 7E 03 57 01 55 07 00 04 43 07 00 7E 05 60 07 00 7E 03 5A 07 00 7E 43 01 45 07 00 7E 03 24 4F 01 42 07 00 7E 43 01 FC 00 01 01 FA 00 06 50 07 00 04 00 41 07 00 8A
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  126    165    168    172    Ljava/lang/Exception;
        //  113    155    158    162    Ljava/lang/Exception;
        //  108    119    122    126    Ljava/lang/Exception;
        //  83     99     102    106    Ljava/lang/Exception;
        //  45     59     59     63     Ljava/lang/Exception;
        //  34     48     51     55     Ljava/lang/Exception;
        //  172    219    222    228    Ljava/lang/Exception;
        //  248    258    261    265    Ljava/lang/Exception;
        //  255    289    292    296    Ljava/lang/Exception;
        //  265    299    302    306    Ljava/lang/Exception;
        //  338    359    362    366    Ljava/lang/Exception;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0126:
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
    
    public void Vulcan_k(final Object[] array) {
        final Player player = (Player)array[0];
        final SendableWrapper sendableWrapper = (SendableWrapper)array[1];
        final long n = PlayerUtils.a ^ (long)array[2];
        final long l = n ^ 0x5BD47F4D70B8L;
        final long i = n ^ 0x46C5FE36F62EL;
        try {
            PacketEvents.Vulcan_g().Vulcan_B().Vulcan_I(new Object[] { this.Vulcan_L(new Object[] { i, player }), sendableWrapper.asNMSPacket(), l });
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
    }
    
    public void Vulcan_c(final Object[] array) {
        final long longValue = (long)array[0];
        final Player player = (Player)array[1];
        final long n = PlayerUtils.a ^ longValue;
        final long l = n ^ 0x2AE8B977689AL;
        final long i = n ^ 0x553A813586F2L;
        try {
            PacketEvents.Vulcan_g().Vulcan_B().Vulcan_H(new Object[] { this.Vulcan_L(new Object[] { i, player }), l });
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
    }
    
    public void Vulcan_N(final Object[] array) {
        final long longValue = (long)array[0];
        final Player player = (Player)array[1];
        final SendableWrapper sendableWrapper = (SendableWrapper)array[2];
        final long n = PlayerUtils.a ^ longValue;
        final long l = n ^ 0x2153803D114FL;
        final long i = n ^ 0x704586A218B2L;
        try {
            PacketEvents.Vulcan_g().Vulcan_B().Vulcan_T(new Object[] { this.Vulcan_L(new Object[] { i, player }), l, sendableWrapper.asNMSPacket() });
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
    }
    
    @Deprecated
    public void Vulcan_H(final Object[] array) {
        final long longValue = (long)array[0];
        final Object o = array[1];
        final SendableWrapper sendableWrapper = (SendableWrapper)array[2];
        final long l = PlayerUtils.a ^ longValue ^ 0x6569D8D7DB7AL;
        try {
            PacketEvents.Vulcan_g().Vulcan_B().Vulcan_T(new Object[] { o, l, sendableWrapper.asNMSPacket() });
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
    }
    
    public void Vulcan_X(final Object[] array) {
        final long longValue = (long)array[0];
        final Player player = (Player)array[1];
        final Object o = array[2];
        final long n = PlayerUtils.a ^ longValue;
        PacketEvents.Vulcan_g().Vulcan_B().Vulcan_T(new Object[] { this.Vulcan_L(new Object[] { n ^ 0x5062DAA7106L, player }), n ^ 0x54102B3578FBL, o });
    }
    
    @Deprecated
    public void Vulcan_K(final Object[] array) {
        PacketEvents.Vulcan_g().Vulcan_B().Vulcan_T(new Object[] { array[0], PlayerUtils.a ^ (long)array[2] ^ 0x488927D08963L, array[1] });
    }
    
    public WrappedGameProfile Vulcan_B(final Object[] array) {
        final Player player = (Player)array[0];
        final long n = PlayerUtils.a ^ (long)array[1];
        return GameProfileUtil.Vulcan_I(new Object[] { n ^ 0x563A52E0A41FL, GameProfileUtil.Vulcan_U(new Object[] { n ^ 0x79FE6F497CACL, player.getUniqueId(), player.getName() }) });
    }
    
    public boolean Vulcan_W(final Object[] array) {
        final Player player = (Player)array[0];
        final long n = PlayerUtils.a ^ (long)array[1];
        final long l = n ^ 0x29F5C9719A19L;
        final long n2 = n ^ 0x608E153317B2L;
        final String vulcan_g = Vulcan_g();
        boolean b;
        try {
            final boolean b2;
            b = (b2 = PacketEvents.Vulcan_g().Vulcan_m().Vulcan_k(new Object[] { l }));
            if (vulcan_g == null) {
                return b2;
            }
            if (!b) {
                return false;
            }
            return GeyserUtils.Vulcan_r(new Object[] { n2, player.getUniqueId() });
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        try {
            if (!b) {
                return false;
            }
        }
        catch (final RuntimeException ex2) {
            throw a(ex2);
        }
        return GeyserUtils.Vulcan_r(new Object[] { n2, player.getUniqueId() });
    }
    
    public boolean Vulcan_c(final Object[] array) {
        final long longValue = (long)array[0];
        final UUID uuid = (UUID)array[1];
        final long n = PlayerUtils.a ^ longValue;
        final long l = n ^ 0xA73ECA04BCCL;
        final long n2 = n ^ 0x430830E2C667L;
        final String vulcan_g = Vulcan_g();
        boolean b;
        try {
            final boolean b2;
            b = (b2 = PacketEvents.Vulcan_g().Vulcan_m().Vulcan_k(new Object[] { l }));
            if (vulcan_g == null) {
                return b2;
            }
            if (!b) {
                return false;
            }
            return GeyserUtils.Vulcan_r(new Object[] { n2, uuid });
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        try {
            if (!b) {
                return false;
            }
        }
        catch (final RuntimeException ex2) {
            throw a(ex2);
        }
        return GeyserUtils.Vulcan_r(new Object[] { n2, uuid });
    }
    
    public void Vulcan_C(final Object[] array) {
        GameProfileUtil.Vulcan_N(new Object[] { PlayerUtils.a ^ (long)array[0] ^ 0x2163E0602320L, NMSUtils.Vulcan_D(new Object[] { array[1] }), array[2] });
    }
    
    public Skin Vulcan_G(final Object[] array) {
        return GameProfileUtil.Vulcan_F(new Object[] { NMSUtils.Vulcan_D(new Object[] { array[1] }), PlayerUtils.a ^ (long)array[0] ^ 0x3258AD027F48L });
    }
    
    @Vulcan_Qh
    public Object Vulcan_L(final Object[] array) {
        final long longValue = (long)array[0];
        final Player player = (Player)array[1];
        final long n = PlayerUtils.a ^ longValue;
        final long l = n ^ 0x5AA38F978A9BL;
        final String vulcan_g = Vulcan_g();
        final String name = player.getName();
        final String s = vulcan_g;
        Object o = this.channels.get(name);
        Object o2 = null;
        Label_0152: {
            Label_0150: {
                try {
                    o2 = o;
                    if (s == null) {
                        break Label_0152;
                    }
                    if (o2 != null) {
                        break Label_0150;
                    }
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                o = NMSUtils.Vulcan_U(new Object[] { player, l });
                Label_0129: {
                    Object o3;
                    try {
                        o3 = o;
                        if (n <= 0L || s == null) {
                            break Label_0152;
                        }
                        if (o3 != null) {
                            break Label_0129;
                        }
                        break Label_0150;
                    }
                    catch (final RuntimeException ex2) {
                        throw a(ex2);
                    }
                    try {
                        if (o3 != null) {
                            this.channels.put(name, o);
                        }
                    }
                    catch (final RuntimeException ex3) {
                        throw a(ex3);
                    }
                }
            }
            try {
                if (n >= 0L) {
                    if (AbstractCheck.Vulcan_U() == 0) {
                        Vulcan_u("R0y3Lc");
                    }
                }
            }
            catch (final RuntimeException ex4) {
                throw a(ex4);
            }
        }
        return o2;
    }
    
    public static void Vulcan_u(final String vulcan_j) {
        PlayerUtils.Vulcan_j = vulcan_j;
    }
    
    public static String Vulcan_g() {
        return PlayerUtils.Vulcan_j;
    }
    
    static {
        a = Vulcan_a.a(-6961897786656833087L, 4270801860473141752L, MethodHandles.lookup().lookupClass()).a(259885823772993L);
        if (Vulcan_g() == null) {
            Vulcan_u("SVvfg");
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
