// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.config.menu;

import lombok.Generated;
import ru.cwcode.tkach.locale.paper.data.ItemData;
import ru.cwcode.tkach.locale.MessageArr;
import ru.cwcode.tkach.locale.Message;
import org.bukkit.Material;
import com.projectkorra.projectkorra.ProjectKorra;
import ru.cwcode.tkach.refreshmenu.inventory.shape.InventoryShape;
import com.projectkorra.projectkorra.data.skill.upgrade.UpgradeItem;
import com.projectkorra.projectkorra.menu.ingredient.skill.GemIngredient;
import com.projectkorra.projectkorra.menu.ingredient.skill.BackButtonIngredient;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import com.projectkorra.projectkorra.menu.ingredient.skill.CloseButtonIngredient;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class SkillsMenuConfig extends YmlConfig implements Reloadable
{
    private static SkillsMenuConfig instance;
    @JsonProperty("close-button-item")
    private CloseButtonIngredient closeButtonIngredient;
    @JsonProperty("back-button-item")
    private BackButtonIngredient backButtonIngredient;
    @JsonProperty("gem-item")
    private GemIngredient gemIngredient;
    @JsonProperty("upgrade-item")
    private UpgradeItem upgradeItem;
    @JsonProperty("menu-shape")
    private InventoryShape menuShape;
    
    public static SkillsMenuConfig getInstance() {
        if (SkillsMenuConfig.instance == null) {
            load();
        }
        return SkillsMenuConfig.instance;
    }
    
    private static void load() {
        SkillsMenuConfig.instance = (SkillsMenuConfig)ProjectKorra.getYmlConfigManager().load("config/menu/skills", (Class)SkillsMenuConfig.class);
    }
    
    private SkillsMenuConfig() {
        this.closeButtonIngredient = new CloseButtonIngredient('X', new ItemData(Material.BARRIER, new Message("\u0417\u0430\u043a\u0440\u044b\u0442\u044c \u043c\u0435\u043d\u044e"), new MessageArr(new String[] { "" }), 0));
        this.backButtonIngredient = new BackButtonIngredient('<', new ItemData(Material.ENCHANTING_TABLE, new Message("\u0412\u0435\u0440\u043d\u0443\u0442\u044c\u0441\u044f \u043a \u0432\u044b\u0431\u043e\u0440\u0443 \u0441\u0442\u0438\u0445\u0438\u0438"), new MessageArr(new String[] { "" }), 0));
        this.gemIngredient = new GemIngredient('I', new ItemData(Material.EMERALD, new Message("\u041a\u043e\u043b-\u0432\u043e \u0433\u0435\u043c\u043e\u0432: <balance> \u0448\u0442."), new MessageArr(new String[] { "" }), 0));
        this.upgradeItem = new UpgradeItem(new ItemData(Material.CHORUS_FLOWER, new Message("\u0423\u043b\u0443\u0447\u0448\u0438\u0442\u044c \u0437\u0430 <levels> \u043b\u0432\u043b\u043e\u0432 \u0438\u043b\u0438 <gems> \u0433\u0435\u043c\u043e\u0432"), new MessageArr(new String[] { "<\u041b\u041a\u041c> - \u043a\u0443\u043f\u0438\u0442\u044c \u0437\u0430 \u0443\u0440\u043e\u0432\u043d\u0438", "<\u041f\u041a\u041c> - \u043a\u0443\u043f\u0438\u0442\u044c \u0437\u0430 \u0433\u0435\u043c\u044b" }), 0), new ItemData(Material.CHORUS_FLOWER, new Message("\u0414\u043e\u0441\u0442\u0438\u0433\u043d\u0443\u0442 \u043c\u0430\u043a\u0441\u0438\u043c\u0430\u043b\u044c\u043d\u044b\u0439 \u0443\u0440\u043e\u0432\u0435\u043d\u044c"), new MessageArr(new String[] { "" }), -1), -1);
        this.menuShape = getDefaultShape();
    }
    
    public InventoryShape getMenuShape() {
        final InventoryShape shape = this.menuShape.clone();
        shape.getIngredientMap().put(this.closeButtonIngredient.menuChar(), this.closeButtonIngredient);
        shape.getIngredientMap().put(this.backButtonIngredient.menuChar(), this.backButtonIngredient);
        shape.getIngredientMap().put(this.gemIngredient.menuChar(), this.gemIngredient);
        return shape;
    }
    
    public boolean saveAllEnabled() {
        return false;
    }
    
    public boolean reload() {
        load();
        return true;
    }
    
    public static InventoryShape getDefaultShape() {
        return InventoryShape.builder().name("<white>\u0421\u043a\u0438\u043b\u043b").chest(54).shape(new String[] { "<#######X", "#########", "########I", "#########", "abcdefghu", "ABCDEFGHU" }).build();
    }
    
    @Generated
    public UpgradeItem getUpgradeItem() {
        return this.upgradeItem;
    }
}
