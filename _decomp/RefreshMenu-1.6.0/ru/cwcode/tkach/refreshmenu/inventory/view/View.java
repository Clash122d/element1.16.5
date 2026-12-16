// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.view;

import org.jetbrains.annotations.NotNull;
import org.bukkit.inventory.Inventory;
import org.bukkit.command.CommandSender;
import ru.cwcode.cwutils.messages.TargetableMessageReturn;
import ru.cwcode.cwutils.messages.MessageReturn;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;
import org.jetbrains.annotations.Nullable;
import ru.cwcode.tkach.refreshmenu.protocol.OpenedWindowService;
import net.kyori.adventure.audience.Audience;
import ru.cwcode.tkach.refreshmenu.Utils;
import ru.cwcode.tkach.refreshmenu.inventory.view.drawer.ViewDrawer;
import java.util.Collection;
import java.util.Set;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import ru.cwcode.tkach.locale.Placeholder;
import org.bukkit.event.inventory.InventoryType;
import java.util.HashMap;
import ru.cwcode.tkach.locale.Placeholders;
import ru.cwcode.tkach.refreshmenu.inventory.view.drawer.AbstractDrawer;
import ru.cwcode.tkach.refreshmenu.inventory.shape.InventoryShape;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonSubTypes;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
@JsonSubTypes({ @JsonSubTypes.Type(value = View.class, name = "View") })
public abstract class View extends AbstractView
{
    protected InventoryShape shape;
    protected transient Behavior behavior;
    protected transient AbstractDrawer drawer;
    protected transient Placeholders placeholders;
    protected transient HashMap<String, String> states;
    
    public View() {
        this.shape = InventoryShape.builder().name("\u041d\u0435 \u043d\u0430\u0441\u0442\u0440\u043e\u0435\u043d\u043e, vk.com/cwcode").shape("-").type(InventoryType.HOPPER).build();
        this.behavior = new Behavior();
        this.placeholders = Placeholder.add("coder", "TkachGeek");
        this.states = new HashMap<String, String>();
        this.initializeDrawer();
    }
    
    @Override
    public void onInventoryClick(final InventoryClickEvent event) {
        super.onInventoryClick(event);
        this.shape.findCharAtIndex(event.getSlot()).ifPresent(character -> {
            this.handleIngredientClickAction(event, character);
            this.execute((Player)event.getWhoClicked(), () -> {
                final boolean success = this.behavior.execute(event, new Behavior.ClickData(character, event.getClick()));
                if (success) {
                    this.prepareForDrawing();
                    this.drawer.drawChars(new MenuContext(this, (Player)event.getWhoClicked()), Set.of(character));
                }
            });
        });
    }
    
    public void prepareForDrawing() {
        this.updateStates();
    }
    
    @Override
    public void onOwnInventoryClick(final InventoryClickEvent event) {
        super.onOwnInventoryClick(event);
        final int playerInvSlot = event.getSlot();
        this.shape.findCharAtIndex(this.inventory.getSize() + ((playerInvSlot < 9) ? (playerInvSlot + 27) : (playerInvSlot - 9))).ifPresent(character -> this.handleIngredientClickAction(event, character));
    }
    
    public ViewDrawer getDrawer() {
        return (ViewDrawer)this.drawer;
    }
    
    @Override
    public void open(final Player player) {
        this.drawInventory(player);
        super.open(player);
    }
    
    public void drawInventory(final Player player) {
        this.prepareForDrawing();
        this.drawer.draw(new MenuContext(this, player));
    }
    
    public void updateInventoryTitle(final Player player) {
        OpenedWindowService.setInventoryTitle(player, Utils.deserialize(this.shape.getName(), this.getPlaceholders(), (Audience)player, false));
    }
    
    public void setState(final String state, final String value) {
        this.states.put(state, value);
    }
    
    @Nullable
    public String getState(final String state) {
        return this.states.get(state);
    }
    
    public void updateRequired(final Player player) {
        this.prepareForDrawing();
        this.drawer.updateRequired(new MenuContext(this, player));
    }
    
    public void updateStates() {
    }
    
    protected void initializeDrawer() {
        this.drawer = new ViewDrawer();
    }
    
    protected boolean handleIngredientClickAction(final InventoryClickEvent event, final char character) {
        final Ingredient clickedIngredient = this.shape.getIngredientMap().get(character);
        if (clickedIngredient == null) {
            return false;
        }
        this.execute((Player)event.getWhoClicked(), () -> {
            final MenuContext context = new MenuContext(this, (Player)event.getWhoClicked());
            clickedIngredient.onClick(context, event);
            this.prepareForDrawing();
            event.getView().setItem(event.getRawSlot(), clickedIngredient.getItem(context));
            return;
        });
        return true;
    }
    
    protected void execute(final Player player, final Runnable runnable) {
        try {
            runnable.run();
        }
        catch (final Exception e) {
            this.handleException(e, player);
        }
    }
    
    protected void handleException(final Exception exception, final Player player) {
        if (exception instanceof final MessageReturn messageReturn) {
            player.sendMessage(messageReturn.getMessage());
        }
        else if (exception instanceof final TargetableMessageReturn targetableMessageReturn) {
            player.sendMessage(targetableMessageReturn.getMessage((CommandSender)player));
        }
        else {
            final String message = exception.getLocalizedMessage();
            player.sendMessage((message == null) ? "Unexpected exception, check console" : message);
            exception.printStackTrace();
        }
    }
    
    @NotNull
    @Override
    public Inventory getInventory() {
        if (this.inventory == null) {
            this.inventory = this.shape.createInventory(this);
        }
        return this.inventory;
    }
    
    public InventoryShape getShape() {
        return this.shape;
    }
    
    public void setShape(final InventoryShape shape) {
        this.shape = shape;
    }
    
    public Behavior getBehavior() {
        return this.behavior;
    }
    
    public Placeholders getPlaceholders() {
        return this.placeholders;
    }
}
