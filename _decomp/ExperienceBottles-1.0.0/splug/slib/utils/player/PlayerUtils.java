// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.utils.player;

import lombok.Generated;
import org.bukkit.Material;
import org.bukkit.Location;
import java.util.Map;
import org.bukkit.inventory.PlayerInventory;
import lombok.NonNull;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;

public final class PlayerUtils
{
    public static void giveOrDropItem(final Player player, @NonNull final ItemStack itemStack) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        final PlayerInventory inv = player.getInventory();
        final Map<Integer, ItemStack> notGiven = inv.addItem(new ItemStack[] { itemStack });
        if (notGiven.isEmpty()) {
            return;
        }
        final Location loc = player.getLocation();
        notGiven.values().forEach(item -> loc.getWorld().dropItem(loc, item));
    }
    
    public static void setPlayerTotalExperience(@NonNull final Player player, final int newExp) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        if (newExp < 0) {
            throw new IllegalArgumentException("\u041a\u043e\u043b\u0438\u0447\u0435\u0441\u0442\u0432\u043e \u043e\u043f\u044b\u0442\u0430 \u0443 \u0438\u0433\u0440\u043e\u043a\u0430 \u043d\u0435 \u0434\u043e\u043b\u0436\u043d\u043e \u0431\u044b\u0442\u044c \u043c\u0435\u043d\u044c\u0448\u0435 0");
        }
        player.setExp(0.0f);
        player.setLevel(0);
        player.setTotalExperience(0);
        int amount = newExp;
        while (amount > 0) {
            final int expToLevel = getExpAtLevel(player.getLevel());
            amount -= expToLevel;
            if (amount >= 0) {
                player.giveExp(expToLevel);
            }
            else {
                amount += expToLevel;
                player.giveExp(amount);
                amount = 0;
            }
        }
    }
    
    public static int getExpAtLevel(final int level) {
        if (level <= 15) {
            return 2 * level + 7;
        }
        if (level <= 30) {
            return 5 * level - 38;
        }
        return 9 * level - 158;
    }
    
    public static int getMaterialCountInInv(@NonNull final Player player, final Material material) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        int count = 0;
        for (final ItemStack item : player.getInventory().getContents()) {
            if (item != null && item.getType().equals((Object)material)) {
                count += item.getAmount();
            }
        }
        return count;
    }
    
    public static void removeMaterialCountFromInv(@NonNull final Player player, final Material material, int count) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        for (final ItemStack item : player.getInventory().getContents()) {
            if (item != null) {
                if (item.getType().equals((Object)material)) {
                    if (item.getAmount() >= count) {
                        item.setAmount(item.getAmount() - count);
                        break;
                    }
                    count -= item.getAmount();
                    item.setAmount(0);
                }
            }
        }
    }
    
    public static boolean hasItemInInventory(final Player player, final ItemStack itemStack) {
        for (final ItemStack item : player.getInventory().getContents()) {
            if (item != null && item.isSimilar(itemStack)) {
                return true;
            }
        }
        return false;
    }
    
    @Generated
    private PlayerUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
