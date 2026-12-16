// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.injector.legacy.early;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import net.minecraft.util.io.netty.channel.Channel;
import io.github.repooper.packetevents.utils.reflection.Reflection;
import java.lang.reflect.Method;
import net.minecraft.util.io.netty.channel.ChannelInitializer;

public class PEChannelInitializerLegacy extends ChannelInitializer
{
    private final ChannelInitializer oldChannelInitializer;
    private Method initChannelMethod;
    private static final long a;
    
    public PEChannelInitializerLegacy(final ChannelInitializer oldChannelInitializer) {
        final long n = PEChannelInitializerLegacy.a ^ 0x4A64EEFE0483L ^ 0x1FECE4314F3BL;
        final int i = (int)(n >>> 32);
        final int n2 = (int)(n << 32 >>> 48);
        final int n3 = (int)(n << 48 >>> 48);
        this.oldChannelInitializer = oldChannelInitializer;
        this.Vulcan_v(new Object[] { i, (int)(short)n2, (int)(char)n3 });
    }
    
    private void Vulcan_v(final Object[] array) {
        this.initChannelMethod = Reflection.Vulcan_N(new Object[] { this.oldChannelInitializer.getClass(), "initChannel", 0, ((long)(int)array[0] << 32 | (long)(int)array[1] << 48 >>> 32 | (long)(int)array[2] << 48 >>> 48) ^ PEChannelInitializerLegacy.a ^ 0x55C810928266L });
    }
    
    public ChannelInitializer Vulcan_U(final Object[] array) {
        return this.oldChannelInitializer;
    }
    
