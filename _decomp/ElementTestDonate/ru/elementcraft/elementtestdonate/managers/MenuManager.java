// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtestdonate.managers;

import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import ru.boomearo.menuinv.api.Menu;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import java.util.List;
import ru.elementcraft.elementtestdonate.ButtonClickType;
import net.luckperms.api.model.data.NodeMap;
import ru.elementcraft.commons.paper.ExtensionsKt;
import ru.elementcraft.elementtestdonate.config.LegacyTitleConfigurationReplacer;
import ru.elementcraft.commons.java.JavaComponentReplacer;
import ru.elementcraft.elementtestdonate.repository.entity.TestDonateEntity;
import net.luckperms.api.node.types.PermissionNode;
import net.luckperms.api.node.Node;
import net.luckperms.api.node.types.InheritanceNode;
import net.kyori.adventure.text.ComponentLike;
import java.util.Collection;
import java.util.ArrayList;
import java.util.concurrent.ForkJoinPool;
import org.bukkit.event.inventory.ClickType;
import ru.boomearo.menuinv.api.icon.ItemIcon;
import net.luckperms.api.model.group.Group;
import net.luckperms.api.model.user.User;
import ru.elementcraft.elementtestdonate.utils.DateUtils;
import ru.elementcraft.commons.java.JavaItemBuilder;
import ru.elementcraft.elementtestdonate.utils.LuckPermsUtils;
import ru.elementcraft.elementtestdonate.menu.TestDonateInventorySession;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import ru.boomearo.menuinv.api.InventoryPage;
import lombok.Generated;
import java.util.Iterator;
import ru.elementcraft.elementtestdonate.config.GroupConfiguration;
import java.util.Map;
import ru.boomearo.menuinv.api.TemplatePage;
import ru.elementcraft.elementtestdonate.config.MenuConfiguration;
import ru.boomearo.menuinv.api.icon.ElementBuilder;
import ru.boomearo.menuinv.api.icon.IconBuilder;
import ru.boomearo.menuinv.api.PluginPage;
import org.bukkit.plugin.Plugin;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import ru.elementcraft.elementtestdonate.menu.TestDonateMenuPage;
import ru.elementcraft.elementtestdonate.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.elementtestdonate.repository.TestDonateRepository;
import ru.elementcraft.elementtestdonate.ElementTestDonate;

public class MenuManager
{
    private final ElementTestDonate elementTestDonate;
    private final TestDonateRepository testDonateRepository;
    private final ConfigurationProvider<Configuration> configurationProvider;
    
    public void load() {
        this.initMainPage();
        this.initChoosePage();
        this.initGroupListPage();
    }
    
