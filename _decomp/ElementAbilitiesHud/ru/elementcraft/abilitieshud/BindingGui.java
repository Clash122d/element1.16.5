// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.abilitieshud;

import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteItemNBT;
import org.jetbrains.annotations.NotNull;
import org.bukkit.inventory.InventoryView;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.entity.HumanEntity;
import org.bukkit.command.CommandSender;
import ru.elementcraft.abilitieshud.utils.KorraUtils;
import org.bukkit.event.inventory.InventoryClickEvent;
import ru.elementcraft.commons.__libraries__.nbtapi.NBT;
import com.projectkorra.projectkorra.ability.ComboAbility;
import me.clip.placeholderapi.PlaceholderAPI;
import com.projectkorra.projectkorra.ability.PassiveAbility;
import ru.elementcraft.abilitieshud.configuration.Settings;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.Bukkit;
import dev.lone.itemsadder.api.FontImages.FontImageWrapper;
import org.bukkit.ChatColor;
import com.projectkorra.projectkorra.event.AbilitiesMenuTitleBuildEvent;
import java.util.Iterator;
import java.util.Arrays;
import ru.elementcraft.abilitieshud.utils.ItemBuilder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import dev.lone.itemsadder.api.CustomStack;
import ru.elementcraft.abilitieshud.utils.StringUtil;
import java.util.function.Predicate;
import java.util.Objects;
import ru.elementcraft.abilitieshud.configuration.objects.BindingConfig;
import com.projectkorra.projectkorra.event.AbilitiesMenuOpenEvent;
import com.projectkorra.projectkorra.menu.view.AbilitiesViewSettings;
import com.projectkorra.projectkorra.menu.view.ViewMode;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.List;
import org.bukkit.inventory.Inventory;
import org.bukkit.entity.Player;
import java.util.Map;
import lombok.Generated;
import java.util.logging.Logger;
import org.bukkit.inventory.InventoryHolder;

public class BindingGui implements InventoryHolder
{
    @Generated
    private static final Logger log;
    public static final Map<String, ElementSettings> SETTINGS_MAP;
    public static final Map<String, ElementSettings> ABILITY_TO_SETTINGS_MAP;
    public static ElementSettings defaultSettings;
    Player player;
    String elementKey;
    int page;
    Inventory inv;
    List<CoreAbility> abilities;
    int maxPage;
    
    public BindingGui(final Player player, final String elementKey) {
        this.page = 0;
        final AbilitiesViewSettings settings = new AbilitiesViewSettings(ViewMode.HIDE, new String[0]);
        final AbilitiesMenuOpenEvent event = new AbilitiesMenuOpenEvent(player, elementKey, false, settings);
        event.callEvent();
        this.player = player;
        this.elementKey = elementKey.toLowerCase();
        this.abilities = AbilitiesHud.getSettings().getBindings().get(elementKey).getAbilities().stream().map(aName -> {
            final CoreAbility ability = CoreAbility.getAbility(aName);
            if (ability == null) {
                BindingGui.log.severe("Not found ability: " + aName);
            }
            return ability;
        }).filter(Objects::nonNull).filter(ability -> {
            final String abilityName = ability.getName();
            final boolean b;
            switch (event.getSettings().getMode()) {
                default: {
                    throw new IncompatibleClassChangeError();
                }
                case VIEW: {
                    event.getSettings().hasAbility(abilityName);
                    break;
                }
                case HIDE: {
                    b = !event.getSettings().hasAbility(abilityName);
                    break;
                }
            }
            final boolean isAvailable = b;
            return isAvailable;
        }).toList();
        this.maxPage = (this.abilities.isEmpty() ? 0 : ((this.abilities.size() - 1) / 27));
        this.updateInventory(true, event.isViewHudArrow());
    }
    
