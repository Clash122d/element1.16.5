// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.menu.impl;

import ru.boomearo.menuinv.api.session.InventorySessionImpl;
import kotlin.jvm.functions.Function1;
import java.util.Iterator;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import org.bukkit.event.inventory.ClickType;
import ru.boomearo.menuinv.api.icon.ItemIcon;
import kotlin.Unit;
import ru.elementcraft.clans.model.ClanDataSnapshot;
import ru.boomearo.menuinv.api.session.InventorySession;
import net.kyori.adventure.text.minimessage.MiniMessage;
import ru.elementcraft.commons.paper.ExtensionsKt;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.kyori.adventure.text.ComponentLike;
import ru.boomearo.menuinv.api.InventoryPage;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.paper.configuration.configurate.type.MenuTemplate;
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
import org.bukkit.Server;
import ru.elementcraft.clans.controller.ClanController;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.clans.configuration.MessagesConfiguration;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.clans.configuration.MenusConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.clans.model.menu.ElementClansMenu;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000j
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
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001$Bw\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010	\u001a\b\u0012\u0004\u0012\u00020\u000b0
                                                   \u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0003\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\u0018\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020!2\u0006\u0010"\u001a\u00020#H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006%""" }, d2 = { "Lru/elementcraft/clans/model/menu/impl/ClanLeaderPanelMenu;", "Lru/elementcraft/clans/model/menu/ElementClansMenu;", "menus", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/clans/configuration/MenusConfiguration;", "messages", "Lru/elementcraft/clans/configuration/MessagesConfiguration;", "plugin", "Lorg/bukkit/plugin/Plugin;", "menuService", "Lru/elementcraft/commons/__libraries__/jakarta/inject/Provider;", "Lru/elementcraft/clans/view/MenuService;", "clanController", "Lru/elementcraft/clans/controller/ClanController;", "server", "Lorg/bukkit/Server;", "viewService", "Lru/elementcraft/clans/view/ViewService;", "configurationProvider", "Lru/elementcraft/clans/configuration/Configuration;", "menusConfiguration", "logger", "Lorg/slf4j/Logger;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/bukkit/plugin/Plugin;Ljakarta/inject/Provider;Lru/elementcraft/clans/controller/ClanController;Lorg/bukkit/Server;Lru/elementcraft/clans/view/ViewService;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/slf4j/Logger;)V", "root", "Lru/elementcraft/commons/paper/NamelessPluginPage;", "getRoot", "()Lru/elementcraft/commons/paper/NamelessPluginPage;", "reload", "", "disbandClan", "player", "Lorg/bukkit/entity/Player;", "page", "Lru/boomearo/menuinv/api/InventoryPage;", "Session", "element-clans" })
@SourceDebugExtension({ """
                        SMAP
                        ClanLeaderPanelMenu.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 ClanLeaderPanelMenu.kt
                        ru/elementcraft/clans/model/menu/impl/ClanLeaderPanelMenu
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,89:1
                        1863#2,2:90
                        *S KotlinDebug
                        *F
                        + 1 ClanLeaderPanelMenu.kt
                        ru/elementcraft/clans/model/menu/impl/ClanLeaderPanelMenu
                        *L
                        78#1:90,2
                        *E
                        """ })
public final class ClanLeaderPanelMenu extends ElementClansMenu
{
    @NotNull
    private final ConfigurationProvider<MenusConfiguration> menus;
    @NotNull
    private final ConfigurationProvider<MessagesConfiguration> messages;
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final ClanController clanController;
    @NotNull
    private final Server server;
    @NotNull
    private final NamelessPluginPage root;
    
