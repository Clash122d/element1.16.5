// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.grant.commands;

import ru.boomearo.menuinv.api.session.InventorySessionImpl;
import kotlin.jvm.functions.Function1;
import net.luckperms.api.node.types.PermissionNode;
import java.time.temporal.TemporalAmount;
import net.luckperms.api.node.types.InheritanceNode;
import net.luckperms.api.node.Node;
import kotlin.Unit;
import net.luckperms.api.model.user.User;
import ru.boomearo.menuinv.api.icon.IconHandlerFactory;
import ru.elementcraft.commons.universal.database.hibernate.session.SessionEnvironment;
import org.bukkit.event.inventory.ClickType;
import ru.boomearo.menuinv.api.icon.ItemIcon;
import ru.elementcraft.commons.paper.ExtensionsKt;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import ru.elementcraft.grant.events.DonateGiveEvent;
import ru.boomearo.menuinv.api.InventoryPage;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.Execute;
import ru.boomearo.menuinv.api.Menu;
import ru.boomearo.menuinv.api.session.InventorySession;
import ru.elementcraft.commons.__libraries__.litecommands.argument.Arg;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import java.util.Iterator;
import ru.boomearo.menuinv.api.TemplatePage;
import ru.boomearo.menuinv.api.icon.AsyncIconBuilder;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import ru.boomearo.menuinv.api.icon.IconBuilder;
import ru.boomearo.menuinv.api.icon.ElementBuilder;
import java.util.Map;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import ru.boomearo.menuinv.api.PluginPage;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.paper.NamelessPluginPage;
import ru.elementcraft.grant.configuration.Configuration;
import org.bukkit.Server;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.grant.configuration.DonateGiveGuiConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.grant.repository.GrantRepository;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.litecommands.command.route.Route;
import ru.elementcraft.commons.__libraries__.litecommands.command.permission.Permission;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Singleton;

