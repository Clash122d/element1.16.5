// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.wgaddons.service;

import org.bukkit.Bukkit;
import org.bukkit.event.inventory.InventoryType;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableItemNBT;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteItemNBT;
import kotlin.TuplesKt;
import kotlin.Pair;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableNBT;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteNBT;
import org.bukkit.Material;
import kotlin.text.StringsKt;
import kotlin.collections.ArraysKt;
import java.util.function.Function;
import java.util.UUID;
import org.bukkit.inventory.PlayerInventory;
import ru.elementcraft.commons.__libraries__.nbtapi.NBT;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;
import java.util.Iterator;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.wgaddons.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.bukkit.Server;
import org.jetbrains.annotations.NotNull;
import org.bukkit.plugin.Plugin;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Singleton;

@Singleton
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000r
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001*B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b	\u0010
                                                   J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0010J(\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u001e\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2
                                                   \b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 H\u0002J\u0018\u0010!\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0012\u0010"\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002J \u0010#\u001a\u00020\u00102\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u001c\u0010(\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u001e0)2\u0006\u0010$\u001a\u00020%H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082D¢\u0006\u0002
                                                   \u0000R\u000e\u0010\r\u001a\u00020\fX\u0082D¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082D¢\u0006\u0002
                                                   \u0000¨\u0006+""" }, d2 = { "Lru/elementcraft/wgaddons/service/ShulkerViewService;", "", "plugin", "Lorg/bukkit/plugin/Plugin;", "server", "Lorg/bukkit/Server;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/wgaddons/configuration/Configuration;", "<init>", "(Lorg/bukkit/plugin/Plugin;Lorg/bukkit/Server;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "shulkerNbtId", "", "permission", "metadataKey", "setup", "", "disable", "save", "holder", "Lru/elementcraft/wgaddons/service/ShulkerViewService$InternalInventoryHolder;", "view", "Lorg/bukkit/inventory/InventoryView;", "player", "Lorg/bukkit/entity/Player;", "shulkerInventory", "Lorg/bukkit/inventory/Inventory;", "isOpenShulker", "", "item", "Lorg/bukkit/inventory/ItemStack;", "uuid", "Ljava/util/UUID;", "isOpenShulkerInInventory", "isShulker", "saveItemToShulker", "compound", "Lru/elementcraft/commons/__libraries__/nbtapi/iface/ReadWriteNBT;", "slot", "", "readItemFromShulker", "Lkotlin/Pair;", "InternalInventoryHolder", "element-wg-addons" })
@SourceDebugExtension({ """
                        SMAP
                        ShulkerViewService.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 ShulkerViewService.kt
                        ru/elementcraft/wgaddons/service/ShulkerViewService
                        + 2 Extensions.kt
                        ru/elementcraft/commons/paper/ExtensionsKt
                        + 3 fake.kt
                        kotlin/jvm/internal/FakeKt
                        + 4 _Arrays.kt
                        kotlin/collections/ArraysKt___ArraysKt
                        *L
                        1#1,253:1
                        71#2,16:254
                        71#2,16:270
                        71#2,16:286
                        75#2,12:302
                        75#2,12:314
                        75#2,12:326
                        75#2,12:338
                        75#2,12:350
                        75#2,12:362
                        1#3:374
                        12567#4,2:375
                        13467#4,3:377
                        *S KotlinDebug
                        *F
                        + 1 ShulkerViewService.kt
                        ru/elementcraft/wgaddons/service/ShulkerViewService
                        *L
                        49#1:254,16
                        60#1:270,16
                        69#1:286,16
                        74#1:302,12
                        80#1:314,12
                        87#1:326,12
                        149#1:338,12
                        157#1:350,12
                        168#1:362,12
                        230#1:375,2
                        208#1:377,3
                        *E
                        """ })
public final class ShulkerViewService
{
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final Server server;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final String shulkerNbtId;
    @NotNull
    private final String permission;
    @NotNull
    private final String metadataKey;
    
    @Inject
    public ShulkerViewService(@NotNull final Plugin plugin, @NotNull final Server server, @NotNull final ConfigurationProvider<Configuration> configurationProvider) {
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        this.plugin = plugin;
        this.server = server;
        this.configurationProvider = configurationProvider;
        this.shulkerNbtId = "shulker_id";
        this.permission = "ElementWGAddons.view_shulker";
        this.metadataKey = "shulker-view";
    }
    
    public final void setup() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        ru/elementcraft/wgaddons/service/ShulkerViewService.plugin:Lorg/bukkit/plugin/Plugin;
        //     4: astore_1        /* $this$eventListener_u24default$iv */
        //     5: getstatic       org/bukkit/event/EventPriority.NORMAL:Lorg/bukkit/event/EventPriority;
        //     8: astore_2        /* priority$iv */
        //     9: iconst_0       
        //    10: istore_3        /* $i$f$eventListener */
        //    11: new             Lru/elementcraft/wgaddons/service/ShulkerViewService$setup$$inlined$eventListener$default$1;
        //    14: dup            
        //    15: invokespecial   ru/elementcraft/wgaddons/service/ShulkerViewService$setup$$inlined$eventListener$default$1.<init>:()V
        //    18: astore          listener$iv
        //    20: aload_1         /* $this$eventListener_u24default$iv */
        //    21: invokeinterface org/bukkit/plugin/Plugin.getServer:()Lorg/bukkit/Server;
        //    26: invokeinterface org/bukkit/Server.getPluginManager:()Lorg/bukkit/plugin/PluginManager;
        //    31: ldc             Lorg/bukkit/event/block/BlockPlaceEvent;.class
        //    33: aload           listener$iv
        //    35: checkcast       Lorg/bukkit/event/Listener;
        //    38: aload_2         /* priority$iv */
        //    39: new             Lru/elementcraft/wgaddons/service/ShulkerViewService$setup$$inlined$eventListener$default$2;
        //    42: dup            
        //    43: aload_0         /* this */
        //    44: invokespecial   ru/elementcraft/wgaddons/service/ShulkerViewService$setup$$inlined$eventListener$default$2.<init>:(Lru/elementcraft/wgaddons/service/ShulkerViewService;)V
        //    47: checkcast       Lorg/bukkit/plugin/EventExecutor;
        //    50: aload_1         /* $this$eventListener_u24default$iv */
        //    51: iconst_0       
        //    52: invokeinterface org/bukkit/plugin/PluginManager.registerEvent:(Ljava/lang/Class;Lorg/bukkit/event/Listener;Lorg/bukkit/event/EventPriority;Lorg/bukkit/plugin/EventExecutor;Lorg/bukkit/plugin/Plugin;Z)V
        //    57: aload           listener$iv
        //    59: checkcast       Lorg/bukkit/event/Listener;
        //    62: pop            
        //    63: aload_0         /* this */
        //    64: getfield        ru/elementcraft/wgaddons/service/ShulkerViewService.plugin:Lorg/bukkit/plugin/Plugin;
        //    67: astore_1        /* $this$eventListener_u24default$iv */
        //    68: getstatic       org/bukkit/event/EventPriority.NORMAL:Lorg/bukkit/event/EventPriority;
        //    71: astore_2        /* priority$iv */
        //    72: iconst_0       
        //    73: istore_3        /* $i$f$eventListener */
        //    74: new             Lru/elementcraft/wgaddons/service/ShulkerViewService$setup$$inlined$eventListener$default$3;
        //    77: dup            
        //    78: invokespecial   ru/elementcraft/wgaddons/service/ShulkerViewService$setup$$inlined$eventListener$default$3.<init>:()V
        //    81: astore          listener$iv
        //    83: aload_1         /* $this$eventListener_u24default$iv */
        //    84: invokeinterface org/bukkit/plugin/Plugin.getServer:()Lorg/bukkit/Server;
        //    89: invokeinterface org/bukkit/Server.getPluginManager:()Lorg/bukkit/plugin/PluginManager;
        //    94: ldc             Lorg/bukkit/event/player/PlayerSwapHandItemsEvent;.class
        //    96: aload           listener$iv
        //    98: checkcast       Lorg/bukkit/event/Listener;
        //   101: aload_2         /* priority$iv */
        //   102: new             Lru/elementcraft/wgaddons/service/ShulkerViewService$setup$$inlined$eventListener$default$4;
        //   105: dup            
        //   106: aload_0         /* this */
        //   107: invokespecial   ru/elementcraft/wgaddons/service/ShulkerViewService$setup$$inlined$eventListener$default$4.<init>:(Lru/elementcraft/wgaddons/service/ShulkerViewService;)V
        //   110: checkcast       Lorg/bukkit/plugin/EventExecutor;
        //   113: aload_1         /* $this$eventListener_u24default$iv */
        //   114: iconst_0       
        //   115: invokeinterface org/bukkit/plugin/PluginManager.registerEvent:(Ljava/lang/Class;Lorg/bukkit/event/Listener;Lorg/bukkit/event/EventPriority;Lorg/bukkit/plugin/EventExecutor;Lorg/bukkit/plugin/Plugin;Z)V
        //   120: aload           listener$iv
        //   122: checkcast       Lorg/bukkit/event/Listener;
        //   125: pop            
        //   126: aload_0         /* this */
        //   127: getfield        ru/elementcraft/wgaddons/service/ShulkerViewService.plugin:Lorg/bukkit/plugin/Plugin;
        //   130: astore_1        /* $this$eventListener_u24default$iv */
        //   131: getstatic       org/bukkit/event/EventPriority.NORMAL:Lorg/bukkit/event/EventPriority;
        //   134: astore_2        /* priority$iv */
        //   135: iconst_0       
        //   136: istore_3        /* $i$f$eventListener */
        //   137: new             Lru/elementcraft/wgaddons/service/ShulkerViewService$setup$$inlined$eventListener$default$5;
        //   140: dup            
        //   141: invokespecial   ru/elementcraft/wgaddons/service/ShulkerViewService$setup$$inlined$eventListener$default$5.<init>:()V
        //   144: astore          listener$iv
        //   146: aload_1         /* $this$eventListener_u24default$iv */
        //   147: invokeinterface org/bukkit/plugin/Plugin.getServer:()Lorg/bukkit/Server;
        //   152: invokeinterface org/bukkit/Server.getPluginManager:()Lorg/bukkit/plugin/PluginManager;
        //   157: ldc             Lorg/bukkit/event/block/BlockPlaceEvent;.class
        //   159: aload           listener$iv
        //   161: checkcast       Lorg/bukkit/event/Listener;
        //   164: aload_2         /* priority$iv */
        //   165: new             Lru/elementcraft/wgaddons/service/ShulkerViewService$setup$$inlined$eventListener$default$6;
        //   168: dup            
        //   169: invokespecial   ru/elementcraft/wgaddons/service/ShulkerViewService$setup$$inlined$eventListener$default$6.<init>:()V
        //   172: checkcast       Lorg/bukkit/plugin/EventExecutor;
        //   175: aload_1         /* $this$eventListener_u24default$iv */
        //   176: iconst_0       
        //   177: invokeinterface org/bukkit/plugin/PluginManager.registerEvent:(Ljava/lang/Class;Lorg/bukkit/event/Listener;Lorg/bukkit/event/EventPriority;Lorg/bukkit/plugin/EventExecutor;Lorg/bukkit/plugin/Plugin;Z)V
        //   182: aload           listener$iv
        //   184: checkcast       Lorg/bukkit/event/Listener;
        //   187: pop            
        //   188: aload_0         /* this */
        //   189: getfield        ru/elementcraft/wgaddons/service/ShulkerViewService.plugin:Lorg/bukkit/plugin/Plugin;
        //   192: astore_1       
        //   193: getstatic       org/bukkit/event/EventPriority.LOWEST:Lorg/bukkit/event/EventPriority;
        //   196: astore_2        /* priority$iv */
        //   197: iconst_0       
        //   198: istore_3        /* $i$f$eventListener */
        //   199: new             Lru/elementcraft/wgaddons/service/ShulkerViewService$setup$$inlined$eventListener$1;
        //   202: dup            
        //   203: invokespecial   ru/elementcraft/wgaddons/service/ShulkerViewService$setup$$inlined$eventListener$1.<init>:()V
        //   206: astore          listener$iv
        //   208: aload_1         /* $this$eventListener$iv */
        //   209: invokeinterface org/bukkit/plugin/Plugin.getServer:()Lorg/bukkit/Server;
        //   214: invokeinterface org/bukkit/Server.getPluginManager:()Lorg/bukkit/plugin/PluginManager;
        //   219: ldc             Lorg/bukkit/event/player/PlayerDropItemEvent;.class
        //   221: aload           listener$iv
        //   223: checkcast       Lorg/bukkit/event/Listener;
        //   226: aload_2         /* priority$iv */
        //   227: new             Lru/elementcraft/wgaddons/service/ShulkerViewService$setup$$inlined$eventListener$2;
        //   230: dup            
        //   231: aload_0         /* this */
        //   232: invokespecial   ru/elementcraft/wgaddons/service/ShulkerViewService$setup$$inlined$eventListener$2.<init>:(Lru/elementcraft/wgaddons/service/ShulkerViewService;)V
        //   235: checkcast       Lorg/bukkit/plugin/EventExecutor;
        //   238: aload_1         /* $this$eventListener$iv */
        //   239: iconst_0       
        //   240: invokeinterface org/bukkit/plugin/PluginManager.registerEvent:(Ljava/lang/Class;Lorg/bukkit/event/Listener;Lorg/bukkit/event/EventPriority;Lorg/bukkit/plugin/EventExecutor;Lorg/bukkit/plugin/Plugin;Z)V
        //   245: aload           listener$iv
        //   247: checkcast       Lorg/bukkit/event/Listener;
        //   250: pop            
        //   251: aload_0         /* this */
        //   252: getfield        ru/elementcraft/wgaddons/service/ShulkerViewService.plugin:Lorg/bukkit/plugin/Plugin;
        //   255: astore_1       
        //   256: getstatic       org/bukkit/event/EventPriority.HIGH:Lorg/bukkit/event/EventPriority;
        //   259: astore_2        /* priority$iv */
        //   260: iconst_0       
        //   261: istore_3        /* $i$f$eventListener */
        //   262: new             Lru/elementcraft/wgaddons/service/ShulkerViewService$setup$$inlined$eventListener$3;
        //   265: dup            
        //   266: invokespecial   ru/elementcraft/wgaddons/service/ShulkerViewService$setup$$inlined$eventListener$3.<init>:()V
        //   269: astore          listener$iv
        //   271: aload_1         /* $this$eventListener$iv */
        //   272: invokeinterface org/bukkit/plugin/Plugin.getServer:()Lorg/bukkit/Server;
        //   277: invokeinterface org/bukkit/Server.getPluginManager:()Lorg/bukkit/plugin/PluginManager;
        //   282: ldc             Lorg/bukkit/event/player/PlayerCommandPreprocessEvent;.class
        //   284: aload           listener$iv
        //   286: checkcast       Lorg/bukkit/event/Listener;
        //   289: aload_2         /* priority$iv */
        //   290: new             Lru/elementcraft/wgaddons/service/ShulkerViewService$setup$$inlined$eventListener$4;
        //   293: dup            
        //   294: invokespecial   ru/elementcraft/wgaddons/service/ShulkerViewService$setup$$inlined$eventListener$4.<init>:()V
        //   297: checkcast       Lorg/bukkit/plugin/EventExecutor;
        //   300: aload_1         /* $this$eventListener$iv */
        //   301: iconst_0       
        //   302: invokeinterface org/bukkit/plugin/PluginManager.registerEvent:(Ljava/lang/Class;Lorg/bukkit/event/Listener;Lorg/bukkit/event/EventPriority;Lorg/bukkit/plugin/EventExecutor;Lorg/bukkit/plugin/Plugin;Z)V
        //   307: aload           listener$iv
        //   309: checkcast       Lorg/bukkit/event/Listener;
        //   312: pop            
        //   313: aload_0         /* this */
        //   314: getfield        ru/elementcraft/wgaddons/service/ShulkerViewService.plugin:Lorg/bukkit/plugin/Plugin;
        //   317: astore_1       
        //   318: getstatic       org/bukkit/event/EventPriority.LOWEST:Lorg/bukkit/event/EventPriority;
        //   321: astore_2        /* priority$iv */
        //   322: iconst_0       
        //   323: istore_3        /* $i$f$eventListener */
        //   324: new             Lru/elementcraft/wgaddons/service/ShulkerViewService$setup$$inlined$eventListener$5;
        //   327: dup            
        //   328: invokespecial   ru/elementcraft/wgaddons/service/ShulkerViewService$setup$$inlined$eventListener$5.<init>:()V
        //   331: astore          listener$iv
        //   333: aload_1         /* $this$eventListener$iv */
        //   334: invokeinterface org/bukkit/plugin/Plugin.getServer:()Lorg/bukkit/Server;
        //   339: invokeinterface org/bukkit/Server.getPluginManager:()Lorg/bukkit/plugin/PluginManager;
        //   344: ldc             Lorg/bukkit/event/player/PlayerInteractEvent;.class
        //   346: aload           listener$iv
        //   348: checkcast       Lorg/bukkit/event/Listener;
        //   351: aload_2         /* priority$iv */
        //   352: new             Lru/elementcraft/wgaddons/service/ShulkerViewService$setup$$inlined$eventListener$6;
        //   355: dup            
        //   356: aload_0         /* this */
        //   357: invokespecial   ru/elementcraft/wgaddons/service/ShulkerViewService$setup$$inlined$eventListener$6.<init>:(Lru/elementcraft/wgaddons/service/ShulkerViewService;)V
        //   360: checkcast       Lorg/bukkit/plugin/EventExecutor;
        //   363: aload_1         /* $this$eventListener$iv */
        //   364: iconst_0       
        //   365: invokeinterface org/bukkit/plugin/PluginManager.registerEvent:(Ljava/lang/Class;Lorg/bukkit/event/Listener;Lorg/bukkit/event/EventPriority;Lorg/bukkit/plugin/EventExecutor;Lorg/bukkit/plugin/Plugin;Z)V
        //   370: aload           listener$iv
        //   372: checkcast       Lorg/bukkit/event/Listener;
        //   375: pop            
        //   376: aload_0         /* this */
        //   377: getfield        ru/elementcraft/wgaddons/service/ShulkerViewService.plugin:Lorg/bukkit/plugin/Plugin;
        //   380: astore_1       
        //   381: getstatic       org/bukkit/event/EventPriority.MONITOR:Lorg/bukkit/event/EventPriority;
        //   384: astore_2        /* priority$iv */
        //   385: iconst_0       
        //   386: istore_3        /* $i$f$eventListener */
        //   387: new             Lru/elementcraft/wgaddons/service/ShulkerViewService$setup$$inlined$eventListener$7;
        //   390: dup            
        //   391: invokespecial   ru/elementcraft/wgaddons/service/ShulkerViewService$setup$$inlined$eventListener$7.<init>:()V
        //   394: astore          listener$iv
        //   396: aload_1         /* $this$eventListener$iv */
        //   397: invokeinterface org/bukkit/plugin/Plugin.getServer:()Lorg/bukkit/Server;
        //   402: invokeinterface org/bukkit/Server.getPluginManager:()Lorg/bukkit/plugin/PluginManager;
        //   407: ldc             Lorg/bukkit/event/inventory/InventoryCloseEvent;.class
        //   409: aload           listener$iv
        //   411: checkcast       Lorg/bukkit/event/Listener;
        //   414: aload_2         /* priority$iv */
        //   415: new             Lru/elementcraft/wgaddons/service/ShulkerViewService$setup$$inlined$eventListener$8;
        //   418: dup            
        //   419: aload_0         /* this */
        //   420: invokespecial   ru/elementcraft/wgaddons/service/ShulkerViewService$setup$$inlined$eventListener$8.<init>:(Lru/elementcraft/wgaddons/service/ShulkerViewService;)V
        //   423: checkcast       Lorg/bukkit/plugin/EventExecutor;
        //   426: aload_1         /* $this$eventListener$iv */
        //   427: iconst_0       
        //   428: invokeinterface org/bukkit/plugin/PluginManager.registerEvent:(Ljava/lang/Class;Lorg/bukkit/event/Listener;Lorg/bukkit/event/EventPriority;Lorg/bukkit/plugin/EventExecutor;Lorg/bukkit/plugin/Plugin;Z)V
        //   433: aload           listener$iv
        //   435: checkcast       Lorg/bukkit/event/Listener;
        //   438: pop            
        //   439: aload_0         /* this */
        //   440: getfield        ru/elementcraft/wgaddons/service/ShulkerViewService.plugin:Lorg/bukkit/plugin/Plugin;
        //   443: astore_1       
        //   444: getstatic       org/bukkit/event/EventPriority.LOWEST:Lorg/bukkit/event/EventPriority;
        //   447: astore_2        /* priority$iv */
        //   448: iconst_0       
        //   449: istore_3        /* $i$f$eventListener */
        //   450: new             Lru/elementcraft/wgaddons/service/ShulkerViewService$setup$$inlined$eventListener$9;
        //   453: dup            
        //   454: invokespecial   ru/elementcraft/wgaddons/service/ShulkerViewService$setup$$inlined$eventListener$9.<init>:()V
        //   457: astore          listener$iv
        //   459: aload_1         /* $this$eventListener$iv */
        //   460: invokeinterface org/bukkit/plugin/Plugin.getServer:()Lorg/bukkit/Server;
        //   465: invokeinterface org/bukkit/Server.getPluginManager:()Lorg/bukkit/plugin/PluginManager;
        //   470: ldc             Lorg/bukkit/event/inventory/InventoryClickEvent;.class
        //   472: aload           listener$iv
        //   474: checkcast       Lorg/bukkit/event/Listener;
        //   477: aload_2         /* priority$iv */
        //   478: new             Lru/elementcraft/wgaddons/service/ShulkerViewService$setup$$inlined$eventListener$10;
        //   481: dup            
        //   482: aload_0         /* this */
        //   483: invokespecial   ru/elementcraft/wgaddons/service/ShulkerViewService$setup$$inlined$eventListener$10.<init>:(Lru/elementcraft/wgaddons/service/ShulkerViewService;)V
        //   486: checkcast       Lorg/bukkit/plugin/EventExecutor;
        //   489: aload_1         /* $this$eventListener$iv */
        //   490: iconst_0       
        //   491: invokeinterface org/bukkit/plugin/PluginManager.registerEvent:(Ljava/lang/Class;Lorg/bukkit/event/Listener;Lorg/bukkit/event/EventPriority;Lorg/bukkit/plugin/EventExecutor;Lorg/bukkit/plugin/Plugin;Z)V
        //   496: aload           listener$iv
        //   498: checkcast       Lorg/bukkit/event/Listener;
        //   501: pop            
        //   502: aload_0         /* this */
        //   503: getfield        ru/elementcraft/wgaddons/service/ShulkerViewService.plugin:Lorg/bukkit/plugin/Plugin;
        //   506: astore_1       
        //   507: getstatic       org/bukkit/event/EventPriority.MONITOR:Lorg/bukkit/event/EventPriority;
        //   510: astore_2        /* priority$iv */
        //   511: iconst_0       
        //   512: istore_3        /* $i$f$eventListener */
        //   513: new             Lru/elementcraft/wgaddons/service/ShulkerViewService$setup$$inlined$eventListener$11;
        //   516: dup            
        //   517: invokespecial   ru/elementcraft/wgaddons/service/ShulkerViewService$setup$$inlined$eventListener$11.<init>:()V
        //   520: astore          listener$iv
        //   522: aload_1         /* $this$eventListener$iv */
        //   523: invokeinterface org/bukkit/plugin/Plugin.getServer:()Lorg/bukkit/Server;
        //   528: invokeinterface org/bukkit/Server.getPluginManager:()Lorg/bukkit/plugin/PluginManager;
        //   533: ldc             Lorg/bukkit/event/entity/PlayerDeathEvent;.class
        //   535: aload           listener$iv
        //   537: checkcast       Lorg/bukkit/event/Listener;
        //   540: aload_2         /* priority$iv */
        //   541: new             Lru/elementcraft/wgaddons/service/ShulkerViewService$setup$$inlined$eventListener$12;
        //   544: dup            
        //   545: aload_0         /* this */
        //   546: invokespecial   ru/elementcraft/wgaddons/service/ShulkerViewService$setup$$inlined$eventListener$12.<init>:(Lru/elementcraft/wgaddons/service/ShulkerViewService;)V
        //   549: checkcast       Lorg/bukkit/plugin/EventExecutor;
        //   552: aload_1         /* $this$eventListener$iv */
        //   553: iconst_0       
        //   554: invokeinterface org/bukkit/plugin/PluginManager.registerEvent:(Ljava/lang/Class;Lorg/bukkit/event/Listener;Lorg/bukkit/event/EventPriority;Lorg/bukkit/plugin/EventExecutor;Lorg/bukkit/plugin/Plugin;Z)V
        //   559: aload           listener$iv
        //   561: checkcast       Lorg/bukkit/event/Listener;
        //   564: pop            
        //   565: return         
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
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
    
    public final void disable() {
        for (final Player player : this.server.getOnlinePlayers()) {
            final InventoryView openInventory = player.getOpenInventory();
            Intrinsics.checkNotNullExpressionValue((Object)openInventory, "getOpenInventory(...)");
            final InventoryView view = openInventory;
            final Inventory topInventory2 = view.getTopInventory();
            Intrinsics.checkNotNullExpressionValue((Object)topInventory2, "getTopInventory(...)");
            final Inventory topInventory = topInventory2;
            final InventoryHolder holder = topInventory.getHolder();
            if (holder instanceof final InternalInventoryHolder holder2) {
                final InventoryView view2 = view;
                Intrinsics.checkNotNull((Object)player);
                this.save(holder2, view2, player, topInventory);
            }
        }
    }
    
    private final void save(final InternalInventoryHolder holder, final InventoryView view, final Player player, final Inventory shulkerInventory) {
        final ItemStack it = holder.getShulker();
        final int n = 0;
        ItemStack itemStack = this.isOpenShulker(it, holder.getUuid()) ? it : null;
        Label_0167: {
            if (itemStack == null) {
                final ItemStack cursor = view.getCursor();
                ItemStack itemStack2;
                if (cursor != null) {
                    final ItemStack it2 = cursor;
                    final int n2 = 0;
                    itemStack = (itemStack2 = (this.isOpenShulker(it2, holder.getUuid()) ? it2 : null));
                }
                else {
                    itemStack = (itemStack2 = null);
                }
                if (itemStack2 == null) {
                    final PlayerInventory inventory = player.getInventory();
                    Intrinsics.checkNotNullExpressionValue((Object)inventory, "getInventory(...)");
                    while (true) {
                        for (final Object next : (Iterable)inventory) {
                            final ItemStack it3 = (ItemStack)next;
                            final int n3 = 0;
                            if (this.isOpenShulker(it3, holder.getUuid())) {
                                final ItemStack itemStack3 = (ItemStack)next;
                                if ((itemStack = itemStack3) == null) {
                                    return;
                                }
                                break Label_0167;
                            }
                        }
                        final ItemStack itemStack3 = null;
                        continue;
                    }
                }
            }
        }
        final ItemStack shulkerItem = itemStack;
        NBT.modify(shulkerItem, ShulkerViewService::save$lambda$17);
        player.removeMetadata(this.metadataKey, this.plugin);
    }
    
    private final boolean isOpenShulker(final ItemStack item, final UUID uuid) {
        if (!this.isShulker(item)) {
            return false;
        }
        final Object value = NBT.get(item, (Function)ShulkerViewService::isOpenShulker$lambda$18);
        Intrinsics.checkNotNullExpressionValue(value, "get(...)");
        return (boolean)value;
    }
    
    private final boolean isOpenShulkerInInventory(final Player player, final UUID uuid) {
        final ItemStack[] contents = player.getInventory().getContents();
        Intrinsics.checkNotNullExpressionValue((Object)contents, "getContents(...)");
        final Object[] $this$any$iv;
        final ItemStack[] inventoryItems = (ItemStack[])($this$any$iv = ArraysKt.plus(ArraysKt.plus((Object[])contents, (Object)player.getInventory().getItemInOffHand()), (Object)player.getInventory().getItemInMainHand()));
        final int $i$f$any = 0;
        for (int i = 0; i < $this$any$iv.length; ++i) {
            final ItemStack it;
            final Object element$iv = it = (ItemStack)$this$any$iv[i];
            final int n = 0;
            if (this.isOpenShulker(it, uuid)) {
                return true;
            }
        }
        return false;
    }
    
    private final boolean isShulker(final ItemStack item) {
        if (item != null) {
            final Material type = item.getType();
            if (type != null) {
                final String name = type.name();
                if (name != null) {
                    return StringsKt.endsWith$default(name, "SHULKER_BOX", false, 2, (Object)null);
                }
            }
        }
        return false;
    }
    
    private final void saveItemToShulker(final ReadWriteNBT compound, final int slot, final ItemStack item) {
        compound.mergeCompound((ReadableNBT)NBT.itemStackToNBT(item));
        compound.setInteger("Slot", Integer.valueOf(slot));
    }
    
    private final Pair<Integer, ItemStack> readItemFromShulker(final ReadWriteNBT compound) {
        final Integer slot = compound.getInteger("Slot");
        final ReadWriteNBT $this$readItemFromShulker_u24lambda_u2420;
        final ReadWriteNBT readWriteNBT = $this$readItemFromShulker_u24lambda_u2420 = NBT.createNBTObject();
        final int n = 0;
        $this$readItemFromShulker_u24lambda_u2420.mergeCompound((ReadableNBT)compound);
        $this$readItemFromShulker_u24lambda_u2420.removeKey("Slot");
        final ReadWriteNBT it = readWriteNBT;
        final int n2 = 0;
        final ItemStack itemStackFromNBT = NBT.itemStackFromNBT((ReadableNBT)it);
        if (itemStackFromNBT == null) {
            throw new IllegalStateException(compound + " produced null item");
        }
        final ItemStack item = itemStackFromNBT;
        return (Pair<Integer, ItemStack>)TuplesKt.to((Object)slot, (Object)item);
    }
    
    private static final void save$lambda$17(final ShulkerViewService this$0, final Inventory $shulkerInventory, final ReadWriteItemNBT nbt) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_0         /* this$0 */
        //     2: getfield        ru/elementcraft/wgaddons/service/ShulkerViewService.shulkerNbtId:Ljava/lang/String;
        //     5: invokeinterface ru/elementcraft/commons/__libraries__/nbtapi/iface/ReadWriteItemNBT.removeKey:(Ljava/lang/String;)V
        //    10: aload_2         /* nbt */
        //    11: ldc_w           "BlockEntityTag"
        //    14: invokeinterface ru/elementcraft/commons/__libraries__/nbtapi/iface/ReadWriteItemNBT.getOrCreateCompound:(Ljava/lang/String;)Lru/elementcraft/commons/__libraries__/nbtapi/iface/ReadWriteNBT;
        //    19: ldc_w           "Items"
        //    22: invokeinterface ru/elementcraft/commons/__libraries__/nbtapi/iface/ReadWriteNBT.getCompoundList:(Ljava/lang/String;)Lru/elementcraft/commons/__libraries__/nbtapi/iface/ReadWriteNBTCompoundList;
        //    27: astore_3        /* list */
        //    28: aload_3         /* list */
        //    29: invokeinterface ru/elementcraft/commons/__libraries__/nbtapi/iface/ReadWriteNBTCompoundList.clear:()V
        //    34: aload_1         /* $shulkerInventory */
        //    35: invokeinterface org/bukkit/inventory/Inventory.getStorageContents:()[Lorg/bukkit/inventory/ItemStack;
        //    40: dup            
        //    41: ldc_w           "getStorageContents(...)"
        //    44: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    47: checkcast       [Ljava/lang/Object;
        //    50: astore          $this$forEachIndexed$iv
        //    52: iconst_0       
        //    53: istore          $i$f$forEachIndexed
        //    55: iconst_0       
        //    56: istore          index$iv
        //    58: iconst_0       
        //    59: istore          7
        //    61: aload           $this$forEachIndexed$iv
        //    63: arraylength    
        //    64: istore          8
        //    66: iload           7
        //    68: iload           8
        //    70: if_icmpge       131
        //    73: aload           $this$forEachIndexed$iv
        //    75: iload           7
        //    77: aaload         
        //    78: astore          item$iv
        //    80: iload           index$iv
        //    82: iinc            index$iv, 1
        //    85: aload           item$iv
        //    87: checkcast       Lorg/bukkit/inventory/ItemStack;
        //    90: astore          10
        //    92: istore          slot
        //    94: iconst_0       
        //    95: istore          $i$a$-forEachIndexed-ShulkerViewService$save$1$1
        //    97: aload           item
        //    99: ifnull          124
        //   102: aload_0         /* this$0 */
        //   103: aload_3         /* list */
        //   104: invokeinterface ru/elementcraft/commons/__libraries__/nbtapi/iface/ReadWriteNBTCompoundList.addCompound:()Lru/elementcraft/commons/__libraries__/nbtapi/iface/ReadWriteNBT;
        //   109: dup            
        //   110: ldc_w           "addCompound(...)"
        //   113: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   116: iload           slot
        //   118: aload           item
        //   120: invokespecial   ru/elementcraft/wgaddons/service/ShulkerViewService.saveItemToShulker:(Lru/elementcraft/commons/__libraries__/nbtapi/iface/ReadWriteNBT;ILorg/bukkit/inventory/ItemStack;)V
        //   123: nop            
        //   124: nop            
        //   125: iinc            7, 1
        //   128: goto            66
        //   131: nop            
        //   132: return         
        //    MethodParameters:
        //  Name               Flags      
        //  -----------------  ---------
        //  this$0             SYNTHETIC
        //  $shulkerInventory  SYNTHETIC
        //  nbt                
        //    StackMapTable: 00 03 FF 00 42 00 09 07 00 02 07 01 18 07 01 FA 07 02 09 07 01 88 01 01 01 01 00 00 FF 00 39 00 0D 07 00 02 07 01 18 07 01 FA 07 02 09 07 01 88 01 01 01 01 07 00 04 07 01 32 01 01 00 00 FF 00 06 00 09 07 00 02 07 01 18 07 01 FA 07 02 09 07 01 88 01 01 01 01 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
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
    
    private static final Boolean isOpenShulker$lambda$18(final UUID $uuid, final ShulkerViewService this$0, final ReadableItemNBT it) {
        return ($uuid == null) ? it.hasTag(this$0.shulkerNbtId) : Intrinsics.areEqual((Object)it.getUUID(this$0.shulkerNbtId), (Object)$uuid);
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u001e
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0007
                                                       \u0002\u0018\u0002
                                                       \u0000\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\b\u0010	R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b
                                                       \u0010\u000b¨\u0006\u000e""" }, d2 = { "Lru/elementcraft/wgaddons/service/ShulkerViewService$InternalInventoryHolder;", "Lorg/bukkit/inventory/InventoryHolder;", "shulker", "Lorg/bukkit/inventory/ItemStack;", "uuid", "Ljava/util/UUID;", "<init>", "(Lorg/bukkit/inventory/ItemStack;Ljava/util/UUID;)V", "getShulker", "()Lorg/bukkit/inventory/ItemStack;", "getUuid", "()Ljava/util/UUID;", "getInventory", "Lorg/bukkit/inventory/Inventory;", "element-wg-addons" })
    private static final class InternalInventoryHolder implements InventoryHolder
    {
        @NotNull
        private final ItemStack shulker;
        @NotNull
        private final UUID uuid;
        
        public InternalInventoryHolder(@NotNull final ItemStack shulker, @NotNull final UUID uuid) {
            Intrinsics.checkNotNullParameter((Object)shulker, "shulker");
            Intrinsics.checkNotNullParameter((Object)uuid, "uuid");
            this.shulker = shulker;
            this.uuid = uuid;
        }
        
        @NotNull
        public final ItemStack getShulker() {
            return this.shulker;
        }
        
        @NotNull
        public final UUID getUuid() {
            return this.uuid;
        }
        
        @NotNull
        public Inventory getInventory() {
            final Inventory inventory = Bukkit.createInventory((InventoryHolder)null, InventoryType.CHEST);
            Intrinsics.checkNotNullExpressionValue((Object)inventory, "createInventory(...)");
            return inventory;
        }
    }
}
