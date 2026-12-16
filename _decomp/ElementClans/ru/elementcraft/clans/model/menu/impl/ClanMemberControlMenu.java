// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.menu.impl;

import ru.boomearo.menuinv.api.session.InventorySessionImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ru.elementcraft.clans.model.entity.PlayerData;
import net.kyori.adventure.text.Component;
import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import org.bukkit.command.CommandSender;
import ru.elementcraft.commons.paper.LocalOfflinePlayer;
import org.bukkit.event.inventory.ClickType;
import ru.boomearo.menuinv.api.icon.ItemIcon;
import ru.elementcraft.clans.model.MemberRole;
import org.bukkit.OfflinePlayer;
import java.util.UUID;
import net.kyori.adventure.text.minimessage.MiniMessage;
import ru.elementcraft.commons.paper.ExtensionsKt;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.bukkit.entity.Player;
import ru.elementcraft.clans.model.PlayerDataSnapshot;
import ru.boomearo.menuinv.api.session.InventorySession;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import org.bukkit.inventory.ItemStack;
import ru.boomearo.menuinv.api.InventoryPage;
import ru.elementcraft.commons.paper.configuration.configurate.type.MenuTemplate;
import ru.boomearo.menuinv.api.icon.IconBuilder;
import ru.boomearo.menuinv.api.icon.ElementBuilder;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function3;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import ru.boomearo.menuinv.api.PluginPage;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;
import ru.elementcraft.clans.configuration.Configuration;
import ru.elementcraft.clans.view.ViewService;
import ru.elementcraft.clans.view.MenuService;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Provider;
import ru.elementcraft.commons.paper.NamelessPluginPage;
import ru.elementcraft.clans.controller.ClanController;
import org.bukkit.Server;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.clans.configuration.MessagesConfiguration;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.clans.configuration.MenusConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.clans.model.menu.ElementClansMenu;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u0086\u0001
                                                   \u0002\u0018\u0002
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
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001/Bw\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010	\u001a\b\u0012\u0004\u0012\u00020\u000b0
                                                   \u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0003\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020"H\u0002J\u0018\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020%2\u0006\u0010!\u001a\u00020"H\u0002J\u0018\u0010&\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020%2\u0006\u0010!\u001a\u00020"H\u0002J \u0010'\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020%2\u0006\u0010!\u001a\u00020"2\u0006\u0010(\u001a\u00020)H\u0002J\u0018\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001b\u0010\u001c¨\u00060""" }, d2 = { "Lru/elementcraft/clans/model/menu/impl/ClanMemberControlMenu;", "Lru/elementcraft/clans/model/menu/ElementClansMenu;", "menus", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/clans/configuration/MenusConfiguration;", "messages", "Lru/elementcraft/clans/configuration/MessagesConfiguration;", "plugin", "Lorg/bukkit/plugin/Plugin;", "menuService", "Lru/elementcraft/commons/__libraries__/jakarta/inject/Provider;", "Lru/elementcraft/clans/view/MenuService;", "server", "Lorg/bukkit/Server;", "clanController", "Lru/elementcraft/clans/controller/ClanController;", "viewService", "Lru/elementcraft/clans/view/ViewService;", "configurationProvider", "Lru/elementcraft/clans/configuration/Configuration;", "menusConfiguration", "logger", "Lorg/slf4j/Logger;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/bukkit/plugin/Plugin;Ljakarta/inject/Provider;Lorg/bukkit/Server;Lru/elementcraft/clans/controller/ClanController;Lru/elementcraft/clans/view/ViewService;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/slf4j/Logger;)V", "root", "Lru/elementcraft/commons/paper/NamelessPluginPage;", "getRoot", "()Lru/elementcraft/commons/paper/NamelessPluginPage;", "reload", "", "createMuteIcon", "Lorg/bukkit/inventory/ItemStack;", "page", "Lru/boomearo/menuinv/api/InventoryPage;", "toggleMute", "player", "Lorg/bukkit/entity/Player;", "kick", "setRole", "role", "Lru/elementcraft/clans/model/MemberRole;", "createInformationButton", "session", "Lru/elementcraft/clans/model/menu/impl/ClanMemberControlMenu$Session;", "template", "Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "Session", "element-clans" })
@SourceDebugExtension({ """
                        SMAP
                        ClanMemberControlMenu.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 ClanMemberControlMenu.kt
                        ru/elementcraft/clans/model/menu/impl/ClanMemberControlMenu
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,238:1
                        1557#2:239
                        1628#2,3:240
                        *S KotlinDebug
                        *F
                        + 1 ClanMemberControlMenu.kt
                        ru/elementcraft/clans/model/menu/impl/ClanMemberControlMenu
                        *L
                        221#1:239
                        221#1:240,3
                        *E
                        """ })
public final class ClanMemberControlMenu extends ElementClansMenu
{
    @NotNull
    private final ConfigurationProvider<MenusConfiguration> menus;
    @NotNull
    private final ConfigurationProvider<MessagesConfiguration> messages;
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final Server server;
    @NotNull
    private final ClanController clanController;
    @NotNull
    private final NamelessPluginPage root;
    
    @Inject
    public ClanMemberControlMenu(@NotNull final ConfigurationProvider<MenusConfiguration> menus, @NotNull final ConfigurationProvider<MessagesConfiguration> messages, @NotNull final Plugin plugin, @NotNull final Provider<MenuService> menuService, @NotNull final Server server, @NotNull final ClanController clanController, @NotNull final ViewService viewService, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final ConfigurationProvider<MenusConfiguration> menusConfiguration, @NotNull final Logger logger) {
        Intrinsics.checkNotNullParameter((Object)menus, "menus");
        Intrinsics.checkNotNullParameter((Object)messages, "messages");
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)menuService, "menuService");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)clanController, "clanController");
        Intrinsics.checkNotNullParameter((Object)viewService, "viewService");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)menusConfiguration, "menusConfiguration");
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        super(viewService, configurationProvider, menuService, menusConfiguration, logger);
        this.menus = menus;
        this.messages = messages;
        this.plugin = plugin;
        this.server = server;
        this.clanController = clanController;
        this.root = new NamelessPluginPage(this.plugin);
    }
    
    @NotNull
    public final NamelessPluginPage getRoot() {
        return this.root;
    }
    
    @Override
    public void reload() {
        final MenuTemplate $this$reload_u24lambda_u2410 = ((MenusConfiguration)this.menus.get()).getClanMemberControl();
        final int n = 0;
        ElementClansMenu.createStaticButton$default(this, ElementClansMenu.createStaticButton$default(this, ElementClansMenu.createStaticButton$default(this, ElementClansMenu.createStaticButton$default(this, ElementClansMenu.createStaticButton$default(this, ElementClansMenu.createStaticButton$default(this, ElementClansMenu.createStaticButton$default(this, $this$reload_u24lambda_u2410.registerMenu(this.plugin, (PluginPage)this.root, new TagResolver[0]), $this$reload_u24lambda_u2410, '<', null, ClanMemberControlMenu::reload$lambda$10$lambda$1, 4, null), $this$reload_u24lambda_u2410, 'I', ClanMemberControlMenu::reload$lambda$10$lambda$2, null, 8, null), $this$reload_u24lambda_u2410, 'Z', null, ClanMemberControlMenu::reload$lambda$10$lambda$3, 4, null), $this$reload_u24lambda_u2410, 'D', null, ClanMemberControlMenu::reload$lambda$10$lambda$4, 4, null), $this$reload_u24lambda_u2410, 'W', null, ClanMemberControlMenu::reload$lambda$10$lambda$5, 4, null), $this$reload_u24lambda_u2410, 'P', null, ClanMemberControlMenu::reload$lambda$10$lambda$6, 4, null), $this$reload_u24lambda_u2410, 'K', null, ClanMemberControlMenu::reload$lambda$10$lambda$7, 4, null).setImmutableIngredient('M', (ElementBuilder)new IconBuilder().setIconClick(ClanMemberControlMenu::reload$lambda$10$lambda$8).setIconUpdate(ClanMemberControlMenu::reload$lambda$10$lambda$9));
    }
    
    private final ItemStack createMuteIcon(final InventoryPage page) {
        final InventorySession session = page.getSession();
        Intrinsics.checkNotNull((Object)session, "null cannot be cast to non-null type ru.elementcraft.clans.model.menu.impl.ClanMemberControlMenu.Session");
        final PlayerDataSnapshot targetSnapshot = ((Session)session).getTargetPlayerDataSnapshot();
        ItemStack itemStack;
        if (targetSnapshot.isMuted()) {
            final ItemConfiguration value = ((MenusConfiguration)this.menus.get()).getClanMemberControl().getItemTemplates().get('U');
            Intrinsics.checkNotNull((Object)value);
            itemStack = value.toItem();
        }
        else {
            final ItemConfiguration value2 = ((MenusConfiguration)this.menus.get()).getClanMemberControl().getItemTemplates().get('M');
            Intrinsics.checkNotNull((Object)value2);
            itemStack = value2.toItem();
        }
        return itemStack;
    }
    
    private final void toggleMute(final Player player, final InventoryPage page) {
        this.callAndHandleAsync(player, (Function0<Unit>)ClanMemberControlMenu::toggleMute$lambda$11);
    }
    
    private final void kick(final Player player, final InventoryPage page) {
        final InventorySession session = page.getSession();
        Intrinsics.checkNotNull((Object)session, "null cannot be cast to non-null type ru.elementcraft.clans.model.menu.impl.ClanMemberControlMenu.Session");
        final PlayerDataSnapshot snapshot = ((Session)session).getTargetPlayerDataSnapshot();
        final UUID targetUuid = snapshot.getUuid();
        final OfflinePlayer offlinePlayer = this.server.getOfflinePlayer(targetUuid);
        Intrinsics.checkNotNullExpressionValue((Object)offlinePlayer, "getOfflinePlayer(...)");
        final OfflinePlayer targetOfflinePlayer = offlinePlayer;
        final MenuService menuService = (MenuService)this.getMenuService().get();
        final String confirmationTitleKick = ((MenusConfiguration)this.menus.get()).getConfirmationTitleKick();
        final TagResolver[] array = { null };
        final int n = 0;
        final String s = "player";
        String name;
        if ((name = targetOfflinePlayer.getName()) == null) {
            name = "?";
        }
        array[n] = (TagResolver)Placeholder.unparsed(s, name);
        menuService.openConfirmationMenu(player, ExtensionsKt.parseMiniMessage$default(confirmationTitleKick, array, (MiniMessage)null, 2, (Object)null)).thenAcceptSync(ClanMemberControlMenu::kick$lambda$16);
    }
    
    private final void setRole(final Player player, final InventoryPage page, final MemberRole role) {
        this.callAndHandleAsync(player, (Function0<Unit>)ClanMemberControlMenu::setRole$lambda$17);
    }
    
    private final ItemStack createInformationButton(final Session session, final ItemConfiguration template) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        ru/elementcraft/clans/model/menu/impl/ClanMemberControlMenu.messages:Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;
        //     4: invokeinterface ru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider.get:()Ljava/lang/Object;
        //     9: checkcast       Lru/elementcraft/clans/configuration/MessagesConfiguration;
        //    12: astore_3        /* messages */
        //    13: aload_1         /* session */
        //    14: invokevirtual   ru/elementcraft/clans/model/menu/impl/ClanMemberControlMenu$Session.getTargetPlayerDataSnapshot:()Lru/elementcraft/clans/model/PlayerDataSnapshot;
        //    17: astore          snapshot
        //    19: aload_0         /* this */
        //    20: getfield        ru/elementcraft/clans/model/menu/impl/ClanMemberControlMenu.server:Lorg/bukkit/Server;
        //    23: aload           snapshot
        //    25: invokevirtual   ru/elementcraft/clans/model/PlayerDataSnapshot.getUuid:()Ljava/util/UUID;
        //    28: invokeinterface org/bukkit/Server.getOfflinePlayer:(Ljava/util/UUID;)Lorg/bukkit/OfflinePlayer;
        //    33: dup            
        //    34: ldc_w           "getOfflinePlayer(...)"
        //    37: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    40: astore          offlinePlayer
        //    42: aload           snapshot
        //    44: invokevirtual   ru/elementcraft/clans/model/PlayerDataSnapshot.getHeadTexture:()Ljava/lang/String;
        //    47: astore          6
        //    49: aload_2         /* template */
        //    50: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.getDisplayName:()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //    53: astore          8
        //    55: aload           8
        //    57: ifnull          165
        //    60: aload           8
        //    62: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //    65: ldc_w           "%lp_prefix%"
        //    68: aload           snapshot
        //    70: invokevirtual   ru/elementcraft/clans/model/PlayerDataSnapshot.getLuckPermsPrefix:()Ljava/lang/String;
        //    73: dup            
        //    74: ifnull          86
        //    77: bipush          38
        //    79: invokestatic    ru/elementcraft/commons/paper/ExtensionsKt.translateAlternateColorCodes:(Ljava/lang/String;C)Ljava/lang/String;
        //    82: dup            
        //    83: ifnonnull       90
        //    86: pop            
        //    87: ldc_w           ""
        //    90: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/Component;
        //    93: astore          9
        //    95: aload           9
        //    97: ifnull          165
        //   100: aload           9
        //   102: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   105: ldc_w           "%player_name%"
        //   108: aload           offlinePlayer
        //   110: invokeinterface org/bukkit/OfflinePlayer.getPlayer:()Lorg/bukkit/entity/Player;
        //   115: dup            
        //   116: ifnull          128
        //   119: invokeinterface org/bukkit/entity/Player.getDisplayName:()Ljava/lang/String;
        //   124: dup            
        //   125: ifnonnull       144
        //   128: pop            
        //   129: aload           offlinePlayer
        //   131: invokeinterface org/bukkit/OfflinePlayer.getName:()Ljava/lang/String;
        //   136: dup            
        //   137: ifnonnull       144
        //   140: pop            
        //   141: ldc_w           "?"
        //   144: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/Component;
        //   147: astore          10
        //   149: aload           10
        //   151: ifnull          165
        //   154: aload           10
        //   156: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   159: invokestatic    ru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapperKt.wrap:(Lnet/kyori/adventure/text/ComponentLike;)Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   162: goto            166
        //   165: aconst_null    
        //   166: astore          7
        //   168: aload_2         /* template */
        //   169: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.getLore:()Ljava/util/List;
        //   172: checkcast       Ljava/lang/Iterable;
        //   175: astore          $this$map$iv
        //   177: iconst_0       
        //   178: istore          $i$f$map
        //   180: aload           $this$map$iv
        //   182: astore          11
        //   184: new             Ljava/util/ArrayList;
        //   187: dup            
        //   188: aload           $this$map$iv
        //   190: bipush          10
        //   192: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   195: invokespecial   java/util/ArrayList.<init>:(I)V
        //   198: checkcast       Ljava/util/Collection;
        //   201: astore          destination$iv$iv
        //   203: iconst_0       
        //   204: istore          $i$f$mapTo
        //   206: aload           $this$mapTo$iv$iv
        //   208: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   213: astore          14
        //   215: aload           14
        //   217: invokeinterface java/util/Iterator.hasNext:()Z
        //   222: ifeq            402
        //   225: aload           14
        //   227: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   232: astore          item$iv$iv
        //   234: aload           destination$iv$iv
        //   236: aload           item$iv$iv
        //   238: checkcast       Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   241: astore          16
        //   243: astore          18
        //   245: iconst_0       
        //   246: istore          $i$a$-map-ClanMemberControlMenu$createInformationButton$1
        //   248: aload           it
        //   250: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   253: ldc_w           "%role%"
        //   256: aload           snapshot
        //   258: invokevirtual   ru/elementcraft/clans/model/PlayerDataSnapshot.getRole:()Lru/elementcraft/clans/model/MemberRole;
        //   261: dup            
        //   262: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   265: aload_3         /* messages */
        //   266: invokevirtual   ru/elementcraft/clans/model/MemberRole.translate:(Lru/elementcraft/clans/configuration/MessagesConfiguration;)Lnet/kyori/adventure/text/ComponentLike;
        //   269: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Lnet/kyori/adventure/text/ComponentLike;)Lnet/kyori/adventure/text/ComponentLike;
        //   272: ldc_w           "%rkdr%"
        //   275: aload           snapshot
        //   277: invokevirtual   ru/elementcraft/clans/model/PlayerDataSnapshot.getTotalRating:()Ljava/lang/Long;
        //   280: invokestatic    java/lang/String.valueOf:(Ljava/lang/Object;)Ljava/lang/String;
        //   283: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/Component;
        //   286: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   289: ldc_w           "%exp_gained%"
        //   292: aload           snapshot
        //   294: invokevirtual   ru/elementcraft/clans/model/PlayerDataSnapshot.getExperienceForCurrentClan:()Ljava/lang/Double;
        //   297: dup            
        //   298: ifnull          311
        //   301: invokevirtual   java/lang/Double.doubleValue:()D
        //   304: d2i            
        //   305: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   308: goto            313
        //   311: pop            
        //   312: aconst_null    
        //   313: invokestatic    java/lang/String.valueOf:(Ljava/lang/Object;)Ljava/lang/String;
        //   316: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/Component;
        //   319: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   322: ldc_w           "%clan_join_date%"
        //   325: aload           snapshot
        //   327: invokevirtual   ru/elementcraft/clans/model/PlayerDataSnapshot.getClanJoinDate:()Ljava/time/Instant;
        //   330: dup            
        //   331: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   334: getstatic       ru/elementcraft/commons/universal/DateTimeFormatters.Companion:Lru/elementcraft/commons/universal/DateTimeFormatters$Companion;
        //   337: invokevirtual   ru/elementcraft/commons/universal/DateTimeFormatters$Companion.getDayMouthYear:()Ljava/time/format/DateTimeFormatter;
        //   340: invokestatic    ru/elementcraft/commons/universal/ExtensionsKt.format:(Ljava/time/Instant;Ljava/time/format/DateTimeFormatter;)Ljava/lang/String;
        //   343: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Ljava/lang/String;)Lnet/kyori/adventure/text/Component;
        //   346: checkcast       Lnet/kyori/adventure/text/ComponentLike;
        //   349: ldc_w           "%is_muted%"
        //   352: aload_0         /* this */
        //   353: invokevirtual   ru/elementcraft/clans/model/menu/impl/ClanMemberControlMenu.getViewService:()Lru/elementcraft/clans/view/ViewService;
        //   356: aload           snapshot
        //   358: invokevirtual   ru/elementcraft/clans/model/PlayerDataSnapshot.isMuted:()Z
        //   361: invokevirtual   ru/elementcraft/clans/view/ViewService.asYesNoLabel:(Z)Lnet/kyori/adventure/text/ComponentLike;
        //   364: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Lnet/kyori/adventure/text/ComponentLike;)Lnet/kyori/adventure/text/ComponentLike;
        //   367: ldc_w           "%is_online%"
        //   370: aload_0         /* this */
        //   371: invokevirtual   ru/elementcraft/clans/model/menu/impl/ClanMemberControlMenu.getViewService:()Lru/elementcraft/clans/view/ViewService;
        //   374: aload           offlinePlayer
        //   376: invokeinterface org/bukkit/OfflinePlayer.isOnline:()Z
        //   381: invokevirtual   ru/elementcraft/clans/view/ViewService.asYesNoLabel:(Z)Lnet/kyori/adventure/text/ComponentLike;
        //   384: invokestatic    ru/elementcraft/commons/paper/adventure/AdventureExtensionsKt.replace:(Lnet/kyori/adventure/text/ComponentLike;Ljava/lang/String;Lnet/kyori/adventure/text/ComponentLike;)Lnet/kyori/adventure/text/ComponentLike;
        //   387: invokestatic    ru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapperKt.wrap:(Lnet/kyori/adventure/text/ComponentLike;)Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;
        //   390: aload           18
        //   392: swap           
        //   393: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   398: pop            
        //   399: goto            215
        //   402: aload           destination$iv$iv
        //   404: checkcast       Ljava/util/List;
        //   407: nop            
        //   408: astore          8
        //   410: aload_2         /* template */
        //   411: aconst_null    
        //   412: iconst_0       
        //   413: aload           7
        //   415: aload           8
        //   417: aconst_null    
        //   418: aconst_null    
        //   419: aload           6
        //   421: aconst_null    
        //   422: aconst_null    
        //   423: sipush          435
        //   426: aconst_null    
        //   427: invokestatic    ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.copy$default:(Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;Lorg/bukkit/Material;ILru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Ljava/util/List;Ljava/util/Set;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Short;Ljava/util/Map;ILjava/lang/Object;)Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;
        //   430: invokevirtual   ru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration.toItem:()Lorg/bukkit/inventory/ItemStack;
        //   433: areturn        
        //    MethodParameters:
        //  Name      Flags  
        //  --------  -----
        //  session   
        //  template  
        //    StackMapTable: 00 0A FF 00 56 00 09 07 00 02 07 00 4B 07 01 25 07 01 A5 07 01 0D 07 01 5C 07 01 69 00 07 01 B9 00 03 07 01 AE 07 01 69 07 01 69 FF 00 03 00 09 07 00 02 07 00 4B 07 01 25 07 01 A5 07 01 0D 07 01 5C 07 01 69 00 07 01 B9 00 03 07 01 AE 07 01 69 07 01 69 FF 00 25 00 0A 07 00 02 07 00 4B 07 01 25 07 01 A5 07 01 0D 07 01 5C 07 01 69 00 07 01 B9 07 01 CA 00 03 07 01 AE 07 01 69 07 01 CC FF 00 0F 00 0A 07 00 02 07 00 4B 07 01 25 07 01 A5 07 01 0D 07 01 5C 07 01 69 00 07 01 B9 07 01 CA 00 03 07 01 AE 07 01 69 07 01 69 FA 00 14 40 07 01 B9 FF 00 30 00 0F 07 00 02 07 00 4B 07 01 25 07 01 A5 07 01 0D 07 01 5C 07 01 69 07 01 B9 07 01 B9 07 01 D8 01 07 01 D8 07 01 E5 01 07 01 EB 00 00 FF 00 5F 00 13 07 00 02 07 00 4B 07 01 25 07 01 A5 07 01 0D 07 01 5C 07 01 69 07 01 B9 07 01 B9 07 01 D8 01 07 01 D8 07 01 E5 01 07 01 EB 07 01 CC 07 01 B9 01 07 01 E5 00 03 07 01 AE 07 01 69 07 02 11 FF 00 01 00 13 07 00 02 07 00 4B 07 01 25 07 01 A5 07 01 0D 07 01 5C 07 01 69 07 01 B9 07 01 B9 07 01 D8 01 07 01 D8 07 01 E5 01 07 01 EB 07 01 CC 07 01 B9 01 07 01 E5 00 03 07 01 AE 07 01 69 07 02 17 FF 00 58 00 0F 07 00 02 07 00 4B 07 01 25 07 01 A5 07 01 0D 07 01 5C 07 01 69 07 01 B9 07 01 B9 07 01 D8 01 07 01 D8 07 01 E5 01 07 01 EB 00 00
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
    
    private static final Unit reload$lambda$10$lambda$1$lambda$0(final ClanMemberControlMenu this$0, final Player $player) {
        ((MenuService)this$0.getMenuService().get()).openClanMembersMenu($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit reload$lambda$10$lambda$1(final ClanMemberControlMenu this$0, final InventoryPage <unused var>, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        this$0.callAndHandleAsync(player, (Function0<Unit>)ClanMemberControlMenu::reload$lambda$10$lambda$1$lambda$0);
        return Unit.INSTANCE;
    }
    
    private static final ItemStack reload$lambda$10$lambda$2(final ClanMemberControlMenu this$0, final ItemConfiguration item, final InventoryPage page, final Player <unused var>) {
        Intrinsics.checkNotNullParameter((Object)item, "item");
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        final InventorySession session = page.getSession();
        Intrinsics.checkNotNull((Object)session, "null cannot be cast to non-null type ru.elementcraft.clans.model.menu.impl.ClanMemberControlMenu.Session");
        return this$0.createInformationButton((Session)session, item);
    }
    
    private static final Unit reload$lambda$10$lambda$3(final ClanMemberControlMenu this$0, final InventoryPage page, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        this$0.setRole(player, page, MemberRole.DEPUTY);
        return Unit.INSTANCE;
    }
    
    private static final Unit reload$lambda$10$lambda$4(final ClanMemberControlMenu this$0, final InventoryPage page, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        this$0.setRole(player, page, MemberRole.MODERATOR);
        return Unit.INSTANCE;
    }
    
    private static final Unit reload$lambda$10$lambda$5(final ClanMemberControlMenu this$0, final InventoryPage page, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        this$0.setRole(player, page, MemberRole.WARRIOR);
        return Unit.INSTANCE;
    }
    
    private static final Unit reload$lambda$10$lambda$6(final ClanMemberControlMenu this$0, final InventoryPage page, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        this$0.setRole(player, page, MemberRole.PLAYER);
        return Unit.INSTANCE;
    }
    
    private static final Unit reload$lambda$10$lambda$7(final ClanMemberControlMenu this$0, final InventoryPage page, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        this$0.kick(player, page);
        return Unit.INSTANCE;
    }
    
    private static final void reload$lambda$10$lambda$8(final ClanMemberControlMenu this$0, final InventoryPage page, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNull((Object)player);
        Intrinsics.checkNotNull((Object)page);
        this$0.toggleMute(player, page);
    }
    
    private static final ItemStack reload$lambda$10$lambda$9(final ClanMemberControlMenu this$0, final InventoryPage page, final Player <unused var>) {
        Intrinsics.checkNotNull((Object)page);
        return this$0.createMuteIcon(page);
    }
    
    private static final Unit toggleMute$lambda$11(final InventoryPage $page, final ClanMemberControlMenu this$0, final Player $player) {
        final InventorySession session = $page.getSession();
        Intrinsics.checkNotNull((Object)session, "null cannot be cast to non-null type ru.elementcraft.clans.model.menu.impl.ClanMemberControlMenu.Session");
        final PlayerDataSnapshot targetSnapshot = ((Session)session).getTargetPlayerDataSnapshot();
        if (targetSnapshot.isMuted()) {
            final LocalOfflinePlayer targetOfflinePlayer = new LocalOfflinePlayer(this$0.server, targetSnapshot.getUuid());
            this$0.clanController.unmute($player, targetOfflinePlayer);
            final CommandSender commandSender = (CommandSender)$player;
            final String unmutedSender = ((MessagesConfiguration)this$0.messages.get()).getUnmutedSender();
            final TagResolver[] array = { null };
            final int n = 0;
            final String s = "player";
            String name;
            if ((name = targetOfflinePlayer.getName()) == null) {
                name = "?";
            }
            array[n] = (TagResolver)Placeholder.unparsed(s, name);
            AdventureExtensionsKt.sendMessage(commandSender, unmutedSender, array);
            final Player onlinePlayer = targetOfflinePlayer.getOnlinePlayer();
            if (onlinePlayer != null) {
                AdventureExtensionsKt.sendMessage((CommandSender)onlinePlayer, ((MessagesConfiguration)this$0.messages.get()).getUnmutedTarget(), new TagResolver[] { (TagResolver)Placeholder.unparsed("player", $player.getName()) });
            }
        }
        else {
            final ClanController clanController = this$0.clanController;
            final UUID uniqueId = $player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
            clanController.mute(uniqueId, targetSnapshot.getUuid());
            final OfflinePlayer offlinePlayer = this$0.server.getOfflinePlayer(targetSnapshot.getUuid());
            Intrinsics.checkNotNullExpressionValue((Object)offlinePlayer, "getOfflinePlayer(...)");
            final OfflinePlayer targetOfflinePlayer2 = offlinePlayer;
            final CommandSender commandSender2 = (CommandSender)$player;
            final String mutedSender = ((MessagesConfiguration)this$0.messages.get()).getMutedSender();
            final TagResolver[] array2 = { null };
            final int n2 = 0;
            final String s2 = "player";
            String name2;
            if ((name2 = targetOfflinePlayer2.getName()) == null) {
                name2 = "?";
            }
            array2[n2] = (TagResolver)Placeholder.unparsed(s2, name2);
            AdventureExtensionsKt.sendMessage(commandSender2, mutedSender, array2);
            final Player player = targetOfflinePlayer2.getPlayer();
            if (player != null) {
                AdventureExtensionsKt.sendMessage((CommandSender)player, ((MessagesConfiguration)this$0.messages.get()).getMutedTarget(), new TagResolver[] { (TagResolver)Placeholder.unparsed("player", $player.getName()) });
            }
        }
        ((MenuService)this$0.getMenuService().get()).openMemberManagement($player, targetSnapshot.getUuid());
        return Unit.INSTANCE;
    }
    
    private static final Unit kick$lambda$15$lambda$14$lambda$13$lambda$12(final Component $message, final PlayerData <unused var>, final Player player) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        player.sendMessage($message);
        return Unit.INSTANCE;
    }
    
    private static final Unit kick$lambda$15$lambda$14(final Boolean $it, final ClanMemberControlMenu this$0, final Player $player, final UUID $targetUuid, final OfflinePlayer $targetOfflinePlayer, final PlayerDataSnapshot $snapshot) {
        if (!$it) {
            ((MenuService)this$0.getMenuService().get()).openMemberManagement($player, $targetUuid);
            return Unit.INSTANCE;
        }
        final MessagesConfiguration messages = (MessagesConfiguration)this$0.messages.get();
        final ClanController clanController = this$0.clanController;
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        clanController.kick(uniqueId, $targetUuid);
        final Player player = $targetOfflinePlayer.getPlayer();
        if (player != null) {
            AdventureExtensionsKt.sendMessage((CommandSender)player, messages.getKickTarget(), new TagResolver[] { (TagResolver)Placeholder.unparsed("player", $player.getName()) });
        }
        final String kickEveryone = messages.getKickEveryone();
        final TagResolver[] array = { (TagResolver)Placeholder.unparsed("player", $player.getName()), null };
        final int n = 1;
        final String s = "target";
        String name;
        if ((name = $targetOfflinePlayer.getName()) == null) {
            name = "?";
        }
        array[n] = (TagResolver)Placeholder.unparsed(s, name);
        final Component message = ExtensionsKt.parseMiniMessage$default(kickEveryone, array, (MiniMessage)null, 2, (Object)null);
        final int n2 = 0;
        final ClanController clanController2 = this$0.clanController;
        final Integer clanId = $snapshot.getClanId();
        Intrinsics.checkNotNull((Object)clanId);
        clanController2.forEachOnlineMember(clanId, (Function2<? super PlayerData, ? super Player, Unit>)ClanMemberControlMenu::kick$lambda$15$lambda$14$lambda$13$lambda$12);
        ((MenuService)this$0.getMenuService().get()).openClanMembersMenu($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit kick$lambda$15(final ClanMemberControlMenu this$0, final Player $player, final UUID $targetUuid, final OfflinePlayer $targetOfflinePlayer, final PlayerDataSnapshot $snapshot, final Boolean it) {
        this$0.callAndHandleAsync($player, (Function0<Unit>)ClanMemberControlMenu::kick$lambda$15$lambda$14);
        return Unit.INSTANCE;
    }
    
    private static final void kick$lambda$16(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    private static final Unit setRole$lambda$17(final ClanMemberControlMenu this$0, final InventoryPage $page, final Player $player, final MemberRole $role) {
        final MessagesConfiguration messages = (MessagesConfiguration)this$0.messages.get();
        final InventorySession session = $page.getSession();
        Intrinsics.checkNotNull((Object)session, "null cannot be cast to non-null type ru.elementcraft.clans.model.menu.impl.ClanMemberControlMenu.Session");
        final UUID targetUuid = ((Session)session).getTargetPlayerDataSnapshot().getUuid();
        final ClanController clanController = this$0.clanController;
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        clanController.setRole(uniqueId, targetUuid, $role);
        final CommandSender commandSender = (CommandSender)$player;
        final String roleSetSender = messages.getRoleSetSender();
        final TagResolver[] array2;
        final TagResolver[] array = array2 = new TagResolver[2];
        final int n = 0;
        final String s = "player";
        String name;
        if ((name = this$0.server.getOfflinePlayer(targetUuid).getName()) == null) {
            name = "?";
        }
        array2[n] = (TagResolver)Placeholder.unparsed(s, name);
        array[1] = (TagResolver)Placeholder.component("role", $role.translate(messages));
        AdventureExtensionsKt.sendMessage(commandSender, roleSetSender, array);
        final Player player = this$0.server.getOfflinePlayer(targetUuid).getPlayer();
        if (player != null) {
            AdventureExtensionsKt.sendMessage((CommandSender)player, messages.getRoleSetTarget(), new TagResolver[] { (TagResolver)Placeholder.unparsed("player", $player.getName()), (TagResolver)Placeholder.component("role", $role.translate(messages)) });
        }
        ((MenuService)this$0.getMenuService().get()).openMemberManagement($player, targetUuid);
        return Unit.INSTANCE;
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u0012
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b""" }, d2 = { "Lru/elementcraft/clans/model/menu/impl/ClanMemberControlMenu$Session;", "Lru/boomearo/menuinv/api/session/InventorySessionImpl;", "targetPlayerDataSnapshot", "Lru/elementcraft/clans/model/PlayerDataSnapshot;", "<init>", "(Lru/elementcraft/clans/model/PlayerDataSnapshot;)V", "getTargetPlayerDataSnapshot", "()Lru/elementcraft/clans/model/PlayerDataSnapshot;", "element-clans" })
    public static final class Session extends InventorySessionImpl
    {
        @NotNull
        private final PlayerDataSnapshot targetPlayerDataSnapshot;
        
        public Session(@NotNull final PlayerDataSnapshot targetPlayerDataSnapshot) {
            Intrinsics.checkNotNullParameter((Object)targetPlayerDataSnapshot, "targetPlayerDataSnapshot");
            this.targetPlayerDataSnapshot = targetPlayerDataSnapshot;
        }
        
        @NotNull
        public final PlayerDataSnapshot getTargetPlayerDataSnapshot() {
            return this.targetPlayerDataSnapshot;
        }
    }
}
