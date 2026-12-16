// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementabilitycollector.managers;

import java.util.Iterator;
import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import java.util.Map;
import com.projectkorra.projectkorra.BendingPlayer;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.util.MultiAbilityManager;
import net.kyori.adventure.text.Component;
import ru.boomearo.menuinv.api.icon.ItemIcon;
import java.time.Duration;
import org.bukkit.event.inventory.ClickType;
import ru.elementcraft.elementabilitycollector.config.EditPageConfiguration;
import java.util.UUID;
import ru.elementcraft.elementabilitycollector.repository.WrappedCache;
import java.util.concurrent.ForkJoinPool;
import ru.elementcraft.elementabilitycollector.repository.entity.CollectedSlotsEntity;
import ru.elementcraft.elementabilitycollector.menu.CollectorInventorySession;
import ru.boomearo.menuinv.api.InventoryPage;
import org.bukkit.ChatColor;
import ru.elementcraft.commons.java.JavaComponentReplacer;
import com.projectkorra.projectkorra.ability.CoreAbility;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import ru.elementcraft.elementabilitycollector.repository.entity.SlotsEntity;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import ru.elementcraft.commons.java.JavaItemBuilder;
import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import java.util.List;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.net.wesjd.anvilgui.AnvilGUI;
import java.util.function.Consumer;
import ru.boomearo.menuinv.api.session.InventorySession;
import org.bukkit.entity.Player;
import ru.boomearo.menuinv.api.TemplatePage;
import ru.boomearo.menuinv.api.icon.ElementBuilder;
import ru.boomearo.menuinv.api.icon.IconBuilder;
import ru.boomearo.menuinv.api.MenuType;
import ru.boomearo.menuinv.api.PluginPage;
import ru.elementcraft.elementabilitycollector.menu.CollectorMenuPage;
import org.bukkit.plugin.Plugin;
import ru.boomearo.menuinv.api.Menu;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.elementabilitycollector.config.Configuration;
import ru.elementcraft.elementabilitycollector.repository.CollectorRepository;
import ru.elementcraft.elementabilitycollector.ElementAbilityCollector;

public class MenuManager
{
    private final ElementAbilityCollector elementAbilityCollector;
    private final CollectorRepository collectorRepository;
    private final Configuration configuration;
    
    public MenuManager(final ElementAbilityCollector elementAbilityCollector, final CollectorRepository collectorRepository, final ConfigurationProvider<Configuration> configurationProvider) {
        this.elementAbilityCollector = elementAbilityCollector;
        this.collectorRepository = collectorRepository;
        this.configuration = (Configuration)configurationProvider.get();
    }
    
    public void load() {
        this.initMainPage();
        this.initEditMenu();
    }
    
