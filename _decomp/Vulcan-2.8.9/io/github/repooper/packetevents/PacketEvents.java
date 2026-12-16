// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import io.github.repooper.packetevents.event.impl.PostPlayerInjectEvent;
import java.util.Iterator;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import io.github.repooper.packetevents.bstats.Metrics$CustomChart;
import java.util.concurrent.Callable;
import io.github.repooper.packetevents.bstats.Metrics$SimplePie;
import io.github.repooper.packetevents.bstats.Metrics;
import org.bukkit.plugin.java.JavaPlugin;
import io.github.repooper.packetevents.exceptions.PacketEventsLoadFailureException;
import java.util.concurrent.ExecutorService;
import me.frep.vulcan.spigot.check.AbstractCheck;
import io.github.repooper.packetevents.event.manager.PEEventManager;
import io.github.repooper.packetevents.updatechecker.UpdateChecker;
import io.github.repooper.packetevents.utils.netty.bytebuf.ByteBufUtil;
import io.github.repooper.packetevents.settings.PacketEventsSettings;
import java.util.concurrent.atomic.AtomicBoolean;
import io.github.repooper.packetevents.injector.GlobalChannelInjector;
import io.github.repooper.packetevents.processor.BukkitEventProcessorInternal;
import io.github.repooper.packetevents.processor.PacketProcessorInternal;
import io.github.repooper.packetevents.utils.server.ServerUtils;
import io.github.repooper.packetevents.utils.player.PlayerUtils;
import io.github.repooper.packetevents.utils.version.PEVersion;
import org.bukkit.plugin.Plugin;
import io.github.repooper.packetevents.event.manager.EventManager;
import org.bukkit.event.Listener;

public final class PacketEvents implements Listener, EventManager
{
    private static PacketEvents instance;
    private static Plugin plugin;
    private final PEVersion version;
    private final EventManager eventManager;
    private final PlayerUtils playerUtils;
    private final ServerUtils serverUtils;
    private final PacketProcessorInternal packetProcessorInternal;
    private final BukkitEventProcessorInternal bukkitEventProcessorInternal;
    private final GlobalChannelInjector injector;
    private final AtomicBoolean injectorReady;
    private String handlerName;
    private PacketEventsSettings settings;
    private ByteBufUtil byteBufUtil;
    private UpdateChecker updateChecker;
    private volatile boolean loading;
    private volatile boolean loaded;
    private boolean initialized;
    private boolean initializing;
    private boolean terminating;
    private boolean lateBind;
    private static String[] Vulcan_J;
    private static final long a;
    
    public PacketEvents() {
        final long n = PacketEvents.a ^ 0x31CCC3E55775L;
        this.version = new PEVersion(new int[] { 1, 8, 4 });
        final String[] vulcan_a = Vulcan_a();
        this.eventManager = new PEEventManager();
        this.playerUtils = new PlayerUtils();
        final String[] array = vulcan_a;
        this.serverUtils = new ServerUtils();
        this.packetProcessorInternal = new PacketProcessorInternal();
        this.bukkitEventProcessorInternal = new BukkitEventProcessorInternal();
        this.injector = new GlobalChannelInjector();
        this.injectorReady = new AtomicBoolean();
        this.settings = new PacketEventsSettings();
        this.lateBind = false;
        if (array != null) {
            int vulcan_U = AbstractCheck.Vulcan_U();
            AbstractCheck.Vulcan_y(++vulcan_U);
        }
    }
    
