// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.utils.items;

import lombok.Generated;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.Nullable;
import lombok.NonNull;
import org.bukkit.inventory.ItemStack;
import splug.slib.utils.strings.JsonUtils;
import org.bukkit.persistence.PersistentDataType;
import java.util.Collection;
import org.bukkit.NamespacedKey;
import org.bukkit.persistence.PersistentDataContainer;

public final class PDCUtils
{
    public static void saveStringList(final PersistentDataContainer pdc, final NamespacedKey nKey, final Collection<String> strings) {
        pdc.set(nKey, PersistentDataType.STRING, (Object)JsonUtils.stringsCollectionToString(strings));
    }
    
    public static Collection<String> getStringList(final PersistentDataContainer pdc, final NamespacedKey nKey) {
        final String formatedString = (String)pdc.get(nKey, PersistentDataType.STRING);
        return JsonUtils.stringToStringsCollection(formatedString);
    }
    
    @Nullable
    public static <T> T getData(@NonNull final ItemStack item, final NamespacedKey nKey, final PersistentDataType<?, T> dataType) {
        if (item == null) {
            throw new NullPointerException("item is marked non-null but is null");
        }
        if (item.getItemMeta() == null) {
            return null;
        }
        return (T)item.getItemMeta().getPersistentDataContainer().get(nKey, (PersistentDataType)dataType);
    }
    
    @Nullable
    public static <T> T getData(@NonNull final ItemStack item, final JavaPlugin plugin, final String key, final PersistentDataType<?, T> dataType) {
        if (item == null) {
            throw new NullPointerException("item is marked non-null but is null");
        }
        return getData(item, new NamespacedKey((Plugin)plugin, key), dataType);
    }
    
    @Nullable
    public static <T> T getData(@NonNull final ItemStack item, final String namespace, final String key, final PersistentDataType<?, T> dataType) {
        if (item == null) {
            throw new NullPointerException("item is marked non-null but is null");
        }
        return getData(item, new NamespacedKey(namespace, key), dataType);
    }
    
    @Generated
    private PDCUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