    private void initMainPage() {
        final TemplatePage page = Menu.registerPages((Plugin)this.elementAbilityCollector).createTemplatePage((PluginPage)CollectorMenuPage.MAIN).setInventoryTitle(inventoryPage -> AdventureExtensionsKt.legacy((ComponentLike)this.configuration.getMainPage().getTitle().asComponent())).setInventoryCloseHandler((inventoryPage, player) -> this.saveData(inventoryPage)).setMenuType(MenuType.CHEST_9X6).setStructure(new String[] { "% # # # # # # # %", "1 2 3 4 5 6 7 8 9", ". . # # # # # . .", ". # . . . . . # .", ". . + . . . - . .", "* . . . ? . . . ." }).setGlobalUpdateDelay((inventoryPage, force) -> {
            if (force) {
                return Duration.ZERO;
            }
            return Duration.ofSeconds(1L);
        }).setImmutableIngredient('%', (ElementBuilder)new IconBuilder().setIconUpdate((inventoryPage, player) -> this.createEmptyItemStack(Material.WHITE_STAINED_GLASS_PANE, (byte)0))).setImmutableIngredient('#', (ElementBuilder)new IconBuilder().setIconUpdate((inventoryPage, player) -> this.createEmptyItemStack(Material.LIGHT_BLUE_STAINED_GLASS_PANE, (byte)3))).setImmutableIngredient('+', (ElementBuilder)new IconBuilder().setIconUpdate((inventoryPage, player) -> new JavaItemBuilder(this.configuration.getMainPage().getEdit()).build()).setIconClick((inventoryPage, itemIcon, player, clickType) -> {
            final CollectorInventorySession inventorySession = (CollectorInventorySession)inventoryPage.getSession();
            inventorySession.setEdit(true);
            Menu.open((PluginPage)CollectorMenuPage.EDIT, player, (InventorySession)inventorySession);
        }).setIconClickDelay((inventoryPage, player, clickType) -> Duration.ofMillis(100L))).setImmutableIngredient('-', (ElementBuilder)new IconBuilder().setIconUpdate((inventoryPage, player) -> new JavaItemBuilder(this.configuration.getMainPage().getDelete()).build()).setIconClick((inventoryPage, itemIcon, player, clickType) -> {
            final CollectorInventorySession inventorySession = (CollectorInventorySession)inventoryPage.getSession();
            inventorySession.setEdit(false);
            Menu.open((PluginPage)CollectorMenuPage.EDIT, player, (InventorySession)inventorySession);
        }).setIconClickDelay((inventoryPage, player, clickType) -> Duration.ofMillis(100L))).setImmutableIngredient('*', (ElementBuilder)new IconBuilder().setIconUpdate((inventoryPage, player) -> new JavaItemBuilder(this.configuration.getMainPage().getExit()).build()).setIconClick((inventoryPage, itemIcon, player, clickType) -> {
            for (final String command : this.configuration.getOnExitCommands()) {
                Bukkit.dispatchCommand((CommandSender)Bukkit.getConsoleSender(), command.replace("%name%", player.getName()));
            }
        }).setIconClickDelay((inventoryPage, player, clickType) -> Duration.ofMillis(1L))).setImmutableIngredient('?', (ElementBuilder)new IconBuilder().setIconUpdate((inventoryPage, player) -> new JavaItemBuilder(this.configuration.getMainPage().getCustom()).build()));
        for (int i = 1; i <= 9; ++i) {
            final char c = String.valueOf(i).charAt(0);
            final int finalI = i;
            page.setIngredient(c, (ElementBuilder)new IconBuilder().setIconClick((inventoryPage, itemIcon, player, clickType) -> {
                final CollectorInventorySession inventorySession = (CollectorInventorySession)inventoryPage.getSession();
                final BendingPlayer bendingPlayer = inventorySession.getBendingPlayer();
                final Map<Integer, String> abilities = bendingPlayer.getActualAbilities();
                final WrappedCache<UUID, CollectedSlotsEntity> wrapper = inventorySession.getWrappedCache();
                final CollectedSlotsEntity collectedSlots = wrapper.getData();
                if (collectedSlots == null) {
                    return;
                }
                if (!player.hasPermission("ElementAbilityCollect.slot." + finalI)) {
                    final ComponentLike text = new JavaComponentReplacer(this.configuration.getMessages().getSlotPermissions()).replace("%id%", String.valueOf(finalI)).get();
                    player.sendMessage(text);
                    return;
                }
                if (MultiAbilityManager.hasMultiAbilityBound(player)) {
                    player.sendMessage((ComponentLike)this.configuration.getMessages().getMultiAbilityUsed());
                    return;
                }
                final SlotsEntity slots = collectedSlots.getSlotsById(finalI);
                if (slots == null) {
                    final String[] newSlots = new String[9];
                    for (int j = 1; j <= 9; ++j) {
                        newSlots[j - 1] = abilities.get(j);
                    }
                    final String defaultName = this.configuration.getDefaultName().replace("%id%", String.valueOf(finalI));
                    final String defaultDescription = this.configuration.getDefaultDescription().replace("%id%", String.valueOf(finalI));
                    collectedSlots.addSlots(new SlotsEntity(finalI, defaultName, defaultDescription, newSlots));
                    inventorySession.setChanged(true);
                    final ComponentLike text2 = new JavaComponentReplacer(this.configuration.getMessages().getSlotSaved()).replace("%id%", String.valueOf(finalI)).get();
                    player.sendMessage(text2);
                    inventoryPage.update(true);
                    return;
                }
                final String[] slotsRaw = slots.getSlots();
                for (int j = 1; j <= 9; ++j) {
                    final String ability = slotsRaw[j - 1];
                    abilities.put(j, ability);
                    GeneralMethods.saveAbility(bendingPlayer, j, ability);
                }
                final ComponentLike text3 = new JavaComponentReplacer(this.configuration.getMessages().getSlotLoaded()).replace("%id%", String.valueOf(finalI)).get();
                player.sendMessage(text3);
                inventoryPage.update(true);
            }).setIconClickDelay((inventoryPage, player, clickType) -> Duration.ofMillis(1L)).setIconUpdate((inventoryPage, player) -> {
                final CollectorInventorySession inventorySession = (CollectorInventorySession)inventoryPage.getSession();
                final WrappedCache<UUID, CollectedSlotsEntity> wrapper = inventorySession.getWrappedCache();
                final CollectedSlotsEntity collectedSlots = wrapper.getData();
                if (collectedSlots == null) {
                    return new JavaItemBuilder(this.configuration.getMainPage().getSlots().getLockedSlot()).replace("%id%", String.valueOf(finalI)).build();
                }
                if (!player.hasPermission("ElementAbilityCollect.slot." + finalI)) {
                    return new JavaItemBuilder(this.configuration.getMainPage().getSlots().getLockedSlot()).replace("%id%", String.valueOf(finalI)).build();
                }
                final SlotsEntity slots = collectedSlots.getSlotsById(finalI);
                if (slots == null) {
                    return new JavaItemBuilder(this.configuration.getMainPage().getSlots().getEmptySlot()).replace("%id%", String.valueOf(finalI)).build();
                }
                return this.createFilledSlot(finalI, slots, this.configuration.getMainPage().getSlots().getFillSlot());
            }));
        }
    }
    