    public static PacketEvents Vulcan_O(final Plugin p0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          140060058834340
        //     6: lxor           
        //     7: lstore_1       
        //     8: invokestatic    io/github/repooper/packetevents/PacketEvents.Vulcan_a:()[Ljava/lang/String;
        //    11: astore_3       
        //    12: invokestatic    org/bukkit/Bukkit.isPrimaryThread:()Z
        //    15: aload_3        
        //    16: ifnonnull       57
        //    19: ifeq            117
        //    22: goto            29
        //    25: invokestatic    io/github/repooper/packetevents/PacketEvents.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    28: athrow         
        //    29: invokestatic    org/bukkit/Bukkit.getServicesManager:()Lorg/bukkit/plugin/ServicesManager;
        //    32: ldc             Lio/github/repooper/packetevents/PacketEvents;.class
        //    34: aload_3        
        //    35: ifnonnull       104
        //    38: goto            45
        //    41: invokestatic    io/github/repooper/packetevents/PacketEvents.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    44: athrow         
        //    45: invokeinterface org/bukkit/plugin/ServicesManager.isProvidedFor:(Ljava/lang/Class;)Z
        //    50: goto            57
        //    53: invokestatic    io/github/repooper/packetevents/PacketEvents.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    56: athrow         
        //    57: ifne            99
        //    60: new             Lio/github/repooper/packetevents/PacketEvents;
        //    63: dup            
        //    64: invokespecial   io/github/repooper/packetevents/PacketEvents.<init>:()V
        //    67: putstatic       io/github/repooper/packetevents/PacketEvents.instance:Lio/github/repooper/packetevents/PacketEvents;
        //    70: invokestatic    org/bukkit/Bukkit.getServicesManager:()Lorg/bukkit/plugin/ServicesManager;
        //    73: ldc             Lio/github/repooper/packetevents/PacketEvents;.class
        //    75: getstatic       io/github/repooper/packetevents/PacketEvents.instance:Lio/github/repooper/packetevents/PacketEvents;
        //    78: aload_0        
        //    79: getstatic       org/bukkit/plugin/ServicePriority.Normal:Lorg/bukkit/plugin/ServicePriority;
        //    82: invokeinterface org/bukkit/plugin/ServicesManager.register:(Ljava/lang/Class;Ljava/lang/Object;Lorg/bukkit/plugin/Plugin;Lorg/bukkit/plugin/ServicePriority;)V
        //    87: aload_0        
        //    88: putstatic       io/github/repooper/packetevents/PacketEvents.plugin:Lorg/bukkit/plugin/Plugin;
        //    91: getstatic       io/github/repooper/packetevents/PacketEvents.instance:Lio/github/repooper/packetevents/PacketEvents;
        //    94: areturn        
        //    95: invokestatic    io/github/repooper/packetevents/PacketEvents.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    98: athrow         
        //    99: invokestatic    org/bukkit/Bukkit.getServicesManager:()Lorg/bukkit/plugin/ServicesManager;
        //   102: ldc             Lio/github/repooper/packetevents/PacketEvents;.class
        //   104: invokeinterface org/bukkit/plugin/ServicesManager.load:(Ljava/lang/Class;)Ljava/lang/Object;
        //   109: checkcast       Lio/github/repooper/packetevents/PacketEvents;
        //   112: dup            
        //   113: putstatic       io/github/repooper/packetevents/PacketEvents.instance:Lio/github/repooper/packetevents/PacketEvents;
        //   116: areturn        
        //   117: getstatic       io/github/repooper/packetevents/PacketEvents.instance:Lio/github/repooper/packetevents/PacketEvents;
        //   120: aload_3        
        //   121: ifnonnull       158
        //   124: ifnonnull       155
        //   127: goto            134
        //   130: invokestatic    io/github/repooper/packetevents/PacketEvents.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   133: athrow         
        //   134: aload_0        
        //   135: putstatic       io/github/repooper/packetevents/PacketEvents.plugin:Lorg/bukkit/plugin/Plugin;
        //   138: new             Lio/github/repooper/packetevents/PacketEvents;
        //   141: dup            
        //   142: invokespecial   io/github/repooper/packetevents/PacketEvents.<init>:()V
        //   145: putstatic       io/github/repooper/packetevents/PacketEvents.instance:Lio/github/repooper/packetevents/PacketEvents;
        //   148: goto            155
        //   151: invokestatic    io/github/repooper/packetevents/PacketEvents.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   154: athrow         
        //   155: getstatic       io/github/repooper/packetevents/PacketEvents.instance:Lio/github/repooper/packetevents/PacketEvents;
        //   158: areturn        
        //    StackMapTable: 00 0F FF 00 19 00 03 07 00 86 04 07 00 78 00 01 07 00 7C 03 4B 07 00 7C FF 00 03 00 03 07 00 86 04 07 00 78 00 02 07 00 8F 07 00 91 47 07 00 7C 43 01 65 07 00 7C 03 FF 00 04 00 03 07 00 86 04 07 00 78 00 02 07 00 8F 07 00 91 0C 4C 07 00 7C 03 50 07 00 7C 03 42 07 00 02
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                                                         
        //  -----  -----  -----  -----  -----------------------------------------------------------------------------
        //  12     22     25     29     Lio/github/repooper/packetevents/exceptions/PacketEventsLoadFailureException;
        //  19     38     41     45     Lio/github/repooper/packetevents/exceptions/PacketEventsLoadFailureException;
        //  29     50     53     57     Lio/github/repooper/packetevents/exceptions/PacketEventsLoadFailureException;
        //  57     95     95     99     Lio/github/repooper/packetevents/exceptions/PacketEventsLoadFailureException;
        //  117    127    130    134    Lio/github/repooper/packetevents/exceptions/PacketEventsLoadFailureException;
        //  124    148    151    155    Lio/github/repooper/packetevents/exceptions/PacketEventsLoadFailureException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0029:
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
    
    public static PacketEvents Vulcan_g() {
        return PacketEvents.instance;
    }
    
    @Deprecated
    public static PacketEvents Vulcan_t() {
        return PacketEvents.instance;
    }
    
    public void Vulcan_M() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          30007185271404
        //     6: lxor           
        //     7: lstore_1       
        //     8: lload_1        
        //     9: dup2           
        //    10: ldc2_w          2837743344261
        //    13: lxor           
        //    14: lstore_3       
        //    15: dup2           
        //    16: ldc2_w          104077095383854
        //    19: lxor           
        //    20: lstore          5
        //    22: dup2           
        //    23: ldc2_w          33488047572242
        //    26: lxor           
        //    27: lstore          7
        //    29: dup2           
        //    30: ldc2_w          86337002635909
        //    33: lxor           
        //    34: lstore          9
        //    36: dup2           
        //    37: ldc2_w          131931547915895
        //    40: lxor           
        //    41: lstore          11
        //    43: dup2           
        //    44: ldc2_w          99669222487820
        //    47: lxor           
        //    48: lstore          13
        //    50: dup2           
        //    51: ldc2_w          103807270049513
        //    54: lxor           
        //    55: lstore          15
        //    57: pop2           
        //    58: invokestatic    io/github/repooper/packetevents/PacketEvents.Vulcan_a:()[Ljava/lang/String;
        //    61: astore          17
        //    63: aload_0        
        //    64: getfield        io/github/repooper/packetevents/PacketEvents.loaded:Z
        //    67: aload           17
        //    69: ifnonnull       105
        //    72: ifne            597
        //    75: goto            82
        //    78: invokestatic    io/github/repooper/packetevents/PacketEvents.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    81: athrow         
        //    82: aload_0        
        //    83: aload           17
        //    85: ifnonnull       109
        //    88: goto            95
        //    91: invokestatic    io/github/repooper/packetevents/PacketEvents.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    94: athrow         
        //    95: getfield        io/github/repooper/packetevents/PacketEvents.loading:Z
        //    98: goto            105
        //   101: invokestatic    io/github/repooper/packetevents/PacketEvents.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   104: athrow         
        //   105: ifne            597
        //   108: aload_0        
        //   109: iconst_1       
        //   110: putfield        io/github/repooper/packetevents/PacketEvents.loading:Z
        //   113: invokestatic    io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_V:()Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   116: astore          18
        //   118: aload           18
        //   120: putstatic       io/github/repooper/packetevents/packetwrappers/WrappedPacket.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   123: aload           18
        //   125: putstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   128: aload           18
        //   130: putstatic       io/github/repooper/packetevents/utils/entityfinder/EntityFinderUtils.version:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   133: aload_0        
        //   134: new             Ljava/lang/StringBuilder;
        //   137: dup            
        //   138: invokespecial   java/lang/StringBuilder.<init>:()V
        //   141: ldc             "pe-"
        //   143: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   146: getstatic       io/github/repooper/packetevents/PacketEvents.plugin:Lorg/bukkit/plugin/Plugin;
        //   149: invokeinterface org/bukkit/plugin/Plugin.getName:()Ljava/lang/String;
        //   154: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   157: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   160: putfield        io/github/repooper/packetevents/PacketEvents.handlerName:Ljava/lang/String;
        //   163: lload           9
        //   165: iconst_1       
        //   166: anewarray       Ljava/lang/Object;
        //   169: dup_x2         
        //   170: dup_x2         
        //   171: pop            
        //   172: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   175: iconst_0       
        //   176: swap           
        //   177: aastore        
        //   178: invokestatic    io/github/repooper/packetevents/utils/nms/NMSUtils.Vulcan_O:([Ljava/lang/Object;)V
        //   181: lload_3        
        //   182: iconst_1       
        //   183: anewarray       Ljava/lang/Object;
        //   186: dup_x2         
        //   187: dup_x2         
        //   188: pop            
        //   189: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   192: iconst_0       
        //   193: swap           
        //   194: aastore        
        //   195: invokestatic    io/github/repooper/packetevents/packettype/PacketTypeClasses.Vulcan_h:([Ljava/lang/Object;)V
        //   198: lload           11
        //   200: iconst_1       
        //   201: anewarray       Ljava/lang/Object;
        //   204: dup_x2         
        //   205: dup_x2         
        //   206: pop            
        //   207: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   210: iconst_0       
        //   211: swap           
        //   212: aastore        
        //   213: invokestatic    io/github/repooper/packetevents/packettype/PacketType.Vulcan_q:([Ljava/lang/Object;)V
        //   216: lload           5
        //   218: iconst_1       
        //   219: anewarray       Ljava/lang/Object;
        //   222: dup_x2         
        //   223: dup_x2         
        //   224: pop            
        //   225: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   228: iconst_0       
        //   229: swap           
        //   230: aastore        
        //   231: invokestatic    io/github/repooper/packetevents/utils/entityfinder/EntityFinderUtils.Vulcan_B:([Ljava/lang/Object;)V
        //   234: aload_0        
        //   235: invokevirtual   io/github/repooper/packetevents/PacketEvents.Vulcan_m:()Lio/github/repooper/packetevents/utils/server/ServerUtils;
        //   238: lload           13
        //   240: iconst_1       
        //   241: anewarray       Ljava/lang/Object;
        //   244: dup_x2         
        //   245: dup_x2         
        //   246: pop            
        //   247: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   250: iconst_0       
        //   251: swap           
        //   252: aastore        
        //   253: invokestatic    io/github/repooper/packetevents/utils/guava/GuavaUtils.Vulcan_O:([Ljava/lang/Object;)Ljava/util/concurrent/ConcurrentMap;
        //   256: putfield        io/github/repooper/packetevents/utils/server/ServerUtils.entityCache:Ljava/util/Map;
        //   259: aload           17
        //   261: ifnonnull       380
        //   264: aload           18
        //   266: getstatic       io/github/repooper/packetevents/utils/server/ServerVersion.v_1_9:Lio/github/repooper/packetevents/utils/server/ServerVersion;
        //   269: invokevirtual   io/github/repooper/packetevents/utils/server/ServerVersion.Vulcan_i:(Lio/github/repooper/packetevents/utils/server/ServerVersion;)Z
        //   272: ifeq            338
        //   275: invokestatic    io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment$EquipmentSlot.values:()[Lio/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment$EquipmentSlot;
        //   278: astore          19
        //   280: aload           19
        //   282: arraylength    
        //   283: istore          20
        //   285: iconst_0       
        //   286: istore          21
        //   288: iload           21
        //   290: iload           20
        //   292: if_icmpge       333
        //   295: aload           19
        //   297: iload           21
        //   299: aaload         
        //   300: astore          22
        //   302: aload           22
        //   304: aload           22
        //   306: invokevirtual   io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment$EquipmentSlot.ordinal:()I
        //   309: i2b            
        //   310: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment$EquipmentSlot.id:B
        //   313: iinc            21, 1
        //   316: aload           17
        //   318: ifnonnull       387
        //   321: aload           17
        //   323: ifnull          288
        //   326: goto            333
        //   329: invokestatic    io/github/repooper/packetevents/PacketEvents.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   332: athrow         
        //   333: aload           17
        //   335: ifnull          387
        //   338: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment$EquipmentSlot.MAINHAND:Lio/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment$EquipmentSlot;
        //   341: iconst_0       
        //   342: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment$EquipmentSlot.id:B
        //   345: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment$EquipmentSlot.OFFHAND:Lio/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment$EquipmentSlot;
        //   348: iconst_m1      
        //   349: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment$EquipmentSlot.id:B
        //   352: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment$EquipmentSlot.BOOTS:Lio/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment$EquipmentSlot;
        //   355: iconst_1       
        //   356: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment$EquipmentSlot.id:B
        //   359: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment$EquipmentSlot.LEGGINGS:Lio/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment$EquipmentSlot;
        //   362: iconst_2       
        //   363: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment$EquipmentSlot.id:B
        //   366: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment$EquipmentSlot.CHESTPLATE:Lio/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment$EquipmentSlot;
        //   369: iconst_3       
        //   370: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment$EquipmentSlot.id:B
        //   373: goto            380
        //   376: invokestatic    io/github/repooper/packetevents/PacketEvents.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   379: athrow         
        //   380: getstatic       io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment$EquipmentSlot.HELMET:Lio/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment$EquipmentSlot;
        //   383: iconst_4       
        //   384: putfield        io/github/repooper/packetevents/packetwrappers/play/out/entityequipment/WrappedPacketOutEntityEquipment$EquipmentSlot.id:B
        //   387: goto            407
        //   390: astore          19
        //   392: aload_0        
        //   393: iconst_0       
        //   394: putfield        io/github/repooper/packetevents/PacketEvents.loading:Z
        //   397: new             Lio/github/repooper/packetevents/exceptions/PacketEventsLoadFailureException;
        //   400: dup            
        //   401: aload           19
        //   403: invokespecial   io/github/repooper/packetevents/exceptions/PacketEventsLoadFailureException.<init>:(Ljava/lang/Throwable;)V
        //   406: athrow         
        //   407: aload_0        
        //   408: getstatic       io/github/repooper/packetevents/utils/nms/NMSUtils.legacyNettyImportMode:Z
        //   411: ifeq            428
        //   414: new             Lio/github/repooper/packetevents/utils/netty/bytebuf/ByteBufUtil_7;
        //   417: dup            
        //   418: invokespecial   io/github/repooper/packetevents/utils/netty/bytebuf/ByteBufUtil_7.<init>:()V
        //   421: goto            435
        //   424: invokestatic    io/github/repooper/packetevents/PacketEvents.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   427: athrow         
        //   428: new             Lio/github/repooper/packetevents/utils/netty/bytebuf/ByteBufUtil_8;
        //   431: dup            
        //   432: invokespecial   io/github/repooper/packetevents/utils/netty/bytebuf/ByteBufUtil_8.<init>:()V
        //   435: putfield        io/github/repooper/packetevents/PacketEvents.byteBufUtil:Lio/github/repooper/packetevents/utils/netty/bytebuf/ByteBufUtil;
        //   438: aload_0        
        //   439: new             Lio/github/repooper/packetevents/updatechecker/UpdateChecker;
        //   442: dup            
        //   443: invokespecial   io/github/repooper/packetevents/updatechecker/UpdateChecker.<init>:()V
        //   446: putfield        io/github/repooper/packetevents/PacketEvents.updateChecker:Lio/github/repooper/packetevents/updatechecker/UpdateChecker;
        //   449: aload_0        
        //   450: aload           17
        //   452: ifnonnull       593
        //   455: getfield        io/github/repooper/packetevents/PacketEvents.injectorReady:Ljava/util/concurrent/atomic/AtomicBoolean;
        //   458: invokevirtual   java/util/concurrent/atomic/AtomicBoolean.get:()Z
        //   461: ifne            587
        //   464: goto            471
        //   467: invokestatic    io/github/repooper/packetevents/PacketEvents.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   470: athrow         
        //   471: aload_0        
        //   472: getfield        io/github/repooper/packetevents/PacketEvents.injector:Lio/github/repooper/packetevents/injector/GlobalChannelInjector;
        //   475: lload           15
        //   477: iconst_1       
        //   478: anewarray       Ljava/lang/Object;
        //   481: dup_x2         
        //   482: dup_x2         
        //   483: pop            
        //   484: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   487: iconst_0       
        //   488: swap           
        //   489: aastore        
        //   490: invokevirtual   io/github/repooper/packetevents/injector/GlobalChannelInjector.Vulcan_h:([Ljava/lang/Object;)V
        //   493: aload_0        
        //   494: aload_0        
        //   495: getfield        io/github/repooper/packetevents/PacketEvents.injector:Lio/github/repooper/packetevents/injector/GlobalChannelInjector;
        //   498: lload           7
        //   500: iconst_1       
        //   501: anewarray       Ljava/lang/Object;
        //   504: dup_x2         
        //   505: dup_x2         
        //   506: pop            
        //   507: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   510: iconst_0       
        //   511: swap           
        //   512: aastore        
        //   513: invokevirtual   io/github/repooper/packetevents/injector/GlobalChannelInjector.Vulcan_T:([Ljava/lang/Object;)Z
        //   516: aload           17
        //   518: ifnonnull       539
        //   521: goto            528
        //   524: invokestatic    io/github/repooper/packetevents/PacketEvents.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   527: athrow         
        //   528: ifne            542
        //   531: goto            538
        //   534: invokestatic    io/github/repooper/packetevents/PacketEvents.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   537: athrow         
        //   538: iconst_1       
        //   539: goto            543
        //   542: iconst_0       
        //   543: putfield        io/github/repooper/packetevents/PacketEvents.lateBind:Z
        //   546: aload_0        
        //   547: aload           17
        //   549: ifnonnull       580
        //   552: getfield        io/github/repooper/packetevents/PacketEvents.lateBind:Z
        //   555: ifne            579
        //   558: goto            565
        //   561: invokestatic    io/github/repooper/packetevents/PacketEvents.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   564: athrow         
        //   565: aload_0        
        //   566: getfield        io/github/repooper/packetevents/PacketEvents.injector:Lio/github/repooper/packetevents/injector/GlobalChannelInjector;
        //   569: invokevirtual   io/github/repooper/packetevents/injector/GlobalChannelInjector.Vulcan_g:()V
        //   572: goto            579
        //   575: invokestatic    io/github/repooper/packetevents/PacketEvents.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   578: athrow         
        //   579: aload_0        
        //   580: getfield        io/github/repooper/packetevents/PacketEvents.injectorReady:Ljava/util/concurrent/atomic/AtomicBoolean;
        //   583: iconst_1       
        //   584: invokevirtual   java/util/concurrent/atomic/AtomicBoolean.set:(Z)V
        //   587: aload_0        
        //   588: iconst_1       
        //   589: putfield        io/github/repooper/packetevents/PacketEvents.loaded:Z
        //   592: aload_0        
        //   593: iconst_0       
        //   594: putfield        io/github/repooper/packetevents/PacketEvents.loading:Z
        //   597: return         
        //    StackMapTable: 00 24 FF 00 4E 00 0A 07 00 02 04 04 04 04 04 04 04 04 07 00 78 00 01 07 00 AF 03 48 07 00 AF 43 07 00 02 45 07 00 AF 43 01 43 07 00 02 FF 00 B2 00 0E 07 00 02 04 04 04 04 04 04 04 04 07 00 78 07 00 C5 07 01 18 01 01 00 00 FF 00 28 00 0F 07 00 02 04 04 04 04 04 04 04 04 07 00 78 07 00 C5 07 01 18 01 01 07 01 12 00 01 07 00 AF FA 00 03 F8 00 04 65 07 00 AF 03 06 42 07 00 AF 10 50 07 00 AF 43 07 00 02 FF 00 06 00 0B 07 00 02 04 04 04 04 04 04 04 04 07 00 78 07 00 C5 00 02 07 00 02 07 01 40 5F 07 00 AF 03 74 07 00 AF FF 00 03 00 0B 07 00 02 04 04 04 04 04 04 04 04 07 00 78 07 00 C5 00 02 07 00 02 01 45 07 00 AF 43 07 00 02 FF 00 00 00 0B 07 00 02 04 04 04 04 04 04 04 04 07 00 78 07 00 C5 00 02 07 00 02 01 42 07 00 02 FF 00 00 00 0B 07 00 02 04 04 04 04 04 04 04 04 07 00 78 07 00 C5 00 02 07 00 02 01 51 07 00 AF 03 49 07 00 AF 03 40 07 00 02 06 45 07 00 02 FA 00 03
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  333    373    376    380    Ljava/lang/Exception;
        //  302    326    329    333    Ljava/lang/Exception;
        //  82     98     101    105    Ljava/lang/Exception;
        //  72     88     91     95     Ljava/lang/Exception;
        //  63     75     78     82     Ljava/lang/Exception;
        //  163    387    390    407    Ljava/lang/Exception;
        //  407    424    424    428    Ljava/lang/Exception;
        //  435    464    467    471    Ljava/lang/Exception;
        //  455    521    524    528    Ljava/lang/Exception;
        //  471    531    534    538    Ljava/lang/Exception;
        //  543    558    561    565    Ljava/lang/Exception;
        //  552    572    575    579    Ljava/lang/Exception;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0082:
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
    
    @Deprecated
    public void Vulcan_z() {
        new Thread(this::Vulcan_M).start();
    }
    
    @Deprecated
    public void Vulcan_Y(final ExecutorService executorService) {
        executorService.execute(this::Vulcan_M);
    }
    
    public void Vulcan_b(final PacketEventsSettings settings) {
        this.settings = settings;
    }
    
    public void Vulcan_Z() {
        this.Vulcan_E(this.Vulcan_S());
    }
    
    public void Vulcan_E(final PacketEventsSettings settings) {
        final long n = PacketEvents.a ^ 0x68ADBCEF6E50L;
        final String[] vulcan_a = Vulcan_a();
        this.Vulcan_M();
        final String[] array = vulcan_a;
        while (true) {
            boolean b4 = false;
            Label_0201: {
                Label_0139: {
                    Label_0117: {
                        boolean b3 = false;
                        Label_0102: {
                            Label_0062: {
                                boolean b2 = false;
                                Label_0047: {
                                    Label_0036: {
                                        boolean b;
                                        try {
                                            final boolean vulcan_F;
                                            b = (b2 = (b3 = (vulcan_F = (b4 = this.initialized))));
                                            if (array != null) {
                                                break Label_0047;
                                            }
                                            if (!b) {
                                                break Label_0036;
                                            }
                                            return;
                                        }
                                        catch (final PacketEventsLoadFailureException ex) {
                                            throw a(ex);
                                        }
                                        try {
                                            if (b) {
                                                return;
                                            }
                                            final boolean vulcan_F;
                                            b3 = (b2 = (vulcan_F = (b4 = this.initializing)));
                                        }
                                        catch (final PacketEventsLoadFailureException ex2) {
                                            throw a(ex2);
                                        }
                                    }
                                    try {
                                        if (array != null) {
                                            break Label_0102;
                                        }
                                        if (!b2) {
                                            break Label_0062;
                                        }
                                        return;
                                    }
                                    catch (final PacketEventsLoadFailureException ex3) {
                                        throw a(ex3);
                                    }
                                }
                                try {
                                    if (b2) {
                                        return;
                                    }
                                    this.initializing = true;
                                    (this.settings = settings).Vulcan_z(new Object[0]);
                                    final boolean vulcan_F = b3 = (b4 = this.settings.Vulcan_w(new Object[0]));
                                }
                                catch (final PacketEventsLoadFailureException ex4) {
                                    throw a(ex4);
                                }
                            }
                            try {
                                if (array != null) {
                                    break Label_0139;
                                }
                                if (b3) {
                                    break Label_0117;
                                }
                                break Label_0117;
                            }
                            catch (final PacketEventsLoadFailureException ex5) {
                                throw a(ex5);
                            }
                        }
                        try {
                            if (b3) {
                                this.Vulcan_f();
                            }
                        }
                        catch (final PacketEventsLoadFailureException ex6) {
                            throw a(ex6);
                        }
                    }
                    boolean vulcan_F;
                    b4 = (vulcan_F = this.settings.Vulcan_F(new Object[0]));
                    try {
                        if (array != null) {
                            break Label_0201;
                        }
                        if (!vulcan_F) {
                            break Label_0194;
                        }
                    }
                    catch (final PacketEventsLoadFailureException ex7) {
                        throw a(ex7);
                    }
                }
                new Metrics((JavaPlugin)this.Vulcan_l(), 11327).addCustomChart(new Metrics$SimplePie("packetevents_version", this::lambda$init$0));
                b4 = this.injectorReady.get();
            }
            if (!b4) {
                continue;
            }
            break;
        }
        final Runnable runnable = this::lambda$init$1;
        Label_0286: {
            Label_0234: {
                boolean lateBind;
                try {
                    lateBind = this.lateBind;
                    if (array != null) {
                        break Label_0286;
                    }
                    if (lateBind) {
                        break Label_0234;
                    }
                    break Label_0286;
                }
                catch (final PacketEventsLoadFailureException ex8) {
                    throw a(ex8);
                }
                try {
                    if (!lateBind) {
                        break Label_0286;
                    }
                    Bukkit.getScheduler().scheduleSyncDelayedTask(PacketEvents.plugin, this.injector::Vulcan_g);
                    Bukkit.getScheduler().scheduleSyncDelayedTask(PacketEvents.plugin, runnable);
                }
                catch (final PacketEventsLoadFailureException ex9) {
                    throw a(ex9);
                }
            }
            try {
                if (array != null) {
                    runnable.run();
                }
            }
            catch (final PacketEventsLoadFailureException ex10) {
                throw a(ex10);
            }
        }
        this.initialized = true;
        this.initializing = false;
    }
    
    @Deprecated
    public void Vulcan_R(final Plugin plugin) {
        this.Vulcan_J(plugin, this.settings);
    }
    
    @Deprecated
    public void Vulcan_J(final Plugin plugin, final PacketEventsSettings packetEventsSettings) {
        this.Vulcan_E(packetEventsSettings);
    }
    
    public void Vulcan_L() {
        final long n = PacketEvents.a ^ 0x79B264680003L;
        final long l = n ^ 0xC1EED5E2AB9L;
        final long n2 = n ^ 0x4F184F534980L;
        final int i = (int)(n2 >>> 32);
        final int n3 = (int)(n2 << 32 >>> 48);
        final int n4 = (int)(n2 << 48 >>> 48);
        final String[] vulcan_a = Vulcan_a();
        boolean b2 = false;
        Label_0073: {
            boolean b;
            try {
                b = (b2 = this.initialized);
                if (vulcan_a != null) {
                    break Label_0073;
                }
                if (b) {
                    break Label_0073;
                }
                return;
            }
            catch (final PacketEventsLoadFailureException ex) {
                throw a(ex);
            }
            try {
                if (!b) {
                    return;
                }
                b2 = this.terminating;
            }
            catch (final PacketEventsLoadFailureException ex2) {
                throw a(ex2);
            }
        }
        if (!b2) {
        Label_0226:
            while (true) {
                for (final Player player : Bukkit.getOnlinePlayers()) {
                    try {
                        this.injector.Vulcan_R(new Object[] { player, l });
                        if (vulcan_a != null) {
                            break Label_0226;
                        }
                        if (vulcan_a == null) {
                            continue;
                        }
                    }
                    catch (final PacketEventsLoadFailureException ex3) {
                        throw a(ex3);
                    }
                    break;
                    this.terminating = false;
                    return;
                }
                this.injector.Vulcan_n(new Object[] { i, (int)(char)n3, (int)(short)n4 });
                this.Vulcan_J().Vulcan_O(new Object[0]);
                this.initialized = false;
                continue Label_0226;
            }
        }
    }
    
    @Deprecated
    public void Vulcan_J() {
        this.Vulcan_L();
    }
    
    public boolean Vulcan_f() {
        return this.loading;
    }
    
    public boolean Vulcan_U() {
        return this.loaded;
    }
    
    public boolean Vulcan_K() {
        return this.terminating;
    }
    
    @Deprecated
    public boolean Vulcan_F() {
        return this.Vulcan_K();
    }
    
    public boolean Vulcan_O() {
        return this.initializing;
    }
    
    public boolean Vulcan_j() {
        return this.initialized;
    }
    
    public Plugin Vulcan_l() {
        return PacketEvents.plugin;
    }
    
    public GlobalChannelInjector Vulcan_B() {
        return this.injector;
    }
    
    public PacketProcessorInternal Vulcan_b() {
        return this.packetProcessorInternal;
    }
    
    public String Vulcan_W() {
        return this.handlerName;
    }
    
    public PacketEventsSettings Vulcan_S() {
        return this.settings;
    }
    
    public PEVersion Vulcan_Q() {
        return this.version;
    }
    
    public EventManager Vulcan_J() {
        return this.eventManager;
    }
    
    public PlayerUtils Vulcan_R() {
        return this.playerUtils;
    }
    
    public ServerUtils Vulcan_m() {
        return this.serverUtils;
    }
    
    public ByteBufUtil Vulcan_v() {
        return this.byteBufUtil;
    }
    
    public UpdateChecker Vulcan_T() {
        return this.updateChecker;
    }
    
    private void Vulcan_f() {
        final long n = PacketEvents.a ^ 0x2DABF5C7D595L;
        final String[] vulcan_a = Vulcan_a();
        Label_0048: {
            PacketEvents packetEvents = null;
            Label_0030: {
                try {
                    packetEvents = this;
                    if (vulcan_a != null) {
                        break Label_0030;
                    }
                    final UpdateChecker updateChecker = this.updateChecker;
                    if (updateChecker == null) {
                        break Label_0030;
                    }
                    break Label_0048;
                }
                catch (final PacketEventsLoadFailureException ex) {
                    throw a(ex);
                }
                try {
                    final UpdateChecker updateChecker = this.updateChecker;
                    if (updateChecker != null) {
                        break Label_0048;
                    }
                    packetEvents = this;
                }
                catch (final PacketEventsLoadFailureException ex2) {
                    throw a(ex2);
                }
            }
            packetEvents.updateChecker = new UpdateChecker();
        }
        new Thread(this::lambda$handleUpdateCheck$2, "packetevents-update-check-thread").start();
    }
    
    private void lambda$handleUpdateCheck$2() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc2_w          92561200698697
        //     6: lxor           
        //     7: lstore_1       
        //     8: lload_1        
        //     9: dup2           
        //    10: ldc2_w          33630286935515
        //    13: lxor           
        //    14: lstore_3       
        //    15: pop2           
        //    16: invokestatic    io/github/repooper/packetevents/PacketEvents.Vulcan_a:()[Ljava/lang/String;
        //    19: aload_0        
        //    20: invokevirtual   io/github/repooper/packetevents/PacketEvents.Vulcan_l:()Lorg/bukkit/plugin/Plugin;
        //    23: invokeinterface org/bukkit/plugin/Plugin.getLogger:()Ljava/util/logging/Logger;
        //    28: ldc_w           "[packetevents] Checking for an update, please wait..."
        //    31: invokevirtual   java/util/logging/Logger.info:(Ljava/lang/String;)V
        //    34: astore          5
        //    36: aload_0        
        //    37: getfield        io/github/repooper/packetevents/PacketEvents.updateChecker:Lio/github/repooper/packetevents/updatechecker/UpdateChecker;
        //    40: lload_3        
        //    41: iconst_1       
        //    42: anewarray       Ljava/lang/Object;
        //    45: dup_x2         
        //    46: dup_x2         
        //    47: pop            
        //    48: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //    51: iconst_0       
        //    52: swap           
        //    53: aastore        
        //    54: invokevirtual   io/github/repooper/packetevents/updatechecker/UpdateChecker.Vulcan_s:([Ljava/lang/Object;)Lio/github/repooper/packetevents/updatechecker/UpdateChecker$UpdateCheckerStatus;
        //    57: astore          6
        //    59: iconst_5       
        //    60: istore          7
        //    62: iconst_5       
        //    63: istore          8
        //    65: iconst_0       
        //    66: istore          9
        //    68: iload           9
        //    70: iload           8
        //    72: if_icmpge       250
        //    75: aload           6
        //    77: getstatic       io/github/repooper/packetevents/updatechecker/UpdateChecker$UpdateCheckerStatus.FAILED:Lio/github/repooper/packetevents/updatechecker/UpdateChecker$UpdateCheckerStatus;
        //    80: if_acmpeq       95
        //    83: aload           5
        //    85: ifnull          250
        //    88: goto            95
        //    91: invokestatic    io/github/repooper/packetevents/PacketEvents.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //    94: athrow         
        //    95: aload_0        
        //    96: invokevirtual   io/github/repooper/packetevents/PacketEvents.Vulcan_l:()Lorg/bukkit/plugin/Plugin;
        //    99: invokeinterface org/bukkit/plugin/Plugin.getLogger:()Ljava/util/logging/Logger;
        //   104: new             Ljava/lang/StringBuilder;
        //   107: dup            
        //   108: invokespecial   java/lang/StringBuilder.<init>:()V
        //   111: ldc_w           "[packetevents] Checking for an update again in "
        //   114: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   117: iload           7
        //   119: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   122: ldc_w           " seconds..."
        //   125: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   128: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   131: invokevirtual   java/util/logging/Logger.severe:(Ljava/lang/String;)V
        //   134: iload           7
        //   136: i2l            
        //   137: ldc2_w          1000
        //   140: lmul           
        //   141: invokestatic    java/lang/Thread.sleep:(J)V
        //   144: goto            158
        //   147: invokestatic    io/github/repooper/packetevents/PacketEvents.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   150: athrow         
        //   151: astore          10
        //   153: aload           10
        //   155: invokevirtual   java/lang/InterruptedException.printStackTrace:()V
        //   158: iload           7
        //   160: iconst_2       
        //   161: imul           
        //   162: istore          7
        //   164: aload_0        
        //   165: getfield        io/github/repooper/packetevents/PacketEvents.updateChecker:Lio/github/repooper/packetevents/updatechecker/UpdateChecker;
        //   168: lload_3        
        //   169: iconst_1       
        //   170: anewarray       Ljava/lang/Object;
        //   173: dup_x2         
        //   174: dup_x2         
        //   175: pop            
        //   176: invokestatic    java/lang/Long.valueOf:(J)Ljava/lang/Long;
        //   179: iconst_0       
        //   180: swap           
        //   181: aastore        
        //   182: invokevirtual   io/github/repooper/packetevents/updatechecker/UpdateChecker.Vulcan_s:([Ljava/lang/Object;)Lio/github/repooper/packetevents/updatechecker/UpdateChecker$UpdateCheckerStatus;
        //   185: astore          6
        //   187: aload           5
        //   189: ifnonnull       245
        //   192: iload           9
        //   194: iload           8
        //   196: iconst_1       
        //   197: isub           
        //   198: if_icmpne       235
        //   201: goto            208
        //   204: invokestatic    io/github/repooper/packetevents/PacketEvents.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   207: athrow         
        //   208: aload_0        
        //   209: invokevirtual   io/github/repooper/packetevents/PacketEvents.Vulcan_l:()Lorg/bukkit/plugin/Plugin;
        //   212: invokeinterface org/bukkit/plugin/Plugin.getLogger:()Ljava/util/logging/Logger;
        //   217: ldc_w           "[packetevents] PacketEvents failed to check for an update. No longer retrying."
        //   220: invokevirtual   java/util/logging/Logger.severe:(Ljava/lang/String;)V
        //   223: aload           5
        //   225: ifnull          250
        //   228: goto            235
        //   231: invokestatic    io/github/repooper/packetevents/PacketEvents.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   234: athrow         
        //   235: iinc            9, 1
        //   238: goto            245
        //   241: invokestatic    io/github/repooper/packetevents/PacketEvents.a:(Ljava/lang/Exception;)Ljava/lang/Exception;
        //   244: athrow         
        //   245: aload           5
        //   247: ifnull          68
        //   250: return         
        //    StackMapTable: 00 0D FF 00 44 00 08 07 00 02 04 04 07 00 78 07 02 31 01 01 01 00 00 56 07 02 1B 03 73 07 00 7C 43 07 02 1B 06 6D 07 02 1B 03 56 07 02 1B 03 45 07 02 1B 03 04
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                                                         
        //  -----  -----  -----  -----  -----------------------------------------------------------------------------
        //  75     88     91     95     Ljava/lang/InterruptedException;
        //  134    144    151    158    Ljava/lang/InterruptedException;
        //  83     147    147    151    Lio/github/repooper/packetevents/exceptions/PacketEventsLoadFailureException;
        //  187    201    204    208    Ljava/lang/InterruptedException;
        //  192    228    231    235    Ljava/lang/InterruptedException;
        //  208    238    241    245    Ljava/lang/InterruptedException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Expression is linked from several locations: Label_0208:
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
    
    private void lambda$init$1() {
        final long n = PacketEvents.a ^ 0x6279B0DF59E3L;
        final long l = n ^ 0x5CB8CE8E9129L;
        final long i = n ^ 0x56FBBE31DCEAL;
        Bukkit.getPluginManager().registerEvents((Listener)this.bukkitEventProcessorInternal, PacketEvents.plugin);
        final String[] vulcan_a = Vulcan_a();
        final Iterator iterator = Bukkit.getOnlinePlayers().iterator();
        final String[] array = vulcan_a;
        while (iterator.hasNext()) {
            final Player player = (Player)iterator.next();
            try {
                this.injector.Vulcan_Z(new Object[] { player, i });
                this.Vulcan_J().Vulcan_e(new Object[] { l, new PostPlayerInjectEvent(player, false) });
            }
            catch (final Exception ex) {
                player.kickPlayer("Failed to inject... Please rejoin!");
            }
            if (array != null) {
                break;
            }
        }
    }
    
    private String lambda$init$0() {
        return this.Vulcan_Q().toString();
    }
    
    public static void Vulcan_A(final String[] vulcan_J) {
        PacketEvents.Vulcan_J = vulcan_J;
    }
    
    public static String[] Vulcan_a() {
        return PacketEvents.Vulcan_J;
    }
    
    static {
        a = Vulcan_a.a(4976672520219742911L, 1303337997960343173L, MethodHandles.lookup().lookupClass()).a(162100925214039L);
        if (Vulcan_a() != null) {
            Vulcan_A(new String[4]);
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
