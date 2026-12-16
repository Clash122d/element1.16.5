// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.injector;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.event.impl.PlayerInjectEvent;
import org.bukkit.entity.Player;
import io.github.repooper.packetevents.injector.modern.late.LateChannelInjectorModern;
import io.github.repooper.packetevents.injector.legacy.late.LateChannelInjectorLegacy;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.injector.modern.early.EarlyChannelInjectorModern;
import io.github.repooper.packetevents.injector.legacy.early.EarlyChannelInjectorLegacy;
import io.github.repooper.packetevents.PacketEvents;
import io.github.repooper.packetevents.utils.nms.NMSUtils;

public class GlobalChannelInjector
{
    private ChannelInjector injector;
    private static boolean Vulcan_K;
    private static final long a;
    
    public void Vulcan_h(final Object[] array) {
        final long n = GlobalChannelInjector.a ^ (long)array[0];
        final boolean vulcan_s = Vulcan_s();
        final boolean legacyNettyImportMode = NMSUtils.legacyNettyImportMode;
        final boolean b = vulcan_s;
        LateInjector injector2 = null;
        Label_0132: {
            Label_0105: {
                GlobalChannelInjector globalChannelInjector = null;
                EarlyInjector injector = null;
                Label_0078: {
                    Label_0057: {
                        try {
                            if (PacketEvents.Vulcan_g().Vulcan_S().Vulcan_V(new Object[0])) {
                                break Label_0105;
                            }
                            globalChannelInjector = this;
                            final boolean b2 = legacyNettyImportMode;
                            if (b2) {
                                break Label_0057;
                            }
                            break Label_0057;
                        }
                        catch (final RuntimeException ex) {
                            throw a(ex);
                        }
                        try {
                            globalChannelInjector = this;
                            final boolean b2 = legacyNettyImportMode;
                            if (b2) {
                                injector = new EarlyChannelInjectorLegacy();
                                break Label_0078;
                            }
                        }
                        catch (final RuntimeException ex2) {
                            throw a(ex2);
                        }
                    }
                    injector = new EarlyChannelInjectorModern();
                }
                globalChannelInjector.injector = injector;
                int vulcan_K;
                final int n2 = vulcan_K = (b ? 1 : 0);
                if (n > 0L) {
                    if (n2 == 0) {
                        return;
                    }
                    vulcan_K = AbstractCheck.Vulcan_K();
                }
                int n3 = vulcan_K;
                AbstractCheck.Vulcan_y(++n3);
                try {
                    if (legacyNettyImportMode) {
                        injector2 = new LateChannelInjectorLegacy();
                        break Label_0132;
                    }
                }
                catch (final RuntimeException ex3) {
                    throw a(ex3);
                }
            }
            injector2 = new LateChannelInjectorModern();
        }
        this.injector = injector2;
    }
    
    public boolean Vulcan_T(final Object[] array) {
        return this.injector.Vulcan_i(new Object[] { GlobalChannelInjector.a ^ (long)array[0] ^ 0xF0F129925BCL });
    }
    
    public void Vulcan_g() {
        final long n = GlobalChannelInjector.a ^ 0x6E1C45EB2B89L;
        final long l = n ^ 0x114E8C90559AL;
        final long i = n ^ 0x3ABC2B079FCDL;
        final long n2 = n ^ 0x25E8751DC3A0L;
        final boolean vulcan_M = Vulcan_M();
        try {
            this.injector.Vulcan_u(new Object[] { n2 });
        }
        catch (final Exception ex) {
            ChannelInjector channelInjector2 = null;
            Label_0086: {
                ChannelInjector channelInjector;
                try {
                    channelInjector = (channelInjector2 = this.injector);
                    if (!vulcan_M) {
                        break Label_0086;
                    }
                    final boolean b = channelInjector instanceof EarlyInjector;
                    if (b) {
                        break Label_0086;
                    }
                    return;
                }
                catch (final Exception ex2) {
                    throw a(ex2);
                }
                try {
                    final boolean b = channelInjector instanceof EarlyInjector;
                    if (!b) {
                        return;
                    }
                    PacketEvents.Vulcan_g().Vulcan_S().Vulcan_c(new Object[] { l, true });
                    this.Vulcan_h(new Object[] { i });
                    channelInjector2 = this.injector;
                }
                catch (final Exception ex3) {
                    throw a(ex3);
                }
            }
            channelInjector2.Vulcan_u(new Object[] { n2 });
            PacketEvents.Vulcan_g().Vulcan_l().getLogger().warning("[packetevents] Failed to inject with the Early Injector. Reverting to the Compatibility/Late Injector... This is just a warning, but please report this!");
            ex.printStackTrace();
        }
    }
    