    private void initEditMenu() {
        final TemplatePage page = Menu.registerPages((Plugin)this.elementAbilityCollector).createTemplatePage((PluginPage)CollectorMenuPage.EDIT).setInventoryTitle(inventoryPage -> {
            final CollectorInventorySession inventorySession = (CollectorInventorySession)inventoryPage.getSession();
            return inventorySession.isEdit() ? AdventureExtensionsKt.legacy((ComponentLike)this.configuration.getEditPage().getTitle()) : AdventureExtensionsKt.legacy((ComponentLike)this.configuration.getDeletePage().getTitle());
        }).setInventoryCloseHandler((inventoryPage, player) -> this.saveData(inventoryPage)).setMenuType(MenuType.CHEST_9X3).setStructure(new String[] { "# # # # # # # # #", "1 2 3 4 5 6 7 8 9", "* # # # # # # # #" }).setGlobalUpdateDelay((inventoryPage, force) -> {
            if (force) {
                return Duration.ZERO;
            }
            return Duration.ofSeconds(1L);
        }).setImmutableIngredient('#', (ElementBuilder)new IconBuilder().setIconUpdate((inventoryPage, player) -> this.createEmptyItemStack(Material.LIGHT_BLUE_STAINED_GLASS_PANE, (byte)3))).setImmutableIngredient('*', (ElementBuilder)new IconBuilder().setIconUpdate((inventoryPage, player) -> new JavaItemBuilder(this.configuration.getEditPage().getBack()).build()).setIconClick((inventoryPage, itemIcon, player, clickType) -> Menu.open((PluginPage)CollectorMenuPage.MAIN, player, inventoryPage.getSession())).setIconClickDelay((inventoryPage, player, clickType) -> Duration.ofMillis(100L)));
        for (int i = 1; i <= 9; ++i) {
            final char c = String.valueOf(i).charAt(0);
            final int finalI = i;
            page.setIngredient(c, (ElementBuilder)new IconBuilder().setIconClick((inventoryPage, itemIcon, player, clickType) -> {
                final CollectorInventorySession inventorySession = (CollectorInventorySession)inventoryPage.getSession();
                final WrappedCache<UUID, CollectedSlotsEntity> wrapper = inventorySession.getWrappedCache();
                final CollectedSlotsEntity collectedSlots = wrapper.getData();
                if (collectedSlots == null) {
                    return;
                }
                if (!player.hasPermission("ElementAbilityCollect.slot." + finalI)) {
                    final ComponentLike text = new JavaComponentReplacer(this.configuration.getMessages().getSlotPermissions()).replace("%id%", String.valueOf(finalI)).get();
                    player.sendMessage(text);
                    return;
                }
                final SlotsEntity slots = collectedSlots.getSlotsById(finalI);
                if (slots == null) {
                    final ComponentLike text2 = new JavaComponentReplacer(this.configuration.getMessages().getSlotEmpty()).replace("%id%", String.valueOf(finalI)).get();
                    player.sendMessage(text2);
                    return;
                }
                if (inventorySession.isEdit()) {
                    switch (clickType) {
                        case LEFT: {
                            if (!player.hasPermission("ElementAbilityCollect.name")) {
                                final Component text3 = this.configuration.getMessages().getSlotNameChangePermissions().asComponent();
                                player.sendMessage(text3);
                                return;
                            }
                            this.openAnvilForRename(player, (InventorySession)inventorySession, slots.getName(), slots.getName(), slots.getDescription(), newName -> {
                                collectedSlots.addSlots(new SlotsEntity(slots.getSlotId(), newName, slots.getDescription(), slots.getSlots()));
                                inventorySession.setChanged(true);
                                final ComponentLike text4 = new JavaComponentReplacer(this.configuration.getMessages().getSlotNameChanged()).replace("%id%", String.valueOf(finalI)).replace("%name%", newName).get();
                                player.sendMessage(text4);
                                return;
                            });
                            break;
                        }
                        case RIGHT: {
                            if (!player.hasPermission("ElementAbilityCollect.desc")) {
                                final Component text3 = this.configuration.getMessages().getSlotDescriptionChangePermissions().asComponent();
                                player.sendMessage(text3);
                                return;
                            }
                            this.openAnvilForRename(player, (InventorySession)inventorySession, slots.getDescription(), slots.getName(), slots.getDescription(), newDescription -> {
                                collectedSlots.addSlots(new SlotsEntity(slots.getSlotId(), slots.getName(), newDescription, slots.getSlots()));
                                inventorySession.setChanged(true);
                                final ComponentLike text5 = new JavaComponentReplacer(this.configuration.getMessages().getSlotDescriptionChanged()).replace("%id%", String.valueOf(finalI)).replace("%description%", newDescription).get();
                                player.sendMessage(text5);
                                return;
                            });
                            break;
                        }
                    }
                    return;
                }
                collectedSlots.removeSlots(finalI);
                inventorySession.setChanged(true);
                final ComponentLike text2 = new JavaComponentReplacer(this.configuration.getMessages().getSlotDeleted()).replace("%id%", String.valueOf(finalI)).get();
                player.sendMessage(text2);
                inventoryPage.update(true);
            }).setIconClickDelay((inventoryPage, player, clickType) -> Duration.ofMillis(1L)).setIconUpdate((inventoryPage, player) -> {
                final CollectorInventorySession inventorySession = (CollectorInventorySession)inventoryPage.getSession();
                final WrappedCache<UUID, CollectedSlotsEntity> wrapper = inventorySession.getWrappedCache();
                final CollectedSlotsEntity collectedSlots = wrapper.getData();
                final EditPageConfiguration editPageConfiguration = inventorySession.isEdit() ? this.configuration.getEditPage() : this.configuration.getDeletePage();
                if (collectedSlots == null) {
                    return new JavaItemBuilder(editPageConfiguration.getSlots().getLockedSlot()).replace("%id%", String.valueOf(finalI)).build();
                }
                if (!player.hasPermission("ElementAbilityCollect.slot." + finalI)) {
                    return new JavaItemBuilder(editPageConfiguration.getSlots().getLockedSlot()).replace("%id%", String.valueOf(finalI)).build();
                }
                final SlotsEntity slots = collectedSlots.getSlotsById(finalI);
                if (slots == null) {
                    return new JavaItemBuilder(editPageConfiguration.getSlots().getEmptySlot()).replace("%id%", String.valueOf(finalI)).build();
                }
                return this.createFilledSlot(finalI, slots, editPageConfiguration.getSlots().getFillSlot());
            }));
        }
    }
    