    private void initMainPage() {
        final MenuConfiguration menuConfiguration = ((Configuration)this.configurationProvider.get()).getMenu();
        final TemplatePage templatePage = menuConfiguration.getMainPage().getMenuTemplate().registerMenu((Plugin)this.elementTestDonate, (PluginPage)TestDonateMenuPage.MAIN, new TagResolver[0]);
        templatePage.setImmutableIngredient('c', (ElementBuilder)new IconBuilder().setIconClick((page, icon, player, click) -> {
            final TestDonateEntity testDonateEntity = this.testDonateRepository.getCachedTestDonateEntityByUUID(player.getUniqueId()).getData();
            if (testDonateEntity != null && ((testDonateEntity.getBoughtTime() == null && testDonateEntity.getTestFinishTime() != null) || testDonateEntity.getUntilTime() != null)) {
                return;
            }
            Menu.open((PluginPage)TestDonateMenuPage.TIME_CHOOSE, player, page.getSession());
        }).setIconUpdate((page, player) -> {
            final TestDonateEntity testDonateEntity = this.testDonateRepository.getCachedTestDonateEntityByUUID(player.getUniqueId()).getData();
            if (testDonateEntity != null) {
                if (testDonateEntity.getBoughtTime() == null && testDonateEntity.getTestFinishTime() != null) {
                    return ((ItemConfiguration)menuConfiguration.getMainPage().getAdvancedItemTemplate().get('c').get("tested")).toItem();
                }
                if (testDonateEntity.getUntilTime() != null) {
                    return ((ItemConfiguration)menuConfiguration.getMainPage().getAdvancedItemTemplate().get('c').get("testing")).toItem();
                }
            }
            return ((ItemConfiguration)menuConfiguration.getMainPage().getAdvancedItemTemplate().get('c').get("main")).toItem();
        }));
        templatePage.setImmutableIngredient('b', (ElementBuilder)new IconBuilder().setIconClick((page, icon, player, click) -> {
            for (final String command : menuConfiguration.getMainPageBackIconCommands()) {
                Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), command.replace("{PLAYER}", player.getName()));
            }
        }).setIconUpdate((page, player) -> ((ItemConfiguration)menuConfiguration.getMainPage().getAdvancedItemTemplate().get('b').get("main")).toItem()));
    }
    
    private void initChoosePage() {
        final MenuConfiguration menuConfiguration = ((Configuration)this.configurationProvider.get()).getMenu();
        final TemplatePage templatePage = menuConfiguration.getChoosePage().registerMenu((Plugin)this.elementTestDonate, (PluginPage)TestDonateMenuPage.TIME_CHOOSE, new TagResolver[0]);
        templatePage.setImmutableIngredient('1', (ElementBuilder)new IconBuilder().setIconClick((page, icon, player, click) -> {
            final TestDonateInventorySession testDonateInventorySession = (TestDonateInventorySession)page.getSession();
            testDonateInventorySession.setButtonClickType(ButtonClickType.FIRST);
            Menu.open((PluginPage)TestDonateMenuPage.GROUP_LIST, player, page.getSession());
        }).setIconUpdate((page, player) -> menuConfiguration.getChoosePage().getItemTemplates().get('1').toItem()));
        templatePage.setImmutableIngredient('2', (ElementBuilder)new IconBuilder().setIconClick((page, icon, player, click) -> {
            final TestDonateInventorySession testDonateInventorySession = (TestDonateInventorySession)page.getSession();
            testDonateInventorySession.setButtonClickType(ButtonClickType.SECOND);
            Menu.open((PluginPage)TestDonateMenuPage.GROUP_LIST, player, page.getSession());
        }).setIconUpdate((page, player) -> menuConfiguration.getChoosePage().getItemTemplates().get('2').toItem()));
        templatePage.setImmutableIngredient('b', (ElementBuilder)new IconBuilder().setIconClick((page, icon, player, click) -> Menu.open((PluginPage)TestDonateMenuPage.MAIN, player, page.getSession())).setIconUpdate((page, player) -> menuConfiguration.getChoosePage().getItemTemplates().get('b').toItem()));
    }
    
    private void initGroupListPage() {
        final MenuConfiguration menuConfiguration = ((Configuration)this.configurationProvider.get()).getMenu();
        final TemplatePage templatePage = menuConfiguration.getGroupListPage().registerMenu((Plugin)this.elementTestDonate, (PluginPage)TestDonateMenuPage.GROUP_LIST, new TagResolver[0]);
        templatePage.setImmutableIngredient('b', (ElementBuilder)new IconBuilder().setIconClick((page, icon, player, click) -> Menu.open((PluginPage)TestDonateMenuPage.TIME_CHOOSE, player, page.getSession())).setIconUpdate((page, player) -> menuConfiguration.getGroupListPage().getItemTemplates().get('b').toItem()));
        for (final Map.Entry<Character, String> entry : menuConfiguration.getGroupDonateIcons().entrySet()) {
            final char c = entry.getKey();
            final String groupName = entry.getValue();
            final GroupConfiguration groupConfiguration = ((Configuration)this.configurationProvider.get()).getDonate().getGroups().get(groupName);
            if (groupConfiguration == null) {
                continue;
            }
            templatePage.setImmutableIngredient(c, (ElementBuilder)new IconBuilder().setIconClick((page, icon, player, click) -> {
                final TestDonateInventorySession testDonateInventorySession = (TestDonateInventorySession)page.getSession();
                final User user = LuckPermsUtils.getUser(player.getUniqueId());
                final String primaryGroupName = user.getPrimaryGroup();
                final Group primaryGroup = LuckPermsUtils.getGroup(primaryGroupName);
                if (primaryGroup == null) {
                    return;
                }
                final Group group = LuckPermsUtils.getGroup(groupName);
                if (group == null) {
                    return;
                }
                if (group.getWeight().orElse(0) <= primaryGroup.getWeight().orElse(0)) {
                    return;
                }
                ForkJoinPool.commonPool().execute(() -> {
                    if (!player.hasPermission("elementtestdonate.multiaccount.bypass")) {
                        final ArrayList entitiesByAddress = new ArrayList<Object>(this.testDonateRepository.getTestDonateEntitiesByAddress(player.getAddress().getHostString()));
                        entitiesByAddress.removeIf(testDonateEntity -> testDonateEntity.getUuid().equals(player.getUniqueId()));
                        if (!entitiesByAddress.isEmpty()) {
                            player.sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getMultiAccountDetected());
                            return;
                        }
                    }
                    final NodeMap nodeMap = user.data();
                    nodeMap.add((Node)InheritanceNode.builder(groupName).build());
                    groupConfiguration.getAntiPermissions().iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final String permission = iterator.next();
                        nodeMap.add((Node)((PermissionNode.Builder)PermissionNode.builder(permission).value(false)).build());
                    }
                    LuckPermsUtils.saveUser(user);
                    final ButtonClickType buttonClickType = testDonateInventorySession.getButtonClickType();
                    final long testDonateTime = groupConfiguration.getMaxTestTime() + buttonClickType.getAdditionTime(this.configurationProvider);
                    final long until = System.currentTimeMillis() + testDonateTime;
                    this.testDonateRepository.saveTestDonateEntity(new TestDonateEntity(player.getUniqueId(), player.getAddress().getHostString(), buttonClickType.name(), primaryGroupName, groupName, System.currentTimeMillis(), until, null, null, 0, null, null));
                    player.sendMessage(new JavaComponentReplacer(((Configuration)this.configurationProvider.get()).getMessages().getTestDonateStarted()).replace("{NAME}", (ComponentLike)groupConfiguration.getDisplayName()).get());
                    ExtensionsKt.sendTitle(player, new LegacyTitleConfigurationReplacer(((Configuration)this.configurationProvider.get()).getMessages().getTestDonateStartedTitle()).replace("{NAME}", (ComponentLike)groupConfiguration.getDisplayName()).build());
                    return;
                });
                page.close();
            }).setIconUpdate((page, player) -> {
                final TestDonateInventorySession testDonateInventorySession = (TestDonateInventorySession)page.getSession();
                final User user = LuckPermsUtils.getUser(player.getUniqueId());
                final String primaryGroupName = user.getPrimaryGroup();
                final Group primaryGroup = LuckPermsUtils.getGroup(primaryGroupName);
                if (primaryGroup == null) {
                    return groupConfiguration.getItem().toItem();
                }
                final Group group = LuckPermsUtils.getGroup(groupName);
                if (group == null) {
                    return null;
                }
                final long testDonateTime = groupConfiguration.getMaxTestTime() + testDonateInventorySession.getButtonClickType().getAdditionTime(this.configurationProvider);
                if (group.getWeight().orElse(0) <= primaryGroup.getWeight().orElse(0)) {
                    return new JavaItemBuilder(groupConfiguration.getItemWeight()).replace("{PLAYER}", player.getName()).replace("{TIME}", DateUtils.formattedTime(testDonateTime)).build();
                }
                return new JavaItemBuilder(groupConfiguration.getItem()).replace("{PLAYER}", player.getName()).replace("{TIME}", DateUtils.formattedTime(testDonateTime)).build();
            }));
        }
    }
    
    @Generated
    public MenuManager(final ElementTestDonate elementTestDonate, final TestDonateRepository testDonateRepository, final ConfigurationProvider<Configuration> configurationProvider) {
        this.elementTestDonate = elementTestDonate;
        this.testDonateRepository = testDonateRepository;
        this.configurationProvider = configurationProvider;
    }
}
