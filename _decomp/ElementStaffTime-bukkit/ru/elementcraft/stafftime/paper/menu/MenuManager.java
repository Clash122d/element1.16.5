// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.stafftime.paper.menu;

import java.util.Iterator;
import java.util.function.Function;
import java.util.HashMap;
import kotlin.text.StringsKt;
import java.util.stream.IntStream;
import ru.boomearo.menuinv.api.icon.IconBuilder;
import java.util.ArrayList;
import ru.boomearo.menuinv.api.Menu;
import ru.boomearo.menuinv.api.session.InventorySession;
import org.bukkit.event.inventory.ClickType;
import ru.boomearo.menuinv.api.icon.ItemIcon;
import net.kyori.adventure.text.Component;
import kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.Map;
import java.util.List;
import kotlin.jvm.functions.Function1;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.Material;
import ru.elementcraft.commons.paper.ItemBuilder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import ru.boomearo.menuinv.api.InventoryPage;
import java.time.LocalDateTime;
import net.md_5.bungee.api.ChatColor;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.DurationSerializer;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.DurationFormats;
import java.time.Duration;
import ru.boomearo.menuinv.api.icon.IconHandler;
import ru.elementcraft.stafftime.universal.session.GameSession;
import java.util.Collection;
import ru.boomearo.menuinv.api.frames.AsyncPagedIconsBuilder;
import ru.elementcraft.commons.paper.configuration.configurate.type.MenuTemplate;
import ru.boomearo.menuinv.api.InfinityUpdateDelay;
import ru.boomearo.menuinv.api.Delayable;
import ru.boomearo.menuinv.api.frames.PagedIconsBuilder;
import ru.boomearo.menuinv.api.frames.PagedElementBuilder;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import ru.boomearo.menuinv.api.PluginPage;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.stafftime.paper.configuration.MenuConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.stafftime.universal.session.GameSessionManager;
import ru.elementcraft.stafftime.universal.time.TimeManager;
import org.bukkit.Server;
import org.jetbrains.annotations.NotNull;
import org.bukkit.plugin.Plugin;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000N
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0010\u001e
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003\u0018\u00002\u00020\u0001B7\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020	\u0012\f\u0010
                                                   \u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u0012\u001a\u00020\u0010H\u0002J\u001e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002J\u0010\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u0019H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\b\u001a\u00020	X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010
                                                   \u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u001c""" }, d2 = { "Lru/elementcraft/stafftime/paper/menu/MenuManager;", "", "plugin", "Lorg/bukkit/plugin/Plugin;", "server", "Lorg/bukkit/Server;", "timeManager", "Lru/elementcraft/stafftime/universal/time/TimeManager;", "gameSessionManager", "Lru/elementcraft/stafftime/universal/session/GameSessionManager;", "menuConfiguration", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/stafftime/paper/configuration/MenuConfiguration;", "<init>", "(Lorg/bukkit/plugin/Plugin;Lorg/bukkit/Server;Lru/elementcraft/stafftime/universal/time/TimeManager;Lru/elementcraft/stafftime/universal/session/GameSessionManager;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "reload", "", "loadMainPage", "loadDayPage", "buttonForStaffMember", "Lru/boomearo/menuinv/api/icon/IconHandler;", "nickname", "", "sessions", "", "Lru/elementcraft/stafftime/universal/session/GameSession;", "toLoreLine", "session", "paper" })
@SourceDebugExtension({ """
                        SMAP
                        MenuManager.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 MenuManager.kt
                        ru/elementcraft/stafftime/paper/menu/MenuManager
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        + 3 ItemBuilder.kt
                        ru/elementcraft/commons/paper/ItemBuilder$Companion
                        + 4 _Maps.kt
                        kotlin/collections/MapsKt___MapsKt
                        *L
                        1#1,183:1
                        1557#2:184
                        1628#2,3:185
                        1863#2,2:189
                        37#3:188
                        37#3:193
                        37#3:194
                        216#4,2:191
                        *S KotlinDebug
                        *F
                        + 1 MenuManager.kt
                        ru/elementcraft/stafftime/paper/menu/MenuManager
                        *L
                        143#1:184
                        143#1:185,3
                        105#1:189,2
                        55#1:188
                        151#1:193
                        162#1:194
                        112#1:191,2
                        *E
                        """ })
public final class MenuManager
{
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final Server server;
    @NotNull
    private final TimeManager timeManager;
    @NotNull
    private final GameSessionManager gameSessionManager;
    @NotNull
    private final ConfigurationProvider<MenuConfiguration> menuConfiguration;
    
    @Inject
    public MenuManager(@NotNull final Plugin plugin, @NotNull final Server server, @NotNull final TimeManager timeManager, @NotNull final GameSessionManager gameSessionManager, @NotNull final ConfigurationProvider<MenuConfiguration> menuConfiguration) {
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)timeManager, "timeManager");
        Intrinsics.checkNotNullParameter((Object)gameSessionManager, "gameSessionManager");
        Intrinsics.checkNotNullParameter((Object)menuConfiguration, "menuConfiguration");
        this.plugin = plugin;
        this.server = server;
        this.timeManager = timeManager;
        this.gameSessionManager = gameSessionManager;
        this.menuConfiguration = menuConfiguration;
    }
    
    public final void reload() {
        this.loadMainPage();
        this.loadDayPage();
    }
    
    private final void loadMainPage() {
        final MenuTemplate $this$loadMainPage_u24lambda_u246 = ((MenuConfiguration)this.menuConfiguration.get()).getMainMenu();
        final int n = 0;
        $this$loadMainPage_u24lambda_u246.registerMenu(this.plugin, (PluginPage)MenuPage.MAIM, new TagResolver[0]).setImmutablePagedIconsIngredients("days", '1', '2', (PagedElementBuilder)new PagedIconsBuilder().setUpdateDelay((Delayable)new InfinityUpdateDelay()).setPagedItemsUpdate(MenuManager::loadMainPage$lambda$6$lambda$5));
    }
    
    private final void loadDayPage() {
        final MenuTemplate $this$loadDayPage_u24lambda_u2414 = ((MenuConfiguration)this.menuConfiguration.get()).getDayMenu();
        final int n = 0;
        $this$loadDayPage_u24lambda_u2414.registerMenu(this.plugin, (PluginPage)MenuPage.DAY, new TagResolver[0]).setInventoryTitle(MenuManager::loadDayPage$lambda$14$lambda$7).setPagedIconsIngredients("players", '1', '2', (PagedElementBuilder)new AsyncPagedIconsBuilder().setAsyncIconResetHandler(MenuManager::loadDayPage$lambda$14$lambda$8).setLoadingPagedIcons(new PagedIconsBuilder().setUpdateDelay((Delayable)new InfinityUpdateDelay())).setLoadedPagedIcons(new PagedIconsBuilder().setUpdateDelay((Delayable)new InfinityUpdateDelay()).setPagedItemsUpdate(MenuManager::loadDayPage$lambda$14$lambda$13)));
    }
    
    private final IconHandler buttonForStaffMember(final String nickname, final Collection<GameSession> sessions) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: invokespecial   java/util/ArrayList.<init>:()V
        //     7: checkcast       Ljava/util/List;
        //    10: astore_3        /* lore */
        //    11: aload_2         /* sessions */
        //    12: invokeinterface java/util/Collection.stream:()Ljava/util/stream/Stream;
        //    17: getstatic       ru/elementcraft/stafftime/paper/menu/MenuManager$buttonForStaffMember$totalDurationPlayed$1.INSTANCE:Lru/elementcraft/stafftime/paper/menu/MenuManager$buttonForStaffMember$totalDurationPlayed$1;
        //    20: checkcast       Lkotlin/jvm/functions/Function1;
        //    23: invokedynamic   BootstrapMethod #4, applyAsInt:(Lkotlin/jvm/functions/Function1;)Ljava/util/function/ToIntFunction;
        //    28: invokeinterface java/util/stream/Stream.mapToInt:(Ljava/util/function/ToIntFunction;)Ljava/util/stream/IntStream;
        //    33: invokeinterface java/util/stream/IntStream.sum:()I
        //    38: i2l            
        //    39: invokestatic    java/time/Duration.ofSeconds:(J)Ljava/time/Duration;
        //    42: invokestatic    ru/elementcraft/commons/__libraries__/io/github/blackbaroness/durationserializer/DurationFormats.mediumLengthRussian:()Lru/elementcraft/commons/__libraries__/io/github/blackbaroness/durationserializer/format/DurationFormat;
        //    45: invokestatic    ru/elementcraft/commons/__libraries__/io/github/blackbaroness/durationserializer/DurationSerializer.serialize:(Ljava/time/Duration;Lru/elementcraft/commons/__libraries__/io/github/blackbaroness/durationserializer/format/DurationFormat;)Ljava/lang/String;
        //    48: astore          5
        //    50: aload           5
        //    52: ldc_w           "serialize(...)"
        //    55: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    58: aload           5
        //    60: astore          totalDurationPlayed
        //    62: aload_3         /* lore */
        //    63: checkcast       Ljava/util/Collection;
        //    66: getstatic       net/md_5/bungee/api/ChatColor.GOLD:Lnet/md_5/bungee/api/ChatColor;
        //    69: aload_1         /* nickname */
        //    70: getstatic       net/md_5/bungee/api/ChatColor.YELLOW:Lnet/md_5/bungee/api/ChatColor;
        //    73: aload           totalDurationPlayed
        //    75: invokedynamic   BootstrapMethod #5, makeConcatWithConstants:(Lnet/md_5/bungee/api/ChatColor;Ljava/lang/String;Lnet/md_5/bungee/api/ChatColor;Ljava/lang/String;)Ljava/lang/String;
        //    80: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    85: pop            
        //    86: aload_2         /* sessions */
        //    87: invokeinterface java/util/Collection.isEmpty:()Z
        //    92: ifeq            116
        //    95: aload_3         /* lore */
        //    96: checkcast       Ljava/util/Collection;
        //    99: getstatic       net/md_5/bungee/api/ChatColor.WHITE:Lnet/md_5/bungee/api/ChatColor;
        //   102: invokedynamic   BootstrapMethod #6, makeConcatWithConstants:(Lnet/md_5/bungee/api/ChatColor;)Ljava/lang/String;
        //   107: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   112: pop            
        //   113: goto            236
        //   116: aload_3         /* lore */
        //   117: checkcast       Ljava/util/Collection;
        //   120: astore          5
        //   122: aload_2         /* sessions */
        //   123: checkcast       Ljava/lang/Iterable;
        //   126: astore          $this$map$iv
        //   128: iconst_0       
        //   129: istore          $i$f$map
        //   131: aload           $this$map$iv
        //   133: astore          8
        //   135: new             Ljava/util/ArrayList;
        //   138: dup            
        //   139: aload           $this$map$iv
        //   141: bipush          10
        //   143: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   146: invokespecial   java/util/ArrayList.<init>:(I)V
        //   149: checkcast       Ljava/util/Collection;
        //   152: astore          destination$iv$iv
        //   154: iconst_0       
        //   155: istore          $i$f$mapTo
        //   157: aload           $this$mapTo$iv$iv
        //   159: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   164: astore          11
        //   166: aload           11
        //   168: invokeinterface java/util/Iterator.hasNext:()Z
        //   173: ifeq            217
        //   176: aload           11
        //   178: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   183: astore          item$iv$iv
        //   185: aload           destination$iv$iv
        //   187: aload           item$iv$iv
        //   189: checkcast       Lru/elementcraft/stafftime/universal/session/GameSession;
        //   192: astore          13
        //   194: astore          15
        //   196: iconst_0       
        //   197: istore          $i$a$-map-MenuManager$buttonForStaffMember$1
        //   199: aload_0         /* this */
        //   200: aload           it
        //   202: invokespecial   ru/elementcraft/stafftime/paper/menu/MenuManager.toLoreLine:(Lru/elementcraft/stafftime/universal/session/GameSession;)Ljava/lang/String;
        //   205: aload           15
        //   207: swap           
        //   208: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   213: pop            
        //   214: goto            166
        //   217: aload           destination$iv$iv
        //   219: checkcast       Ljava/util/List;
        //   222: nop            
        //   223: checkcast       Ljava/lang/Iterable;
        //   226: astore          6
        //   228: aload           5
        //   230: aload           6
        //   232: invokestatic    kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //   235: pop            
        //   236: new             Lru/boomearo/menuinv/api/icon/AsyncIconBuilder;
        //   239: dup            
        //   240: invokespecial   ru/boomearo/menuinv/api/icon/AsyncIconBuilder.<init>:()V
        //   243: invokedynamic   BootstrapMethod #7, onIconReset:()Lru/boomearo/menuinv/api/AsyncResetHandler;
        //   248: invokevirtual   ru/boomearo/menuinv/api/icon/AsyncIconBuilder.setAsyncIconResetHandler:(Lru/boomearo/menuinv/api/AsyncResetHandler;)Lru/boomearo/menuinv/api/icon/AsyncIconBuilder;
        //   251: new             Lru/boomearo/menuinv/api/icon/IconBuilder;
        //   254: dup            
        //   255: invokespecial   ru/boomearo/menuinv/api/icon/IconBuilder.<init>:()V
        //   258: aload_0         /* this */
        //   259: aload_1         /* nickname */
        //   260: aload_3         /* lore */
        //   261: invokedynamic   BootstrapMethod #8, onUpdate:(Lru/elementcraft/stafftime/paper/menu/MenuManager;Ljava/lang/String;Ljava/util/List;)Lru/boomearo/menuinv/api/icon/IconUpdate;
        //   266: invokevirtual   ru/boomearo/menuinv/api/icon/IconBuilder.setIconUpdate:(Lru/boomearo/menuinv/api/icon/IconUpdate;)Lru/boomearo/menuinv/api/icon/IconBuilder;
        //   269: new             Lru/boomearo/menuinv/api/InfinityUpdateDelay;
        //   272: dup            
        //   273: invokespecial   ru/boomearo/menuinv/api/InfinityUpdateDelay.<init>:()V
        //   276: checkcast       Lru/boomearo/menuinv/api/Delayable;
        //   279: invokevirtual   ru/boomearo/menuinv/api/icon/IconBuilder.setUpdateDelay:(Lru/boomearo/menuinv/api/Delayable;)Lru/boomearo/menuinv/api/icon/IconBuilder;
        //   282: checkcast       Lru/boomearo/menuinv/api/icon/ElementBuilder;
        //   285: invokevirtual   ru/boomearo/menuinv/api/icon/AsyncIconBuilder.setLoadedIcon:(Lru/boomearo/menuinv/api/icon/ElementBuilder;)Lru/boomearo/menuinv/api/icon/AsyncIconBuilder;
        //   288: new             Lru/boomearo/menuinv/api/icon/IconBuilder;
        //   291: dup            
        //   292: invokespecial   ru/boomearo/menuinv/api/icon/IconBuilder.<init>:()V
        //   295: aload_0         /* this */
        //   296: aload_1         /* nickname */
        //   297: aload_3         /* lore */
        //   298: invokedynamic   BootstrapMethod #9, onUpdate:(Lru/elementcraft/stafftime/paper/menu/MenuManager;Ljava/lang/String;Ljava/util/List;)Lru/boomearo/menuinv/api/icon/IconUpdate;
        //   303: invokevirtual   ru/boomearo/menuinv/api/icon/IconBuilder.setIconUpdate:(Lru/boomearo/menuinv/api/icon/IconUpdate;)Lru/boomearo/menuinv/api/icon/IconBuilder;
        //   306: new             Lru/boomearo/menuinv/api/InfinityUpdateDelay;
        //   309: dup            
        //   310: invokespecial   ru/boomearo/menuinv/api/InfinityUpdateDelay.<init>:()V
        //   313: checkcast       Lru/boomearo/menuinv/api/Delayable;
        //   316: invokevirtual   ru/boomearo/menuinv/api/icon/IconBuilder.setUpdateDelay:(Lru/boomearo/menuinv/api/Delayable;)Lru/boomearo/menuinv/api/icon/IconBuilder;
        //   319: checkcast       Lru/boomearo/menuinv/api/icon/ElementBuilder;
        //   322: invokevirtual   ru/boomearo/menuinv/api/icon/AsyncIconBuilder.setLoadingIcon:(Lru/boomearo/menuinv/api/icon/ElementBuilder;)Lru/boomearo/menuinv/api/icon/AsyncIconBuilder;
        //   325: invokevirtual   ru/boomearo/menuinv/api/icon/AsyncIconBuilder.build:()Lru/boomearo/menuinv/api/icon/IconHandlerFactory;
        //   328: invokeinterface ru/boomearo/menuinv/api/icon/IconHandlerFactory.create:()Lru/boomearo/menuinv/api/icon/IconHandler;
        //   333: dup            
        //   334: ldc_w           "create(...)"
        //   337: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   340: areturn        
        //    Signature:
        //  (Ljava/lang/String;Ljava/util/Collection<Lru/elementcraft/stafftime/universal/session/GameSession;>;)Lru/boomearo/menuinv/api/icon/IconHandler;
        //    MethodParameters:
        //  Name      Flags  
        //  --------  -----
        //  nickname  
        //  sessions  
        //    StackMapTable: 00 04 FE 00 74 07 00 E6 07 01 47 07 01 47 FF 00 31 00 0C 07 00 02 07 01 47 07 00 E8 07 00 E6 07 01 47 07 00 E8 07 01 49 01 07 01 49 07 00 E8 01 07 01 58 00 00 32 FF 00 12 00 06 07 00 02 07 01 47 07 00 E8 07 00 E6 07 01 47 07 00 04 00 00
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
    
    private final String toLoreLine(final GameSession session) {
        final String serialize = DurationSerializer.serialize(Duration.ofSeconds(session.getSecondsPlayed()), DurationFormats.mediumLengthRussian());
        Intrinsics.checkNotNullExpressionValue((Object)serialize, "serialize(...)");
        final String duration = serialize;
        return ChatColor.WHITE + session.getServer() + " - " + duration;
    }
    
    private static final LocalDateTime loadMainPage$lambda$6$lambda$5$lambda$4$lambda$0(final int $slot, final LocalDateTime it) {
        Intrinsics.checkNotNullParameter((Object)it, "it");
        return it.minusDays($slot);
    }
    
    private static final ItemStack loadMainPage$lambda$6$lambda$5$lambda$4$lambda$2(final MenuManager this$0, final String $today, final InventoryPage <unused var>, final Player <unused var>) {
        final ItemBuilder.Companion companion = ItemBuilder.Companion;
        final Server server$iv = this$0.server;
        final int $i$f$build = 0;
        final ItemBuilder $this$loadMainPage_u24lambda_u246_u24lambda_u245_u24lambda_u244_u24lambda_u242_u24lambda_u241;
        final ItemBuilder itemBuilder = $this$loadMainPage_u24lambda_u246_u24lambda_u245_u24lambda_u244_u24lambda_u242_u24lambda_u241 = new ItemBuilder((Material)null, 0, (ComponentLike)null, (String)null, (Short)null, (Function1)null, (List)null, (Map)null, (Map)null, (Collection)null, 1023, (DefaultConstructorMarker)null);
        final int n = 0;
        $this$loadMainPage_u24lambda_u246_u24lambda_u245_u24lambda_u244_u24lambda_u242_u24lambda_u241.setMaterial(Material.PAPER);
        $this$loadMainPage_u24lambda_u246_u24lambda_u245_u24lambda_u244_u24lambda_u242_u24lambda_u241.setDisplayName((ComponentLike)Component.text($today));
        return itemBuilder.build();
    }
    
    private static final void loadMainPage$lambda$6$lambda$5$lambda$4$lambda$3(final String $today, final InventoryPage <unused var>, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        final StaffTimeSession staffTimeSession = new StaffTimeSession($today);
        Menu.open((PluginPage)MenuPage.DAY, player, (InventorySession)staffTimeSession);
    }
    
    private static final void loadMainPage$lambda$6$lambda$5$lambda$4(final MenuManager this$0, final ArrayList $handlers, final int slot) {
        final String today = this$0.timeManager.getDayFormatted(MenuManager::loadMainPage$lambda$6$lambda$5$lambda$4$lambda$0);
        $handlers.add(new IconBuilder().setIconUpdate(MenuManager::loadMainPage$lambda$6$lambda$5$lambda$4$lambda$2).setIconClick(MenuManager::loadMainPage$lambda$6$lambda$5$lambda$4$lambda$3).build().create());
    }
    
    private static final List loadMainPage$lambda$6$lambda$5(final MenuManager this$0, final InventoryPage <unused var>, final Player <unused var>) {
        final ArrayList handlers = new ArrayList();
        IntStream.range(0, 54).forEach(MenuManager::loadMainPage$lambda$6$lambda$5$lambda$4);
        return handlers;
    }
    
    private static final String loadDayPage$lambda$14$lambda$7(final MenuManager this$0, final InventoryPage page) {
        final InventorySession session = page.getSession();
        Intrinsics.checkNotNull((Object)session, "null cannot be cast to non-null type ru.elementcraft.stafftime.paper.menu.StaffTimeSession");
        final StaffTimeSession staffTimeSession = (StaffTimeSession)session;
        return StringsKt.replace$default(((MenuConfiguration)this$0.menuConfiguration.get()).getDayMenu().getTitle(), "{DATE}", staffTimeSession.getDay(), false, 4, (Object)null);
    }
    
    private static final boolean loadDayPage$lambda$14$lambda$8(final InventoryPage <unused var>, final boolean <unused var>) {
        return false;
    }
    
    private static final List loadDayPage$lambda$14$lambda$13$lambda$11$lambda$9(final String <unused var>) {
        return new ArrayList();
    }
    
    private static final List loadDayPage$lambda$14$lambda$13$lambda$11$lambda$10(final Function1 $tmp0, final Object p0) {
        return (List)$tmp0.invoke(p0);
    }
    
    private static final List loadDayPage$lambda$14$lambda$13(final MenuManager this$0, final InventoryPage page, final Player <unused var>) {
        final InventorySession session = page.getSession();
        Intrinsics.checkNotNull((Object)session, "null cannot be cast to non-null type ru.elementcraft.stafftime.paper.menu.StaffTimeSession");
        final StaffTimeSession staffTimeSession = (StaffTimeSession)session;
        final String day = staffTimeSession.getDay();
        final Collection sessionsOfDay = this$0.gameSessionManager.getSessionsForDay(day);
        final HashMap sorted = new HashMap();
        final ArrayList handlers = new ArrayList();
        final Iterable $this$forEach$iv = sessionsOfDay;
        int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final GameSession it = (GameSession)element$iv;
            final int n = 0;
            final String playerName = it.getPlayerName();
            if (playerName == null) {
                return handlers;
            }
            final String name = playerName;
            final List computeIfAbsent = sorted.computeIfAbsent(name, MenuManager::loadDayPage$lambda$14$lambda$13$lambda$11$lambda$10);
            Intrinsics.checkNotNullExpressionValue((Object)computeIfAbsent, "computeIfAbsent(...)");
            final List data = computeIfAbsent;
            data.add(it);
        }
        final Map $this$forEach$iv2 = sorted;
        $i$f$forEach = 0;
        for (final Map.Entry it2 : $this$forEach$iv2.entrySet()) {
            final Map.Entry element$iv2 = it2;
            final int n2 = 0;
            handlers.add(this$0.buttonForStaffMember(it2.getKey(), it2.getValue()));
        }
        return handlers;
    }
    
    private static final int buttonForStaffMember$lambda$15(final Function1 $tmp0, final Object p0) {
        return ((Number)$tmp0.invoke(p0)).intValue();
    }
    
    private static final boolean buttonForStaffMember$lambda$17(final InventoryPage <unused var>, final boolean <unused var>) {
        return false;
    }
    
    private static final ItemStack buttonForStaffMember$lambda$19(final MenuManager this$0, final String $nickname, final List $lore, final InventoryPage <unused var>, final Player <unused var>) {
        final ItemBuilder.Companion companion = ItemBuilder.Companion;
        final Server server$iv = this$0.server;
        final int $i$f$build = 0;
        final ItemBuilder $this$buttonForStaffMember_u24lambda_u2419_u24lambda_u2418;
        final ItemBuilder itemBuilder = $this$buttonForStaffMember_u24lambda_u2419_u24lambda_u2418 = new ItemBuilder((Material)null, 0, (ComponentLike)null, (String)null, (Short)null, (Function1)null, (List)null, (Map)null, (Map)null, (Collection)null, 1023, (DefaultConstructorMarker)null);
        final int n = 0;
        $this$buttonForStaffMember_u24lambda_u2419_u24lambda_u2418.headTexture($nickname);
        $this$buttonForStaffMember_u24lambda_u2419_u24lambda_u2418.setDisplayName((ComponentLike)Component.text($nickname));
        $this$buttonForStaffMember_u24lambda_u2419_u24lambda_u2418.lore($lore);
        return itemBuilder.build();
    }
    
    private static final ItemStack buttonForStaffMember$lambda$21(final MenuManager this$0, final String $nickname, final List $lore, final InventoryPage <unused var>, final Player <unused var>) {
        final ItemBuilder.Companion companion = ItemBuilder.Companion;
        final Server server$iv = this$0.server;
        final int $i$f$build = 0;
        final ItemBuilder $this$buttonForStaffMember_u24lambda_u2421_u24lambda_u2420;
        final ItemBuilder itemBuilder = $this$buttonForStaffMember_u24lambda_u2421_u24lambda_u2420 = new ItemBuilder((Material)null, 0, (ComponentLike)null, (String)null, (Short)null, (Function1)null, (List)null, (Map)null, (Map)null, (Collection)null, 1023, (DefaultConstructorMarker)null);
        final int n = 0;
        $this$buttonForStaffMember_u24lambda_u2421_u24lambda_u2420.setMaterial(Material.PLAYER_HEAD);
        $this$buttonForStaffMember_u24lambda_u2421_u24lambda_u2420.setDisplayName((ComponentLike)Component.text($nickname));
        $this$buttonForStaffMember_u24lambda_u2421_u24lambda_u2420.lore($lore);
        return itemBuilder.build();
    }
}