    private void openAnvilForRename(final Player player, final InventorySession inventorySession, final String oldName, final String name, final String description, final Consumer<String> consumer) {
        new AnvilGUI.Builder().onClose(stateSnapshot -> Menu.open((PluginPage)CollectorMenuPage.EDIT, player, inventorySession)).onClick((slot, stateSnapshot) -> {
            if (slot == 1) {
                return Collections.emptyList();
            }
            else {
                final String newName = stateSnapshot.getText();
                if (newName == null || newName.isEmpty()) {
                    return Collections.emptyList();
                }
                else {
                    consumer.accept(newName);
                    return (List<Object>)List.of(AnvilGUI.ResponseAction.run(() -> Menu.open((PluginPage)CollectorMenuPage.EDIT, player, inventorySession)));
                }
            }
        }).title(AdventureExtensionsKt.legacy((ComponentLike)this.configuration.getAnvilPage().getTitle())).text(oldName).plugin((Plugin)ElementAbilityCollector.getInstance()).itemLeft(new JavaItemBuilder(this.configuration.getAnvilPage().getLeft()).replace("%old_name%", oldName).replace("%name%", name).replace("%description%", description).build()).open(player);
    }
    
    private ItemStack createEmptyItemStack(final Material type, final byte subId) {
        final ItemStack itemStack = new ItemStack(type, 1, (short)subId);
        final ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.setDisplayName(" ");
        itemMeta.addItemFlags(ItemFlag.values());
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }
    
