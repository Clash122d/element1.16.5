// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.hooks.citizens;

import org.bukkit.event.EventHandler;
import java.util.Iterator;
import java.util.List;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.util.service.types.ShopService;
import de.Keyle.MyPet.MyPetApi;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.player.Permissions;
import net.citizensnpcs.api.event.NPCRightClickEvent;
import net.citizensnpcs.api.exception.NPCLoadException;
import net.citizensnpcs.api.util.DataKey;
import net.citizensnpcs.api.trait.Trait;

public class ShopTrait extends Trait
{
    private String shop;
    
    public ShopTrait() {
        super("mypet-shop");
        this.shop = "";
    }
    
    public void load(final DataKey key) throws NPCLoadException {
        this.shop = key.getString("shop", (String)null);
    }
    
    public void save(final DataKey key) {
        key.setString("shop", this.shop);
    }
    
    public void setShop(final String shop) {
        this.shop = shop;
    }
    
    @EventHandler
    public void onRightClick(final NPCRightClickEvent npcEvent) {
        if (this.npc != npcEvent.getNPC()) {
            return;
        }
        final Player player = npcEvent.getClicker();
        if (!Permissions.has(player, "MyPet.npc.shop")) {
            player.sendMessage(Translation.getString("Message.No.Allowed", player));
            return;
        }
        final List<ShopService> shopServiceList = MyPetApi.getServiceManager().getServices((Class<? extends ShopService>)ShopService.class);
        for (final ShopService service : shopServiceList) {
            service.open(this.shop, player);
        }
    }
    
    public String toString() {
        return "MyPetWalletTrait{shop: " + this.shop + "}";
    }
}
