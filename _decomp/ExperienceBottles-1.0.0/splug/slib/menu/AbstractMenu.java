// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.menu;

import lombok.Generated;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import java.util.function.Consumer;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.Bukkit;
import java.util.HashSet;
import java.util.HashMap;
import net.kyori.adventure.text.Component;
import org.bukkit.inventory.Inventory;
import java.util.Set;
import splug.slib.menu.buttons.AbstractMenuButton;
import java.util.Map;
import org.bukkit.plugin.java.JavaPlugin;

public abstract class AbstractMenu<T extends JavaPlugin>
{
    private final T plugin;
    private final Map<Integer, AbstractMenuButton> buttons;
    private final Set<Integer> editableSlots;
    private final String title;
    private Inventory inventory;
    
    @Deprecated
    public AbstractMenu(final T plugin, final int size, final String title) {
        this(plugin, size, (Component)Component.text(title));
    }
    
    public AbstractMenu(final T plugin, final int size, final Component title) {
        this.buttons = new HashMap<Integer, AbstractMenuButton>();
        this.editableSlots = new HashSet<Integer>();
        this.plugin = plugin;
        this.title = title.toString();
        this.setInventory(Bukkit.createInventory((InventoryHolder)null, size, title));
    }
    
    public void fill() {
        this.buttons.forEach((slot, button) -> this.inventory.setItem((int)slot, button.getItemStack()));
    }
    
    public void fill(final int slot) {
        final AbstractMenuButton button = this.buttons.get(slot);
        if (button != null) {
            this.inventory.setItem(slot, button.getItemStack());
        }
    }
    
    public void fill(final Set<Integer> slots) {
        slots.forEach(this::fill);
    }
    
    public void fill(final Integer... slots) {
        this.fill(Set.of(slots));
    }
    
    public void onClick(final InventoryClickEvent event) {
        if (!this.editableSlots.contains(event.getSlot())) {
            event.setCancelled(true);
        }
        if (!this.buttons.containsKey(event.getSlot())) {
            return;
        }
        this.buttons.get(event.getSlot()).onClick(event);
    }
    
    public void addButton(int slot, final AbstractMenuButton button) {
        if (slot > this.inventory.getSize() - 1) {
            this.log("§c\u041d\u043e\u043c\u0435\u0440 \u0441\u043b\u043e\u0442\u0430 §b%d §c\u043d\u0435 \u043c\u043e\u0436\u0435\u0442 \u0431\u044b\u0442\u044c \u0431\u043e\u043b\u044c\u0448\u0435 \u0440\u0430\u0437\u043c\u0435\u0440\u0430 \u0438\u043d\u0432\u0435\u043d\u0442\u043e\u0440\u044f(§b%s§c)".formatted(slot, this.inventory.getSize()) + " §f| \u0423\u0441\u0442\u0430\u043d\u043e\u0432\u043b\u0435\u043d\u043e \u043c\u0430\u043a\u0441\u0438\u043c\u0430\u043b\u044c\u043d\u043e \u0432\u043e\u0437\u043c\u043e\u0436\u043d\u043e\u0435 \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435");
            slot = this.inventory.getSize() - 1;
        }
        if (this.buttons.containsKey(slot)) {
            this.log("§c\u0421\u043b\u043e\u0442 §b%d §c\u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u043d \u0434\u0432\u0430\u0436\u0434\u044b".formatted(slot));
        }
        this.buttons.put(slot, button);
    }
    
    public void addButtons(final AbstractMenuButton button, final int... slots) {
        for (final int slot : slots) {
            this.addButton(slot, button);
        }
    }
    
    public void addButtonForced(int slot, final AbstractMenuButton button) {
        if (slot > this.inventory.getSize() - 1) {
            this.log("§c\u041d\u043e\u043c\u0435\u0440 \u0441\u043b\u043e\u0442\u0430 §b%d §c\u043d\u0435 \u043c\u043e\u0436\u0435\u0442 \u0431\u044b\u0442\u044c \u0431\u043e\u043b\u044c\u0448\u0435 \u0440\u0430\u0437\u043c\u0435\u0440\u0430 \u0438\u043d\u0432\u0435\u043d\u0442\u043e\u0440\u044f(§b%s§c)".formatted(slot, this.inventory.getSize()) + " §f| \u0423\u0441\u0442\u0430\u043d\u043e\u0432\u043b\u0435\u043d\u043e \u043c\u0430\u043a\u0441\u0438\u043c\u0430\u043b\u044c\u043d\u043e \u0432\u043e\u0437\u043c\u043e\u0436\u043d\u043e\u0435 \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435");
            slot = this.inventory.getSize() - 1;
        }
        this.buttons.put(slot, button);
    }
    