    private ItemStack createFilledSlot(final int id, final SlotsEntity slots, final ItemConfiguration itemConfiguration) {
        final JavaItemBuilder javaItemBuilder = new JavaItemBuilder(itemConfiguration).replace("%id%", String.valueOf(id)).replace("%name%", slots.getName()).replace("%description%", slots.getDescription());
        final String[] slotsRaw = slots.getSlots();
        for (int j = 1; j <= 9; ++j) {
            String ability = slotsRaw[j - 1];
            ChatColor color = null;
            final CoreAbility coreAbility = CoreAbility.getAbility(ability);
            if (coreAbility != null) {
                color = coreAbility.getElement().getColor();
            }
            else {
                ability = this.configuration.getEmptyAbility();
            }
            final ComponentLike formatAbilityName = new JavaComponentReplacer(this.configuration.getAbilityFormat()).replace("%id%", String.valueOf(j)).replace("%ability%", String.valueOf((color != null) ? color : "") + ability).get();
            javaItemBuilder.replace("%ability-" + j, formatAbilityName);
        }
        return javaItemBuilder.build();
    }
    
    private void saveData(final InventoryPage inventoryPage) {
        final CollectorInventorySession inventorySession = (CollectorInventorySession)inventoryPage.getSession();
        final WrappedCache<UUID, CollectedSlotsEntity> wrapper = inventorySession.getWrappedCache();
        final CollectedSlotsEntity collectedSlots = wrapper.getData();
        if (collectedSlots != null && inventorySession.isChanged()) {
            inventorySession.setChanged(false);
            ForkJoinPool.commonPool().execute(() -> this.collectorRepository.save(collectedSlots));
        }
    }
}
