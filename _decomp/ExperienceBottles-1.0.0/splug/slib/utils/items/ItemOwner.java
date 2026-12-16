// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.utils.items;

import lombok.Generated;
import javax.annotation.Nullable;
import java.util.Objects;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.inventory.ItemStack;
import org.bukkit.NamespacedKey;

public final class ItemOwner
{
    private static final NamespacedKey namespaceKey;
    
    public static ItemStack set(final ItemStack itemStack, final String owner) {
        final ItemMeta itemMeta = itemStack.getItemMeta();
        assert itemMeta != null;
        final PersistentDataContainer pdc = itemMeta.getPersistentDataContainer();
        pdc.set(ItemOwner.namespaceKey, PersistentDataType.STRING, (Object)owner);
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }
    
    public static boolean hasOwner(final ItemStack itemStack) {
        return Objects.requireNonNull(itemStack.getItemMeta()).getPersistentDataContainer().has(ItemOwner.namespaceKey, PersistentDataType.STRING);
    }
    
    @Nullable
    public static String getOwnerName(final ItemStack itemStack) {
        if (!hasOwner(itemStack)) {
            return null;
        }
        final ItemMeta itemMeta = itemStack.getItemMeta();
        assert itemMeta != null;
        final PersistentDataContainer pdc = itemMeta.getPersistentDataContainer();
        return (String)pdc.get(ItemOwner.namespaceKey, PersistentDataType.STRING);
    }
    
    @Generated
    private ItemOwner() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    @Generated
    public static NamespacedKey getNamespaceKey() {
        return ItemOwner.namespaceKey;
    }
    
    static {
        namespaceKey = new NamespacedKey("owner", "name");
    }
}
