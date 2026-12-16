// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import net.essentialsx.providers.ProviderTest;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.NamespacedKey;
import org.bukkit.block.Sign;
import org.bukkit.plugin.Plugin;
import net.essentialsx.providers.ProviderData;
import net.ess3.provider.SignDataProvider;

@ProviderData(description = "1.14+ Sign Data Provider")
public class ModernSignDataProvider implements SignDataProvider
{
    private final Plugin plugin;
    
    public ModernSignDataProvider(final Plugin plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public void setSignData(final Sign sign, final String key, final String value) {
        if (sign == null || key == null || value == null) {
            return;
        }
        sign.getPersistentDataContainer().set(new NamespacedKey(this.plugin, key), PersistentDataType.STRING, (Object)value);
        sign.update();
    }
    
    @Override
    public String getSignData(final Sign sign, final String key) {
        if (sign == null || key == null) {
            return null;
        }
        try {
            return (String)sign.getPersistentDataContainer().get(new NamespacedKey(this.plugin, key), PersistentDataType.STRING);
        }
        catch (final IllegalArgumentException ignored) {
            return null;
        }
    }
    
    @ProviderTest
    public static boolean test() {
        try {
            Class.forName("org.bukkit.block.TileState");
            return true;
        }
        catch (final ClassNotFoundException e) {
            return false;
        }
    }
}
