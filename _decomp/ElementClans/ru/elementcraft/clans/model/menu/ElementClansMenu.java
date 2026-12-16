// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.menu;

import java.time.Duration;
import java.util.Map;
import java.util.Set;
import org.bukkit.Material;
import org.bukkit.command.CommandSender;
import ru.boomearo.menuinv.api.icon.AsyncIconBuilder;
import ru.boomearo.menuinv.api.icon.ElementBuilder;
import kotlin.jvm.internal.Reflection;
import org.bukkit.event.inventory.ClickType;
import ru.boomearo.menuinv.api.icon.ItemIcon;
import kotlin.jvm.functions.Function4;
import ru.boomearo.menuinv.api.InventoryPage;
import kotlin.jvm.functions.Function3;
import ru.elementcraft.commons.paper.configuration.configurate.type.MenuTemplate;
import ru.boomearo.menuinv.api.TemplatePage;
import ru.elementcraft.commons.paper.ExtensionsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.bukkit.entity.Player;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.clans.configuration.MenusConfiguration;
import ru.boomearo.menuinv.api.icon.IconBuilder;
import org.bukkit.inventory.ItemStack;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import org.slf4j.Logger;
import ru.elementcraft.clans.view.MenuService;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Provider;
import ru.elementcraft.clans.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.clans.view.ViewService;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u0090\u0001
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u000e
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0006
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\f
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0004\b&\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020	0\b\u0012\f\u0010
                                                   \u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010*\u001a\u00020+H&J\u001e\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020.2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020+00H\u0004Jp\u00101\u001a\u000202*\u0002022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062 \b\u0002\u00107\u001a\u001a\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020 082&\b\u0002\u0010:\u001a \u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020+0;2\b\b\u0002\u0010>\u001a\u00020?H\u0004Jp\u00101\u001a\u000202*\u0002022\u0006\u0010@\u001a\u00020\u001c2\u0006\u00105\u001a\u0002062 \b\u0002\u00107\u001a\u001a\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020 082&\b\u0002\u0010:\u001a \u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020+0;2\b\b\u0002\u0010>\u001a\u00020?H\u0004Jf\u0010A\u001a\u000202*\u0002022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062 \b\u0002\u00107\u001a\u001a\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020 082&\b\u0002\u0010B\u001a \u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020+0;H\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0084\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020	0\bX\u0084\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\f\u001a\u00020\rX\u0084\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00068DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u001cX\u0084\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020 X\u0084\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b!\u0010"R\u001c\u0010#\u001a
                                                    %*\u0004\u0018\u00010$0$X\u0084\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020 X\u0084\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b)\u0010"¨\u0006C""" }, d2 = { "Lru/elementcraft/clans/model/menu/ElementClansMenu;", "", "viewService", "Lru/elementcraft/clans/view/ViewService;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/clans/configuration/Configuration;", "menuService", "Lru/elementcraft/commons/__libraries__/jakarta/inject/Provider;", "Lru/elementcraft/clans/view/MenuService;", "menusConfiguration", "Lru/elementcraft/clans/configuration/MenusConfiguration;", "logger", "Lorg/slf4j/Logger;", "<init>", "(Lru/elementcraft/clans/view/ViewService;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Ljakarta/inject/Provider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/slf4j/Logger;)V", "getViewService", "()Lru/elementcraft/clans/view/ViewService;", "getConfigurationProvider", "()Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "getMenuService", "()Ljakarta/inject/Provider;", "getLogger", "()Lorg/slf4j/Logger;", "config", "getConfig", "()Lru/elementcraft/clans/configuration/Configuration;", "loadingButtonTemplate", "Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "getLoadingButtonTemplate", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "loadingButton", "Lorg/bukkit/inventory/ItemStack;", "getLoadingButton", "()Lorg/bukkit/inventory/ItemStack;", "loadingButtonIcon", "Lru/boomearo/menuinv/api/icon/IconBuilder;", "kotlin.jvm.PlatformType", "getLoadingButtonIcon", "()Lru/boomearo/menuinv/api/icon/IconBuilder;", "accessRestrictedButton", "getAccessRestrictedButton", "reload", "", "callAndHandleAsync", "player", "Lorg/bukkit/entity/Player;", "action", "Lkotlin/Function0;", "createAsyncButton", "Lru/boomearo/menuinv/api/TemplatePage;", "menuTemplate", "Lru/elementcraft/commons/paper/configuration/configurate/type/MenuTemplate;", "char", "", "update", "Lkotlin/Function3;", "Lru/boomearo/menuinv/api/InventoryPage;", "click", "Lkotlin/Function4;", "Lru/boomearo/menuinv/api/icon/ItemIcon;", "Lorg/bukkit/event/inventory/ClickType;", "fastUpdate", "", "itemTemplate", "createStaticButton", "onClick", "element-clans" })
