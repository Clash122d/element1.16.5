// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.model.menu.impl;

import kotlin.sequences.Sequence;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import org.bukkit.Material;
import ru.elementcraft.clans.model.entity.ClanData;
import java.util.UUID;
import java.util.Set;
import ru.elementcraft.commons.paper.ExtensionsKt;
import kotlin.collections.CollectionsKt;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import kotlin.jvm.functions.Function0;
import org.bukkit.event.inventory.ClickType;
import ru.boomearo.menuinv.api.icon.ItemIcon;
import ru.boomearo.menuinv.api.InventoryPage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import java.util.Iterator;
import ru.boomearo.menuinv.api.TemplatePage;
import ru.elementcraft.commons.paper.configuration.configurate.type.MenuTemplate;
import kotlin.jvm.functions.Function4;
import java.util.Map;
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
import ru.elementcraft.clans.controller.DataService;
import ru.elementcraft.clans.controller.ClanController;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.clans.configuration.MenusConfiguration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.clans.model.menu.ElementClansMenu;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000l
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
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000\u0018\u00002\u00020\u0001Bi\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020	0\b\u0012\u0006\u0010
                                                   \u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J \u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020"2\u0006\u0010#\u001a\u00020$H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010
                                                   \u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006%""" }, d2 = { "Lru/elementcraft/clans/model/menu/impl/ClanLevelsMenu;", "Lru/elementcraft/clans/model/menu/ElementClansMenu;", "menus", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/clans/configuration/MenusConfiguration;", "plugin", "Lorg/bukkit/plugin/Plugin;", "menuService", "Lru/elementcraft/commons/__libraries__/jakarta/inject/Provider;", "Lru/elementcraft/clans/view/MenuService;", "clanController", "Lru/elementcraft/clans/controller/ClanController;", "dataService", "Lru/elementcraft/clans/controller/DataService;", "viewService", "Lru/elementcraft/clans/view/ViewService;", "configurationProvider", "Lru/elementcraft/clans/configuration/Configuration;", "menusConfiguration", "logger", "Lorg/slf4j/Logger;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/bukkit/plugin/Plugin;Ljakarta/inject/Provider;Lru/elementcraft/clans/controller/ClanController;Lru/elementcraft/clans/controller/DataService;Lru/elementcraft/clans/view/ViewService;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lorg/slf4j/Logger;)V", "root", "Lru/elementcraft/commons/paper/NamelessPluginPage;", "getRoot", "()Lru/elementcraft/commons/paper/NamelessPluginPage;", "reload", "", "createLevelButton", "Lorg/bukkit/inventory/ItemStack;", "level", "", "config", "Lru/elementcraft/clans/configuration/MenusConfiguration$ClanLevelsConfiguration$Level;", "player", "Lorg/bukkit/entity/Player;", "element-clans" })
@SourceDebugExtension({ """
                        SMAP
                        ClanLevelsMenu.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 ClanLevelsMenu.kt
                        ru/elementcraft/clans/model/menu/impl/ClanLevelsMenu
                        + 2 _Maps.kt
                        kotlin/collections/MapsKt___MapsKt
                        *L
                        1#1,84:1
                        216#2,2:85
                        *S KotlinDebug
                        *F
                        + 1 ClanLevelsMenu.kt
                        ru/elementcraft/clans/model/menu/impl/ClanLevelsMenu
                        *L
                        49#1:85,2
                        *E
                        """ })
public final class ClanLevelsMenu extends ElementClansMenu
{
    @NotNull
    private final ConfigurationProvider<MenusConfiguration> menus;
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final ClanController clanController;
    @NotNull
    private final DataService dataService;
    @NotNull
    private final NamelessPluginPage root;
    
    @Inject
    public ClanLevelsMenu(@NotNull final ConfigurationProvider<MenusConfiguration> menus, @NotNull final Plugin plugin, @NotNull final Provider<MenuService> menuService, @NotNull final ClanController clanController, @NotNull final DataService dataService, @NotNull final ViewService viewService, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final ConfigurationProvider<MenusConfiguration> menusConfiguration, @NotNull final Logger logger) {
        Intrinsics.checkNotNullParameter((Object)menus, "menus");
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)menuService, "menuService");
        Intrinsics.checkNotNullParameter((Object)clanController, "clanController");
        Intrinsics.checkNotNullParameter((Object)dataService, "dataService");
        Intrinsics.checkNotNullParameter((Object)viewService, "viewService");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)menusConfiguration, "menusConfiguration");
        Intrinsics.checkNotNullParameter((Object)logger, "logger");
        super(viewService, configurationProvider, menuService, menusConfiguration, logger);
        this.menus = menus;
        this.plugin = plugin;
        this.clanController = clanController;
        this.dataService = dataService;
        this.root = new NamelessPluginPage(this.plugin);
    }
    
    @NotNull
    public final NamelessPluginPage getRoot() {
        return this.root;
    }
    
    @Override
    public void reload() {
        final MenusConfiguration.ClanLevelsConfiguration config = ((MenusConfiguration)this.menus.get()).getClanLevels();
        final MenuTemplate $this$reload_u24lambda_u244 = config.getTemplate();
        final int n = 0;
        final TemplatePage templatePage = ElementClansMenu.createStaticButton$default(this, $this$reload_u24lambda_u244.registerMenu(this.plugin, (PluginPage)this.root, new TagResolver[0]), $this$reload_u24lambda_u244, '<', null, ClanLevelsMenu::reload$lambda$4$lambda$1, 4, null);
        final Map $this$forEach$iv = config.getLevels();
        final int $i$f$forEach = 0;
        for (final Map.Entry entry : $this$forEach$iv.entrySet()) {
            final Map.Entry element$iv = entry;
            final int n2 = 0;
            final int level = ((Number)entry.getKey()).intValue();
            final MenusConfiguration.ClanLevelsConfiguration.Level levelConfig = (MenusConfiguration.ClanLevelsConfiguration.Level)entry.getValue();
            ElementClansMenu.createAsyncButton$default(this, templatePage, levelConfig.getIconUnclaimed(), levelConfig.getSymbol(), ClanLevelsMenu::reload$lambda$4$lambda$3$lambda$2, null, false, 24, null);
        }
    }
    
    private final ItemStack createLevelButton(final int level, final MenusConfiguration.ClanLevelsConfiguration.Level config, final Player player) {
        return this.dataService.read((kotlin.jvm.functions.Function1<? super DataService.ReadSession, ? extends ItemStack>)ClanLevelsMenu::createLevelButton$lambda$6);
    }
    
    private static final Unit reload$lambda$4$lambda$1$lambda$0(final ClanLevelsMenu this$0, final Player $player) {
        ((MenuService)this$0.getMenuService().get()).openMainMenu($player);
        return Unit.INSTANCE;
    }
    
    private static final Unit reload$lambda$4$lambda$1(final ClanLevelsMenu this$0, final InventoryPage <unused var>, final ItemIcon <unused var>, final Player player, final ClickType <unused var>) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        this$0.callAndHandleAsync(player, (Function0<Unit>)ClanLevelsMenu::reload$lambda$4$lambda$1$lambda$0);
        return Unit.INSTANCE;
    }
    
    private static final ItemStack reload$lambda$4$lambda$3$lambda$2(final ClanLevelsMenu this$0, final int $level, final MenusConfiguration.ClanLevelsConfiguration.Level $levelConfig, final ItemConfiguration <unused var>, final InventoryPage page, final Player player) {
        Intrinsics.checkNotNullParameter((Object)<unused var>, "<unused var>");
        Intrinsics.checkNotNullParameter((Object)page, "page");
        Intrinsics.checkNotNullParameter((Object)player, "player");
        return this$0.createLevelButton($level, $levelConfig, player);
    }
    
    private static final ItemStack createLevelButton$lambda$6(final Player $player, final ClanLevelsMenu this$0, final int $level, final MenusConfiguration.ClanLevelsConfiguration.Level $config, final DataService.ReadSession $this$read) {
        Intrinsics.checkNotNullParameter((Object)$this$read, "$this$read");
        final UUID uniqueId = $player.getUniqueId();
        Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
        final ClanData clan2 = $this$read.player(uniqueId).getClan();
        if (clan2 == null) {
            return this$0.getAccessRestrictedButton();
        }
        final ClanData clan = clan2;
        final double currentExp = clan.getExperience();
        final int currentLevel = this$0.clanController.getClanLevel(currentExp);
        final ItemConfiguration it = (currentLevel == $level) ? $config.getIconCurrent() : ((currentLevel > $level) ? $config.getIconClaimed() : $config.getIconUnclaimed());
        final int n = 0;
        final ItemConfiguration itemConfiguration = it;
        final Material material = null;
        final int n2 = 0;
        final ComponentWrapper componentWrapper = null;
        final Sequence sequence = CollectionsKt.asSequence((Iterable)it.getLore());
        final String s = "%exp_required%";
        final Double experienceForLevel = this$0.clanController.getExperienceForLevel($level);
        final Integer n3 = (experienceForLevel != null) ? Integer.valueOf((int)(double)experienceForLevel) : null;
        Intrinsics.checkNotNull((Object)n3);
        return ItemConfiguration.copy$default(itemConfiguration, material, n2, componentWrapper, ExtensionsKt.wrap(ExtensionsKt.replace(ExtensionsKt.replace(sequence, s, (Number)n3), "%exp_has%", (Number)(int)currentExp)), (Set)null, (Map)null, (String)null, (Short)null, (Map)null, 503, (Object)null).toItem();
    }
}
