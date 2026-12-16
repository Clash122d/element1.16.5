// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.config.menu;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonSetter;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonGetter;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import ru.cwcode.tkach.locale.Placeholder;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.menu.view.ViewMode;
import java.util.Iterator;
import com.projectkorra.projectkorra.menu.view.ElementsViewSettings;
import com.projectkorra.projectkorra.menu.ingredient.element.OldElementIngredient;
import com.projectkorra.projectkorra.menu.ingredient.element.NewElementIngredient;
import ru.cwcode.tkach.locale.paper.data.ItemData;
import ru.cwcode.tkach.locale.MessageArr;
import org.bukkit.Material;
import java.util.LinkedHashMap;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.menu.ingredient.element.ElementIngredient;
import java.util.Map;
import ru.cwcode.tkach.refreshmenu.inventory.shape.InventoryShape;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import ru.cwcode.tkach.locale.Message;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class ElementsMenuConfig extends YmlConfig implements Reloadable
{
    private static ElementsMenuConfig instance;
    @JsonProperty("command-pattern")
    private Message commandPattern;
    @JsonProperty("menu-shape")
    private InventoryShape menuShape;
    private final Map<String, ElementIngredient> elements;
    
    public static ElementsMenuConfig getInstance() {
        if (ElementsMenuConfig.instance == null) {
            load();
        }
        return ElementsMenuConfig.instance;
    }
    
    private static void load() {
        ElementsMenuConfig.instance = (ElementsMenuConfig)ProjectKorra.getYmlConfigManager().load("config/menu/elements", (Class)ElementsMenuConfig.class);
    }
    
    private ElementsMenuConfig() {
        this.commandPattern = new Message("bmenu <element>");
        this.menuShape = getDefaultShape();
        this.elements = new LinkedHashMap<String, ElementIngredient>();
        final ElementIngredient water = new NewElementIngredient("water", true, "", new ItemData(Material.WATER_BUCKET, new Message("<aqua>\u0412\u043e\u0434\u0430"), new MessageArr(new String[] { "" }), 0), new ItemData(Material.WATER_BUCKET, new Message("<gray>\u0412\u043e\u0434\u0430"), new MessageArr(new String[] { "" }), -1), 'B');
        this.elements.put(water.getName(), water);
        final ElementIngredient earth = new NewElementIngredient("earth", true, "", new ItemData(Material.DIRT, new Message("<green>\u0417\u0435\u043c\u043b\u044f"), new MessageArr(new String[] { "" }), 0), new ItemData(Material.DIRT, new Message("<gray>\u0417\u0435\u043c\u043b\u044f"), new MessageArr(new String[] { "" }), -1), 'C');
        this.elements.put(earth.getName(), earth);
        final ElementIngredient fire = new NewElementIngredient("fire", true, "", new ItemData(Material.FIRE_CHARGE, new Message("<red>\u041e\u0433\u043e\u043d\u044c"), new MessageArr(new String[] { "" }), 0), new ItemData(Material.FIRE_CHARGE, new Message("<gray>\u041e\u0433\u043e\u043d\u044c"), new MessageArr(new String[] { "" }), -1), 'D');
        this.elements.put(fire.getName(), fire);
        final ElementIngredient air = new NewElementIngredient("air", true, "", new ItemData(Material.FEATHER, new Message("<white>\u0412\u043e\u0437\u0434\u0443\u0445"), new MessageArr(new String[] { "" }), 0), new ItemData(Material.FEATHER, new Message("<gray>\u0412\u043e\u0437\u0434\u0443\u0445"), new MessageArr(new String[] { "" }), -1), 'E');
        this.elements.put(air.getName(), air);
        final ElementIngredient chi = new OldElementIngredient("chi", false, "group.chi", new ItemData(Material.GOLDEN_APPLE, new Message("<dark_aqua>\u0426\u0438"), new MessageArr(new String[] { "" }), 0), new ItemData(Material.GOLDEN_APPLE, new Message("<gray>\u0426\u0438"), new MessageArr(new String[] { "" }), -1), 'F');
        this.elements.put(chi.getName(), chi);
        final ElementIngredient lightning = new OldElementIngredient("lightning", false, "group.lfire", new ItemData(Material.GLOWSTONE_DUST, new Message("<yellow>\u041c\u043e\u043b\u043d\u0438\u044f"), new MessageArr(new String[] { "" }), 0), new ItemData(Material.GLOWSTONE_DUST, new Message("<gray>\u041c\u043e\u043b\u043d\u0438\u044f"), new MessageArr(new String[] { "" }), -1), 'G');
        this.elements.put(lightning.getName(), lightning);
        final ElementIngredient blood = new OldElementIngredient("blood", false, "group.blood", new ItemData(Material.REDSTONE, new Message("<dark_red>\u041a\u0440\u043e\u0432\u044c"), new MessageArr(new String[] { "" }), 0), new ItemData(Material.REDSTONE, new Message("<gray>\u041a\u0440\u043e\u0432\u044c"), new MessageArr(new String[] { "" }), -1), 'H');
        this.elements.put(blood.getName(), blood);
        final ElementIngredient avatar = new OldElementIngredient("avatar", false, "group.avatar", new ItemData(Material.NETHER_STAR, new Message("<light_purple>\u0410\u0432\u0430\u0442\u0430\u0440"), new MessageArr(new String[] { "" }), 0), new ItemData(Material.NETHER_STAR, new Message("<gray>\u0410\u0432\u0430\u0442\u0430\u0440"), new MessageArr(new String[] { "" }), -1), 'J');
        this.elements.put(avatar.getName(), avatar);
        final ElementIngredient lightspirit = new OldElementIngredient("lightspirit", false, "group.sdux", new ItemData(Material.GLOWSTONE, new Message("<white>\u0414\u0443\u0445 \u0421\u0432\u0435\u0442\u0430"), new MessageArr(new String[] { "" }), 0), new ItemData(Material.GLOWSTONE, new Message("<gray>\u0414\u0443\u0445 \u0421\u0432\u0435\u0442\u0430"), new MessageArr(new String[] { "" }), -1), 'K');
        this.elements.put(lightspirit.getName(), lightspirit);
        final ElementIngredient darkspirit = new OldElementIngredient("darkspirit", false, "group.ddux", new ItemData(Material.OBSIDIAN, new Message("<dark_gray>\u0414\u0443\u0445 \u0422\u044c\u043c\u044b"), new MessageArr(new String[] { "" }), 0), new ItemData(Material.OBSIDIAN, new Message("<gray>\u0414\u0443\u0445 \u0422\u044c\u043c\u044b"), new MessageArr(new String[] { "" }), -1), 'L');
        this.elements.put(darkspirit.getName(), darkspirit);
        final ElementIngredient lava = new OldElementIngredient("lava", false, "group.lava", new ItemData(Material.LAVA_BUCKET, new Message("<gold>\u041b\u0430\u0432\u0430"), new MessageArr(new String[] { "" }), 0), new ItemData(Material.LAVA_BUCKET, new Message("<gray>\u041b\u0430\u0432\u0430"), new MessageArr(new String[] { "" }), -1), 'M');
        this.elements.put(lava.getName(), lava);
        final ElementIngredient energy = new OldElementIngredient("energy", false, "group.great", new ItemData(Material.ENDER_PEARL, new Message("<dark_purple>\u042d\u043d\u0435\u0440\u0433\u0438\u044f"), new MessageArr(new String[] { "" }), 0), new ItemData(Material.ENDER_PEARL, new Message("<gray>\u042d\u043d\u0435\u0440\u0433\u0438\u044f"), new MessageArr(new String[] { "" }), -1), 'N');
        this.elements.put(energy.getName(), energy);
        final ElementIngredient plant = new OldElementIngredient("plant", false, "group.water", new ItemData(Material.VINE, new Message("<green>\u0420\u0430\u0441\u0442\u0435\u043d\u0438\u044f"), new MessageArr(new String[] { "" }), 0), new ItemData(Material.VINE, new Message("<gray>\u0420\u0430\u0441\u0442\u0435\u043d\u0438\u044f"), new MessageArr(new String[] { "" }), -1), 'O');
        this.elements.put(plant.getName(), plant);
        final ElementIngredient metal = new OldElementIngredient("metal", false, "group.earth", new ItemData(Material.IRON_INGOT, new Message("<gray>\u041c\u0435\u0442\u0430\u043b"), new MessageArr(new String[] { "" }), 0), new ItemData(Material.IRON_INGOT, new Message("<gray>\u041c\u0435\u0442\u0430\u043b"), new MessageArr(new String[] { "" }), -1), 'P');
        this.elements.put(metal.getName(), metal);
        final ElementIngredient sound = new OldElementIngredient("sound", false, "group.air", new ItemData(Material.NOTE_BLOCK, new Message("<gray>\u0417\u0432\u0443\u043a"), new MessageArr(new String[] { "" }), 0), new ItemData(Material.NOTE_BLOCK, new Message("<gray>\u0417\u0432\u0443\u043a"), new MessageArr(new String[] { "" }), -1), 'Q');
        this.elements.put(sound.getName(), sound);
        final ElementIngredient adv = new OldElementIngredient("adv", false, "group.theruler", new ItemData(Material.ENCHANTED_BOOK, new Message("<yellow>\u0423\u043b\u0443\u0447\u0448\u0435\u043d\u043d\u044b\u0435 \u0441\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u0438"), new MessageArr(new String[] { "" }), 0), new ItemData(Material.ENCHANTED_BOOK, new Message("<gray>\u0423\u043b\u0443\u0447\u0448\u0435\u043d\u043d\u044b\u0435 \u0441\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u0438"), new MessageArr(new String[] { "" }), -1), 'A');
        this.elements.put(adv.getName(), adv);
    }
    
    public InventoryShape getMenuShape(final ElementsViewSettings settings) {
        final InventoryShape shape = this.menuShape.clone();
        for (final ElementIngredient ingredient : this.getMenuElements()) {
            final String name = ingredient.getName();
            final boolean isAvailable = switch (settings.getMode()) {
                default -> throw new IncompatibleClassChangeError();
                case VIEW -> settings.hasElement(name);
                case HIDE -> !settings.hasElement(name);
            };
            if (isAvailable) {
                shape.getIngredientMap().put(ingredient.getMenuChar(), ingredient);
            }
        }
        return shape;
    }
    
    public InventoryShape getMenuShape() {
        final ElementsViewSettings settings = new ElementsViewSettings(ViewMode.HIDE, new String[0]);
        return this.getMenuShape(settings);
    }
    
    public String getCommandPattern(final Player player, final String element) {
        final Component command = this.commandPattern.get(Placeholder.add("player", player.getName()).add("element", element));
        return LegacyComponentSerializer.legacySection().serialize(command);
    }
    
    @JsonGetter("elements")
    public List<ElementIngredient> getMenuElements() {
        return new ArrayList<ElementIngredient>(this.elements.values());
    }
    
    @JsonSetter("elements")
    private void setMenuElements(final List<ElementIngredient> elements) {
        this.elements.clear();
        for (final ElementIngredient element : elements) {
            this.elements.put(element.getName(), element);
        }
    }
    
    public ElementIngredient getElement(final String name) {
        return this.elements.get(name);
    }
    
    public boolean hasElement(final String name) {
        return this.elements.containsKey(name);
    }
    
    public boolean saveAllEnabled() {
        return false;
    }
    
    public boolean reload() {
        load();
        return true;
    }
    
    public static InventoryShape getDefaultShape() {
        return InventoryShape.builder().name("<white>\u0421\u0442\u0438\u0445\u0438\u0438").chest(54).shape(new String[] { "#########", "####A####", "##BCDEF##", "##GHJKL##", "##MNOPQ##", "#########" }).build();
    }
}