@Singleton
@Permission({ "ElementGrant.donate" })
@Route(name = "donate")
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000X
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001dB=\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010	\u001a\u00020
                                                   \u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010\u0011\u001a\u00020\u0012J\u001a\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0001\u0010\u0016\u001a\u00020\u0015H\u0007J,\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u00182
                                                   \u0010\u0019\u001a\u00060\u001aR\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001cH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010	\u001a\u00020
                                                   X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u001e""" }, d2 = { "Lru/elementcraft/grant/commands/DonateCommand;", "", "grantRepository", "Lru/elementcraft/grant/repository/GrantRepository;", "donateGiveGuiConfiguration", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/grant/configuration/DonateGiveGuiConfiguration;", "plugin", "Lorg/bukkit/plugin/Plugin;", "server", "Lorg/bukkit/Server;", "configurationProvider", "Lru/elementcraft/grant/configuration/Configuration;", "<init>", "(Lru/elementcraft/grant/repository/GrantRepository;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/bukkit/plugin/Plugin;Lorg/bukkit/Server;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "page", "Lru/elementcraft/commons/paper/NamelessPluginPage;", "reload", "", "grant", "player", "Lorg/bukkit/entity/Player;", "target", "handleClick", "Lru/boomearo/menuinv/api/InventoryPage;", "inventorySession", "Lru/elementcraft/grant/commands/DonateCommand$Session;", "donate", "Lru/elementcraft/grant/configuration/DonateGiveGuiConfiguration$Donate;", "Session", "element-grant" })
@SourceDebugExtension({ """
                        SMAP
                        DonateCommand.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 DonateCommand.kt
                        ru/elementcraft/grant/commands/DonateCommand
                        + 2 _Maps.kt
                        kotlin/collections/MapsKt___MapsKt
                        + 3 SessionEnvironment.kt
                        ru/elementcraft/commons/universal/database/hibernate/session/SessionEnvironment
                        + 4 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        + 5 fake.kt
                        kotlin/jvm/internal/FakeKt
                        *L
                        1#1,238:1
                        216#2,2:239
                        63#3:241
                        63#3:252
                        63#3:256
                        774#4:242
                        865#4,2:243
                        1053#4:245
                        1567#4:246
                        1598#4,3:247
                        1601#4:251
                        774#4:253
                        865#4,2:254
                        1#5:250
                        *S KotlinDebug
                        *F
                        + 1 DonateCommand.kt
                        ru/elementcraft/grant/commands/DonateCommand
                        *L
                        62#1:239,2
                        87#1:241
                        155#1:252
                        166#1:256
                        90#1:242
                        90#1:243,2
                        93#1:245
                        94#1:246
                        94#1:247,3
                        94#1:251
                        159#1:253
                        159#1:254,2
                        *E
                        """ })
public final class DonateCommand
{
    @NotNull
    private final GrantRepository grantRepository;
    @NotNull
    private final ConfigurationProvider<DonateGiveGuiConfiguration> donateGiveGuiConfiguration;
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final Server server;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final NamelessPluginPage page;
    
    @Inject
    public DonateCommand(@NotNull final GrantRepository grantRepository, @NotNull final ConfigurationProvider<DonateGiveGuiConfiguration> donateGiveGuiConfiguration, @NotNull final Plugin plugin, @NotNull final Server server, @NotNull final ConfigurationProvider<Configuration> configurationProvider) {
        Intrinsics.checkNotNullParameter((Object)grantRepository, "grantRepository");
        Intrinsics.checkNotNullParameter((Object)donateGiveGuiConfiguration, "donateGiveGuiConfiguration");
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        this.grantRepository = grantRepository;
        this.donateGiveGuiConfiguration = donateGiveGuiConfiguration;
        this.plugin = plugin;
        this.server = server;
        this.configurationProvider = configurationProvider;
        this.page = new NamelessPluginPage(this.plugin);
    }
    
    public final void reload() {
        final DonateGiveGuiConfiguration config = (DonateGiveGuiConfiguration)this.donateGiveGuiConfiguration.get();
        final TemplatePage $this$reload_u24lambda_u2413 = config.getTemplate().registerMenu(this.plugin, (PluginPage)this.page, new TagResolver[0]);
        final int n = 0;
        final Map $this$forEach$iv = config.getDonates();
        final int $i$f$forEach = 0;
        for (final Map.Entry entry : $this$forEach$iv.entrySet()) {
            final Map.Entry element$iv = entry;
            final int n2 = 0;
            final char symbol = (char)entry.getKey();
            final DonateGiveGuiConfiguration.Donate donate = (DonateGiveGuiConfiguration.Donate)entry.getValue();
            final ItemStack icon = donate.getIcon().toItem();
            $this$reload_u24lambda_u2413.setImmutableIngredient(symbol, (ElementBuilder)new IconBuilder().setIconUpdate(DonateCommand::reload$lambda$13$lambda$2$lambda$0).setIconClick(DonateCommand::reload$lambda$13$lambda$2$lambda$1));
        }
        final ItemConfiguration value = config.getTemplate().getItemTemplates().get('L');
        Intrinsics.checkNotNull((Object)value);
        final ItemConfiguration listTemplate = value;
        $this$reload_u24lambda_u2413.setIngredient('L', (ElementBuilder)new AsyncIconBuilder().setLoadingIcon(DonateCommand::reload$lambda$13$lambda$12));
    }
    
    @Execute(route = "grant")
    public final void grant(@NotNull final Player player, @Arg @NotNull final Player target) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)target, "target");
        if (Intrinsics.areEqual((Object)player, (Object)target)) {
            return;
        }
        Menu.open((PluginPage)this.page, player, (InventorySession)new Session(target));
    }
    
    private final void handleClick(final Player player, final InventoryPage page, final Session inventorySession, final DonateGiveGuiConfiguration.Donate donate) {
        final DonateGiveEvent donateGiveEvent = new DonateGiveEvent(player);
        Bukkit.getPluginManager().callEvent((Event)donateGiveEvent);
        if (donateGiveEvent.isCancelled()) {
            return;
        }
        player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessageWait());
        page.close(true);
        final Player targetPlayer = inventorySession.getTarget();
        ExtensionsKt.runAsync(DonateCommand::handleClick$lambda$19);
    }
    
    private static final ItemStack reload$lambda$13$lambda$2$lambda$0(final ItemStack $icon, final InventoryPage <unused var>, final Player <unused var>) {
        return $icon;
    }
    
    private static final void reload$lambda$13$lambda$2$lambda$1(final DonateCommand this$0, final DonateGiveGuiConfiguration.Donate $donate, final InventoryPage page, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNull((Object)player);
        Intrinsics.checkNotNull((Object)page);
        final InventorySession session = page.getSession();
        Intrinsics.checkNotNull((Object)session, "null cannot be cast to non-null type ru.elementcraft.grant.commands.DonateCommand.Session");
        this$0.handleClick(player, page, (Session)session, $donate);
    }
    
    private static final ItemStack reload$lambda$13$lambda$12$lambda$11$lambda$10(final Player $player, final DonateCommand this$0, final ItemConfiguration $listTemplate, final DonateGiveGuiConfiguration $config, final SessionEnvironment $this$openSession) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     2: ldc_w           "$this$openSession"
        //     5: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     8: aload           $this$openSession
        //    10: invokevirtual   ru/elementcraft/commons/universal/database/hibernate/session/SessionEnvironment.getSession:()Lru/elementcraft/commons/__libraries__/org/hibernate/Session;
        //    13: iconst_1       
        //    14: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/Session.setDefaultReadOnly:(Z)V
        //    19: aload           $this$openSession
        //    21: astore          7
        //    23: ldc_w           "FROM GivenDonate WHERE issuerUuid = :uuid"
        //    26: astore          hql$iv
        //    28: iconst_0       
        //    29: istore          $i$f$createSelectionQuery
        //    31: aload           this_$iv
        //    33: invokevirtual   ru/elementcraft/commons/universal/database/hibernate/session/SessionEnvironment.getSession:()Lru/elementcraft/commons/__libraries__/org/hibernate/Session;
        //    36: aload           hql$iv
        //    38: ldc_w           Lru/elementcraft/grant/repository/entity/GivenDonate;.class
        //    41: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/Session.createSelectionQuery:(Ljava/lang/String;Ljava/lang/Class;)Lru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery;
        //    46: dup            
        //    47: ldc_w           "createSelectionQuery(...)"
        //    50: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    53: ldc_w           "uuid"
        //    56: aload_0         /* $player */
        //    57: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //    62: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery.setParameter:(Ljava/lang/String;Ljava/lang/Object;)Lru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery;
        //    67: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery.getResultList:()Ljava/util/List;
        //    72: dup            
        //    73: ldc_w           "getResultList(...)"
        //    76: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    79: checkcast       Ljava/lang/Iterable;
        //    82: astore          6
        //    84: nop            
        //    85: iconst_0       
        //    86: istore          $i$f$filter
        //    88: aload           $this$filter$iv
        //    90: astore          8
        //    92: new             Ljava/util/ArrayList;
        //    95: dup            
        //    96: invokespecial   java/util/ArrayList.<init>:()V
        //    99: checkcast       Ljava/util/Collection;
        //   102: astore          destination$iv$iv
        //   104: iconst_0       
        //   105: istore          $i$f$filterTo
        //   107: aload           $this$filterTo$iv$iv
        //   109: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   114: astore          11
        //   116: aload           11
        //   118: invokeinterface java/util/Iterator.hasNext:()Z
        //   123: ifeq            174
        //   126: aload           11
        //   128: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   133: astore          element$iv$iv
        //   135: aload           element$iv$iv
        //   137: checkcast       Lru/elementcraft/grant/repository/entity/GivenDonate;
        //   140: astore          it
        //   142: iconst_0       
        //   143: istore          $i$a$-filter-DonateCommand$reload$1$2$1$1$givenDonates$1
        //   145: aload           it
        //   147: invokevirtual   ru/elementcraft/grant/repository/entity/GivenDonate.getExpired:()Z
        //   150: ifne            157
        //   153: iconst_1       
        //   154: goto            158
        //   157: iconst_0       
        //   158: ifeq            116
        //   161: aload           destination$iv$iv
        //   163: aload           element$iv$iv
        //   165: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   170: pop            
        //   171: goto            116
        //   174: aload           destination$iv$iv
        //   176: checkcast       Ljava/util/List;
        //   179: nop            
        //   180: astore          givenDonates
        //   182: aload_1         /* this$0 */
        //   183: getfield        ru/elementcraft/grant/commands/DonateCommand.donateGiveGuiConfiguration:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //   186: invokeinterface ru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider.get:()Ljava/lang/Object;
        //   191: checkcast       Lru/elementcraft/grant/configuration/DonateGiveGuiConfiguration;
        //   194: invokevirtual   ru/elementcraft/grant/configuration/DonateGiveGuiConfiguration.getDonates:()Ljava/util/Map;
        //   197: invokeinterface java/util/Map.values:()Ljava/util/Collection;
        //   202: checkcast       Ljava/lang/Iterable;
        //   205: astore          7
        //   207: nop            
        //   208: iconst_0       
        //   209: istore          $i$f$sortedBy
        //   211: aload           $this$sortedBy$iv
        //   213: new             Lru/elementcraft/grant/commands/DonateCommand$reload$lambda$13$lambda$12$lambda$11$lambda$10$$inlined$sortedBy$1;
        //   216: dup            
        //   217: aload           givenDonates
        //   219: invokespecial   ru/elementcraft/grant/commands/DonateCommand$reload$lambda$13$lambda$12$lambda$11$lambda$10$$inlined$sortedBy$1.<init>:(Ljava/util/List;)V
        //   222: checkcast       Ljava/util/Comparator;
        //   225: invokestatic    kotlin/collections/CollectionsKt.sortedWith:(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;
        //   228: checkcast       Ljava/lang/Iterable;
        //   231: astore          7
        //   233: nop            
        //   234: iconst_0       
        //   235: istore          $i$f$mapIndexed
        //   237: aload           $this$mapIndexed$iv
        //   239: astore          9
        //   241: new             Ljava/util/ArrayList;
        //   244: dup            
        //   245: aload           $this$mapIndexed$iv
        //   247: bipush          10
        //   249: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   252: invokespecial   java/util/ArrayList.<init>:(I)V
        //   255: checkcast       Ljava/util/Collection;
        //   258: astore          destination$iv$iv
        //   260: iconst_0       
        //   261: istore          $i$f$mapIndexedTo
        //   263: iconst_0       
        //   264: istore          index$iv$iv
        //   266: aload           $this$mapIndexedTo$iv$iv
        //   268: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   273: astore          13
        //   275: aload           13
        //   277: invokeinterface java/util/Iterator.hasNext:()Z
        //   282: ifeq            650
        //   285: aload           13
        //   287: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   292: astore          item$iv$iv
        //   294: aload           destination$iv$iv
        //   296: iload           index$iv$iv
        //   298: iinc            index$iv$iv, 1
        //   301: istore          15
        //   303: iload           15
        //   305: ifge            311
        //   308: invokestatic    kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //   311: iload           15
        //   313: aload           item$iv$iv
        //   315: checkcast       Lru/elementcraft/grant/configuration/DonateGiveGuiConfiguration$Donate;
        //   318: astore          16
        //   320: istore          17
        //   322: astore          31
        //   324: iconst_0       
        //   325: istore          $i$a$-mapIndexed-DonateCommand$reload$1$2$1$1$lore$2
        //   327: aload           givenDonates
        //   329: checkcast       Ljava/lang/Iterable;
        //   332: astore          19
        //   334: aload           19
        //   336: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   341: astore          20
        //   343: aload           20
        //   345: invokeinterface java/util/Iterator.hasNext:()Z
        //   350: ifeq            393
        //   353: aload           20
        //   355: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   360: astore          21
        //   362: aload           21
        //   364: checkcast       Lru/elementcraft/grant/repository/entity/GivenDonate;
        //   367: astore          it
        //   369: iconst_0       
        //   370: istore          $i$a$-find-DonateCommand$reload$1$2$1$1$lore$2$givenDonate$1
        //   372: aload           it
        //   374: invokevirtual   ru/elementcraft/grant/repository/entity/GivenDonate.getGrantedGroupId:()Ljava/lang/String;
        //   377: aload           donate
        //   379: invokevirtual   ru/elementcraft/grant/configuration/DonateGiveGuiConfiguration$Donate.getGroup:()Ljava/lang/String;
        //   382: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   385: ifeq            343
        //   388: aload           21
        //   390: goto            394
        //   393: aconst_null    
        //   394: checkcast       Lru/elementcraft/grant/repository/entity/GivenDonate;
        //   397: astore          givenDonate
        //   399: aload_3         /* $config */
        //   400: invokevirtual   ru/elementcraft/grant/configuration/DonateGiveGuiConfiguration.getListFormat:()Ljava/lang/String;
        //   403: iconst_4       
        //   404: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   407: astore          25
        //   409: aload           25
        //   411: iconst_0       
        //   412: ldc_w           "index"
        //   415: iload           index
        //   417: iconst_1       
        //   418: iadd           
        //   419: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   422: checkcast       Ljava/lang/Number;
        //   425: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Formatter.number:(Ljava/lang/String;Ljava/lang/Number;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   428: aastore        
        //   429: aload           25
        //   431: iconst_1       
        //   432: ldc_w           "group"
        //   435: aload           donate
        //   437: invokevirtual   ru/elementcraft/grant/configuration/DonateGiveGuiConfiguration$Donate.getGroupName:()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   440: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   443: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.component:(Ljava/lang/String;Lnet/kyori/adventure/text/ComponentLike;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   446: aastore        
        //   447: aload           25
        //   449: iconst_2       
        //   450: ldc_w           "target"
        //   453: aload           givenDonate
        //   455: dup            
        //   456: ifnull          516
        //   459: astore          21
        //   461: astore          26
        //   463: istore          27
        //   465: astore          28
        //   467: astore          29
        //   469: iconst_0       
        //   470: istore          $i$a$-let-DonateCommand$reload$1$2$1$1$lore$2$1
        //   472: aload_1         /* this$0 */
        //   473: getfield        ru/elementcraft/grant/commands/DonateCommand.server:Lorg/bukkit/Server;
        //   476: aload           it
        //   478: invokevirtual   ru/elementcraft/grant/repository/entity/GivenDonate.getTargetUuid:()Ljava/util/UUID;
        //   481: dup            
        //   482: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   485: invokeinterface org/bukkit/Server.getOfflinePlayer:(Ljava/util/UUID;)Lorg/bukkit/OfflinePlayer;
        //   490: astore          30
        //   492: aload           29
        //   494: aload           28
        //   496: iload           27
        //   498: aload           26
        //   500: aload           30
        //   502: nop            
        //   503: dup            
        //   504: ifnull          516
        //   507: invokeinterface org/bukkit/OfflinePlayer.getName:()Ljava/lang/String;
        //   512: dup            
        //   513: ifnonnull       520
        //   516: pop            
        //   517: ldc_w           "\u041f\u0443\u0441\u0442\u043e"
        //   520: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.unparsed:(Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   523: aastore        
        //   524: aload           25
        //   526: iconst_3       
        //   527: ldc_w           "time_left"
        //   530: aload           givenDonate
        //   532: dup            
        //   533: ifnull          616
        //   536: astore          21
        //   538: astore          26
        //   540: istore          27
        //   542: astore          28
        //   544: astore          29
        //   546: iconst_0       
        //   547: istore          $i$a$-let-DonateCommand$reload$1$2$1$1$lore$2$2
        //   549: invokestatic    java/time/Instant.now:()Ljava/time/Instant;
        //   552: checkcast       Ljava/time/temporal/Temporal;
        //   555: aload           it
        //   557: invokevirtual   ru/elementcraft/grant/repository/entity/GivenDonate.getExpiryDate:()Ljava/time/Instant;
        //   560: dup            
        //   561: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   564: checkcast       Ljava/time/temporal/Temporal;
        //   567: invokestatic    java/time/Duration.between:(Ljava/time/temporal/Temporal;Ljava/time/temporal/Temporal;)Ljava/time/Duration;
        //   570: dup            
        //   571: ldc_w           "between(...)"
        //   574: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   577: getstatic       java/time/temporal/ChronoUnit.SECONDS:Ljava/time/temporal/ChronoUnit;
        //   580: iconst_0       
        //   581: iconst_2       
        //   582: aconst_null    
        //   583: invokestatic    ru/elementcraft/commons/universal/ExtensionsKt.truncate$default:(Ljava/time/Duration;Ljava/time/temporal/ChronoUnit;ZILjava/lang/Object;)Ljava/time/Duration;
        //   586: invokestatic    ru/elementcraft/commons/__libraries__/io/github/blackbaroness/durationserializer/DurationFormats.mediumLengthRussian:()Lru/elementcraft/commons/__libraries__/io/github/blackbaroness/durationserializer/format/DurationFormat;
        //   589: dup            
        //   590: ldc_w           "mediumLengthRussian(...)"
        //   593: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   596: invokestatic    ru/elementcraft/commons/universal/ExtensionsKt.format:(Ljava/time/Duration;Lru/elementcraft/commons/__libraries__/io/github/blackbaroness/durationserializer/format/DurationFormat;)Ljava/lang/String;
        //   599: astore          30
        //   601: aload           29
        //   603: aload           28
        //   605: iload           27
        //   607: aload           26
        //   609: aload           30
        //   611: nop            
        //   612: dup            
        //   613: ifnonnull       620
        //   616: pop            
        //   617: ldc_w           ""
        //   620: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.unparsed:(Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   623: aastore        
        //   624: aload           25
        //   626: aconst_null    
        //   627: iconst_2       
        //   628: aconst_null    
        //   629: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   632: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   635: invokestatic    ru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapperKt.wrap:(Lnet/kyori/adventure/text/ComponentLike;)Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   638: aload           31
        //   640: swap           
        //   641: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   646: pop            
        //   647: goto            275
        //   650: aload           destination$iv$iv
        //   652: checkcast       Ljava/util/List;
        //   655: nop            
        //   656: astore          lore
        //   658: aload_2         /* $listTemplate */
        //   659: aconst_null    
        //   660: iconst_0       
        //   661: aconst_null    
        //   662: aload           lore
        //   664: aconst_null    
        //   665: aconst_null    
        //   666: aconst_null    
        //   667: aconst_null    
        //   668: aconst_null    
        //   669: sipush          503
        //   672: aconst_null    
        //   673: invokestatic    ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.copy$default:(Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Lorg/bukkit/Material;ILru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Ljava/util/List;Ljava/util/Set;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Short;Ljava/util/Map;ILjava/lang/Object;)Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;
        //   676: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.toItem:()Lorg/bukkit/inventory/ItemStack;
        //   679: areturn        
        //    MethodParameters:
        //  Name               Flags      
        //  -----------------  ---------
        //  $player            SYNTHETIC
        //  this$0             SYNTHETIC
        //  $listTemplate      SYNTHETIC
        //  $config            SYNTHETIC
        //  $this$openSession  
        //    StackMapTable: 00 0E FF 00 74 00 0C 07 01 4E 07 00 02 07 00 B2 07 00 4F 07 01 88 00 07 01 B1 01 07 01 B1 07 01 B6 01 07 00 99 00 00 FE 00 28 07 00 04 07 01 94 01 40 01 F8 00 0F FF 00 64 00 0E 07 01 4E 07 00 02 07 00 B2 07 00 4F 07 01 88 07 01 C0 07 01 B1 07 01 B1 01 07 01 B1 07 01 B6 01 01 07 00 99 00 00 FF 00 23 00 10 07 01 4E 07 00 02 07 00 B2 07 00 4F 07 01 88 07 01 C0 07 01 B1 07 01 B1 01 07 01 B1 07 01 B6 01 01 07 00 99 07 00 04 01 00 01 07 01 B6 FF 00 1F 00 20 07 01 4E 07 00 02 07 00 B2 07 00 4F 07 01 88 07 01 C0 07 01 B1 07 01 B1 01 07 01 B1 07 01 B6 01 01 07 00 99 07 00 04 01 07 00 4D 01 01 07 01 B1 07 00 99 00 00 00 00 00 00 00 00 00 00 07 01 B6 00 00 31 40 07 00 04 FF 00 79 00 20 07 01 4E 07 00 02 07 00 B2 07 00 4F 07 01 88 07 01 C0 07 01 B1 07 01 B1 01 07 01 B1 07 01 B6 01 01 07 00 99 07 00 04 01 07 00 4D 01 01 07 01 B1 07 00 99 00 00 00 07 01 94 07 02 0F 00 00 00 00 00 07 01 B6 00 05 07 02 11 07 02 0F 01 07 02 11 07 00 04 FF 00 03 00 20 07 01 4E 07 00 02 07 00 B2 07 00 4F 07 01 88 07 01 C0 07 01 B1 07 01 B1 01 07 01 B1 07 01 B6 01 01 07 00 99 07 00 04 01 07 00 4D 01 01 07 01 B1 07 00 99 00 00 00 07 01 94 07 02 0F 00 00 00 00 00 07 01 B6 00 05 07 02 11 07 02 0F 01 07 02 11 07 02 11 FF 00 5F 00 20 07 01 4E 07 00 02 07 00 B2 07 00 4F 07 01 88 07 01 C0 07 01 B1 07 01 B1 01 07 01 B1 07 01 B6 01 01 07 00 99 07 00 04 01 07 00 4D 01 01 07 01 B1 07 00 99 00 00 00 07 01 94 07 02 0F 00 00 00 00 00 07 01 B6 00 05 07 02 11 07 02 0F 01 07 02 11 07 00 04 FF 00 03 00 20 07 01 4E 07 00 02 07 00 B2 07 00 4F 07 01 88 07 01 C0 07 01 B1 07 01 B1 01 07 01 B1 07 01 B6 01 01 07 00 99 07 00 04 01 07 00 4D 01 01 07 01 B1 07 00 99 00 00 00 07 01 94 07 02 0F 00 00 00 00 00 07 01 B6 00 05 07 02 11 07 02 0F 01 07 02 11 07 02 11 FF 00 1D 00 0E 07 01 4E 07 00 02 07 00 B2 07 00 4F 07 01 88 07 01 C0 07 01 B1 07 01 B1 01 07 01 B1 07 01 B6 01 01 07 00 99 00 00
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
    
    private static final ItemStack reload$lambda$13$lambda$12$lambda$11(final DonateCommand this$0, final ItemConfiguration $listTemplate, final DonateGiveGuiConfiguration $config, final InventoryPage <unused var>, final Player player) {
        return (ItemStack)this$0.grantRepository.openSession(DonateCommand::reload$lambda$13$lambda$12$lambda$11$lambda$10);
    }
    
    private static final IconHandlerFactory reload$lambda$13$lambda$12(final DonateCommand this$0, final ItemConfiguration $listTemplate, final DonateGiveGuiConfiguration $config) {
        return new IconBuilder().setIconUpdate(DonateCommand::reload$lambda$13$lambda$12$lambda$11).build();
    }
    
    private static final Unit handleClick$lambda$19$lambda$18$lambda$15(final DonateGiveGuiConfiguration.Donate $donate, final User user) {
        user.data().add((Node)((InheritanceNode.Builder)InheritanceNode.builder($donate.getGroup()).expiry((TemporalAmount)$donate.getDuration())).build());
        user.data().add((Node)((PermissionNode.Builder)((PermissionNode.Builder)PermissionNode.builder($donate.getGroup() + ".givedonate").expiry((TemporalAmount)$donate.getDuration())).value(false)).build());
        return Unit.INSTANCE;
    }
    
    private static final void handleClick$lambda$19$lambda$18$lambda$16(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Unit handleClick$lambda$19$lambda$18(final Player $player, final DonateGiveGuiConfiguration.Donate $donate, final DonateCommand this$0, final Player $targetPlayer, final SessionEnvironment $this$openSession) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     2: ldc_w           "$this$openSession"
        //     5: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     8: aload           $this$openSession
        //    10: astore          6
        //    12: ldc_w           "FROM GivenDonate WHERE issuerUuid = :uuid AND grantedGroupId = :group"
        //    15: astore          hql$iv
        //    17: iconst_0       
        //    18: istore          $i$f$createSelectionQuery
        //    20: aload           this_$iv
        //    22: invokevirtual   ru/elementcraft/commons/universal/database/hibernate/session/SessionEnvironment.getSession:()Lru/elementcraft/commons/__libraries__/org/hibernate/Session;
        //    25: aload           hql$iv
        //    27: ldc_w           Lru/elementcraft/grant/repository/entity/GivenDonate;.class
        //    30: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/Session.createSelectionQuery:(Ljava/lang/String;Ljava/lang/Class;)Lru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery;
        //    35: dup            
        //    36: ldc_w           "createSelectionQuery(...)"
        //    39: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    42: ldc_w           "uuid"
        //    45: aload_0         /* $player */
        //    46: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //    51: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery.setParameter:(Ljava/lang/String;Ljava/lang/Object;)Lru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery;
        //    56: ldc_w           "group"
        //    59: aload_1         /* $donate */
        //    60: invokevirtual   ru/elementcraft/grant/configuration/DonateGiveGuiConfiguration$Donate.getGroup:()Ljava/lang/String;
        //    63: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery.setParameter:(Ljava/lang/String;Ljava/lang/Object;)Lru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery;
        //    68: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery.list:()Ljava/util/List;
        //    73: dup            
        //    74: ldc_w           "list(...)"
        //    77: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    80: checkcast       Ljava/lang/Iterable;
        //    83: astore          5
        //    85: nop            
        //    86: iconst_0       
        //    87: istore          $i$f$filter
        //    89: aload           $this$filter$iv
        //    91: astore          7
        //    93: new             Ljava/util/ArrayList;
        //    96: dup            
        //    97: invokespecial   java/util/ArrayList.<init>:()V
        //   100: checkcast       Ljava/util/Collection;
        //   103: astore          destination$iv$iv
        //   105: iconst_0       
        //   106: istore          $i$f$filterTo
        //   108: aload           $this$filterTo$iv$iv
        //   110: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   115: astore          10
        //   117: aload           10
        //   119: invokeinterface java/util/Iterator.hasNext:()Z
        //   124: ifeq            175
        //   127: aload           10
        //   129: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   134: astore          element$iv$iv
        //   136: aload           element$iv$iv
        //   138: checkcast       Lru/elementcraft/grant/repository/entity/GivenDonate;
        //   141: astore          it
        //   143: iconst_0       
        //   144: istore          $i$a$-filter-DonateCommand$handleClick$1$1$1
        //   146: aload           it
        //   148: invokevirtual   ru/elementcraft/grant/repository/entity/GivenDonate.getExpired:()Z
        //   151: ifne            158
        //   154: iconst_1       
        //   155: goto            159
        //   158: iconst_0       
        //   159: ifeq            117
        //   162: aload           destination$iv$iv
        //   164: aload           element$iv$iv
        //   166: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   171: pop            
        //   172: goto            117
        //   175: aload           destination$iv$iv
        //   177: checkcast       Ljava/util/List;
        //   180: nop            
        //   181: checkcast       Ljava/util/Collection;
        //   184: invokeinterface java/util/Collection.isEmpty:()Z
        //   189: ifne            196
        //   192: iconst_1       
        //   193: goto            197
        //   196: iconst_0       
        //   197: ifeq            228
        //   200: aload_0         /* $player */
        //   201: aload_2         /* this$0 */
        //   202: getfield        ru/elementcraft/grant/commands/DonateCommand.configurationProvider:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //   205: invokeinterface ru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider.get:()Ljava/lang/Object;
        //   210: checkcast       Lru/elementcraft/grant/configuration/Configuration;
        //   213: invokevirtual   ru/elementcraft/grant/configuration/Configuration.getMessageDonateAlreadyAssigned:()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   216: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   219: invokeinterface org/bukkit/entity/Player.sendMessage:(Lnet/kyori/adventure/text/ComponentLike;)V
        //   224: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   227: areturn        
        //   228: aload           $this$openSession
        //   230: astore          6
        //   232: ldc_w           "FROM GivenDonate WHERE targetUuid = :uuid"
        //   235: astore          hql$iv
        //   237: iconst_0       
        //   238: istore          $i$f$createSelectionQuery
        //   240: aload           this_$iv
        //   242: invokevirtual   ru/elementcraft/commons/universal/database/hibernate/session/SessionEnvironment.getSession:()Lru/elementcraft/commons/__libraries__/org/hibernate/Session;
        //   245: aload           hql$iv
        //   247: ldc_w           Lru/elementcraft/grant/repository/entity/GivenDonate;.class
        //   250: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/Session.createSelectionQuery:(Ljava/lang/String;Ljava/lang/Class;)Lru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery;
        //   255: dup            
        //   256: ldc_w           "createSelectionQuery(...)"
        //   259: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   262: ldc_w           "uuid"
        //   265: aload_3         /* $targetPlayer */
        //   266: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //   271: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery.setParameter:(Ljava/lang/String;Ljava/lang/Object;)Lru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery;
        //   276: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/query/SelectionQuery.list:()Ljava/util/List;
        //   281: dup            
        //   282: ldc_w           "list(...)"
        //   285: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   288: checkcast       Ljava/util/Collection;
        //   291: invokeinterface java/util/Collection.isEmpty:()Z
        //   296: ifne            303
        //   299: iconst_1       
        //   300: goto            304
        //   303: iconst_0       
        //   304: ifeq            335
        //   307: aload_0         /* $player */
        //   308: aload_2         /* this$0 */
        //   309: getfield        ru/elementcraft/grant/commands/DonateCommand.configurationProvider:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //   312: invokeinterface ru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider.get:()Ljava/lang/Object;
        //   317: checkcast       Lru/elementcraft/grant/configuration/Configuration;
        //   320: invokevirtual   ru/elementcraft/grant/configuration/Configuration.getMessageTargetAlreadyHasDonateAssigned:()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   323: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   326: invokeinterface org/bukkit/entity/Player.sendMessage:(Lnet/kyori/adventure/text/ComponentLike;)V
        //   331: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   334: areturn        
        //   335: new             Lru/elementcraft/grant/repository/entity/GivenDonate;
        //   338: dup            
        //   339: aload_0         /* $player */
        //   340: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //   345: dup            
        //   346: ldc_w           "getUniqueId(...)"
        //   349: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   352: aload_3         /* $targetPlayer */
        //   353: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //   358: dup            
        //   359: ldc_w           "getUniqueId(...)"
        //   362: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   365: invokestatic    java/time/Instant.now:()Ljava/time/Instant;
        //   368: aload_1         /* $donate */
        //   369: invokevirtual   ru/elementcraft/grant/configuration/DonateGiveGuiConfiguration$Donate.getDuration:()Ljava/time/Duration;
        //   372: checkcast       Ljava/time/temporal/TemporalAmount;
        //   375: invokevirtual   java/time/Instant.plus:(Ljava/time/temporal/TemporalAmount;)Ljava/time/Instant;
        //   378: dup            
        //   379: ldc_w           "plus(...)"
        //   382: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   385: aload_1         /* $donate */
        //   386: invokevirtual   ru/elementcraft/grant/configuration/DonateGiveGuiConfiguration$Donate.getGroup:()Ljava/lang/String;
        //   389: invokespecial   ru/elementcraft/grant/repository/entity/GivenDonate.<init>:(Ljava/util/UUID;Ljava/util/UUID;Ljava/time/Instant;Ljava/lang/String;)V
        //   392: astore          entity
        //   394: aload           $this$openSession
        //   396: aload           entity
        //   398: invokevirtual   ru/elementcraft/commons/universal/database/hibernate/session/SessionEnvironment.persist:(Ljava/lang/Object;)Ljava/lang/Object;
        //   401: pop            
        //   402: aload           $this$openSession
        //   404: invokevirtual   ru/elementcraft/commons/universal/database/hibernate/session/SessionEnvironment.getSession:()Lru/elementcraft/commons/__libraries__/org/hibernate/Session;
        //   407: invokeinterface ru/elementcraft/commons/__libraries__/org/hibernate/Session.flush:()V
        //   412: invokestatic    net/luckperms/api/LuckPermsProvider.get:()Lnet/luckperms/api/LuckPerms;
        //   415: invokeinterface net/luckperms/api/LuckPerms.getUserManager:()Lnet/luckperms/api/model/user/UserManager;
        //   420: aload_3         /* $targetPlayer */
        //   421: invokeinterface org/bukkit/entity/Player.getUniqueId:()Ljava/util/UUID;
        //   426: aload_1         /* $donate */
        //   427: invokedynamic   BootstrapMethod #7, invoke:(Lru/elementcraft/grant/configuration/DonateGiveGuiConfiguration$Donate;)Lkotlin/jvm/functions/Function1;
        //   432: invokedynamic   BootstrapMethod #8, accept:(Lkotlin/jvm/functions/Function1;)Ljava/util/function/Consumer;
        //   437: invokeinterface net/luckperms/api/model/user/UserManager.modifyUser:(Ljava/util/UUID;Ljava/util/function/Consumer;)Ljava/util/concurrent/CompletableFuture;
        //   442: pop            
        //   443: aload_3         /* $targetPlayer */
        //   444: invokestatic    com/projectkorra/projectkorra/BendingPlayer.getBendingPlayer:(Lorg/bukkit/entity/Player;)Lcom/projectkorra/projectkorra/BendingPlayer;
        //   447: dup            
        //   448: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   451: astore          6
        //   453: aload           6
        //   455: astore          bendingPlayer
        //   457: iconst_0       
        //   458: istore          $i$a$-also-DonateCommand$handleClick$1$1$3
        //   460: aload_1         /* $donate */
        //   461: invokevirtual   ru/elementcraft/grant/configuration/DonateGiveGuiConfiguration$Donate.getElements:()Ljava/util/Set;
        //   464: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //   469: astore          9
        //   471: aload           9
        //   473: invokeinterface java/util/Iterator.hasNext:()Z
        //   478: ifeq            544
        //   481: aload           9
        //   483: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   488: checkcast       Ljava/lang/String;
        //   491: astore          elementName
        //   493: aload           elementName
        //   495: invokestatic    com/projectkorra/projectkorra/Element.getElement:(Ljava/lang/String;)Lcom/projectkorra/projectkorra/Element;
        //   498: astore          element
        //   500: aload           bendingPlayer
        //   502: aload           element
        //   504: iconst_0       
        //   505: invokevirtual   com/projectkorra/projectkorra/BendingPlayer.hasElement:(Lcom/projectkorra/projectkorra/Element;Z)Z
        //   508: ifne            471
        //   511: aload           entity
        //   513: invokevirtual   ru/elementcraft/grant/repository/entity/GivenDonate.getGivenElements:()Ljava/util/Set;
        //   516: aload           elementName
        //   518: invokeinterface java/util/Set.add:(Ljava/lang/Object;)Z
        //   523: pop            
        //   524: aload           bendingPlayer
        //   526: aload           element
        //   528: invokevirtual   com/projectkorra/projectkorra/BendingPlayer.addElement:(Lcom/projectkorra/projectkorra/Element;)V
        //   531: aload           bendingPlayer
        //   533: invokestatic    com/projectkorra/projectkorra/GeneralMethods.saveElements:(Lcom/projectkorra/projectkorra/BendingPlayer;)V
        //   536: aload           bendingPlayer
        //   538: invokestatic    com/projectkorra/projectkorra/GeneralMethods.saveSubElements:(Lcom/projectkorra/projectkorra/BendingPlayer;)V
        //   541: goto            471
        //   544: nop            
        //   545: nop            
        //   546: aload_1         /* $donate */
        //   547: invokevirtual   ru/elementcraft/grant/configuration/DonateGiveGuiConfiguration$Donate.getDuration:()Ljava/time/Duration;
        //   550: getstatic       java/time/temporal/ChronoUnit.SECONDS:Ljava/time/temporal/ChronoUnit;
        //   553: iconst_0       
        //   554: iconst_2       
        //   555: aconst_null    
        //   556: invokestatic    ru/elementcraft/commons/universal/ExtensionsKt.truncate$default:(Ljava/time/Duration;Ljava/time/temporal/ChronoUnit;ZILjava/lang/Object;)Ljava/time/Duration;
        //   559: invokestatic    ru/elementcraft/commons/__libraries__/io/github/blackbaroness/durationserializer/DurationFormats.mediumLengthRussian:()Lru/elementcraft/commons/__libraries__/io/github/blackbaroness/durationserializer/format/DurationFormat;
        //   562: dup            
        //   563: ldc_w           "mediumLengthRussian(...)"
        //   566: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   569: invokestatic    ru/elementcraft/commons/universal/ExtensionsKt.format:(Ljava/time/Duration;Lru/elementcraft/commons/__libraries__/io/github/blackbaroness/durationserializer/format/DurationFormat;)Ljava/lang/String;
        //   572: astore          duration
        //   574: aload_0         /* $player */
        //   575: aload_2         /* this$0 */
        //   576: getfield        ru/elementcraft/grant/commands/DonateCommand.configurationProvider:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //   579: invokeinterface ru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider.get:()Ljava/lang/Object;
        //   584: checkcast       Lru/elementcraft/grant/configuration/Configuration;
        //   587: invokevirtual   ru/elementcraft/grant/configuration/Configuration.getMessageGaveIssuer:()Ljava/lang/String;
        //   590: iconst_3       
        //   591: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   594: astore          7
        //   596: aload           7
        //   598: iconst_0       
        //   599: ldc_w           "duration"
        //   602: aload           duration
        //   604: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.unparsed:(Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   607: aastore        
        //   608: aload           7
        //   610: iconst_1       
        //   611: ldc_w           "target"
        //   614: aload_3         /* $targetPlayer */
        //   615: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //   620: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.unparsed:(Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   623: aastore        
        //   624: aload           7
        //   626: iconst_2       
        //   627: ldc_w           "group"
        //   630: aload_1         /* $donate */
        //   631: invokevirtual   ru/elementcraft/grant/configuration/DonateGiveGuiConfiguration$Donate.getGroupName:()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   634: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   637: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.component:(Ljava/lang/String;Lnet/kyori/adventure/text/ComponentLike;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   640: aastore        
        //   641: aload           7
        //   643: aconst_null    
        //   644: iconst_2       
        //   645: aconst_null    
        //   646: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   649: invokeinterface org/bukkit/entity/Player.sendMessage:(Lnet/kyori/adventure/text/Component;)V
        //   654: aload_3         /* $targetPlayer */
        //   655: aload_2         /* this$0 */
        //   656: getfield        ru/elementcraft/grant/commands/DonateCommand.configurationProvider:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //   659: invokeinterface ru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider.get:()Ljava/lang/Object;
        //   664: checkcast       Lru/elementcraft/grant/configuration/Configuration;
        //   667: invokevirtual   ru/elementcraft/grant/configuration/Configuration.getMessageGaveTarget:()Ljava/lang/String;
        //   670: iconst_3       
        //   671: anewarray       Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;
        //   674: astore          7
        //   676: aload           7
        //   678: iconst_0       
        //   679: ldc_w           "duration"
        //   682: aload           duration
        //   684: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.unparsed:(Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   687: aastore        
        //   688: aload           7
        //   690: iconst_1       
        //   691: ldc_w           "issuer"
        //   694: aload_0         /* $player */
        //   695: invokeinterface org/bukkit/entity/Player.getName:()Ljava/lang/String;
        //   700: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.unparsed:(Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   703: aastore        
        //   704: aload           7
        //   706: iconst_2       
        //   707: ldc_w           "group"
        //   710: aload_1         /* $donate */
        //   711: invokevirtual   ru/elementcraft/grant/configuration/DonateGiveGuiConfiguration$Donate.getGroupName:()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   714: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   717: invokestatic    net/kyori/adventure/text/minimessage/tag/resolver/Placeholder.component:(Ljava/lang/String;Lnet/kyori/adventure/text/ComponentLike;)Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver$Single;
        //   720: aastore        
        //   721: aload           7
        //   723: aconst_null    
        //   724: iconst_2       
        //   725: aconst_null    
        //   726: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.parseMiniMessage$default:(Ljava/lang/String;[Lnet/kyori/adventure/text/minimessage/tag/resolver/TagResolver;Lnet/kyori/adventure/text/minimessage/MiniMessage;ILjava/lang/Object;)Lnet/kyori/adventure/text/Component;
        //   729: invokeinterface org/bukkit/entity/Player.sendMessage:(Lnet/kyori/adventure/text/Component;)V
        //   734: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   737: areturn        
        //    MethodParameters:
        //  Name               Flags      
        //  -----------------  ---------
        //  $player            SYNTHETIC
        //  $donate            SYNTHETIC
        //  this$0             SYNTHETIC
        //  $targetPlayer      SYNTHETIC
        //  $this$openSession  
        //    StackMapTable: 00 0C FF 00 75 00 0B 07 01 4E 07 00 4D 07 00 02 07 01 4E 07 01 88 07 01 B1 01 07 01 B1 07 01 B6 01 07 00 99 00 00 FE 00 28 07 00 04 07 01 94 01 40 01 F8 00 0F 14 40 01 1E FF 00 4A 00 0B 07 01 4E 07 00 4D 07 00 02 07 01 4E 07 01 88 07 01 B1 07 01 88 07 02 11 01 01 07 00 99 00 00 40 01 1E FF 00 87 00 0B 07 01 4E 07 00 4D 07 00 02 07 01 4E 07 01 88 07 01 94 07 03 1D 07 03 1D 01 07 00 99 07 00 04 00 00 FB 00 48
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
    
    private static final Unit handleClick$lambda$19(final DonateCommand this$0, final Player $player, final DonateGiveGuiConfiguration.Donate $donate, final Player $targetPlayer) {
        this$0.grantRepository.openSession(DonateCommand::handleClick$lambda$19$lambda$18);
        return Unit.INSTANCE;
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u0012
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b""" }, d2 = { "Lru/elementcraft/grant/commands/DonateCommand$Session;", "Lru/boomearo/menuinv/api/session/InventorySessionImpl;", "target", "Lorg/bukkit/entity/Player;", "<init>", "(Lru/elementcraft/grant/commands/DonateCommand;Lorg/bukkit/entity/Player;)V", "getTarget", "()Lorg/bukkit/entity/Player;", "element-grant" })
    private final class Session extends InventorySessionImpl
    {
        @NotNull
        private final Player target;
        
        public Session(final Player target) {
            Intrinsics.checkNotNullParameter((Object)target, "target");
            this.target = target;
        }
        
        @NotNull
        public final Player getTarget() {
            return this.target;
        }
    }
}
