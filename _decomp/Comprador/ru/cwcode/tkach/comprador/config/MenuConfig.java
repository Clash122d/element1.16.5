// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.comprador.config;

import ru.cwcode.tkach.refreshmenu.inventory.ingredient.extra.Extra;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.action.Action;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.action.SetViewAction;
import org.bukkit.event.inventory.ClickType;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.extra.ExtraBind;
import org.bukkit.Material;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.ExtraIngredientBuilder;
import ru.cwcode.tkach.locale.Message;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.IngredientImpl;
import java.util.Map;
import ru.cwcode.tkach.refreshmenu.inventory.shape.InventoryShape;
import ru.cwcode.tkach.minedi.common.cwcode.config.Config;
import ru.cwcode.tkach.minedi.common.cwcode.config.ReloadableYmlConfig;

@Config
public class MenuConfig extends ReloadableYmlConfig
{
    public InventoryShape categorySelectShape;
    public InventoryShape defaultCategoryShape;
    public Map<String, InventoryShape> categoryShapeOverride;
    public InventoryShape hotItemsShape;
    public IngredientImpl categoryIngredient;
    public IngredientImpl sellItemIngredient;
    public IngredientImpl sellItemCountsAs1Ingredient;
    public IngredientImpl sellItemNoProgressIngredient;
    public IngredientImpl sellItemHotIngredient;
    public Message autoSellEnabled;
    public Message autoSellDisabled;
    public Message sellModeEnabled;
    public Message sellModeDisabled;
    
