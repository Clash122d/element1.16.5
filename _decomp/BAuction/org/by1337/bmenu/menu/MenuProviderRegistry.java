// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bmenu.menu;

import org.bukkit.entity.Player;
import org.by1337.bmenu.menu.menu.SimpleMenu;
import org.jetbrains.annotations.Nullable;
import java.util.HashMap;
import java.util.Map;

public class MenuProviderRegistry
{
    private static final MenuProviderRegistry INSTANCE;
    private final Map<String, MenuCreator> LOOKUP;
    public static final MenuCreator DEFAULT;
    
    private MenuProviderRegistry() {
        this.LOOKUP = new HashMap<String, MenuCreator>();
    }
    
    public static MenuCreator register(final String name, final MenuCreator creator) {
        if (MenuProviderRegistry.INSTANCE.LOOKUP.containsKey(name)) {
            throw new IllegalStateException();
        }
        MenuProviderRegistry.INSTANCE.LOOKUP.put(name, creator);
        return creator;
    }
    
    @Nullable
    public static MenuCreator getByName(final String name) {
        return MenuProviderRegistry.INSTANCE.LOOKUP.get(name);
    }
    
    static {
        INSTANCE = new MenuProviderRegistry();
        DEFAULT = register("default", SimpleMenu::new);
    }
    
    public interface MenuCreator
    {
        Menu create(final MenuSetting setting, final Player player, @Nullable final Menu previousMenu, final MenuLoader loader);
    }
}