    public void addButtonsForced(final AbstractMenuButton button, final int... slots) {
        for (final int slot : slots) {
            this.addButtonForced(slot, button);
        }
    }
    
    public void addEditableSlot(int slot) {
        if (slot > this.inventory.getSize() - 1) {
            this.log("§c\u041d\u043e\u043c\u0435\u0440 \u0441\u043b\u043e\u0442\u0430 §b%d §c\u043d\u0435 \u043c\u043e\u0436\u0435\u0442 \u0431\u044b\u0442\u044c \u0431\u043e\u043b\u044c\u0448\u0435 \u0440\u0430\u0437\u043c\u0435\u0440\u0430 \u0438\u043d\u0432\u0435\u043d\u0442\u043e\u0440\u044f(§b%s§c)".formatted(slot, this.inventory.getSize()) + " §f| \u0423\u0441\u0442\u0430\u043d\u043e\u0432\u043b\u0435\u043d\u043e \u043c\u0430\u043a\u0441\u0438\u043c\u0430\u043b\u044c\u043d\u043e \u0432\u043e\u0437\u043c\u043e\u0436\u043d\u043e\u0435 \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435");
            slot = this.inventory.getSize() - 1;
        }
        this.editableSlots.add(slot);
    }
    
    public void openMenu(final Player player) {
        player.closeInventory();
        Bukkit.getScheduler().runTaskLater(this.getPlugin(), () -> player.openInventory(this.inventory), 1L);
    }
    
    public void log(final String msg) {
        this.getPlugin().getLogger().warning("§8[§6\u041c\u0435\u043d\u044e§8] §8[§r%s§8] §f%s".formatted(this.title, msg));
    }
    
    @Generated
    public T getPlugin() {
        return this.plugin;
    }
    
    @Generated
    public Map<Integer, AbstractMenuButton> getButtons() {
        return this.buttons;
    }
    
    @Generated
    public Set<Integer> getEditableSlots() {
        return this.editableSlots;
    }
    
    @Generated
    public String getTitle() {
        return this.title;
    }
    
    @Generated
    public Inventory getInventory() {
        return this.inventory;
    }
    
    @Generated
    public void setInventory(final Inventory inventory) {
        this.inventory = inventory;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof AbstractMenu)) {
            return false;
        }
        final AbstractMenu<?> other = (AbstractMenu<?>)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$plugin = this.getPlugin();
        final Object other$plugin = other.getPlugin();
        Label_0065: {
            if (this$plugin == null) {
                if (other$plugin == null) {
                    break Label_0065;
                }
            }
            else if (this$plugin.equals(other$plugin)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$buttons = this.getButtons();
        final Object other$buttons = other.getButtons();
        Label_0102: {
            if (this$buttons == null) {
                if (other$buttons == null) {
                    break Label_0102;
                }
            }
            else if (this$buttons.equals(other$buttons)) {
                break Label_0102;
            }
            return false;
        }
        final Object this$editableSlots = this.getEditableSlots();
        final Object other$editableSlots = other.getEditableSlots();
        Label_0139: {
            if (this$editableSlots == null) {
                if (other$editableSlots == null) {
                    break Label_0139;
                }
            }
            else if (this$editableSlots.equals(other$editableSlots)) {
                break Label_0139;
            }
            return false;
        }
        final Object this$title = this.getTitle();
        final Object other$title = other.getTitle();
        Label_0176: {
            if (this$title == null) {
                if (other$title == null) {
                    break Label_0176;
                }
            }
            else if (this$title.equals(other$title)) {
                break Label_0176;
            }
            return false;
        }
        final Object this$inventory = this.getInventory();
        final Object other$inventory = other.getInventory();
        if (this$inventory == null) {
            if (other$inventory == null) {
                return true;
            }
        }
        else if (this$inventory.equals(other$inventory)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof AbstractMenu;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $plugin = this.getPlugin();
        result = result * 59 + (($plugin == null) ? 43 : $plugin.hashCode());
        final Object $buttons = this.getButtons();
        result = result * 59 + (($buttons == null) ? 43 : $buttons.hashCode());
        final Object $editableSlots = this.getEditableSlots();
        result = result * 59 + (($editableSlots == null) ? 43 : $editableSlots.hashCode());
        final Object $title = this.getTitle();
        result = result * 59 + (($title == null) ? 43 : $title.hashCode());
        final Object $inventory = this.getInventory();
        result = result * 59 + (($inventory == null) ? 43 : $inventory.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "AbstractMenu(plugin=" + String.valueOf(this.getPlugin()) + ", buttons=" + String.valueOf(this.getButtons()) + ", editableSlots=" + String.valueOf(this.getEditableSlots()) + ", title=" + this.getTitle() + ", inventory=" + String.valueOf(this.getInventory());
    }
}