    public MenuConfig() {
        this.categorySelectShape = InventoryShape.builder().name("\u0412\u044b\u0431\u0435\u0440\u0438\u0442\u0435 \u043a\u0430\u0442\u0435\u0433\u043e\u0440\u0438\u044e").chest(45).shape(new String[] { "_________", "____#____", "___#H#___", "____#____", "_________" }).ingredient('H', (Ingredient)((ExtraIngredientBuilder)((ExtraIngredientBuilder)Ingredient.extra().name("\u0413\u043e\u0440\u044f\u0447\u0438\u0435 \u0442\u043e\u0432\u0430\u0440\u044b")).type(Material.NETHER_STAR)).extra((Extra)ExtraBind.builder().bind(ClickType.LEFT, (Action)new SetViewAction("hot")).build()).build()).build();
        this.defaultCategoryShape = InventoryShape.builder().name("<category>").chest(45).shape(new String[] { "___BU____", "__#####__", "___###___", "____#____" }).ingredient('B', (Ingredient)((ExtraIngredientBuilder)((ExtraIngredientBuilder)Ingredient.extra().name("\u041d\u0430\u0437\u0430\u0434")).type(Material.SPECTRAL_ARROW)).extra((Extra)ExtraBind.builder().bind(ClickType.LEFT, (Action)new SetViewAction("default")).build()).build()).ingredient('U', (Ingredient)Ingredient.builder().name("\u041f\u0440\u043e\u043a\u0430\u0447\u043a\u0430 \u043a\u0430\u0442\u0435\u0433\u043e\u0440\u0438\u0438").type(Material.EXPERIENCE_BOTTLE).description(new String[] { "\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level>", "\u041f\u0440\u043e\u0433\u0440\u0435\u0441\u0441: <progress>/<max_progress>", "\u041c\u043d\u043e\u0436\u0438\u0442\u0435\u043b\u044c: <multiplier>" }).build()).build();
        this.categoryShapeOverride = Map.of("food", InventoryShape.builder().name("<category>").chest(45).shape(new String[] { "___BU____", "__#####__", "___###___", "____#____" }).ingredient('B', (Ingredient)((ExtraIngredientBuilder)((ExtraIngredientBuilder)Ingredient.extra().name("\u041d\u0430\u0437\u0430\u0434")).type(Material.SPECTRAL_ARROW)).extra((Extra)ExtraBind.builder().bind(ClickType.LEFT, (Action)new SetViewAction("default")).build()).build()).ingredient('U', (Ingredient)Ingredient.builder().name("\u041f\u0440\u043e\u043a\u0430\u0447\u043a\u0430 \u043a\u0430\u0442\u0435\u0433\u043e\u0440\u0438\u0438").type(Material.EXPERIENCE_BOTTLE).description(new String[] { "\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level>", "\u041f\u0440\u043e\u0433\u0440\u0435\u0441\u0441: <progress>/<max_progress>", "\u041c\u043d\u043e\u0436\u0438\u0442\u0435\u043b\u044c: <multiplier>" }).build()).build());
        this.hotItemsShape = InventoryShape.builder().name("\u0413\u043e\u0440\u044f\u0447\u0438\u0435 \u043f\u0438\u0440\u043e\u0436\u043a\u0438").chest(45).shape(new String[] { "___B_____", "__#####__", "___###___", "____#____" }).ingredient('B', (Ingredient)((ExtraIngredientBuilder)((ExtraIngredientBuilder)Ingredient.extra().name("\u041d\u0430\u0437\u0430\u0434")).type(Material.SPECTRAL_ARROW)).extra((Extra)ExtraBind.builder().bind(ClickType.LEFT, (Action)new SetViewAction("default")).build()).build()).build();
        this.categoryIngredient = Ingredient.builder().type(Material.PAPER).name("\u041a\u0430\u0442\u0435\u0433\u043e\u0440\u0438\u044f: <name>").description("\u041d\u0430\u0436\u043c\u0438\u0442\u0435, \u0447\u0442\u043e\u0431\u044b \u043f\u0435\u0440\u0435\u0439\u0442\u0438 \u0432 \u043a\u0430\u0442\u0435\u0433\u043e\u0440\u0438\u044e").build();
        this.sellItemIngredient = Ingredient.builder().name("<name>").type(Material.PAPER).description(new String[] { "[\u041b\u041a\u041c] \u041f\u0440\u043e\u0434\u0430\u0442\u044c", "\u0426\u0435\u043d\u0430 \u0437\u0430 1 \u0448\u0442: <price>", "", "[\u0421\u041a\u041c \u0438\u043b\u0438 Q] \u043f\u0435\u0440\u0435\u043a\u043b\u044e\u0447\u0438\u0442\u044c \u0430\u0432\u0442\u043e-\u0441\u043a\u0443\u043f\u043a\u0443", "\u0410\u0432\u0442\u043e \u0441\u043a\u0443\u043f\u043a\u0430: <auto_sell_status>", "", "[\u041f\u041a\u041c] \u043d\u0430\u0441\u0442\u0440\u043e\u0438\u0442\u044c", "<sell_mode_1>\u041f\u0440\u043e\u0434\u0430\u0442\u044c <sell_mode_1>1 \u0448\u0442", "<sell_mode_16>\u041f\u0440\u043e\u0434\u0430\u0442\u044c <sell_mode_16>16 \u0448\u0442", "<sell_mode_64>\u041f\u0440\u043e\u0434\u0430\u0442\u044c <sell_mode_64>64 \u0448\u0442", "<sell_mode_all>\u041f\u0440\u043e\u0434\u0430\u0442\u044c <sell_mode_all>\u0412\u0421\u0401", "", "\u0414\u043b\u044f \u043f\u0440\u043e\u043a\u0430\u0447\u043a\u0438 \u0437\u0430\u0441\u0447\u0438\u0442\u0430\u043d\u043e", "<progress>/<max_progress> (\u0441\u0447\u0438\u0442\u0430\u0435\u0442\u0441\u044f \u0437\u0430 <counts_as>)" }).build();
        this.sellItemCountsAs1Ingredient = Ingredient.builder().name("<name>").type(Material.PAPER).description(new String[] { "[\u041b\u041a\u041c] \u041f\u0440\u043e\u0434\u0430\u0442\u044c", "\u0426\u0435\u043d\u0430 \u0437\u0430 1 \u0448\u0442: <price>", "", "[\u0421\u041a\u041c \u0438\u043b\u0438 Q] \u043f\u0435\u0440\u0435\u043a\u043b\u044e\u0447\u0438\u0442\u044c \u0430\u0432\u0442\u043e-\u0441\u043a\u0443\u043f\u043a\u0443", "\u0410\u0432\u0442\u043e \u0441\u043a\u0443\u043f\u043a\u0430: <auto_sell_status>", "", "[\u041f\u041a\u041c] \u043d\u0430\u0441\u0442\u0440\u043e\u0438\u0442\u044c", "<sell_mode_1>\u041f\u0440\u043e\u0434\u0430\u0442\u044c <sell_mode_1>1 \u0448\u0442", "<sell_mode_16>\u041f\u0440\u043e\u0434\u0430\u0442\u044c <sell_mode_16>16 \u0448\u0442", "<sell_mode_64>\u041f\u0440\u043e\u0434\u0430\u0442\u044c <sell_mode_64>64 \u0448\u0442", "<sell_mode_all>\u041f\u0440\u043e\u0434\u0430\u0442\u044c <sell_mode_all>\u0412\u0421\u0401", "", "\u0414\u043b\u044f \u043f\u0440\u043e\u043a\u0430\u0447\u043a\u0438 \u0437\u0430\u0441\u0447\u0438\u0442\u0430\u043d\u043e", "<progress>/<max_progress>" }).build();
        this.sellItemNoProgressIngredient = Ingredient.builder().name("<name>").type(Material.PAPER).description(new String[] { "[\u041b\u041a\u041c] \u041f\u0440\u043e\u0434\u0430\u0442\u044c", "\u0426\u0435\u043d\u0430 \u0437\u0430 1 \u0448\u0442: <price>", "", "[\u0421\u041a\u041c \u0438\u043b\u0438 Q] \u043f\u0435\u0440\u0435\u043a\u043b\u044e\u0447\u0438\u0442\u044c \u0430\u0432\u0442\u043e-\u0441\u043a\u0443\u043f\u043a\u0443", "\u0410\u0432\u0442\u043e \u0441\u043a\u0443\u043f\u043a\u0430: <auto_sell_status>", "", "[\u041f\u041a\u041c] \u043d\u0430\u0441\u0442\u0440\u043e\u0438\u0442\u044c", "<sell_mode_1>\u041f\u0440\u043e\u0434\u0430\u0442\u044c <sell_mode_1>1 \u0448\u0442", "<sell_mode_16>\u041f\u0440\u043e\u0434\u0430\u0442\u044c <sell_mode_16>16 \u0448\u0442", "<sell_mode_64>\u041f\u0440\u043e\u0434\u0430\u0442\u044c <sell_mode_64>64 \u0448\u0442", "<sell_mode_all>\u041f\u0440\u043e\u0434\u0430\u0442\u044c <sell_mode_all>\u0412\u0421\u0401", "", "\u0414\u043b\u044f \u043f\u0440\u043e\u043a\u0430\u0447\u043a\u0438 \u043d\u0435 \u0437\u0430\u0441\u0447\u0438\u0442\u044b\u0432\u0430\u0435\u0442\u0441\u044f" }).build();
        this.sellItemHotIngredient = Ingredient.builder().name("<name>").type(Material.PAPER).description(new String[] { "[\u041b\u041a\u041c] \u041f\u0440\u043e\u0434\u0430\u0442\u044c", "\u0426\u0435\u043d\u0430 \u0437\u0430 1 \u0448\u0442: <price>", "", "[\u041f\u041a\u041c] \u043d\u0430\u0441\u0442\u0440\u043e\u0438\u0442\u044c", "<sell_mode_1>\u041f\u0440\u043e\u0434\u0430\u0442\u044c <sell_mode_1>1 \u0448\u0442", "<sell_mode_16>\u041f\u0440\u043e\u0434\u0430\u0442\u044c <sell_mode_16>16 \u0448\u0442", "<sell_mode_64>\u041f\u0440\u043e\u0434\u0430\u0442\u044c <sell_mode_64>64 \u0448\u0442", "<sell_mode_all>\u041f\u0440\u043e\u0434\u0430\u0442\u044c <sell_mode_all>\u0412\u0421\u0401", "", "\u041b\u0438\u043c\u0438\u0442 <sold>/<limit>", "", "\u041d\u043e\u0432\u044b\u0435 \u0442\u043e\u0432\u0430\u0440\u044b \u0447\u0435\u0440\u0435\u0437 <refresh>" }).build();
        this.autoSellEnabled = new Message("\u0432\u043a\u043b\u044e\u0447\u0435\u043d\u0430");
        this.autoSellDisabled = new Message("\u0432\u044b\u043a\u043b\u044e\u0447\u0435\u043d\u0430");
        this.sellModeEnabled = new Message("<green>");
        this.sellModeDisabled = new Message("<gray>");
    }
}