    public static void loadSettings() {
        BindingGui.SETTINGS_MAP.clear();
        BindingGui.ABILITY_TO_SETTINGS_MAP.clear();
        for (Map.Entry<String, BindingConfig> bindingEntry : AbilitiesHud.getSettings().getBindings().entrySet()) {
            final BindingConfig bc = bindingEntry.getValue();
            final String c = StringUtil.colorize(bc.getColor());
            final ElementSettings settings = new ElementSettings(bindingEntry.getKey().toLowerCase(), StringUtil.colorize(c + bc.getName()), c, CustomStack.getInstance("korra_abilities:am__" + bc.getAbilityModel()).getItemStack(), new ItemStack(Material.PAPER), ItemBuilder.newBuilder(CustomStack.getInstance("_iainternal:icon_next_orange").getItemStack()).setName(c + AbilitiesHud.messages().getNextPage()).create(), ItemBuilder.newBuilder(CustomStack.getInstance("_iainternal:icon_back_orange").getItemStack()).setName(c + AbilitiesHud.messages().getPrevPage()).create(), ItemBuilder.newBuilder(CustomStack.getInstance("korra_abilities:back_button").getItemStack()).setName(AbilitiesHud.messages().getBackToMenu()).create(), ItemBuilder.newBuilder(CustomStack.getInstance("korra_abilities:info_button").getItemStack()).setName(c + AbilitiesHud.getSettings().getInfoItem().getName()).setLore(Arrays.stream(AbilitiesHud.getSettings().getInfoItem().getLore().split("\n")).map(row -> c + row).toList()).create());
            if (bindingEntry.getKey().equalsIgnoreCase("__default__")) {
                BindingGui.defaultSettings = settings;
            }
            else {
                for (final String ability : bc.getAbilities()) {
                    BindingGui.ABILITY_TO_SETTINGS_MAP.put(ability.toLowerCase(), settings);
                }
                BindingGui.SETTINGS_MAP.put(bindingEntry.getKey().toLowerCase(), settings);
            }
        }
    }
    
    public void updateInventory(final boolean redraw, final boolean isViewHudArrow) {
        if (redraw) {
            StringBuilder titleBuilder = new StringBuilder();
            final AbilitiesMenuTitleBuildEvent event = new AbilitiesMenuTitleBuildEvent(this.player, this.elementKey, titleBuilder);
            event.callEvent();
            titleBuilder = event.getTitleBuilder();
            if (isViewHudArrow) {
                final String menuHudArrow = AbilitiesHud.getSettings().getMenuHudArrow();
                titleBuilder.append(menuHudArrow);
            }
            titleBuilder.append(":offset_-46:").append(":element_gui:").append(":offset_-180:").append(ChatColor.stripColor(this.getSettings().title()));
            (this.inv = Bukkit.createInventory((InventoryHolder)this, 54, FontImageWrapper.replaceFontImages(titleBuilder.toString()))).setItem(0, this.getSettings().backHead());
            this.inv.setItem(8, this.getSettings().infoHead());
            if (this.abilities.isEmpty()) {
                this.inv.setItem(39, (ItemStack)null);
                this.inv.setItem(41, (ItemStack)null);
            }
        }
        this.inv.setItem(39, (this.page == 0) ? null : ItemBuilder.newBuilder(this.getSettings().prevPageHead()).replaceName("%page%", String.valueOf(this.page)).create());
        this.inv.setItem(41, (this.page >= this.maxPage) ? null : ItemBuilder.newBuilder(this.getSettings().nextPageHead()).replaceName("%page%", String.valueOf(this.page + 2)).create());
        int slot = 0;
        for (int i = 0; i < 27; ++i) {
            slot = i + 9;
            final int id = i + this.page * 27;
            if (id < this.abilities.size()) {
                try {
                    final CoreAbility ability = this.abilities.get(id);
                    final ItemStack guiItem = this.getGuiItem(ability, false);
                    this.inv.setItem(slot, guiItem);
                }
                catch (final Throwable t) {
                    BindingGui.log.severe("Error while loading icon for: " + this.abilities.get(id).getName());
                    t.printStackTrace();
                }
            }
            else {
                this.inv.setItem(slot, (ItemStack)null);
            }
        }
        final CoreAbility[] abilities = new CoreAbility[9];
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(this.player.getUniqueId());
        String abilityName = null;
        bPlayer.getActualAbilities().forEach((slot, abilityName) -> {
            final CoreAbility coreAbility = CoreAbility.getAbility(abilityName);
            abilities[slot - 1] = coreAbility;
            return;
        });
        for (int j = 0; j < 9; ++j) {
            final CoreAbility ability = abilities[j];
            if (ability == null) {
                this.inv.setItem(45 + j, (ItemStack)null);
            }
            else {
                abilityName = ability.getName().toLowerCase();
                final ElementSettings settings = BindingGui.ABILITY_TO_SETTINGS_MAP.get(abilityName);
                if (settings == null) {
                    BindingGui.log.severe("\u041d\u0430\u0441\u0442\u0440\u043e\u0439\u043a\u0438 \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d\u044b \u0434\u043b\u044f \u0441\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u0438: " + abilityName);
                    this.inv.setItem(45 + j, (ItemStack)null);
                }
                else {
                    final ItemStack guiItem2 = this.getGuiItem(ability, true);
                    this.inv.setItem(45 + j, guiItem2);
                }
            }
        }
        if (redraw) {
            this.open();
        }
    }
    
    public void updateInventory(final boolean redraw) {
        this.updateInventory(redraw, false);
    }
    
