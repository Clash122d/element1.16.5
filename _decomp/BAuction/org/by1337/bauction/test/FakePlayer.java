// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.test;

import org.by1337.bauction.db.event.SellItemEvent;
import java.util.concurrent.TimeUnit;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.by1337.bauction.db.kernel.User;
import org.by1337.bauction.db.kernel.SellItem;
import org.bukkit.Bukkit;
import org.by1337.bauction.Main;
import org.by1337.bauction.db.event.BuyItemEvent;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Charsets;
import java.util.UUID;
import org.by1337.bauction.db.kernel.FileDataBase;
import java.util.Random;

public class FakePlayer
{
    private final Random random;
    private final FileDataBase storage;
    private UUID uuid;
    private String nickName;
    private int ahLimit;
    
    public FakePlayer(final FileDataBase storage) {
        this(storage, Integer.MAX_VALUE);
    }
    
    public FakePlayer(final FileDataBase core, final int ahLimit) {
        this.random = new Random();
        this.ahLimit = ahLimit;
        this.storage = core;
        this.nickName = UUID.randomUUID().toString().substring(30);
        this.uuid = UUID.nameUUIDFromBytes(("OfflinePlayer:" + this.nickName).getBytes(Charsets.UTF_8));
    }
    
    public void randomAction() {
        if (this.storage.getSellItemsSize() >= this.ahLimit) {
            this.buyItem();
            return;
        }
        if (this.random.nextBoolean()) {
            this.buyItem();
        }
        else {
            this.sellItem();
        }
    }
    
    private void buyItem() {
        if (this.storage.getSellItemsSize() == 0) {
            return;
        }
        final SellItem item = this.storage.getFirstSellItem();
        final User user = this.storage.getUserOrCreate(this.nickName, this.uuid);
        final BuyItemEvent event = new BuyItemEvent(user, item);
        Main.getStorage().validateAndRemoveItem(event);
        final OfflinePlayer seller = Bukkit.getOfflinePlayer(item.getSellerUuid());
        if (event.isValid()) {
            Main.getEcon().depositPlayer(seller, item.getPrice());
        }
    }
    
    private void sellItem() {
        final User user = this.storage.getUserOrCreate(this.nickName, this.uuid);
        user.setExternalSlots(9999);
        final ItemStack itemStack = new ItemStack(Material.values()[this.random.nextInt(50) + 1]);
        itemStack.setAmount(this.random.nextInt(itemStack.getType().getMaxStackSize() - 1) + 1);
        final SellItem sellItem = new SellItem(this.nickName, this.uuid, itemStack, this.random.nextInt(200) + 200, Main.getCfg().getDefaultSellTime() + TimeUnit.HOURS.toMillis(24L), true);
        final SellItemEvent event = new SellItemEvent(user, sellItem);
        this.storage.validateAndAddItem(event);
    }
}