    public void Vulcan_n(final Object[] array) {
        this.injector.Vulcan_E(new Object[] { ((long)(int)array[0] << 32 | (long)(int)array[1] << 48 >>> 32 | (long)(int)array[2] << 48 >>> 48) ^ GlobalChannelInjector.a ^ 0x5BAA22C74720L });
    }
    
    public void Vulcan_Z(final Object[] array) {
        final Player player = (Player)array[0];
        final long n = GlobalChannelInjector.a ^ (long)array[1];
        final long l = n ^ 0xD9DF1ADC057L;
        final long i = n ^ 0x333A82810CA6L;
        final PlayerInjectEvent playerInjectEvent = new PlayerInjectEvent(player);
        try {
            PacketEvents.Vulcan_g().Vulcan_e(new Object[] { l, playerInjectEvent });
            if (!playerInjectEvent.Vulcan_D(new Object[0])) {
                this.injector.Vulcan_b(new Object[] { i, player });
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
    }
    
    public void Vulcan_R(final Object[] p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: iconst_0       
        //     3: aaload         
        //     4: checkcast       Lorg/bukkit/entity/Player;
        //     7: astore          4
        //     9: dup            
        //    10: iconst_1       
        //    11: aaload         
        //    12: checkcast       Ljava/lang/Long;
        //    15: invokevirtual   java/lang/Long.longValue:()J
        //    18: lstore_2       
        //    19: pop            
        //    20: getstatic       io/github/repooper/packetevents/injector/GlobalChannelInjector.a:J
        //    23: lload_2        
        //    24: lxor           
        //    25: lstore_2       
        //    26: lload_2        
        //    27: dup2           
        //    28: ldc2_w          84333670264804
        //    31: lxor           
        //    32: lstore          5
        //    34: dup2           
        //    35: ldc2_w          13697571931780
        //    38: lxor           
        //    39: lstore          7
        //    41: pop2           
        //    42: invokestatic    io/github/repooper/packetevents/injector/GlobalChannelInjector.Vulcan_M:()Z
        //    45: new             Lio/github/repooper/packetevents/event/impl/PlayerEjectEvent;
        //    48: dup            
        //    49: aload           4
        //    51: invokespecial   io/github/repooper/packetevents/event/impl/PlayerEjectEvent.<init>:(Lorg/bukkit/entity/Player;)V
        //    54: astore          10
        //    56: istore          9
        //    58: invokestatic    io/github/repooper/packetevents/PacketEvents.Vulcan_g:()Lio/github/repooper/packetevents/PacketEvents;
        //    61: lload           5
        //    63: aload           10
        //    65: iconst_2       
        //    66: anewarray       Ljava/lang/Object;
        //    69: dup_x1         
        //    70: swap           
        //    71: iconst_1       
        //    72: swap           
        //    73: aastore        
        //    74: dup_x2         
        //    75: dup_x2         
        //    76: pop            
        //    77: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    80: iconst_0       
        //    81: swap           
        //    82: aastore        
        //    83: invokevirtual   io/github/repooper/packetevents/PacketEvents.Vulcan_e:([Ljava/lang/Object;)Lio/github/repooper/packetevents/event/manager/EventManager;
        //    86: pop            
        //    87: aload           10
        //    89: iconst_0       
        //    90: anewarray       Ljava/lang/Object;
        //    93: invokevirtual   io/github/repooper/packetevents/event/impl/PlayerEjectEvent.Vulcan_D:([Ljava/lang/Object;)Z
        //    96: ifne            137
        //    99: aload_0        
        //   100: getfield        io/github/repooper/packetevents/injector/GlobalChannelInjector.injector:Lio/github/repooper/packetevents/injector/ChannelInjector;
        //   103: lload           7
        //   105: aload           4
        //   107: iconst_2       
        //   108: anewarray       Ljava/lang/Object;
        //   111: dup_x1         
        //   112: swap           
        //   113: iconst_1       
        //   114: swap           
        //   115: aastore        
        //   116: dup_x2         
        //   117: dup_x2         
        //   118: pop            
        //   119: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   122: iconst_0       
        //   123: swap           
        //   124: aastore        
        //   125: invokeinterface io/github/repooper/packetevents/injector/ChannelInjector.Vulcan__:([Ljava/lang/Object;)V
        //   130: goto            137
        //   133: invokestatic    io/github/repooper/packetevents/injector/GlobalChannelInjector.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   136: athrow         
        //   137: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_K:()I
        //   140: lload_2        
        //   141: lconst_0       
        //   142: lcmp           
        //   143: iflt            151
        //   146: ifeq            173
        //   149: iload           9
        //   151: ifeq            169
        //   154: goto            161
        //   157: invokestatic    io/github/repooper/packetevents/injector/GlobalChannelInjector.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   160: athrow         
        //   161: iconst_0       
        //   162: goto            170
        //   165: invokestatic    io/github/repooper/packetevents/injector/GlobalChannelInjector.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   168: athrow         
        //   169: iconst_1       
        //   170: invokestatic    io/github/repooper/packetevents/injector/GlobalChannelInjector.Vulcan_A:(Z)V
        //   173: return         
        //    StackMapTable: 00 09 FF 00 85 00 08 07 00 02 07 00 36 04 07 00 9E 04 04 01 07 00 B8 00 01 07 00 13 03 4D 01 45 07 00 13 03 43 07 00 13 03 40 01 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  58     130    133    137    Ljava/lang/RuntimeException;
        //  137    154    157    161    Ljava/lang/RuntimeException;
        //  149    165    165    169    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0151:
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
    
    public boolean Vulcan_M(final Object[] array) {
        return this.injector.Vulcan__(new Object[] { GlobalChannelInjector.a ^ (long)array[0] ^ 0x3D3D9B877E66L, array[1] });
    }
    
    public void Vulcan_I(final Object[] array) {
        this.injector.Vulcan_L(new Object[] { array[0], array[1], GlobalChannelInjector.a ^ (long)array[2] ^ 0x2EBFF4FF1268L });
    }
    
    public void Vulcan_H(final Object[] array) {
        this.injector.Vulcan_T(new Object[] { GlobalChannelInjector.a ^ (long)array[1] ^ 0x65A406C07B82L, array[0] });
    }
    
    public void Vulcan_T(final Object[] array) {
        this.injector.Vulcan_t(new Object[] { array[0], array[2], GlobalChannelInjector.a ^ (long)array[1] ^ 0x6C5D5A04958EL });
    }
    
    public static void Vulcan_A(final boolean vulcan_K) {
        GlobalChannelInjector.Vulcan_K = vulcan_K;
    }
    
    public static boolean Vulcan_M() {
        return GlobalChannelInjector.Vulcan_K;
    }
    
    public static boolean Vulcan_s() {
        final boolean vulcan_M = Vulcan_M();
        try {
            if (!vulcan_M) {
                return true;
            }
        }
        catch (final RuntimeException ex) {
            throw a(ex);
        }
        return false;
    }
    
    static {
        a = Vulcan_a.a(-2636477474416189226L, 634369471493086661L, MethodHandles.lookup().lookupClass()).a(77326125521151L);
        if (Vulcan_s()) {
            Vulcan_A(true);
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
