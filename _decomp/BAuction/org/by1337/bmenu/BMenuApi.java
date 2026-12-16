// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bmenu;

import org.by1337.bmenu.config.adapter.AdapterIRequirement;
import org.by1337.bmenu.menu.requirement.Requirement;
import org.by1337.bmenu.config.adapter.AdapterMenuItemBuilder;
import org.by1337.bmenu.menu.MenuItemBuilder;
import org.by1337.blib.configuration.adapter.ClassAdapter;
import org.by1337.bmenu.config.adapter.AdapterRequirements;
import org.by1337.bmenu.menu.requirement.Requirements;
import org.by1337.blib.configuration.adapter.PrimitiveAdapter;
import org.by1337.blib.configuration.adapter.AdapterRegistry;
import org.by1337.blib.configuration.adapter.impl.primitive.AdapterEnum;
import org.bukkit.event.inventory.InventoryType;
import org.by1337.bauction.util.threading.ThreadCreator;
import java.util.concurrent.ThreadFactory;
import org.bukkit.plugin.Plugin;
import org.by1337.blib.chat.util.Message;

public class BMenuApi
{
    private static Message message;
    private static Plugin owner;
    private static ThreadFactory threadFactory;
    
    public static void setup(final Message message, final Plugin owner) {
        BMenuApi.message = message;
        BMenuApi.owner = owner;
    }
    
    public static void enable() {
        BMenuApi.threadFactory = ThreadCreator.createWithName("Menu click executor #%d");
        AdapterRegistry.registerPrimitiveAdapter((Class)InventoryType.class, (PrimitiveAdapter)new AdapterEnum((Class)InventoryType.class));
        AdapterRegistry.registerAdapter((Class)Requirements.class, (ClassAdapter)new AdapterRequirements());
        AdapterRegistry.registerAdapter((Class)MenuItemBuilder.class, (ClassAdapter)new AdapterMenuItemBuilder());
        AdapterRegistry.registerAdapter((Class)Requirement.class, (ClassAdapter)new AdapterIRequirement());
    }
    
    public static void disable() {
        AdapterRegistry.unregisterAdapter((Class)Requirements.class);
        AdapterRegistry.unregisterAdapter((Class)MenuItemBuilder.class);
        AdapterRegistry.unregisterAdapter((Class)Requirement.class);
    }
    
    public static Message getMessage() {
        return BMenuApi.message;
    }
    
    public static Plugin getInstance() {
        return BMenuApi.owner;
    }
    
    public static Plugin getOwner() {
        return BMenuApi.owner;
    }
    
    public static ThreadFactory getThreadFactory() {
        return BMenuApi.threadFactory;
    }
}
