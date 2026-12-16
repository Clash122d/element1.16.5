// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.processor;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.event.impl.PostPlayerInjectEvent;
import io.github.repooper.packetevents.utils.player.ClientVersion;
import io.github.repooper.packetevents.utils.versionlookup.VersionLookupUtils;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.entity.Entity;
import org.bukkit.event.entity.EntitySpawnEvent;
import java.net.InetSocketAddress;
import java.util.UUID;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import io.github.repooper.packetevents.settings.PacketEventsSettings;
import org.bukkit.entity.Player;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.PacketEvents;
import org.bukkit.event.player.PlayerLoginEvent;
import org.bukkit.event.Listener;

public class BukkitEventProcessorInternal implements Listener
{
    private static final long a;
    
    @EventHandler(priority = EventPriority.LOWEST)
    public void Vulcan_G(final PlayerLoginEvent playerLoginEvent) {
        final long l = BukkitEventProcessorInternal.a ^ 0x1D1DFC5D1E39L ^ 0x29D7C519ABCL;
        final AbstractCheck[] vulcan_W = PacketProcessorInternal.Vulcan_W();
        final Player player = playerLoginEvent.getPlayer();
        final AbstractCheck[] array = vulcan_W;
        PacketEvents packetEvents2 = null;
        Label_0056: {
            PacketEvents packetEvents;
            try {
                packetEvents = (packetEvents2 = PacketEvents.Vulcan_g());
                if (array == null) {
                    break Label_0056;
                }
                final PacketEventsSettings packetEventsSettings = packetEvents.Vulcan_S();
                final int n = 0;
                final Object[] array2 = new Object[n];
                final boolean b = packetEventsSettings.Vulcan_V(array2);
                if (!b) {
                    break Label_0056;
                }
                return;
            }
            catch (final RuntimeException ex) {
                throw a(ex);
            }
            try {
                final PacketEventsSettings packetEventsSettings = packetEvents.Vulcan_S();
                final int n = 0;
                final Object[] array2 = new Object[n];
                final boolean b = packetEventsSettings.Vulcan_V(array2);
                if (b) {
                    return;
                }
                packetEvents2 = PacketEvents.Vulcan_g();
            }
            catch (final RuntimeException ex2) {
                throw a(ex2);
            }
        }
        packetEvents2.Vulcan_B().Vulcan_Z(new Object[] { player, l });
    }
    
