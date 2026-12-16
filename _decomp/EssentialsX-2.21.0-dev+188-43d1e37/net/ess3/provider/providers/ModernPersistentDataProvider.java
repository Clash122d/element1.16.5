// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import net.essentialsx.providers.ProviderTest;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import net.essentialsx.providers.ProviderData;
import net.ess3.provider.PersistentDataProvider;

@ProviderData(description = "1.14.4+ Persistent Data Container Provider", weight = 1)
public class ModernPersistentDataProvider implements PersistentDataProvider
{
    private final Plugin plugin;
    
    public ModernPersistentDataProvider(final Plugin plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public void set(final ItemStack itemStack, final String key, final String value) {
        if (itemStack == null || itemStack.getItemMeta() == null || key == null || value == null) {
            return;
        }
        final ItemMeta im = itemStack.getItemMeta();
        im.getPersistentDataContainer().set(new NamespacedKey(this.plugin, key), PersistentDataType.STRING, (Object)value);
        itemStack.setItemMeta(im);
    }
    
    @Override
    public String getString(final ItemStack itemStack, final String key) {
        if (itemStack == null || itemStack.getItemMeta() == null || key == null) {
            return null;
        }
        try {
            return (String)itemStack.getItemMeta().getPersistentDataContainer().get(new NamespacedKey(this.plugin, key), PersistentDataType.STRING);
        }
        catch (final IllegalArgumentException ignored) {
            return null;
        }
    }
    
    @Override
    public void remove(final ItemStack itemStack, final String key) {
        itemStack.getItemMeta().getPersistentDataContainer().remove(new NamespacedKey(this.plugin, key));
    }
    
    @ProviderTest
    public static boolean test() {
        try {
            Class.forName("org.bukkit.persistence.PersistentDataHolder");
            return true;
        }
        catch (final ClassNotFoundException ignored) {
            return false;
        }
    }
}
