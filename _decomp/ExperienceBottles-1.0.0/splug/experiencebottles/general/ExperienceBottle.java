// 
// Decompiled by Procyon v0.6.0
// 

package splug.experiencebottles.general;

import splug.experiencebottles.util.Experience;
import org.bukkit.entity.Player;
import splug.slib.utils.items.PDCBuilder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.NamespacedKey;

public class ExperienceBottle
{
    private static final NamespacedKey nKey;
    private final String key;
    private final ItemStack item;
    private final int exp;
    
    public ExperienceBottle(final String key, final ItemStack item, final int exp) {
        this.key = key;
        if (key.equals("default")) {
            this.item = item;
        }
        else {
            this.item = PDCBuilder.of(item, ExperienceBottle.nKey).stringData(key).build();
        }
        this.exp = exp;
    }
    
    public boolean takeExp(final Player player) {
        if (Experience.getExp(player) < this.exp) {
            return false;
        }
        Experience.changeExp(player, -this.exp);
        return true;
    }
    
    public int takeMaxExp(final Player player, final int bottles) {
        if (Experience.getExp(player) < this.exp) {
            return 0;
        }
        final int out = Experience.getExp(player) / this.exp;
        int sub;
        if (out <= bottles) {
            sub = this.exp * out;
        }
        else {
            sub = this.exp * bottles;
        }
        Experience.changeExp(player, -sub);
        return out;
    }
    
    public void use(final Player player) {
        Experience.changeExp(player, this.exp);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ExperienceBottle)) {
            return false;
        }
        final ExperienceBottle other = (ExperienceBottle)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getExp() != other.getExp()) {
            return false;
        }
        final Object this$key = this.getKey();
        final Object other$key = other.getKey();
        Label_0078: {
            if (this$key == null) {
                if (other$key == null) {
                    break Label_0078;
                }
            }
            else if (this$key.equals(other$key)) {
                break Label_0078;
            }
            return false;
        }
        final Object this$item = this.getItem();
        final Object other$item = other.getItem();
        if (this$item == null) {
            if (other$item == null) {
                return true;
            }
        }
        else if (this$item.equals(other$item)) {
            return true;
        }
        return false;
    }
    
    protected boolean canEqual(final Object other) {
        return other instanceof ExperienceBottle;
    }
    
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getExp();
        final Object $key = this.getKey();
        result = result * 59 + (($key == null) ? 43 : $key.hashCode());
        final Object $item = this.getItem();
        result = result * 59 + (($item == null) ? 43 : $item.hashCode());
        return result;
    }
    
    @Override
    public String toString() {
        return "ExperienceBottle(key=" + this.getKey() + ", item=" + String.valueOf(this.getItem()) + ", exp=" + this.getExp();
    }
    
    public String getKey() {
        return this.key;
    }
    
    public ItemStack getItem() {
        return this.item;
    }
    
    public int getExp() {
        return this.exp;
    }
    
    public static NamespacedKey getNKey() {
        return ExperienceBottle.nKey;
    }
    
    static {
        nKey = new NamespacedKey("exp-bottles", "type");
    }
}
