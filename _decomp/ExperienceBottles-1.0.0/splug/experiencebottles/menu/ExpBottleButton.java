// 
// Decompiled by Procyon v0.6.0
// 

package splug.experiencebottles.menu;

import java.util.List;
import splug.slib.utils.items.ItemStackBuilder;
import splug.slib.utils.player.PlayerUtils;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import splug.experiencebottles.general.ExperienceBottle;
import splug.slib.menu.buttons.AbstractMenuButton;

public class ExpBottleButton extends AbstractMenuButton
{
    private ExpChangeMenu menu;
    private final int slot;
    private final ExperienceBottle expBottle;
    private final String lore;
    
    public ExpBottleButton(final ItemStack itemStack, final int slot, final ExperienceBottle experienceBottle, final String lore) {
        super(itemStack);
        this.slot = slot;
        this.expBottle = experienceBottle;
        this.lore = lore;
    }
    
    @Override
    public void onClick(final InventoryClickEvent event) {
        event.setCancelled(true);
        final Player player = (Player)event.getWhoClicked();
        final int glassBottleCount = PlayerUtils.getMaterialCountInInv(player, Material.GLASS_BOTTLE);
        if (!event.getClick().isShiftClick()) {
            if (glassBottleCount > 0) {
                if (!this.expBottle.takeExp(player)) {
                    player.sendMessage(this.menu.getCfg().getCompMsgByKey("exchange.no-exp"));
                    return;
                }
                PlayerUtils.removeMaterialCountFromInv(player, Material.GLASS_BOTTLE, 1);
                PlayerUtils.giveOrDropItem(player, this.expBottle.getItem());
                this.menu.update();
                player.playSound(player.getLocation(), this.menu.getCfg().getTradeOneSound(), 1.0f, 1.0f);
            }
            else {
                player.sendMessage(this.menu.getCfg().getCompMsgByKey("exchange.no-glass-bottle"));
            }
            return;
        }
        if (glassBottleCount > 0) {
            final int count = this.expBottle.takeMaxExp(player, glassBottleCount);
            if (count == 0) {
                player.sendMessage(this.menu.getCfg().getCompMsgByKey("exchange.no-exp"));
                return;
            }
            final int amount = this.getPossibleCount(count, glassBottleCount);
            PlayerUtils.removeMaterialCountFromInv(player, Material.GLASS_BOTTLE, amount);
            final ItemStack itemStack = new ItemStack(this.expBottle.getItem());
            itemStack.setAmount(amount);
            PlayerUtils.giveOrDropItem(player, itemStack);
            this.menu.update();
            player.playSound(player.getLocation(), this.menu.getCfg().getTradeAllSound(), 1.0f, 1.0f);
        }
        else {
            player.sendMessage(this.menu.getCfg().getCompMsgByKey("exchange.no-glass-bottle"));
        }
    }
    
    private int getPossibleCount(final int count, final int glassBottleCount) {
        return Math.min(count, glassBottleCount);
    }
    
    public void updateItem(final Player player) {
        this.setItemStack(ItemStackBuilder.of(this.getItemStack()).lore(List.of(this.lore.replace((CharSequence)"%your-exp%", "" + player.getTotalExperience()).split("\n"))).build());
        this.menu.fill(this.slot);
    }
    
    public void setMenu(final ExpChangeMenu menu) {
        this.menu = menu;
    }
}
