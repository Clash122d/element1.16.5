// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.utils.items;

import lombok.Generated;
import org.bukkit.persistence.PersistentDataType;
import java.util.Objects;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemStack;
import org.bukkit.NamespacedKey;

public final class UnStackableItem
{
    private static final NamespacedKey namespaceKey;
    
    public static ItemStack create(final ItemStack itemStack) {
        return ItemStackBuilder.of(itemStack).unStackable(true).build();
    }
    
    public static boolean isUnStackable(final ItemStack itemStack) {
        return Objects.requireNonNull(itemStack.getItemMeta()).getPersistentDataContainer().has(UnStackableItem.namespaceKey, PersistentDataType.STRING);
    }
    
    @Generated
    private UnStackableItem() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    @Generated
    public static NamespacedKey getNamespaceKey() {
        return UnStackableItem.namespaceKey;
    }
    
    static {
        namespaceKey = new NamespacedKey("random", "id");
    }
}