    @Inject
    public ClanLeaderPanelMenu(@NotNull final ConfigurationProvider<MenusConfiguration> menus, @NotNull final ConfigurationProvider<MessagesConfiguration> messages, @NotNull final Plugin plugin, @NotNull final Provider<MenuService> menuService, @NotNull final ClanController clanController, @NotNull final Server server, @NotNull final ViewService viewService, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final ConfigurationProvider<MenusConfiguration> menusConfiguration, @NotNull final Logger logger) {
        Intrinsics.checkNotNullParameter((Object)menus, "menus");
        Intrinsics.checkNotNullParameter((Object)messages, "messages");
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)menuService, "menuService");
        Intrinsics.checkNotNullParameter((Object)clanController, "clanController");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)viewService, "viewService");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)menusConfiguration, "menusConfiguration");
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        super(viewService, configurationProvider, menuService, menusConfiguration, logger);
        this.menus = menus;
        this.messages = messages;
        this.plugin = plugin;
        this.clanController = clanController;
        this.server = server;
        this.root = new NamelessPluginPage(this.plugin);
    }
    
    @NotNull
    public final NamelessPluginPage getRoot() {
        return this.root;
    }
    
    @Override
    public void reload() {
        final MenuTemplate $this$reload_u24lambda_u245 = ((MenusConfiguration)this.menus.get()).getClanLeaderPanel();
        final int n = 0;
        ElementClansMenu.createStaticButton$default(this, ElementClansMenu.createStaticButton$default(this, ElementClansMenu.createStaticButton$default(this, $this$reload_u24lambda_u245.registerMenu(this.plugin, (PluginPage)this.root, new TagResolver[0]), $this$reload_u24lambda_u245, '<', null, ClanLeaderPanelMenu::reload$lambda$5$lambda$1, 4, null), $this$reload_u24lambda_u245, 'D', null, ClanLeaderPanelMenu::reload$lambda$5$lambda$3, 4, null), $this$reload_u24lambda_u245, 'T', null, ClanLeaderPanelMenu::reload$lambda$5$lambda$4, 4, null);
    }
    
    private final void disbandClan(final Player player, final InventoryPage page) {
        final InventorySession session = page.getSession();
        Intrinsics.checkNotNull((Object)session, "null cannot be cast to non-null type ru.elementcraft.clans.model.menu.impl.ClanLeaderPanelMenu.Session");
        final ClanDataSnapshot snapshot = ((Session)session).getClanDataSnapshot();
        ((MenuService)this.getMenuService().get()).openConfirmationMenu(player, ExtensionsKt.parseMiniMessage$default(((MenusConfiguration)this.menus.get()).getConfirmationDisbandClan(), new TagResolver[] { (TagResolver)Placeholder.component("clan_display_name", (ComponentLike)snapshot.getDisplayName()) }, (MiniMessage)null, 2, (Object)null)).thenAcceptSync(ClanLeaderPanelMenu::disbandClan$lambda$10);
    }
    
    private static final Unit reload$lambda$5$lambda$1$lambda$0(final ClanLeaderPanelMenu this$0, final Player $player) {
        ((MenuService)this$0.getMenuService().get()).openMainMenu($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit reload$lambda$5$lambda$1(final ClanLeaderPanelMenu this$0, final InventoryPage <unused var>, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        this$0.callAndHandleAsync(player, (Function0<Unit>)ClanLeaderPanelMenu::reload$lambda$5$lambda$1$lambda$0);
        return Unit.INSTANCE;
    }
    
    private static final Unit reload$lambda$5$lambda$3$lambda$2(final ClanLeaderPanelMenu this$0, final Player $player, final InventoryPage $page) {
        this$0.disbandClan($player, $page);
        return Unit.INSTANCE;
    }
    
    private static final Unit reload$lambda$5$lambda$3(final ClanLeaderPanelMenu this$0, final InventoryPage page, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        this$0.callAndHandleAsync(player, (Function0<Unit>)ClanLeaderPanelMenu::reload$lambda$5$lambda$3$lambda$2);
        return Unit.INSTANCE;
    }
    
    private static final Unit reload$lambda$5$lambda$4(final ClanLeaderPanelMenu this$0, final InventoryPage page, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        page.close();
        player.sendMessage(ExtensionsKt.parseMiniMessage$default(((MessagesConfiguration)this$0.messages.get()).getInfoTransfer(), new TagResolver[0], (MiniMessage)null, 2, (Object)null));
        return Unit.INSTANCE;
    }
    
    private static final Unit disbandClan$lambda$9$lambda$8$lambda$6(final Player $player) {
        $player.closeInventory();
        return Unit.INSTANCE;
    }
    
    private static final Unit disbandClan$lambda$9$lambda$8(final Boolean $it, final ClanLeaderPanelMenu this$0, final Player $player) {
        if (!$it) {
            ((MenuService)this$0.getMenuService().get()).openClanLeaderPanel($player);
            return Unit.INSTANCE;
        }
        ExtensionsKt.runSync(ClanLeaderPanelMenu::disbandClan$lambda$9$lambda$8$lambda$6);
        final Iterable $this$forEach$iv = this$0.clanController.disbandClan($player).getOldMembers();
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final UUID it = (UUID)element$iv;
            final int n = 0;
            final Player player = this$0.server.getPlayer(it);
            if (player != null) {
                player.sendMessage((ComponentLike)((MessagesConfiguration)this$0.messages.get()).getClanDisbanded());
            }
        }
        return Unit.INSTANCE;
    }
    
    private static final Unit disbandClan$lambda$9(final ClanLeaderPanelMenu this$0, final Player $player, final Boolean it) {
        this$0.callAndHandleAsync($player, (Function0<Unit>)ClanLeaderPanelMenu::disbandClan$lambda$9$lambda$8);
        return Unit.INSTANCE;
    }
    
    private static final void disbandClan$lambda$10(final Function1 $tmp0, final Object p0) {
        $tmp0.invoke(p0);
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u0012
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b""" }, d2 = { "Lru/elementcraft/clans/model/menu/impl/ClanLeaderPanelMenu$Session;", "Lru/boomearo/menuinv/api/session/InventorySessionImpl;", "clanDataSnapshot", "Lru/elementcraft/clans/model/ClanDataSnapshot;", "<init>", "(Lru/elementcraft/clans/model/ClanDataSnapshot;)V", "getClanDataSnapshot", "()Lru/elementcraft/clans/model/ClanDataSnapshot;", "element-clans" })
    public static final class Session extends InventorySessionImpl
    {
        @NotNull
        private final ClanDataSnapshot clanDataSnapshot;
        
        public Session(@NotNull final ClanDataSnapshot clanDataSnapshot) {
            Intrinsics.checkNotNullParameter((Object)clanDataSnapshot, "clanDataSnapshot");
            this.clanDataSnapshot = clanDataSnapshot;
        }
        
        @NotNull
        public final ClanDataSnapshot getClanDataSnapshot() {
            return this.clanDataSnapshot;
        }
    }
}