    private ItemStack getGuiItem(final CoreAbility ability, final boolean isBound) {
        final String abilityName = ability.getName().toLowerCase();
        final String description = AbilitiesHud.getDescriptions().get(abilityName).orElse("NO DESCRIPTION");
        String colorPrefix = "";
        for (final BindingConfig value : ((Settings)AbilitiesHud.settingsProvider.get()).getBindings().values()) {
            if (value.getAbilities().contains(ability.getName())) {
                colorPrefix = value.getColor();
                break;
            }
        }
        ItemBuilder icon;
        if (ability instanceof PassiveAbility) {
            icon = ItemBuilder.newBuilder(Material.FILLED_MAP).setName(colorPrefix + AbilitiesHud.getSettings().getMessages().getPassiveNameFormat().replace("%ability%", ability.getName())).setLore(PlaceholderAPI.setPlaceholders(this.player, description)).addLore(AbilitiesHud.messages().getPassiveAbility());
        }
        else if (ability instanceof ComboAbility) {
            icon = ItemBuilder.newBuilder(Material.MAP).setName(colorPrefix + AbilitiesHud.getSettings().getMessages().getComboNameFormat().replace("%ability%", ability.getName())).setLore(PlaceholderAPI.setPlaceholders(this.player, description)).addLore(AbilitiesHud.messages().getComboAbility());
        }
        else {
            icon = ItemBuilder.newBuilder(this.getSettings().abilityHead()).setName(colorPrefix + ability.getName()).setLore(PlaceholderAPI.setPlaceholders(this.player, description)).addLore("");
            final String actionLore = isBound ? "§c\u25b6 \u041d\u0430\u0436\u043c\u0438 Q \u0438 \u0432\u044b\u0431\u0440\u043e\u0441\u0438 \u0441\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u044c." : "§e\u25b6 \u041a\u043b\u0438\u043a\u043d\u0438 \u0438 \u043f\u0435\u0440\u0435\u0442\u0430\u0449\u0438 \u0441\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u044c.";
            icon.addLore(actionLore);
        }
        final ItemStack itemStack = icon.create();
        NBT.modify(itemStack, nbt -> nbt.setString("gui_ability", abilityName));
        final int model = AbilitiesHud.getModelsActive().get(abilityName).orElse(0);
        itemStack.setCustomModelData(Integer.valueOf(model));
        return itemStack;
    }
    
    public void onClick(final InventoryClickEvent event) {
        final HumanEntity whoClicked = event.getWhoClicked();
        if (!(whoClicked instanceof Player)) {
            return;
        }
        final Player player = (Player)whoClicked;
        final boolean isBindingGuiInventory = event.getClickedInventory() == event.getInventory();
        if (!isBindingGuiInventory) {
            final ItemStack cursorItem = event.getCursor();
            final boolean isGuiItem = KorraUtils.isGuiItem(cursorItem);
            if (isGuiItem) {
                this.updateInventory(true, true);
            }
            return;
        }
        final int slot = event.getSlot();
        switch (slot) {
            case 0: {
                Bukkit.dispatchCommand((CommandSender)player, "b");
                break;
            }
            case 8: {
                break;
            }
            case 39: {
                if (this.page > 0 && event.getCurrentItem() != null) {
                    --this.page;
                    this.updateInventory(false);
                    break;
                }
                break;
            }
            case 41: {
                if (this.page < this.maxPage && event.getCurrentItem() != null) {
                    ++this.page;
                    this.updateInventory(false);
                    break;
                }
                break;
            }
            default: {
                if (slot >= 9 && slot <= 35) {
                    this.handleAbilityClick(player, event);
                    break;
                }
                if (slot >= 45 && slot <= 53) {
                    this.handleHotbarClick(player, event);
                    break;
                }
                break;
            }
        }
    }
    
