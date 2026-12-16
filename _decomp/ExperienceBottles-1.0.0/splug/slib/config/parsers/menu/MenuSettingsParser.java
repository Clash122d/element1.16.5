// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.config.parsers.menu;

import org.bukkit.Bukkit;
import splug.slib.menu.AbstractMenu;
import java.util.HashMap;
import java.util.Map;
import lombok.Generated;
import java.util.Set;
import org.bukkit.inventory.ItemStack;
import java.util.Iterator;
import splug.slib.menu.buttons.CommandButton;
import splug.slib.menu.buttons.BackGroundButton;
import java.util.Collection;
import java.util.HashSet;
import splug.slib.menu.buttons.AbstractMenuButton;
import splug.slib.menu.buttons.CloseButton;
import splug.slib.config.parsers.item.exception.ItemStackParserException;
import splug.slib.config.parsers.item.ItemStackParser;
import net.kyori.adventure.text.Component;
import org.bukkit.plugin.java.JavaPlugin;
import lombok.NonNull;
import org.bukkit.configuration.ConfigurationSection;

public final class MenuSettingsParser
{
    @NonNull
    public static MenuSettings parseMenuSetting(@NonNull final ConfigurationSection menuSection, final JavaPlugin plugin) {
        if (menuSection == null) {
            throw new NullPointerException("menuSection is marked non-null but is null");
        }
        final int size = menuSection.getInt("size", 54);
        final Component title = (Component)Component.text(menuSection.getString("title", ""));
        final MenuSettings menuSettings = new MenuSettings(size, title);
        final ConfigurationSection contentSection = menuSection.getConfigurationSection("content");
        if (contentSection == null) {
            return menuSettings;
        }
        for (final String key : contentSection.getKeys(false)) {
            final ConfigurationSection itemSection = contentSection.getConfigurationSection(key);
            if (itemSection == null) {
                continue;
            }
            ItemStack itemStack;
            try {
                itemStack = ItemStackParser.parse(itemSection, plugin);
            }
            catch (final ItemStackParserException e) {
                continue;
            }
            final Set<Integer> slots = SlotsParser.parseSlots(itemSection, plugin.getLogger());
            if (itemSection.getBoolean("close-button", false)) {
                for (final Integer slot : slots) {
                    menuSettings.addButton(slot, new CloseButton(itemStack));
                }
            }
            else {
                final Set<String> commands = new HashSet<String>(itemSection.getStringList("click-commands"));
                if (commands.isEmpty()) {
                    for (final Integer slot2 : slots) {
                        menuSettings.addButton(slot2, new BackGroundButton(itemStack));
                    }
                }
                else {
                    for (final Integer slot2 : slots) {
                        menuSettings.addButton(slot2, new CommandButton(itemStack, commands));
                    }
                }
            }
        }
        return menuSettings;
    }
    
    @Generated
    private MenuSettingsParser() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    @Generated
    @Override
    public String toString() {
        return "MenuSettingsParser()";
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        return o == this || o instanceof MenuSettingsParser;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int result = 1;
        return 1;
    }
    
    public static class MenuSettings
    {
        private final int size;
        private final Component title;
        private final Map<Integer, AbstractMenuButton> buttons;
        
        public MenuSettings(int size, final Component title) {
            this.buttons = new HashMap<Integer, AbstractMenuButton>();
            if (size > 54 || size % 9 != 0) {
                this.log("§c\u0420\u0430\u0437\u043c\u0435\u0440 \u043c\u0435\u043d\u044e \u043d\u0435 \u043c\u043e\u0436\u0435\u0442 \u0431\u044b\u0442\u044c \u0431\u043e\u043b\u044c\u0448\u0435 §b54 §c\u0438 \u0434\u043e\u043b\u0436\u0435\u043d \u0431\u044b\u0442\u044c \u043a\u0440\u0430\u0442\u0435\u043d §b9 §f| \u0440\u0430\u0437\u043c\u0435\u0440: §b%d §f| \u0440\u0430\u0437\u043c\u0435\u0440 \u0443\u0441\u0442\u0430\u043d\u043e\u0432\u043b\u0435\u043d \u043d\u0430 \u043c\u0430\u043a\u0441\u0438\u043c\u0430\u043b\u044c\u043d\u043e \u0432\u043e\u0437\u043c\u043e\u0436\u043d\u044b\u0439 §b54".formatted(size));
                size = 54;
            }
            this.size = size;
            this.title = title;
        }
        
        public void addButton(final int slot, final AbstractMenuButton button) {
            this.buttons.put(slot, button);
        }
        
        public void putButtonsToMenu(final AbstractMenu<?> menu) {
            for (final Map.Entry<Integer, AbstractMenuButton> entry : this.buttons.entrySet()) {
                menu.addButton(entry.getKey(), entry.getValue());
            }
        }
        
        private void log(final Object o) {
            Bukkit.getLogger().info("§f[§6MenuSettings§f] %s".formatted(o.toString()));
        }
        
        @Generated
        public int getSize() {
            return this.size;
        }
        
        @Generated
        public Component getTitle() {
            return this.title;
        }
        
        @Generated
        public Map<Integer, AbstractMenuButton> getButtons() {
            return this.buttons;
        }
        
        @Generated
        @Override
        public boolean equals(final Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof MenuSettings)) {
                return false;
            }
            final MenuSettings other = (MenuSettings)o;
            if (!other.canEqual(this)) {
                return false;
            }
            if (this.getSize() != other.getSize()) {
                return false;
            }
            final Object this$title = this.getTitle();
            final Object other$title = other.getTitle();
            Label_0078: {
                if (this$title == null) {
                    if (other$title == null) {
                        break Label_0078;
                    }
                }
                else if (this$title.equals(other$title)) {
                    break Label_0078;
                }
                return false;
            }
            final Object this$buttons = this.getButtons();
            final Object other$buttons = other.getButtons();
            if (this$buttons == null) {
                if (other$buttons == null) {
                    return true;
                }
            }
            else if (this$buttons.equals(other$buttons)) {
                return true;
            }
            return false;
        }
        
        @Generated
        protected boolean canEqual(final Object other) {
            return other instanceof MenuSettings;
        }
        
        @Generated
        @Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            result = result * 59 + this.getSize();
            final Object $title = this.getTitle();
            result = result * 59 + (($title == null) ? 43 : $title.hashCode());
            final Object $buttons = this.getButtons();
            result = result * 59 + (($buttons == null) ? 43 : $buttons.hashCode());
            return result;
        }
        
        @Generated
        @Override
        public String toString() {
            return "MenuSettingsParser.MenuSettings(size=" + this.getSize() + ", title=" + String.valueOf(this.getTitle()) + ", buttons=" + String.valueOf(this.getButtons());
        }
    }
}