    @EventHandler(priority = EventPriority.HIGH)
    public void Vulcan_U(final PlayerJoinEvent p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          25868166663576
        //     6: lxor           
        //     7: lstore_2       
        //     8: lload_2        
        //     9: dup2           
        //    10: ldc2_w          2495750423774
        //    13: lxor           
        //    14: lstore          4
        //    16: dup2           
        //    17: ldc2_w          13359117240687
        //    20: lxor           
        //    21: lstore          6
        //    23: dup2           
        //    24: ldc2_w          100732892411055
        //    27: lxor           
        //    28: lstore          8
        //    30: dup2           
        //    31: ldc2_w          8823589701917
        //    34: lxor           
        //    35: lstore          10
        //    37: pop2           
        //    38: aload_1        
        //    39: invokevirtual   org/bukkit/event/player/PlayerJoinEvent.getPlayer:()Lorg/bukkit/entity/Player;
        //    42: astore          13
        //    44: invokestatic    io/github/repooper/packetevents/processor/PacketProcessorInternal.Vulcan_W:()[Lme/frep/vulcan/spigot/check/AbstractCheck;
        //    47: aload           13
        //    49: invokeinterface org/bukkit/entity/Player.getAddress:()Ljava/net/InetSocketAddress;
        //    54: astore          14
        //    56: astore          12
        //    58: invokestatic    io/github/repooper/packetevents/PacketEvents.Vulcan_g:()Lio/github/repooper/packetevents/PacketEvents;
        //    61: invokevirtual   io/github/repooper/packetevents/PacketEvents.Vulcan_S:()Lio/github/repooper/packetevents/settings/PacketEventsSettings;
        //    64: iconst_0       
        //    65: anewarray       Ljava/lang/Object;
        //    68: invokevirtual   io/github/repooper/packetevents/settings/PacketEventsSettings.Vulcan_V:([Ljava/lang/Object;)Z
        //    71: aload           12
        //    73: ifnull          144
        //    76: ifne            143
        //    79: goto            86
        //    82: invokestatic    io/github/repooper/packetevents/processor/BukkitEventProcessorInternal.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //    85: athrow         
        //    86: invokestatic    io/github/repooper/packetevents/PacketEvents.Vulcan_g:()Lio/github/repooper/packetevents/PacketEvents;
        //    89: invokevirtual   io/github/repooper/packetevents/PacketEvents.Vulcan_B:()Lio/github/repooper/packetevents/injector/GlobalChannelInjector;
        //    92: aload_1        
        //    93: invokevirtual   org/bukkit/event/player/PlayerJoinEvent.getPlayer:()Lorg/bukkit/entity/Player;
        //    96: lload           8
        //    98: dup2_x1        
        //    99: pop2           
        //   100: iconst_2       
        //   101: anewarray       Ljava/lang/Object;
        //   104: dup_x1         
        //   105: swap           
        //   106: iconst_1       
        //   107: swap           
        //   108: aastore        
        //   109: dup_x2         
        //   110: dup_x2         
        //   111: pop            
        //   112: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   115: iconst_0       
        //   116: swap           
        //   117: aastore        
        //   118: invokevirtual   io/github/repooper/packetevents/injector/GlobalChannelInjector.Vulcan_M:([Ljava/lang/Object;)Z
        //   121: aload           12
        //   123: ifnull          144
        //   126: goto            133
        //   129: invokestatic    io/github/repooper/packetevents/processor/BukkitEventProcessorInternal.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   132: athrow         
        //   133: ifne            147
        //   136: goto            143
        //   139: invokestatic    io/github/repooper/packetevents/processor/BukkitEventProcessorInternal.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   142: athrow         
        //   143: iconst_1       
        //   144: goto            148
        //   147: iconst_0       
        //   148: istore          15
        //   150: iload           15
        //   152: aload           12
        //   154: ifnull          223
        //   157: ifeq            205
        //   160: goto            167
        //   163: invokestatic    io/github/repooper/packetevents/processor/BukkitEventProcessorInternal.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   166: athrow         
        //   167: invokestatic    io/github/repooper/packetevents/PacketEvents.Vulcan_g:()Lio/github/repooper/packetevents/PacketEvents;
        //   170: invokevirtual   io/github/repooper/packetevents/PacketEvents.Vulcan_B:()Lio/github/repooper/packetevents/injector/GlobalChannelInjector;
        //   173: aload           13
        //   175: lload           10
        //   177: iconst_2       
        //   178: anewarray       Ljava/lang/Object;
        //   181: dup_x2         
        //   182: dup_x2         
        //   183: pop            
        //   184: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   187: iconst_1       
        //   188: swap           
        //   189: aastore        
        //   190: dup_x1         
        //   191: swap           
        //   192: iconst_0       
        //   193: swap           
        //   194: aastore        
        //   195: invokevirtual   io/github/repooper/packetevents/injector/GlobalChannelInjector.Vulcan_Z:([Ljava/lang/Object;)V
        //   198: goto            205
        //   201: invokestatic    io/github/repooper/packetevents/processor/BukkitEventProcessorInternal.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   204: athrow         
        //   205: lload           6
        //   207: iconst_1       
        //   208: anewarray       Ljava/lang/Object;
        //   211: dup_x2         
        //   212: dup_x2         
        //   213: pop            
        //   214: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   217: iconst_0       
        //   218: swap           
        //   219: aastore        
        //   220: invokestatic    io/github/repooper/packetevents/utils/versionlookup/VersionLookupUtils.Vulcan_x:([Ljava/lang/Object;)Z
        //   223: istore          16
        //   225: invokestatic    io/github/repooper/packetevents/PacketEvents.Vulcan_g:()Lio/github/repooper/packetevents/PacketEvents;
        //   228: aload           12
        //   230: ifnull          359
        //   233: invokevirtual   io/github/repooper/packetevents/PacketEvents.Vulcan_R:()Lio/github/repooper/packetevents/utils/player/PlayerUtils;
        //   236: getfield        io/github/repooper/packetevents/utils/player/PlayerUtils.loginTime:Ljava/util/Map;
        //   239: aload           13
        //   241: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //   246: invokestatic    java/lang/System.currentTimeMillis:()J
        //   249: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   252: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   257: pop            
        //   258: iload           16
        //   260: ifeq            307
        //   263: goto            270
        //   266: invokestatic    io/github/repooper/packetevents/processor/BukkitEventProcessorInternal.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   269: athrow         
        //   270: invokestatic    org/bukkit/Bukkit.getScheduler:()Lorg/bukkit/scheduler/BukkitScheduler;
        //   273: invokestatic    io/github/repooper/packetevents/PacketEvents.Vulcan_g:()Lio/github/repooper/packetevents/PacketEvents;
        //   276: invokevirtual   io/github/repooper/packetevents/PacketEvents.Vulcan_l:()Lorg/bukkit/plugin/Plugin;
        //   279: aload           13
        //   281: aload           14
        //   283: invokedynamic   BootstrapMethod #0, run:(Lorg/bukkit/entity/Player;Ljava/net/InetSocketAddress;)Ljava/lang/Runnable;
        //   288: lconst_1       
        //   289: invokeinterface org/bukkit/scheduler/BukkitScheduler.runTaskLaterAsynchronously:(Lorg/bukkit/plugin/Plugin;Ljava/lang/Runnable;J)Lorg/bukkit/scheduler/BukkitTask;
        //   294: pop            
        //   295: aload           12
        //   297: ifnonnull       360
        //   300: goto            307
        //   303: invokestatic    io/github/repooper/packetevents/processor/BukkitEventProcessorInternal.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   306: athrow         
        //   307: invokestatic    io/github/repooper/packetevents/PacketEvents.Vulcan_g:()Lio/github/repooper/packetevents/PacketEvents;
        //   310: invokevirtual   io/github/repooper/packetevents/PacketEvents.Vulcan_J:()Lio/github/repooper/packetevents/event/manager/EventManager;
        //   313: new             Lio/github/repooper/packetevents/event/impl/PostPlayerInjectEvent;
        //   316: dup            
        //   317: aload_1        
        //   318: invokevirtual   org/bukkit/event/player/PlayerJoinEvent.getPlayer:()Lorg/bukkit/entity/Player;
        //   321: iconst_0       
        //   322: invokespecial   io/github/repooper/packetevents/event/impl/PostPlayerInjectEvent.<init>:(Lorg/bukkit/entity/Player;Z)V
        //   325: lload           4
        //   327: dup2_x1        
        //   328: pop2           
        //   329: iconst_2       
        //   330: anewarray       Ljava/lang/Object;
        //   333: dup_x1         
        //   334: swap           
        //   335: iconst_1       
        //   336: swap           
        //   337: aastore        
        //   338: dup_x2         
        //   339: dup_x2         
        //   340: pop            
        //   341: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   344: iconst_0       
        //   345: swap           
        //   346: aastore        
        //   347: invokeinterface io/github/repooper/packetevents/event/manager/EventManager.Vulcan_e:([Ljava/lang/Object;)Lio/github/repooper/packetevents/event/manager/EventManager;
        //   352: goto            359
        //   355: invokestatic    io/github/repooper/packetevents/processor/BukkitEventProcessorInternal.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   358: athrow         
        //   359: pop            
        //   360: invokestatic    io/github/repooper/packetevents/PacketEvents.Vulcan_g:()Lio/github/repooper/packetevents/PacketEvents;
        //   363: invokevirtual   io/github/repooper/packetevents/PacketEvents.Vulcan_m:()Lio/github/repooper/packetevents/utils/server/ServerUtils;
        //   366: getfield        io/github/repooper/packetevents/utils/server/ServerUtils.entityCache:Ljava/util/Map;
        //   369: aload_1        
        //   370: invokevirtual   org/bukkit/event/player/PlayerJoinEvent.getPlayer:()Lorg/bukkit/entity/Player;
        //   373: invokeinterface org/bukkit/entity/Player.getEntityId:()I
        //   378: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   381: aload_1        
        //   382: invokevirtual   org/bukkit/event/player/PlayerJoinEvent.getPlayer:()Lorg/bukkit/entity/Player;
        //   385: invokeinterface java/util/Map.putIfAbsent:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   390: pop            
        //   391: invokestatic    me/frep/vulcan/spigot/check/AbstractCheck.Vulcan_U:()I
        //   394: ifne            411
        //   397: iconst_5       
        //   398: anewarray       Lme/frep/vulcan/spigot/check/AbstractCheck;
        //   401: invokestatic    io/github/repooper/packetevents/processor/PacketProcessorInternal.Vulcan_n:([Lme/frep/vulcan/spigot/check/AbstractCheck;)V
        //   404: goto            411
        //   407: invokestatic    io/github/repooper/packetevents/processor/BukkitEventProcessorInternal.a:(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
        //   410: athrow         
        //   411: return         
        //    StackMapTable: 00 17 FF 00 52 00 0A 07 00 02 07 00 5D 04 04 04 04 04 07 00 39 07 00 3B 07 00 64 00 01 07 00 15 03 6A 07 00 15 43 01 45 07 00 15 03 40 01 02 40 01 FF 00 0E 00 0B 07 00 02 07 00 5D 04 04 04 04 04 07 00 39 07 00 3B 07 00 64 01 00 01 07 00 15 03 61 07 00 15 03 51 01 FF 00 2A 00 0C 07 00 02 07 00 5D 04 04 04 04 04 07 00 39 07 00 3B 07 00 64 01 01 00 01 07 00 15 03 60 07 00 15 03 6F 07 00 15 43 07 00 B2 00 6E 07 00 15 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                        
        //  -----  -----  -----  -----  ----------------------------
        //  58     79     82     86     Ljava/lang/RuntimeException;
        //  76     126    129    133    Ljava/lang/RuntimeException;
        //  86     136    139    143    Ljava/lang/RuntimeException;
        //  150    160    163    167    Ljava/lang/RuntimeException;
        //  157    198    201    205    Ljava/lang/RuntimeException;
        //  225    263    266    270    Ljava/lang/RuntimeException;
        //  233    300    303    307    Ljava/lang/RuntimeException;
        //  270    352    355    359    Ljava/lang/RuntimeException;
        //  360    404    407    411    Ljava/lang/RuntimeException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0086:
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
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void Vulcan_o(final PlayerQuitEvent playerQuitEvent) {
        final long n = BukkitEventProcessorInternal.a ^ 0x35A186A1210FL;
        final AbstractCheck[] vulcan_W = PacketProcessorInternal.Vulcan_W();
        final Player player = playerQuitEvent.getPlayer();
        final UUID uniqueId = player.getUniqueId();
        final InetSocketAddress address = player.getAddress();
        PacketEvents.Vulcan_g().Vulcan_R().loginTime.remove(uniqueId);
        final AbstractCheck[] array = vulcan_W;
        PacketEvents.Vulcan_g().Vulcan_R().playerPingMap.remove(uniqueId);
        PacketEvents.Vulcan_g().Vulcan_R().playerSmoothedPingMap.remove(uniqueId);
        PacketEvents.Vulcan_g().Vulcan_R().clientVersionsMap.remove(address);
        PacketEvents.Vulcan_g().Vulcan_R().tempClientVersionMap.remove(address);
        PacketEvents.Vulcan_g().Vulcan_R().keepAliveMap.remove(uniqueId);
        PacketEvents.Vulcan_g().Vulcan_R().channels.remove(player.getName());
        PacketEvents.Vulcan_g().Vulcan_m().entityCache.remove(playerQuitEvent.getPlayer().getEntityId());
        if (array == null) {
            int vulcan_K = AbstractCheck.Vulcan_K();
            AbstractCheck.Vulcan_y(++vulcan_K);
        }
    }
    
    @EventHandler
    public void Vulcan_B(final EntitySpawnEvent entitySpawnEvent) {
        final Entity entity = entitySpawnEvent.getEntity();
        PacketEvents.Vulcan_g().Vulcan_m().entityCache.putIfAbsent(entity.getEntityId(), entity);
    }
    
    @EventHandler
    public void Vulcan_H(final EntityDeathEvent entityDeathEvent) {
        PacketEvents.Vulcan_g().Vulcan_m().entityCache.remove(entityDeathEvent.getEntity().getEntityId());
    }
    
    private static void lambda$onJoin$0(final Player player, final InetSocketAddress inetSocketAddress) {
        final long n = BukkitEventProcessorInternal.a ^ 0x1899A5DACB65L;
        final long l = n ^ 0xD5A55690223L;
        final long i = n ^ 0x1434785E0EA7L;
        try {
            PacketEvents.Vulcan_g().Vulcan_R().clientVersionsMap.put(inetSocketAddress, ClientVersion.Vulcan_H(VersionLookupUtils.Vulcan_E(new Object[] { player, i })));
        }
        catch (final Exception ex) {}
        PacketEvents.Vulcan_g().Vulcan_J().Vulcan_e(new Object[] { l, new PostPlayerInjectEvent(player, true) });
    }
    
    static {
        a = Vulcan_a.a(-4842929955024912545L, 7701586254751818938L, MethodHandles.lookup().lookupClass()).a(252975777223555L);
    }
    
    private static RuntimeException a(final RuntimeException ex) {
        return ex;
    }
}
