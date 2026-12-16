// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.config.menu;

import lombok.Generated;
import org.bukkit.entity.Player;
import java.util.function.Consumer;
import java.util.Collection;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.button.MenuButton;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.action.PrevPageIngredientAction;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.action.Action;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.action.NextPageIngredientAction;
import org.bukkit.event.inventory.ClickType;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.extra.ExtraBind;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.extra.Extra;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.extra.ExtraState;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.ExtraIngredientBuilder;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.button.ArrowPageMenuIngredient;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.button.CloseMenuIngredient;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.button.UpdateMenuIngredient;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.button.UserSellsMenuIngredient;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.button.SellMenuIngredient;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.button.BuyMenuIngredient;
import ru.cwcode.tkach.locale.Message;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import ru.cwcode.tkach.refreshmenu.inventory.shape.InventoryShape;
import ru.cwcode.tkach.minedi.common.cwcode.config.Config;
import ru.cwcode.tkach.minedi.common.cwcode.config.ReloadableYmlConfig;

@Config(path = "config/menu/exchange")
public class ExchangeMenuConfig extends ReloadableYmlConfig
{
    @JsonProperty("menu-shape")
    private InventoryShape menuShape;
    @JsonProperty("if-selected")
    private final Message ifSelected;
    @JsonProperty("if-not-selected")
    private final Message ifNotSelected;
    @JsonProperty("buy-menu-ingredient")
    private BuyMenuIngredient buyMenuIngredient;
    @JsonProperty("sell-menu-ingredient")
    private SellMenuIngredient sellMenuIngredient;
    @JsonProperty("user-sells-menu-ingredient")
    private UserSellsMenuIngredient userSellsMenuIngredient;
    @JsonProperty("update-menu-ingredient")
    private UpdateMenuIngredient updateMenuIngredient;
    @JsonProperty("close-menu-ingredient")
    private CloseMenuIngredient closeMenuIngredient;
    @JsonProperty("next-page-menu-ingredient")
    private ArrowPageMenuIngredient nextPageMenuIngredient;
    @JsonProperty("prev-page-menu-ingredient")
    private ArrowPageMenuIngredient prevPageMenuIngredient;
    
    private ExchangeMenuConfig() {
        this.menuShape = this.getDefaultShape();
        this.ifSelected = new Message("<red>");
        this.ifNotSelected = new Message("<green>");
        this.buyMenuIngredient = new BuyMenuIngredient('B', (Ingredient)Ingredient.builder().type(Material.DIAMOND_BLOCK).name((Component)Component.text("\u041e\u0442\u043a\u0440\u044b\u0442\u044c \u0431\u0438\u0440\u0436\u0443")).description("").customModelData(0).build());
        this.sellMenuIngredient = new SellMenuIngredient('S', (Ingredient)Ingredient.builder().type(Material.DIAMOND).name((Component)Component.text("\u0412\u044b\u0441\u0442\u0430\u0432\u0438\u0442\u044c \u043d\u0430 \u043f\u0440\u043e\u0434\u0430\u0436\u0443")).description("").customModelData(0).build());
        this.userSellsMenuIngredient = new UserSellsMenuIngredient('U', (Ingredient)Ingredient.builder().type(Material.GOLD_INGOT).name((Component)Component.text("\u041c\u043e\u0438 \u043f\u0440\u0435\u0434\u043b\u043e\u0436\u0435\u043d\u0438\u044f")).description("").customModelData(0).build());
        this.updateMenuIngredient = new UpdateMenuIngredient('@', (Ingredient)Ingredient.builder().type(Material.NETHER_STAR).name((Component)Component.empty()).description(new String[] { "<selected>- <category>", "", "[\u041b\u041a\u041c] - \u043e\u0431\u043d\u043e\u0432\u0438\u0442\u044c", "[\u041f\u041a\u041c] - \u0441\u043e\u0440\u0442\u0438\u0440\u043e\u0432\u0430\u0442\u044c" }).customModelData(0).build());
        this.closeMenuIngredient = new CloseMenuIngredient('X', (Ingredient)Ingredient.builder().type(Material.REDSTONE_BLOCK).name((Component)Component.text("\u0412\u0435\u0440\u043d\u0443\u0442\u044c\u0441\u044f \u0432 \u043c\u0435\u043d\u044e \u0431\u0438\u0440\u0436\u0438")).description("").customModelData(0).build());
        this.nextPageMenuIngredient = new ArrowPageMenuIngredient('>', (Ingredient)((ExtraIngredientBuilder)((ExtraIngredientBuilder)((ExtraIngredientBuilder)((ExtraIngredientBuilder)Ingredient.extra().type(Material.LIGHT_GRAY_STAINED_GLASS_PANE)).name((Component)Component.text("ElementCraft"))).description("")).customModelData(0)).extra((Extra)ExtraState.builder().addState("hasNextPage:true", (Ingredient)Ingredient.builder().name("\u0412\u043f\u0435\u0440\u0451\u0434").type(Material.SPECTRAL_ARROW).customModelData(0).build()).build()).extra((Extra)ExtraBind.builder().bind(ClickType.LEFT, (Action)new NextPageIngredientAction()).build()).build());
        this.prevPageMenuIngredient = new ArrowPageMenuIngredient('<', (Ingredient)((ExtraIngredientBuilder)((ExtraIngredientBuilder)((ExtraIngredientBuilder)((ExtraIngredientBuilder)Ingredient.extra().type(Material.LIGHT_GRAY_STAINED_GLASS_PANE)).name((Component)Component.text("ElementCraft"))).description("")).customModelData(0)).extra((Extra)ExtraState.builder().addState("hasPrevPage:true", (Ingredient)Ingredient.builder().name("\u041d\u0430\u0437\u0430\u0434").type(Material.SPECTRAL_ARROW).customModelData(0).build()).build()).extra((Extra)ExtraBind.builder().bind(ClickType.LEFT, (Action)new PrevPageIngredientAction()).build()).build());
    }
    