public abstract class ElementClansMenu
{
    @NotNull
    private final ViewService viewService;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final Provider<MenuService> menuService;
    @NotNull
    private final Logger logger;
    @NotNull
    private final ItemConfiguration loadingButtonTemplate;
    @NotNull
    private final ItemStack loadingButton;
    private final IconBuilder loadingButtonIcon;
    @NotNull
    private final ItemStack accessRestrictedButton;
    
    public ElementClansMenu(@NotNull final ViewService viewService, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final Provider<MenuService> menuService, @NotNull final ConfigurationProvider<MenusConfiguration> menusConfiguration, @NotNull final Logger logger) {
        Intrinsics.checkNotNullParameter((Object)viewService, "viewService");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)menuService, "menuService");
        Intrinsics.checkNotNullParameter((Object)menusConfiguration, "menusConfiguration");
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        this.viewService = viewService;
        this.configurationProvider = configurationProvider;
        this.menuService = menuService;
        this.logger = logger;
        this.loadingButtonTemplate = ((MenusConfiguration)menusConfiguration.get()).getLoadingButton();
        this.loadingButton = this.loadingButtonTemplate.toItem();
        this.loadingButtonIcon = new IconBuilder().setIconUpdate(ElementClansMenu::loadingButtonIcon$lambda$0);
        this.accessRestrictedButton = ((MenusConfiguration)menusConfiguration.get()).getAccessRestrictedButton().toItem();
    }
    
    @NotNull
    protected final ViewService getViewService() {
        return this.viewService;
    }
    
    @NotNull
    protected final ConfigurationProvider<Configuration> getConfigurationProvider() {
        return this.configurationProvider;
    }
    
    @NotNull
    protected final Provider<MenuService> getMenuService() {
        return this.menuService;
    }
    
    @NotNull
    protected final Logger getLogger() {
        return this.logger;
    }
    
    @NotNull
    protected final Configuration getConfig() {
        return (Configuration)this.configurationProvider.get();
    }
    
    @NotNull
    protected final ItemConfiguration getLoadingButtonTemplate() {
        return this.loadingButtonTemplate;
    }
    
    @NotNull
    protected final ItemStack getLoadingButton() {
        return this.loadingButton;
    }
    
    protected final IconBuilder getLoadingButtonIcon() {
        return this.loadingButtonIcon;
    }
    
    @NotNull
    protected final ItemStack getAccessRestrictedButton() {
        return this.accessRestrictedButton;
    }
    
    public abstract void reload();
    
    protected final void callAndHandleAsync(@NotNull final Player player, @NotNull final Function0<Unit> action) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)action, "action");
        ExtensionsKt.runAsync(ElementClansMenu::callAndHandleAsync$lambda$3);
    }
    
    @NotNull
    protected final TemplatePage createAsyncButton(@NotNull final TemplatePage $this$createAsyncButton, @NotNull final MenuTemplate menuTemplate, final char char, @NotNull final Function3<? super ItemConfiguration, ? super InventoryPage, ? super Player, ? extends ItemStack> update, @NotNull final Function4<? super InventoryPage, ? super ItemIcon, ? super Player, ? super ClickType, Unit> click, final boolean fastUpdate) {
        Intrinsics.checkNotNullParameter((Object)$this$createAsyncButton, "<this>");
        Intrinsics.checkNotNullParameter((Object)menuTemplate, "menuTemplate");
        Intrinsics.checkNotNullParameter((Object)update, "update");
        Intrinsics.checkNotNullParameter((Object)click, "click");
        final ItemConfiguration itemConfiguration = menuTemplate.getItemTemplates().get(char);
        if (itemConfiguration == null) {
            final int n = 0;
            this.logger.error("Missing item template '" + char + "' for menu " + Reflection.getOrCreateKotlinClass((Class)this.getClass()).getSimpleName());
            return $this$createAsyncButton;
        }
        final ItemConfiguration itemTemplate = itemConfiguration;
        final TemplatePage setIngredient = $this$createAsyncButton.setIngredient(char, (ElementBuilder)new AsyncIconBuilder().setExecutorService(((MenuService)this.menuService.get()).getIconUpdateExecutorService()).setLoadingIcon((ElementBuilder)new IconBuilder().setIconUpdate(ElementClansMenu::createAsyncButton$lambda$7).setUpdateDelay(ElementClansMenu::createAsyncButton$lambda$8)).setLoadedIcon((ElementBuilder)new IconBuilder().setIconUpdate(ElementClansMenu::createAsyncButton$lambda$9).setUpdateDelay(ElementClansMenu::createAsyncButton$lambda$10).setIconClick(ElementClansMenu::createAsyncButton$lambda$11)));
        Intrinsics.checkNotNullExpressionValue((Object)setIngredient, "setIngredient(...)");
        return setIngredient;
    }
    
    @NotNull
    protected final TemplatePage createAsyncButton(@NotNull final TemplatePage $this$createAsyncButton, @NotNull final ItemConfiguration itemTemplate, final char char, @NotNull final Function3<? super ItemConfiguration, ? super InventoryPage, ? super Player, ? extends ItemStack> update, @NotNull final Function4<? super InventoryPage, ? super ItemIcon, ? super Player, ? super ClickType, Unit> click, final boolean fastUpdate) {
        Intrinsics.checkNotNullParameter((Object)$this$createAsyncButton, "<this>");
        Intrinsics.checkNotNullParameter((Object)itemTemplate, "itemTemplate");
        Intrinsics.checkNotNullParameter((Object)update, "update");
        Intrinsics.checkNotNullParameter((Object)click, "click");
        final TemplatePage setIngredient = $this$createAsyncButton.setIngredient(char, (ElementBuilder)new AsyncIconBuilder().setExecutorService(((MenuService)this.menuService.get()).getIconUpdateExecutorService()).setLoadingIcon((ElementBuilder)new IconBuilder().setIconUpdate(ElementClansMenu::createAsyncButton$lambda$14).setUpdateDelay(ElementClansMenu::createAsyncButton$lambda$15)).setLoadedIcon((ElementBuilder)new IconBuilder().setIconUpdate(ElementClansMenu::createAsyncButton$lambda$16).setUpdateDelay(ElementClansMenu::createAsyncButton$lambda$17).setIconClick(ElementClansMenu::createAsyncButton$lambda$18)));
        Intrinsics.checkNotNullExpressionValue((Object)setIngredient, "setIngredient(...)");
        return setIngredient;
    }
    
    @NotNull
    protected final TemplatePage createStaticButton(@NotNull final TemplatePage $this$createStaticButton, @NotNull final MenuTemplate menuTemplate, final char char, @NotNull final Function3<? super ItemConfiguration, ? super InventoryPage, ? super Player, ? extends ItemStack> update, @NotNull final Function4<? super InventoryPage, ? super ItemIcon, ? super Player, ? super ClickType, Unit> onClick) {
        Intrinsics.checkNotNullParameter((Object)$this$createStaticButton, "<this>");
        Intrinsics.checkNotNullParameter((Object)menuTemplate, "menuTemplate");
        Intrinsics.checkNotNullParameter((Object)update, "update");
        Intrinsics.checkNotNullParameter((Object)onClick, "onClick");
        final ItemConfiguration itemConfiguration = menuTemplate.getItemTemplates().get(char);
        if (itemConfiguration == null) {
            final int n = 0;
            this.logger.error("Missing item template '" + char + "' for menu " + Reflection.getOrCreateKotlinClass((Class)this.getClass()).getSimpleName());
            return $this$createStaticButton;
        }
        final ItemConfiguration itemTemplate = itemConfiguration;
        final TemplatePage setImmutableIngredient = $this$createStaticButton.setImmutableIngredient(char, (ElementBuilder)new IconBuilder().setIconUpdate(ElementClansMenu::createStaticButton$lambda$22).setIconClick(ElementClansMenu::createStaticButton$lambda$23));
        Intrinsics.checkNotNullExpressionValue((Object)setImmutableIngredient, "setImmutableIngredient(...)");
        return setImmutableIngredient;
    }
    
    private static final ItemStack loadingButtonIcon$lambda$0(final ElementClansMenu this$0, final InventoryPage <unused var>, final Player <unused var>) {
        return this$0.loadingButton;
    }
    
    private static final Unit callAndHandleAsync$lambda$3$lambda$1(final Function0 $action) {
        $action.invoke();
        return Unit.INSTANCE;
    }
    
    private static final Unit callAndHandleAsync$lambda$3$lambda$2(final Player $player) {
        $player.closeInventory();
        return Unit.INSTANCE;
    }
    
    private static final Unit callAndHandleAsync$lambda$3(final ElementClansMenu this$0, final Player $player, final Function0 $action) {
        if (!this$0.viewService.handleException((CommandSender)$player, (Function0<Unit>)ElementClansMenu::callAndHandleAsync$lambda$3$lambda$1)) {
            ExtensionsKt.runSync(ElementClansMenu::callAndHandleAsync$lambda$3$lambda$2);
        }
        return Unit.INSTANCE;
    }
    
    private static final ItemStack createAsyncButton$lambda$4(final ItemConfiguration item, final InventoryPage <unused var>, final Player <unused var>) {
        Intrinsics.checkNotNullParameter((Object)item, "item");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        return item.toItem();
    }
    
    private static final Unit createAsyncButton$lambda$5(final InventoryPage <unused var>, final ItemIcon <unused var>, final Player <unused var>, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        return Unit.INSTANCE;
    }
    
    private static final ItemStack createAsyncButton$lambda$7(final ItemConfiguration $itemTemplate, final ElementClansMenu this$0, final InventoryPage <unused var>, final Player <unused var>) {
        return ItemConfiguration.copy$default($itemTemplate, (Material)null, 0, this$0.loadingButtonTemplate.getDisplayName(), this$0.loadingButtonTemplate.getLore(), (Set)null, (Map)null, (String)null, (Short)null, (Map)null, 499, (Object)null).toItem();
    }
    
    private static final Duration createAsyncButton$lambda$8(final InventoryPage <unused var>, final boolean force) {
        if (force) {
            return Duration.ZERO;
        }
        return Duration.ofMillis(Long.MAX_VALUE);
    }
    
    private static final ItemStack createAsyncButton$lambda$9(final Function3 $update, final ItemConfiguration $itemTemplate, final InventoryPage page, final Player player) {
        Intrinsics.checkNotNull((Object)page);
        Intrinsics.checkNotNull((Object)player);
        return (ItemStack)$update.invoke((Object)$itemTemplate, (Object)page, (Object)player);
    }
    
    private static final Duration createAsyncButton$lambda$10(final boolean $fastUpdate, final ElementClansMenu this$0, final InventoryPage <unused var>, final boolean force) {
        if (force) {
            return Duration.ZERO;
        }
        if ($fastUpdate) {
            return ((Configuration)this$0.configurationProvider.get()).getGuiFastUpdateRate();
        }
        return ((Configuration)this$0.configurationProvider.get()).getGuiNormalUpdateRate();
    }
    
    private static final void createAsyncButton$lambda$11(final Function4 $tmp0, final InventoryPage p0, final ItemIcon p1, final Player p2, final ClickType p3) {
        $tmp0.invoke((Object)p0, (Object)p1, (Object)p2, (Object)p3);
    }
    
    private static final ItemStack createAsyncButton$lambda$12(final ItemConfiguration item, final InventoryPage <unused var>, final Player <unused var>) {
        Intrinsics.checkNotNullParameter((Object)item, "item");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        return item.toItem();
    }
    
    private static final Unit createAsyncButton$lambda$13(final InventoryPage <unused var>, final ItemIcon <unused var>, final Player <unused var>, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        return Unit.INSTANCE;
    }
    
    private static final ItemStack createAsyncButton$lambda$14(final ItemConfiguration $itemTemplate, final ElementClansMenu this$0, final InventoryPage <unused var>, final Player <unused var>) {
        return ItemConfiguration.copy$default($itemTemplate, (Material)null, 0, this$0.loadingButtonTemplate.getDisplayName(), this$0.loadingButtonTemplate.getLore(), (Set)null, (Map)null, (String)null, (Short)null, (Map)null, 499, (Object)null).toItem();
    }
    
    private static final Duration createAsyncButton$lambda$15(final InventoryPage <unused var>, final boolean force) {
        if (force) {
            return Duration.ZERO;
        }
        return Duration.ofMillis(Long.MAX_VALUE);
    }
    
    private static final ItemStack createAsyncButton$lambda$16(final Function3 $update, final ItemConfiguration $itemTemplate, final InventoryPage page, final Player player) {
        Intrinsics.checkNotNull((Object)page);
        Intrinsics.checkNotNull((Object)player);
        return (ItemStack)$update.invoke((Object)$itemTemplate, (Object)page, (Object)player);
    }
    
    private static final Duration createAsyncButton$lambda$17(final boolean $fastUpdate, final ElementClansMenu this$0, final InventoryPage <unused var>, final boolean force) {
        if (force) {
            return Duration.ZERO;
        }
        if ($fastUpdate) {
            return ((Configuration)this$0.configurationProvider.get()).getGuiFastUpdateRate();
        }
        return ((Configuration)this$0.configurationProvider.get()).getGuiNormalUpdateRate();
    }
    
    private static final void createAsyncButton$lambda$18(final Function4 $tmp0, final InventoryPage p0, final ItemIcon p1, final Player p2, final ClickType p3) {
        $tmp0.invoke((Object)p0, (Object)p1, (Object)p2, (Object)p3);
    }
    
    private static final ItemStack createStaticButton$lambda$19(final ItemConfiguration item, final InventoryPage <unused var>, final Player <unused var>) {
        Intrinsics.checkNotNullParameter((Object)item, "item");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        return item.toItem();
    }
    
    private static final Unit createStaticButton$lambda$20(final InventoryPage <unused var>, final ItemIcon <unused var>, final Player <unused var>, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        return Unit.INSTANCE;
    }
    
    private static final ItemStack createStaticButton$lambda$22(final Function3 $update, final ItemConfiguration $itemTemplate, final InventoryPage page, final Player player) {
        Intrinsics.checkNotNull((Object)page);
        Intrinsics.checkNotNull((Object)player);
        return (ItemStack)$update.invoke((Object)$itemTemplate, (Object)page, (Object)player);
    }
    
    private static final void createStaticButton$lambda$23(final Function4 $tmp0, final InventoryPage p0, final ItemIcon p1, final Player p2, final ClickType p3) {
        $tmp0.invoke((Object)p0, (Object)p1, (Object)p2, (Object)p3);
    }
}