    private void handleAbilityClick(final Player player, final InventoryClickEvent event) {
        final int index = event.getSlot() - 9 + this.page * 27;
        if (index < 0 || index >= this.abilities.size()) {
            return;
        }
        final ItemStack currentItem = event.getCurrentItem();
        if (currentItem == null) {
            return;
        }
        final String abilityName = NBT.readNbt(currentItem).getString("gui_ability");
        if (abilityName == null || abilityName.isEmpty()) {
            return;
        }
        final CoreAbility ability = CoreAbility.getAbility(abilityName);
        if (ability == null) {
            return;
        }
        if (ability instanceof PassiveAbility) {
            Bukkit.dispatchCommand((CommandSender)player, "b togglepassive " + ability.getName());
            this.updateInventory(false);
            return;
        }
        if (ability instanceof ComboAbility) {
            player.sendMessage("§c\u041a\u043e\u043c\u0431\u043e \u0441\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u0438 \u043d\u0435\u043b\u044c\u0437\u044f \u043f\u043e\u043b\u0443\u0447\u0438\u0442\u044c \u043a\u0430\u043a \u043f\u0440\u0435\u0434\u043c\u0435\u0442!");
            player.sendMessage("§7\u0418\u0441\u043f\u043e\u043b\u044c\u0437\u0443\u0439\u0442\u0435 \u043a\u043e\u043c\u0431\u0438\u043d\u0430\u0446\u0438\u0438 \u0434\u0440\u0443\u0433\u0438\u0445 \u0441\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u0435\u0439 \u0434\u043b\u044f \u0430\u043a\u0442\u0438\u0432\u0430\u0446\u0438\u0438.");
            return;
        }
        if (event.getClick() == ClickType.NUMBER_KEY) {
            final int slot = event.getHotbarButton() + 1;
            this.bind(player, currentItem, slot);
            return;
        }
        final ItemStack cursorItem = event.getView().getCursor();
        if (!KorraUtils.isEmptyItem(cursorItem)) {
            return;
        }
        event.getView().setCursor(currentItem);
    }
    
    private void handleHotbarClick(final Player player, final InventoryClickEvent event) {
        event.setCancelled(true);
        final InventoryView view = event.getView();
        final ItemStack cursorItem = view.getCursor();
        final boolean cursorItemIsGuiItem = KorraUtils.isGuiItem(cursorItem);
        if (cursorItemIsGuiItem) {
            view.setCursor((ItemStack)null);
        }
        final int hotbarSlot = event.getSlot() - 44;
        final ItemStack currentItem = event.getCurrentItem();
        final boolean currentItemIsGuiItem = KorraUtils.isGuiItem(currentItem);
        switch (event.getClick()) {
            case DROP:
            case CONTROL_DROP: {
                if (!currentItemIsGuiItem) {
                    return;
                }
                this.clearBind(player, hotbarSlot);
                break;
            }
            case LEFT: {
                final boolean cursorItemIsEmptyItem = KorraUtils.isEmptyItem(cursorItem);
                if (cursorItemIsEmptyItem && currentItemIsGuiItem) {
                    view.setCursor(currentItem);
                    this.clearBind(player, hotbarSlot);
                    return;
                }
                if (cursorItemIsGuiItem) {
                    if (currentItemIsGuiItem) {
                        view.setCursor(currentItem);
                    }
                    this.bind(player, cursorItem, hotbarSlot);
                    break;
                }
                break;
            }
        }
    }
    
    public void clearBind(final Player player, final int hotbarSlot) {
        Bukkit.dispatchCommand((CommandSender)player, "b clear " + hotbarSlot);
        this.updateInventory(true);
    }
    
    public void bind(final Player player, final ItemStack guiItem, final int hotbarSlot) {
        if (guiItem == null || guiItem.getType().isAir()) {
            return;
        }
        final String abilityName = NBT.readNbt(guiItem).getString("gui_ability");
        if (abilityName == null || abilityName.isEmpty()) {
            return;
        }
        Bukkit.dispatchCommand((CommandSender)player, "b bind " + abilityName + " " + hotbarSlot);
        this.updateInventory(true);
    }
    
    @NotNull
    public Inventory getInventory() {
        return this.inv;
    }
    
    public void open() {
        final ItemStack cursorItem = this.player.getItemOnCursor();
        this.player.setItemOnCursor((ItemStack)null);
        this.player.openInventory(this.inv);
        final boolean isEmptyItem = KorraUtils.isEmptyItem(cursorItem);
        if (!isEmptyItem) {
            this.player.setItemOnCursor(cursorItem);
        }
    }
    
    private ElementSettings getSettings() {
        return BindingGui.SETTINGS_MAP.getOrDefault(this.elementKey.toLowerCase(), BindingGui.defaultSettings);
    }
    
    static {
        log = Logger.getLogger(BindingGui.class.getName());
        SETTINGS_MAP = new HashMap<String, ElementSettings>();
        ABILITY_TO_SETTINGS_MAP = new HashMap<String, ElementSettings>();
    }
    
    record ElementSettings(String sectionName, String title, String colorPrefix, ItemStack abilityHead, ItemStack lvlUpHead, ItemStack nextPageHead, ItemStack prevPageHead, ItemStack backHead, ItemStack infoHead) {
        public ItemStack prevPageHead() {
            return this.prevPageHead.clone();
        }
        
        public ItemStack nextPageHead() {
            return this.nextPageHead.clone();
        }
        
        public ItemStack abilityHead() {
            return this.abilityHead.clone();
        }
    }
}
