// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.injector.legacy.late;

import net.minecraft.util.io.netty.channel.ChannelHandler;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.PacketEvents;
import net.minecraft.util.io.netty.channel.Channel;
import io.github.repooper.packetevents.injector.legacy.PlayerChannelHandlerLegacy;
import org.bukkit.entity.Player;
import io.github.repooper.packetevents.injector.LateInjector;

public class LateChannelInjectorLegacy implements LateInjector
{
    private static String[] Vulcan_G;
    
    @Override
    public void Vulcan_u(final Object[] array) {
        ((Long)array[0]).longValue();
    }
    
    @Override
    public void Vulcan_E(final Object[] array) {
        ((Long)array[0]).longValue();
    }
    
    @Override
    public void Vulcan_b(final Object[] array) {
        final long longValue = (long)array[0];
        final Player player = (Player)array[1];
        final long l = longValue ^ 0x55999BF6F26CL;
        final String[] vulcan_d = Vulcan_d();
        final PlayerChannelHandlerLegacy playerChannelHandlerLegacy = new PlayerChannelHandlerLegacy();
        playerChannelHandlerLegacy.player = player;
        final String[] array2 = vulcan_d;
        final Channel channel = (Channel)PacketEvents.Vulcan_g().Vulcan_R().Vulcan_L(new Object[] { l, player });
        Label_0121: {
            Channel channel2 = null;
            Label_0102: {
                try {
                    channel2 = channel;
                    if (array2 != null) {
                        break Label_0102;
                    }
                    if (channel2 == null) {
                        break Label_0121;
                    }
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
            }
            channel2.eventLoop().execute(LateChannelInjectorLegacy::lambda$injectPlayer$0);
        }
        if (array2 != null) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
    }
    
    @Override
    public void Vulcan__(final Object[] array) {
        final long longValue = (long)array[0];
        final Player player = (Player)array[1];
        final long l = longValue ^ 0x2BF8A84797FDL;
        final String[] vulcan_d = Vulcan_d();
        final Object vulcan_L = PacketEvents.Vulcan_g().Vulcan_R().Vulcan_L(new Object[] { l, player });
        final String[] array2 = vulcan_d;
        Label_0086: {
            try {
                final Object o;
                final Channel channel = (Channel)(o = vulcan_L);
                if (array2 != null) {
                    break Label_0086;
                }
                if (channel == null) {
                    return;
                }
            }
            catch (final Exception ex) {
                throw a(ex);
            }
            try {
                final Object o = vulcan_L;
                ((Channel)o).pipeline().remove(PacketEvents.Vulcan_g().Vulcan_W());
            }
            catch (final Exception ex2) {}
        }
    }
    
    @Override
    public boolean Vulcan__(final Object[] array) {
        final long longValue = (long)array[0];
        final Player player = (Player)array[1];
        final long l = longValue ^ 0x805505A7D1EL;
        final String[] vulcan_d = Vulcan_d();
        final Channel channel = (Channel)PacketEvents.Vulcan_g().Vulcan_R().Vulcan_L(new Object[] { l, player });
        final String[] array2 = vulcan_d;
        boolean b = false;
        Label_0115: {
            Label_0087: {
                Channel channel2;
                try {
                    channel2 = channel;
                    if (array2 != null) {
                        break Label_0087;
                    }
                    if (channel2 == null) {
                        break Label_0087;
                    }
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    if (channel2.pipeline().get(PacketEvents.Vulcan_g().Vulcan_W()) != null) {
                        b = true;
                        break Label_0115;
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            b = false;
            try {
                final int vulcan_K = AbstractCheck.Vulcan_K();
                if (longValue <= 0L || vulcan_K != 0) {
                    Vulcan_T(new String[vulcan_K]);
                }
            }
            catch (final RuntimeException ex3) {
                throw a(ex3);
            }
        }
        return b;
    }
    
    @Override
    public void Vulcan_L(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Object;
        //     7: astore          5
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Object;
        //    15: astore          4
        //    17: dup            
        //    18: iconst_2       
        //    19: aaload         
        //    20: checkcast       Ljava/lang/Long;
        //    23: invokevirtual   java/lang/Long.longValue:()J
        //    26: lstore_2       
        //    27: pop            
        //    28: invokestatic    io/github/repooper/packetevents/injector/legacy/late/LateChannelInjectorLegacy.Vulcan_d:()[Ljava/lang/String;
        //    31: aload           5
        //    33: checkcast       Lnet/minecraft/util/io/netty/channel/Channel;
        //    36: astore          7
        //    38: astore          6
        //    40: aload           7
        //    42: lload_2        
        //    43: lconst_0       
        //    44: lcmp           
        //    45: iflt            65
        //    48: aload           6
        //    50: ifnonnull       65
        //    53: ifnull          150
        //    56: goto            63
        //    59: invokestatic    io/github/repooper/packetevents/injector/legacy/late/LateChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    62: athrow         
        //    63: aload           7
        //    65: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    68: iconst_1       
        //    69: anewarray       Ljava/lang/Object;
        //    72: dup_x1         
        //    73: swap           
        //    74: iconst_0       
        //    75: swap           
        //    76: aastore        
        //    77: invokestatic    io/github/repooper/packetevents/utils/reflection/ClassUtil.Vulcan_W:([Ljava/lang/Object;)Ljava/lang/String;
        //    80: ldc             "FakeChannel"
        //    82: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    85: aload           6
        //    87: ifnonnull       147
        //    90: ifne            150
        //    93: goto            100
        //    96: invokestatic    io/github/repooper/packetevents/injector/legacy/late/LateChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    99: athrow         
        //   100: aload           7
        //   102: aload           6
        //   104: lload_2        
        //   105: lconst_0       
        //   106: lcmp           
        //   107: iflt            155
        //   110: ifnonnull       153
        //   113: goto            120
        //   116: invokestatic    io/github/repooper/packetevents/injector/legacy/late/LateChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   119: athrow         
        //   120: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   123: iconst_1       
        //   124: anewarray       Ljava/lang/Object;
        //   127: dup_x1         
        //   128: swap           
        //   129: iconst_0       
        //   130: swap           
        //   131: aastore        
        //   132: invokestatic    io/github/repooper/packetevents/utils/reflection/ClassUtil.Vulcan_W:([Ljava/lang/Object;)Ljava/lang/String;
        //   135: ldc             "SpoofedChannel"
        //   137: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   140: goto            147
        //   143: invokestatic    io/github/repooper/packetevents/injector/legacy/late/LateChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   146: athrow         
        //   147: ifeq            151
        //   150: return         
        //   151: aload           7
        //   153: aload           4
        //   155: invokeinterface net/minecraft/util/io/netty/channel/Channel.write:(Ljava/lang/Object;)Lnet/minecraft/util/io/netty/channel/ChannelFuture;
        //   160: pop            
        //   161: return         
        //    StackMapTable: 00 0D FF 00 3B 00 07 07 00 02 07 00 40 04 07 00 04 07 00 04 07 00 41 07 00 3E 00 01 07 00 19 03 41 07 00 3E 5E 07 00 19 03 4F 07 00 19 43 07 00 3E 56 07 00 19 43 01 02 00 41 07 00 3E FF 00 01 00 07 07 00 02 07 00 40 04 07 00 04 07 00 04 07 00 41 07 00 3E 00 02 07 00 3E 07 00 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  40     56     59     63     Ljava/lang/RuntimeException;
        //  65     93     96     100    Ljava/lang/RuntimeException;
        //  90     113    116    120    Ljava/lang/RuntimeException;
        //  100    140    143    147    Ljava/lang/RuntimeException;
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
    
    @Override
    public void Vulcan_T(final Object[] p0) {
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
        //    14: checkcast       Ljava/lang/Object;
        //    17: astore_2       
        //    18: pop            
        //    19: invokestatic    io/github/repooper/packetevents/injector/legacy/late/LateChannelInjectorLegacy.Vulcan_d:()[Ljava/lang/String;
        //    22: aload_2        
        //    23: checkcast       Lnet/minecraft/util/io/netty/channel/Channel;
        //    26: astore          6
        //    28: astore          5
        //    30: aload           6
        //    32: lload_3        
        //    33: lconst_0       
        //    34: lcmp           
        //    35: ifle            55
        //    38: aload           5
        //    40: ifnonnull       55
        //    43: ifnull          140
        //    46: goto            53
        //    49: invokestatic    io/github/repooper/packetevents/injector/legacy/late/LateChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    52: athrow         
        //    53: aload           6
        //    55: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    58: iconst_1       
        //    59: anewarray       Ljava/lang/Object;
        //    62: dup_x1         
        //    63: swap           
        //    64: iconst_0       
        //    65: swap           
        //    66: aastore        
        //    67: invokestatic    io/github/repooper/packetevents/utils/reflection/ClassUtil.Vulcan_W:([Ljava/lang/Object;)Ljava/lang/String;
        //    70: ldc             "FakeChannel"
        //    72: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    75: aload           5
        //    77: ifnonnull       137
        //    80: ifne            140
        //    83: goto            90
        //    86: invokestatic    io/github/repooper/packetevents/injector/legacy/late/LateChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    89: athrow         
        //    90: lload_3        
        //    91: lconst_0       
        //    92: lcmp           
        //    93: iflt            149
        //    96: aload           6
        //    98: aload           5
        //   100: ifnonnull       148
        //   103: goto            110
        //   106: invokestatic    io/github/repooper/packetevents/injector/legacy/late/LateChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   109: athrow         
        //   110: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   113: iconst_1       
        //   114: anewarray       Ljava/lang/Object;
        //   117: dup_x1         
        //   118: swap           
        //   119: iconst_0       
        //   120: swap           
        //   121: aastore        
        //   122: invokestatic    io/github/repooper/packetevents/utils/reflection/ClassUtil.Vulcan_W:([Ljava/lang/Object;)Ljava/lang/String;
        //   125: ldc             "SpoofedChannel"
        //   127: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   130: goto            137
        //   133: invokestatic    io/github/repooper/packetevents/injector/legacy/late/LateChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   136: athrow         
        //   137: ifeq            141
        //   140: return         
        //   141: aload           6
        //   143: invokeinterface net/minecraft/util/io/netty/channel/Channel.flush:()Lnet/minecraft/util/io/netty/channel/Channel;
        //   148: pop            
        //   149: return         
        //    StackMapTable: 00 0D FF 00 31 00 06 07 00 02 07 00 40 07 00 04 04 07 00 41 07 00 3E 00 01 07 00 19 03 41 07 00 3E 5E 07 00 19 03 4F 07 00 19 43 07 00 3E 56 07 00 19 43 01 02 00 46 07 00 3E 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  30     46     49     53     Ljava/lang/RuntimeException;
        //  55     83     86     90     Ljava/lang/RuntimeException;
        //  80     103    106    110    Ljava/lang/RuntimeException;
        //  90     130    133    137    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0090:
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
    public void Vulcan_t(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Ljava/lang/Object;
        //     7: astore          5
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Object;
        //    15: astore          4
        //    17: dup            
        //    18: iconst_2       
        //    19: aaload         
        //    20: checkcast       Ljava/lang/Long;
        //    23: invokevirtual   java/lang/Long.longValue:()J
        //    26: lstore_2       
        //    27: pop            
        //    28: invokestatic    io/github/repooper/packetevents/injector/legacy/late/LateChannelInjectorLegacy.Vulcan_d:()[Ljava/lang/String;
        //    31: aload           5
        //    33: checkcast       Lnet/minecraft/util/io/netty/channel/Channel;
        //    36: astore          7
        //    38: astore          6
        //    40: aload           7
        //    42: lload_2        
        //    43: lconst_0       
        //    44: lcmp           
        //    45: iflt            65
        //    48: aload           6
        //    50: ifnonnull       65
        //    53: ifnull          150
        //    56: goto            63
        //    59: invokestatic    io/github/repooper/packetevents/injector/legacy/late/LateChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    62: athrow         
        //    63: aload           7
        //    65: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    68: iconst_1       
        //    69: anewarray       Ljava/lang/Object;
        //    72: dup_x1         
        //    73: swap           
        //    74: iconst_0       
        //    75: swap           
        //    76: aastore        
        //    77: invokestatic    io/github/repooper/packetevents/utils/reflection/ClassUtil.Vulcan_W:([Ljava/lang/Object;)Ljava/lang/String;
        //    80: ldc             "FakeChannel"
        //    82: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    85: aload           6
        //    87: ifnonnull       147
        //    90: ifne            150
        //    93: goto            100
        //    96: invokestatic    io/github/repooper/packetevents/injector/legacy/late/LateChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    99: athrow         
        //   100: lload_2        
        //   101: lconst_0       
        //   102: lcmp           
        //   103: iflt            166
        //   106: aload           7
        //   108: aload           6
        //   110: ifnonnull       153
        //   113: goto            120
        //   116: invokestatic    io/github/repooper/packetevents/injector/legacy/late/LateChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   119: athrow         
        //   120: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   123: iconst_1       
        //   124: anewarray       Ljava/lang/Object;
        //   127: dup_x1         
        //   128: swap           
        //   129: iconst_0       
        //   130: swap           
        //   131: aastore        
        //   132: invokestatic    io/github/repooper/packetevents/utils/reflection/ClassUtil.Vulcan_W:([Ljava/lang/Object;)Ljava/lang/String;
        //   135: ldc             "SpoofedChannel"
        //   137: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   140: goto            147
        //   143: invokestatic    io/github/repooper/packetevents/injector/legacy/late/LateChannelInjectorLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   146: athrow         
        //   147: ifeq            151
        //   150: return         
        //   151: aload           7
        //   153: invokeinterface net/minecraft/util/io/netty/channel/Channel.pipeline:()Lnet/minecraft/util/io/netty/channel/ChannelPipeline;
        //   158: aload           4
        //   160: invokeinterface net/minecraft/util/io/netty/channel/ChannelPipeline.writeAndFlush:(Ljava/lang/Object;)Lnet/minecraft/util/io/netty/channel/ChannelFuture;
        //   165: pop            
        //   166: return         
        //    StackMapTable: 00 0D FF 00 3B 00 07 07 00 02 07 00 40 04 07 00 04 07 00 04 07 00 41 07 00 3E 00 01 07 00 19 03 41 07 00 3E 5E 07 00 19 03 4F 07 00 19 43 07 00 3E 56 07 00 19 43 01 02 00 41 07 00 3E 0C
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  40     56     59     63     Ljava/lang/RuntimeException;
        //  65     93     96     100    Ljava/lang/RuntimeException;
        //  90     113    116    120    Ljava/lang/RuntimeException;
        //  100    140    143    147    Ljava/lang/RuntimeException;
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
    
    private static void lambda$injectPlayer$0(final Channel channel, final PlayerChannelHandlerLegacy playerChannelHandlerLegacy) {
        channel.pipeline().addBefore("packet_handler", PacketEvents.Vulcan_g().Vulcan_W(), (ChannelHandler)playerChannelHandlerLegacy);
    }
    
    public static void Vulcan_T(final String[] vulcan_G) {
        LateChannelInjectorLegacy.Vulcan_G = vulcan_G;
    }
    
    public static String[] Vulcan_d() {
        return LateChannelInjectorLegacy.Vulcan_G;
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
    
    static {
        if (Vulcan_d() != null) {
            Vulcan_T(new String[3]);
        }
    }
}
