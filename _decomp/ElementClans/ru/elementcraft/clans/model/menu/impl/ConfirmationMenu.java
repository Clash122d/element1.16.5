// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.menu.impl;

import me.lucko.helper.promise.Promise;
import net.kyori.adventure.text.Component;
import ru.boomearo.menuinv.api.session.InventorySessionImpl;
import kotlin.Unit;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.entity.Player;
import ru.boomearo.menuinv.api.icon.ItemIcon;
import ru.boomearo.menuinv.api.session.InventorySession;
import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import net.kyori.adventure.text.ComponentLike;
import ru.boomearo.menuinv.api.InventoryPage;
import ru.boomearo.menuinv.api.TemplatePage;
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
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.clans.configuration.MenusConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.Metadata;
import ru.elementcraft.clans.model.menu.ElementClansMenu;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000J
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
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
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0019BY\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020	0\b\u0012\u0006\u0010
                                                   \u001a\u00020\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0003\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001a""" }, d2 = { "Lru/elementcraft/clans/model/menu/impl/ConfirmationMenu;", "Lru/elementcraft/clans/model/menu/ElementClansMenu;", "menus", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/clans/configuration/MenusConfiguration;", "plugin", "Lorg/bukkit/plugin/Plugin;", "menuService", "Lru/elementcraft/commons/__libraries__/jakarta/inject/Provider;", "Lru/elementcraft/clans/view/MenuService;", "viewService", "Lru/elementcraft/clans/view/ViewService;", "configurationProvider", "Lru/elementcraft/clans/configuration/Configuration;", "menusConfiguration", "logger", "Lorg/slf4j/Logger;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/bukkit/plugin/Plugin;Ljakarta/inject/Provider;Lru/elementcraft/clans/view/ViewService;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/slf4j/Logger;)V", "root", "Lru/elementcraft/commons/paper/NamelessPluginPage;", "getRoot", "()Lru/elementcraft/commons/paper/NamelessPluginPage;", "reload", "", "Session", "element-clans" })
public final class ConfirmationMenu extends ElementClansMenu
{
    @NotNull
    private final ConfigurationProvider<MenusConfiguration> menus;
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final NamelessPluginPage root;
    
    @Inject
    public ConfirmationMenu(@NotNull final ConfigurationProvider<MenusConfiguration> menus, @NotNull final Plugin plugin, @NotNull final Provider<MenuService> menuService, @NotNull final ViewService viewService, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final ConfigurationProvider<MenusConfiguration> menusConfiguration, @NotNull final Logger logger) {
        Intrinsics.checkNotNullParameter((Object)menus, "menus");
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)menuService, "menuService");
        Intrinsics.checkNotNullParameter((Object)viewService, "viewService");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)menusConfiguration, "menusConfiguration");
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        super(viewService, configurationProvider, menuService, menusConfiguration, logger);
        this.menus = menus;
        this.plugin = plugin;
        this.root = new NamelessPluginPage(this.plugin);
    }
    
    @NotNull
    public final NamelessPluginPage getRoot() {
        return this.root;
    }
    
    @Override
    public void reload() {
        final MenuTemplate $this$reload_u24lambda_u243 = ((MenusConfiguration)this.menus.get()).getConfirmation();
        final int n = 0;
        final ElementClansMenu elementClansMenu = this;
        final ElementClansMenu elementClansMenu2 = this;
        final TemplatePage setInventoryTitle = $this$reload_u24lambda_u243.registerMenu(this.plugin, (PluginPage)this.root, new TagResolver[0]).setInventoryTitle(ConfirmationMenu::reload$lambda$3$lambda$0);
        Intrinsics.checkNotNullExpressionValue((Object)setInventoryTitle, "setInventoryTitle(...)");
        ElementClansMenu.createStaticButton$default(elementClansMenu, ElementClansMenu.createStaticButton$default(elementClansMenu2, setInventoryTitle, $this$reload_u24lambda_u243, 'N', null, ConfirmationMenu::reload$lambda$3$lambda$1, 4, null), $this$reload_u24lambda_u243, 'Y', null, ConfirmationMenu::reload$lambda$3$lambda$2, 4, null);
    }
    
    private static final String reload$lambda$3$lambda$0(final InventoryPage page) {
        final InventorySession session = page.getSession();
        Intrinsics.checkNotNull((Object)session, "null cannot be cast to non-null type ru.elementcraft.clans.model.menu.impl.ConfirmationMenu.Session");
        return AdventureExtensionsKt.legacy((ComponentLike)((Session)session).getTitle());
    }
    
    private static final Unit reload$lambda$3$lambda$1(final InventoryPage page, final ItemIcon <unused var>, final Player <unused var>, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        final InventorySession session = page.getSession();
        Intrinsics.checkNotNull((Object)session, "null cannot be cast to non-null type ru.elementcraft.clans.model.menu.impl.ConfirmationMenu.Session");
        ((Session)session).getPromise().supply((Object)false);
        return Unit.INSTANCE;
    }
    
    private static final Unit reload$lambda$3$lambda$2(final InventoryPage page, final ItemIcon <unused var>, final Player <unused var>, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        final InventorySession session = page.getSession();
        Intrinsics.checkNotNull((Object)session, "null cannot be cast to non-null type ru.elementcraft.clans.model.menu.impl.ConfirmationMenu.Session");
        ((Session)session).getPromise().supply((Object)true);
        return Unit.INSTANCE;
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000\u001c
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u000b
                                                       \u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b	\u0010
                                                       R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000b\u0010\f¨\u0006""" }, d2 = { "Lru/elementcraft/clans/model/menu/impl/ConfirmationMenu$Session;", "Lru/boomearo/menuinv/api/session/InventorySessionImpl;", "title", "Lnet/kyori/adventure/text/Component;", "promise", "Lme/lucko/helper/promise/Promise;", "", "<init>", "(Lnet/kyori/adventure/text/Component;Lme/lucko/helper/promise/Promise;)V", "getTitle", "()Lnet/kyori/adventure/text/Component;", "getPromise", "()Lme/lucko/helper/promise/Promise;", "element-clans" })
    public static final class Session extends InventorySessionImpl
    {
        @NotNull
        private final Component title;
        @NotNull
        private final Promise<Boolean> promise;
        
        public Session(@NotNull final Component title, @NotNull final Promise<Boolean> promise) {
            Intrinsics.checkNotNullParameter((Object)title, "title");
            Intrinsics.checkNotNullParameter((Object)promise, "promise");
            this.title = title;
            this.promise = promise;
        }
        
        @NotNull
        public final Component getTitle() {
            return this.title;
        }
        
        @NotNull
        public final Promise<Boolean> getPromise() {
            return this.promise;
        }
    }
}
