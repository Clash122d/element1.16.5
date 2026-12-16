// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.injector.modern.late;

import io.netty.channel.ChannelHandler;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.PacketEvents;
import io.netty.channel.Channel;
import io.github.repooper.packetevents.injector.modern.PlayerChannelHandlerModern;
import org.bukkit.entity.Player;
import io.github.repooper.packetevents.injector.LateInjector;

public class LateChannelInjectorModern implements LateInjector
{
    private static String[] Vulcan_H;
    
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
        final String[] vulcan_r = Vulcan_r();
        final PlayerChannelHandlerModern playerChannelHandlerModern = new PlayerChannelHandlerModern();
        final String[] array2 = vulcan_r;
        playerChannelHandlerModern.player = player;
        final Channel channel = (Channel)PacketEvents.Vulcan_g().Vulcan_R().Vulcan_L(new Object[] { l, player });
        Label_0121: {
            Channel channel2 = null;
            Label_0102: {
                try {
                    channel2 = channel;
                    if (array2 == null) {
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
            channel2.eventLoop().execute(LateChannelInjectorModern::lambda$injectPlayer$0);
        }
        if (array2 == null) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
    }
    
    @Override
    public void Vulcan__(final Object[] array) {
        final long longValue = (long)array[0];
        final Player player = (Player)array[1];
        final long l = longValue ^ 0x2BF8A84797FDL;
        final String[] vulcan_r = Vulcan_r();
        final Object vulcan_L = PacketEvents.Vulcan_g().Vulcan_R().Vulcan_L(new Object[] { l, player });
        final String[] array2 = vulcan_r;
        Label_0084: {
            try {
                final Object o;
                final Channel channel = (Channel)(o = vulcan_L);
                if (array2 == null) {
                    break Label_0084;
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
        final String[] vulcan_r = Vulcan_r();
        final Channel channel = (Channel)PacketEvents.Vulcan_g().Vulcan_R().Vulcan_L(new Object[] { l, player });
        final String[] array2 = vulcan_r;
        boolean b = false;
        Label_0117: {
            Label_0089: {
                Channel channel2;
                try {
                    channel2 = channel;
                    if (array2 == null) {
                        break Label_0089;
                    }
                    if (channel2 == null) {
                        break Label_0089;
                    }
                }
                catch (final RuntimeException ex) {
                    throw a(ex);
                }
                try {
                    if (channel2.pipeline().get(PacketEvents.Vulcan_g().Vulcan_W()) != null) {
                        b = true;
                        break Label_0117;
                    }
                }
                catch (final RuntimeException ex2) {
                    throw a(ex2);
                }
            }
            b = false;
            try {
                final int vulcan_K = AbstractCheck.Vulcan_K();
                if (longValue < 0L || vulcan_K != 0) {
                    Vulcan_g(new String[vulcan_K]);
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
        //     7: astore_2       
        //     8: dup            
        //     9: iconst_1       
        //    10: aaload         
        //    11: checkcast       Ljava/lang/Object;
        //    14: astore          5
        //    16: dup            
        //    17: iconst_2       
        //    18: aaload         
        //    19: checkcast       Ljava/lang/Long;
        //    22: invokevirtual   java/lang/Long.longValue:()J
        //    25: lstore_3       
        //    26: pop            
        //    27: invokestatic    io/github/repooper/packetevents/injector/modern/late/LateChannelInjectorModern.Vulcan_r:()[Ljava/lang/String;
        //    30: aload_2        
        //    31: checkcast       Lio/netty/channel/Channel;
        //    34: astore          7
        //    36: astore          6
        //    38: aload           7
        //    40: lload_3        
        //    41: lconst_0       
        //    42: lcmp           
        //    43: ifle            63
        //    46: aload           6
        //    48: ifnull          63
        //    51: ifnull          148
        //    54: goto            61
        //    57: invokestatic    io/github/repooper/packetevents/injector/modern/late/LateChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    60: athrow         
        //    61: aload           7
        //    63: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    66: iconst_1       
        //    67: anewarray       Ljava/lang/Object;
        //    70: dup_x1         
        //    71: swap           
        //    72: iconst_0       
        //    73: swap           
        //    74: aastore        
        //    75: invokestatic    io/github/repooper/packetevents/utils/reflection/ClassUtil.Vulcan_W:([Ljava/lang/Object;)Ljava/lang/String;
        //    78: ldc             "FakeChannel"
        //    80: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    83: aload           6
        //    85: ifnull          145
        //    88: ifne            148
        //    91: goto            98
        //    94: invokestatic    io/github/repooper/packetevents/injector/modern/late/LateChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    97: athrow         
        //    98: aload           7
        //   100: aload           6
        //   102: lload_3        
        //   103: lconst_0       
        //   104: lcmp           
        //   105: iflt            153
        //   108: ifnull          151
        //   111: goto            118
        //   114: invokestatic    io/github/repooper/packetevents/injector/modern/late/LateChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   117: athrow         
        //   118: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   121: iconst_1       
        //   122: anewarray       Ljava/lang/Object;
        //   125: dup_x1         
        //   126: swap           
        //   127: iconst_0       
        //   128: swap           
        //   129: aastore        
        //   130: invokestatic    io/github/repooper/packetevents/utils/reflection/ClassUtil.Vulcan_W:([Ljava/lang/Object;)Ljava/lang/String;
        //   133: ldc             "SpoofedChannel"
        //   135: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   138: goto            145
        //   141: invokestatic    io/github/repooper/packetevents/injector/modern/late/LateChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   144: athrow         
        //   145: ifeq            149
        //   148: return         
        //   149: aload           7
        //   151: aload           5
        //   153: invokeinterface io/netty/channel/Channel.write:(Ljava/lang/Object;)Lio/netty/channel/ChannelFuture;
        //   158: pop            
        //   159: return         
        //    StackMapTable: 00 0D FF 00 39 00 07 07 00 02 07 00 40 07 00 04 04 07 00 04 07 00 41 07 00 3E 00 01 07 00 19 03 41 07 00 3E 5E 07 00 19 03 4F 07 00 19 43 07 00 3E 56 07 00 19 43 01 02 00 41 07 00 3E FF 00 01 00 07 07 00 02 07 00 40 07 00 04 04 07 00 04 07 00 41 07 00 3E 00 02 07 00 3E 07 00 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  38     54     57     61     Ljava/lang/RuntimeException;
        //  63     91     94     98     Ljava/lang/RuntimeException;
        //  88     111    114    118    Ljava/lang/RuntimeException;
        //  98     138    141    145    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0098:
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
        //    10: lstore_2       
        //    11: dup            
        //    12: iconst_1       
        //    13: aaload         
        //    14: checkcast       Ljava/lang/Object;
        //    17: astore          4
        //    19: pop            
        //    20: invokestatic    io/github/repooper/packetevents/injector/modern/late/LateChannelInjectorModern.Vulcan_r:()[Ljava/lang/String;
        //    23: aload           4
        //    25: checkcast       Lio/netty/channel/Channel;
        //    28: astore          6
        //    30: astore          5
        //    32: aload           6
        //    34: lload_2        
        //    35: lconst_0       
        //    36: lcmp           
        //    37: ifle            57
        //    40: aload           5
        //    42: ifnull          57
        //    45: ifnull          142
        //    48: goto            55
        //    51: invokestatic    io/github/repooper/packetevents/injector/modern/late/LateChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    54: athrow         
        //    55: aload           6
        //    57: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    60: iconst_1       
        //    61: anewarray       Ljava/lang/Object;
        //    64: dup_x1         
        //    65: swap           
        //    66: iconst_0       
        //    67: swap           
        //    68: aastore        
        //    69: invokestatic    io/github/repooper/packetevents/utils/reflection/ClassUtil.Vulcan_W:([Ljava/lang/Object;)Ljava/lang/String;
        //    72: ldc             "FakeChannel"
        //    74: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    77: aload           5
        //    79: ifnull          139
        //    82: ifne            142
        //    85: goto            92
        //    88: invokestatic    io/github/repooper/packetevents/injector/modern/late/LateChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    91: athrow         
        //    92: lload_2        
        //    93: lconst_0       
        //    94: lcmp           
        //    95: ifle            151
        //    98: aload           6
        //   100: aload           5
        //   102: ifnull          150
        //   105: goto            112
        //   108: invokestatic    io/github/repooper/packetevents/injector/modern/late/LateChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   111: athrow         
        //   112: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   115: iconst_1       
        //   116: anewarray       Ljava/lang/Object;
        //   119: dup_x1         
        //   120: swap           
        //   121: iconst_0       
        //   122: swap           
        //   123: aastore        
        //   124: invokestatic    io/github/repooper/packetevents/utils/reflection/ClassUtil.Vulcan_W:([Ljava/lang/Object;)Ljava/lang/String;
        //   127: ldc             "SpoofedChannel"
        //   129: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   132: goto            139
        //   135: invokestatic    io/github/repooper/packetevents/injector/modern/late/LateChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   138: athrow         
        //   139: ifeq            143
        //   142: return         
        //   143: aload           6
        //   145: invokeinterface io/netty/channel/Channel.flush:()Lio/netty/channel/Channel;
        //   150: pop            
        //   151: return         
        //    StackMapTable: 00 0D FF 00 33 00 06 07 00 02 07 00 40 04 07 00 04 07 00 41 07 00 3E 00 01 07 00 19 03 41 07 00 3E 5E 07 00 19 03 4F 07 00 19 43 07 00 3E 56 07 00 19 43 01 02 00 46 07 00 3E 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  32     48     51     55     Ljava/lang/RuntimeException;
        //  57     85     88     92     Ljava/lang/RuntimeException;
        //  82     105    108    112    Ljava/lang/RuntimeException;
        //  92     132    135    139    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0092:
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
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Object;
        //    15: astore          5
        //    17: dup            
        //    18: iconst_2       
        //    19: aaload         
        //    20: checkcast       Ljava/lang/Long;
        //    23: invokevirtual   java/lang/Long.longValue:()J
        //    26: lstore_2       
        //    27: pop            
        //    28: invokestatic    io/github/repooper/packetevents/injector/modern/late/LateChannelInjectorModern.Vulcan_r:()[Ljava/lang/String;
        //    31: aload           4
        //    33: checkcast       Lio/netty/channel/Channel;
        //    36: astore          7
        //    38: astore          6
        //    40: aload           7
        //    42: lload_2        
        //    43: lconst_0       
        //    44: lcmp           
        //    45: iflt            65
        //    48: aload           6
        //    50: ifnull          65
        //    53: ifnull          150
        //    56: goto            63
        //    59: invokestatic    io/github/repooper/packetevents/injector/modern/late/LateChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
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
        //    87: ifnull          147
        //    90: ifne            150
        //    93: goto            100
        //    96: invokestatic    io/github/repooper/packetevents/injector/modern/late/LateChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    99: athrow         
        //   100: lload_2        
        //   101: lconst_0       
        //   102: lcmp           
        //   103: iflt            166
        //   106: aload           7
        //   108: aload           6
        //   110: ifnull          153
        //   113: goto            120
        //   116: invokestatic    io/github/repooper/packetevents/injector/modern/late/LateChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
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
        //   143: invokestatic    io/github/repooper/packetevents/injector/modern/late/LateChannelInjectorModern.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   146: athrow         
        //   147: ifeq            151
        //   150: return         
        //   151: aload           7
        //   153: invokeinterface io/netty/channel/Channel.pipeline:()Lio/netty/channel/ChannelPipeline;
        //   158: aload           5
        //   160: invokeinterface io/netty/channel/ChannelPipeline.writeAndFlush:(Ljava/lang/Object;)Lio/netty/channel/ChannelFuture;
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
    
    private static void lambda$injectPlayer$0(final Channel channel, final PlayerChannelHandlerModern playerChannelHandlerModern) {
        channel.pipeline().addBefore("packet_handler", PacketEvents.Vulcan_g().Vulcan_W(), (ChannelHandler)playerChannelHandlerModern);
    }
    
    public static void Vulcan_g(final String[] vulcan_H) {
        LateChannelInjectorModern.Vulcan_H = vulcan_H;
    }
    
    public static String[] Vulcan_r() {
        return LateChannelInjectorModern.Vulcan_H;
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
    
    static {
        if (Vulcan_r() == null) {
            Vulcan_g(new String[3]);
        }
    }
}