    public InventoryShape getShape(final MenuButton... buttons) {
        final InventoryShape shape = this.menuShape.clone();
        for (final MenuButton button : buttons) {
            shape.getIngredientMap().put(button.getMenuChar(), button);
        }
        return shape;
    }
    
    public InventoryShape getShape(final Collection<MenuButton> buttons) {
        return this.getShape((MenuButton[])buttons.toArray(new MenuButton[0]));
    }
    
    public CloseMenuIngredient getCloseMenuIngredient(final Consumer<Player> onClick) {
        return new CloseMenuIngredient(this.closeMenuIngredient, onClick);
    }
    
    public boolean saveAllEnabled() {
        return false;
    }
    
    private InventoryShape getDefaultShape() {
        return InventoryShape.builder().name("<green>\u0411\u0438\u0440\u0436\u0430").chest(27).shape(new String[] { ".........", "..B...S..", "........." }).ingredient('.', (Ingredient)Ingredient.builder().type(Material.LIGHT_GRAY_STAINED_GLASS_PANE).name((Component)Component.text("ElementCraft")).description("").customModelData(0).build()).build();
    }
    
    @Generated
    public Message getIfSelected() {
        return this.ifSelected;
    }
    
    @Generated
    public Message getIfNotSelected() {
        return this.ifNotSelected;
    }
    
    @Generated
    public BuyMenuIngredient getBuyMenuIngredient() {
        return this.buyMenuIngredient;
    }
    
    @Generated
    public SellMenuIngredient getSellMenuIngredient() {
        return this.sellMenuIngredient;
    }
    
    @Generated
    public UserSellsMenuIngredient getUserSellsMenuIngredient() {
        return this.userSellsMenuIngredient;
    }
    
    @Generated
    public UpdateMenuIngredient getUpdateMenuIngredient() {
        return this.updateMenuIngredient;
    }
    
    @Generated
    public CloseMenuIngredient getCloseMenuIngredient() {
        return this.closeMenuIngredient;
    }
    
    @Generated
    public ArrowPageMenuIngredient getNextPageMenuIngredient() {
        return this.nextPageMenuIngredient;
    }
    
    @Generated
    public ArrowPageMenuIngredient getPrevPageMenuIngredient() {
        return this.prevPageMenuIngredient;
    }
    
    @Generated
    private InventoryShape getMenuShape() {
        return this.menuShape;
    }
}
