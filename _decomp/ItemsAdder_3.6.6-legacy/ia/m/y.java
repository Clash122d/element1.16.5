// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import com.comphenix.protocol.events.PacketContainer;
import java.util.List;
import org.bukkit.inventory.Merchant;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.MerchantRecipe;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.MerchantInventory;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.events.PacketAdapter$AdapterParameteters;
import com.comphenix.protocol.events.PacketAdapter;

class Y extends PacketAdapter
{
    final /* synthetic */ W eS;
    
    Y(final W es, final PacketAdapter$AdapterParameteters packetAdapter$AdapterParameteters) {
        this.eS = es;
        super(packetAdapter$AdapterParameteters);
    }
    
    public void onPacketReceiving(final PacketEvent packetEvent) {
        if (packetEvent.isCancelled() || packetEvent.isPlayerTemporary()) {
            return;
        }
        final Player player = packetEvent.getPlayer();
        if (!(player.getOpenInventory().getTopInventory() instanceof MerchantInventory)) {
            return;
        }
        final Merchant merchant = ((MerchantInventory)player.getOpenInventory().getTopInventory()).getMerchant();
        final Integer n = (Integer)packetEvent.getPacket().getIntegers().read(0);
        if (n > merchant.getRecipeCount() - 1) {
            return;
        }
        if (!oV.Oi.asMap().containsKey(player)) {
            return;
        }
        final MerchantRecipe recipe = merchant.getRecipe((int)n);
        final ItemStack adjustedIngredient1 = recipe.getAdjustedIngredient1();
        final ItemStack itemStack = (recipe.getIngredients().size() == 2) ? recipe.getIngredients().get(1) : null;
        recipe.getResult();
        final boolean customItem = eL.isCustomItem(adjustedIngredient1);
        final boolean customItem2 = eL.isCustomItem(itemStack);
        if (customItem || customItem2) {
            rA.a(() -> {
                if (!(!rm.aL(merchantInventory.getItem(2)))) {
                    merchant2.getRecipes();
                    int i = n2 + 1;
                    final List list;
                    list.size();
                    final int n3;
                    while (i < n3) {
                        final MerchantRecipe merchantRecipe = list.get(i);
                        merchantRecipe.getAdjustedIngredient1();
                        final ItemStack itemStack5 = (merchantRecipe.getIngredients().size() == 2) ? merchantRecipe.getIngredients().get(1) : null;
                        merchantRecipe.getResult();
                        final ItemStack itemStack6;
                        final ItemStack itemStack7;
                        if (this.eS.a(itemStack2, itemStack6) && this.eS.a(itemStack3, itemStack5) && this.eS.a(itemStack4, itemStack7)) {
                            packetEvent2.getPacket().deepClone();
                            final PacketContainer packetContainer;
                            packetContainer.getIntegers().write(0, (Object)i);
                            ms.b(player2, packetContainer, false);
                            final Z z = new Z((Inventory)merchantInventory, i, itemStack2, itemStack3);
                            this.eS.eQ.put((Object)player2, (Object)z);
                            this.eS.a(player2, z);
                        }
                        else {
                            ++i;
                        }
                    }
                }
            }, 3L);
        }
    }
}