    protected void initChannel(final Channel p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          45575653383326
        //     6: lxor           
        //     7: lstore_2       
        //     8: aload_0        
        //     9: getfield        io/github/repooper/packetevents/injector/legacy/early/PEChannelInitializerLegacy.initChannelMethod:Ljava/lang/reflect/Method;
        //    12: aload_0        
        //    13: getfield        io/github/repooper/packetevents/injector/legacy/early/PEChannelInitializerLegacy.oldChannelInitializer:Lnet/minecraft/util/io/netty/channel/ChannelInitializer;
        //    16: iconst_1       
        //    17: anewarray       Ljava/lang/Object;
        //    20: dup            
        //    21: iconst_0       
        //    22: aload_1        
        //    23: aastore        
        //    24: invokevirtual   java/lang/reflect/Method.invoke:(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
        //    27: pop            
        //    28: invokestatic    io/github/repooper/packetevents/injector/legacy/early/EarlyChannelInjectorLegacy.Vulcan_Y:()[I
        //    31: new             Lio/github/repooper/packetevents/injector/legacy/PlayerChannelHandlerLegacy;
        //    34: dup            
        //    35: invokespecial   io/github/repooper/packetevents/injector/legacy/PlayerChannelHandlerLegacy.<init>:()V
        //    38: astore          5
        //    40: astore          4
        //    42: aload_1        
        //    43: aload           4
        //    45: ifnull          59
        //    48: ifnull          137
        //    51: goto            58
        //    54: invokestatic    io/github/repooper/packetevents/injector/legacy/early/PEChannelInitializerLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    57: athrow         
        //    58: aload_1        
        //    59: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //    62: iconst_1       
        //    63: anewarray       Ljava/lang/Object;
        //    66: dup_x1         
        //    67: swap           
        //    68: iconst_0       
        //    69: swap           
        //    70: aastore        
        //    71: invokestatic    io/github/repooper/packetevents/utils/reflection/ClassUtil.Vulcan_W:([Ljava/lang/Object;)Ljava/lang/String;
        //    74: ldc             "FakeChannel"
        //    76: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    79: aload           4
        //    81: ifnull          134
        //    84: ifne            137
        //    87: goto            94
        //    90: invokestatic    io/github/repooper/packetevents/injector/legacy/early/PEChannelInitializerLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    93: athrow         
        //    94: aload_1        
        //    95: aload           4
        //    97: ifnull          139
        //   100: goto            107
        //   103: invokestatic    io/github/repooper/packetevents/injector/legacy/early/PEChannelInitializerLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   106: athrow         
        //   107: invokevirtual   java/lang/Object.getClass:()Ljava/lang/Class;
        //   110: iconst_1       
        //   111: anewarray       Ljava/lang/Object;
        //   114: dup_x1         
        //   115: swap           
        //   116: iconst_0       
        //   117: swap           
        //   118: aastore        
        //   119: invokestatic    io/github/repooper/packetevents/utils/reflection/ClassUtil.Vulcan_W:([Ljava/lang/Object;)Ljava/lang/String;
        //   122: ldc             "SpoofedChannel"
        //   124: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   127: goto            134
        //   130: invokestatic    io/github/repooper/packetevents/injector/legacy/early/PEChannelInitializerLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   133: athrow         
        //   134: ifeq            138
        //   137: return         
        //   138: aload_1        
        //   139: invokeinterface net/minecraft/util/io/netty/channel/Channel.pipeline:()Lnet/minecraft/util/io/netty/channel/ChannelPipeline;
        //   144: ldc             "packet_handler"
        //   146: invokeinterface net/minecraft/util/io/netty/channel/ChannelPipeline.get:(Ljava/lang/String;)Lnet/minecraft/util/io/netty/channel/ChannelHandler;
        //   151: ifnull          243
        //   154: invokestatic    io/github/repooper/packetevents/PacketEvents.Vulcan_g:()Lio/github/repooper/packetevents/PacketEvents;
        //   157: invokevirtual   io/github/repooper/packetevents/PacketEvents.Vulcan_W:()Ljava/lang/String;
        //   160: astore          6
        //   162: aload_1        
        //   163: invokeinterface net/minecraft/util/io/netty/channel/Channel.pipeline:()Lnet/minecraft/util/io/netty/channel/ChannelPipeline;
        //   168: aload           6
        //   170: aload           4
        //   172: ifnull          233
        //   175: invokeinterface net/minecraft/util/io/netty/channel/ChannelPipeline.get:(Ljava/lang/String;)Lnet/minecraft/util/io/netty/channel/ChannelHandler;
        //   180: ifnull          218
        //   183: goto            190
        //   186: invokestatic    io/github/repooper/packetevents/injector/legacy/early/PEChannelInitializerLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   189: athrow         
        //   190: invokestatic    io/github/repooper/packetevents/PacketEvents.Vulcan_g:()Lio/github/repooper/packetevents/PacketEvents;
        //   193: invokevirtual   io/github/repooper/packetevents/PacketEvents.Vulcan_l:()Lorg/bukkit/plugin/Plugin;
        //   196: invokeinterface org/bukkit/plugin/Plugin.getLogger:()Ljava/util/logging/Logger;
        //   201: ldc             "[PacketEvents] Attempted to initialize a channel twice!"
        //   203: invokevirtual   java/util/logging/Logger.warning:(Ljava/lang/String;)V
        //   206: aload           4
        //   208: ifnonnull       243
        //   211: goto            218
        //   214: invokestatic    io/github/repooper/packetevents/injector/legacy/early/PEChannelInitializerLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   217: athrow         
        //   218: aload_1        
        //   219: invokeinterface net/minecraft/util/io/netty/channel/Channel.pipeline:()Lnet/minecraft/util/io/netty/channel/ChannelPipeline;
        //   224: ldc             "packet_handler"
        //   226: goto            233
        //   229: invokestatic    io/github/repooper/packetevents/injector/legacy/early/PEChannelInitializerLegacy.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   232: athrow         
        //   233: aload           6
        //   235: aload           5
        //   237: invokeinterface net/minecraft/util/io/netty/channel/ChannelPipeline.addBefore:(Ljava/lang/String;Ljava/lang/String;Lnet/minecraft/util/io/netty/channel/ChannelHandler;)Lnet/minecraft/util/io/netty/channel/ChannelPipeline;
        //   242: pop            
        //   243: return         
        //    StackMapTable: 00 13 FF 00 36 00 05 07 00 02 07 00 55 04 07 00 57 07 00 52 00 01 07 00 42 03 40 07 00 55 5E 07 00 42 03 48 07 00 42 43 07 00 55 56 07 00 42 43 01 02 00 40 07 00 55 FF 00 2E 00 06 07 00 02 07 00 55 04 07 00 57 07 00 52 07 00 64 00 01 07 00 42 03 57 07 00 42 03 4A 07 00 42 FF 00 03 00 06 07 00 02 07 00 55 04 07 00 57 07 00 52 07 00 64 00 02 07 00 72 07 00 64 FA 00 09
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  42     51     54     58     Ljava/lang/Exception;
        //  59     87     90     94     Ljava/lang/Exception;
        //  84     100    103    107    Ljava/lang/Exception;
        //  94     127    130    134    Ljava/lang/Exception;
        //  162    183    186    190    Ljava/lang/Exception;
        //  175    211    214    218    Ljava/lang/Exception;
        //  190    226    229    233    Ljava/lang/Exception;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0094:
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
    
    static {
        a = Vulcan_a.a(3844935100555431477L, -4651484124730645191L, MethodHandles.lookup().lookupClass()).a(17129461654445L);
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
