// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.utils.items;

import lombok.Generated;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.NamespacedKey;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemStack;

public class PDCBuilder
{
    private final ItemStack item;
    private final ItemMeta meta;
    private final PersistentDataContainer pdc;
    private final NamespacedKey key;
    
    public PDCBuilder(final ItemStack item, final NamespacedKey key) {
        this.item = item;
        this.meta = item.getItemMeta();
        this.pdc = this.meta.getPersistentDataContainer();
        this.key = key;
    }
    
    public static PDCBuilder of(final ItemStack item, final NamespacedKey key) {
        return new PDCBuilder(item, key);
    }
    
    public static PDCBuilder of(final ItemStack item, final JavaPlugin plugin, final String key) {
        return new PDCBuilder(item, new NamespacedKey((Plugin)plugin, key));
    }
    
    public static PDCBuilder of(final ItemStack item, final String namespace, final String key) {
        return new PDCBuilder(item, new NamespacedKey(namespace, key));
    }
    
    public PDCBuilder stringData(final String string) {
        this.pdc.set(this.key, PersistentDataType.STRING, (Object)string);
        return this;
    }
    
    public PDCBuilder byteData(final byte b) {
        this.pdc.set(this.key, PersistentDataType.BYTE, (Object)b);
        return this;
    }
    
    public ItemStack build() {
        this.item.setItemMeta(this.meta);
        return this.item;
    }
    
    @Generated
    @Override
    public String toString() {
        return "PDCBuilder(item=" + String.valueOf(this.item) + ", meta=" + String.valueOf(this.meta) + ", pdc=" + String.valueOf(this.pdc) + ", key=" + String.valueOf(this.key);
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PDCBuilder)) {
            return false;
        }
        final PDCBuilder other = (PDCBuilder)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$item = this.item;
        final Object other$item = other.item;
        Label_0065: {
            if (this$item == null) {
                if (other$item == null) {
                    break Label_0065;
                }
            }
            else if (this$item.equals(other$item)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$meta = this.meta;
        final Object other$meta = other.meta;
        Label_0102: {
            if (this$meta == null) {
                if (other$meta == null) {
                    break Label_0102;
                }
            }
            else if (this$meta.equals(other$meta)) {
                break Label_0102;
            }
            return false;
        }
        final Object this$pdc = this.pdc;
        final Object other$pdc = other.pdc;
        Label_0139: {
            if (this$pdc == null) {
                if (other$pdc == null) {
                    break Label_0139;
                }
            }
            else if (this$pdc.equals(other$pdc)) {
                break Label_0139;
            }
            return false;
        }
        final Object this$key = this.key;
        final Object other$key = other.key;
        if (this$key == null) {
            if (other$key == null) {
                return true;
            }
        }
        else if (this$key.equals(other$key)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof PDCBuilder;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $item = this.item;
        result = result * 59 + (($item == null) ? 43 : $item.hashCode());
        final Object $meta = this.meta;
        result = result * 59 + (($meta == null) ? 43 : $meta.hashCode());
        final Object $pdc = this.pdc;
        result = result * 59 + (($pdc == null) ? 43 : $pdc.hashCode());
        final Object $key = this.key;
        result = result * 59 + (($key == null) ? 43 : $key.hashCode());
        return result;
    }
}
