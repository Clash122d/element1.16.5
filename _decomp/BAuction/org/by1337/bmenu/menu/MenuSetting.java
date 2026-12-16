// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bmenu.menu;

import org.jetbrains.annotations.Nullable;
import org.bukkit.entity.Player;
import java.util.Objects;
import org.by1337.blib.util.NameKey;
import org.by1337.blib.configuration.YamlContext;
import org.bukkit.event.inventory.InventoryType;
import org.by1337.bmenu.menu.requirement.Requirements;
import java.util.List;

public class MenuSetting
{
    private final List<MenuItemBuilder> items;
    private final String title;
    private final int size;
    private final Requirements viewRequirement;
    private final InventoryType type;
    private final List<String> openCommands;
    private final YamlContext context;
    private final NameKey id;
    private final String provider;
    private final MenuLoader loader;
    private Object cache;
    
    public MenuSetting(final List<MenuItemBuilder> items, final String title, final int size, final Requirements viewRequirement, final InventoryType type, final List<String> openCommands, final YamlContext context, final NameKey id, final MenuLoader loader) {
        this.items = items;
        this.title = title;
        this.size = size;
        this.viewRequirement = viewRequirement;
        this.type = type;
        this.openCommands = openCommands;
        this.context = context;
        this.id = id;
        this.provider = Objects.requireNonNull(context.getAsString("provider", (String)null), "provider is null!");
        this.loader = loader;
    }
    
    public YamlContext getContext() {
        return this.context;
    }
    
    public List<String> getOpenCommands() {
        return this.openCommands;
    }
    
    public List<MenuItemBuilder> getItems() {
        return this.items;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public int getSize() {
        return this.size;
    }
    
    public Requirements getViewRequirement() {
        return this.viewRequirement;
    }
    
    public InventoryType getType() {
        return this.type;
    }
    
    public Object getCache() {
        return this.cache;
    }
    
    public void setCache(final Object cash) {
        this.cache = cash;
    }
    
    public Menu create(final Player player, @Nullable final Menu backMenu) {
        final MenuProviderRegistry.MenuCreator creator = MenuProviderRegistry.getByName(this.provider);
        if (creator == null) {
            throw new IllegalStateException("unknown provider " + this.provider);
        }
        return creator.create(this, player, backMenu, this.loader);
    }
    
    public NameKey getId() {
        return this.id;
    }
}
