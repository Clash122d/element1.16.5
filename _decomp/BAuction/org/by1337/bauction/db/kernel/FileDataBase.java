// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.db.kernel;

import org.bukkit.event.HandlerList;
import java.util.Iterator;
import org.by1337.bauction.api.serialize.SerializableToByteArray;
import java.util.Collection;
import org.by1337.bauction.util.time.TimeCounter;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import org.by1337.bauction.serialize.FileUtil;
import java.io.File;
import org.by1337.blib.util.Pair;
import org.bukkit.inventory.ItemStack;
import org.by1337.bauction.api.event.EventBuyItemCount;
import org.by1337.bauction.api.event.BuyItemCountProcess;
import org.by1337.bauction.db.event.BuyItemCountEvent;
import org.by1337.bauction.api.event.EventBuyItem;
import org.by1337.bauction.api.event.BuyItemProcess;
import org.by1337.bauction.db.event.BuyItemEvent;
import org.by1337.bauction.api.event.EventTakeUnsoldItem;
import org.by1337.bauction.api.event.TakeUnsoldItemProcess;
import org.by1337.bauction.db.event.TakeUnsoldItemEvent;
import org.by1337.bauction.api.event.EventTakeItem;
import org.by1337.bauction.api.event.TakeItemProcess;
import org.by1337.bauction.db.event.TakeItemEvent;
import org.by1337.bauction.api.event.EventSellItem;
import org.by1337.blib.BLib;
import org.by1337.bauction.lang.Lang;
import org.by1337.bauction.api.event.SellItemProcess;
import org.by1337.bauction.db.event.SellItemEvent;
import org.by1337.bauction.event.Event;
import org.by1337.blib.chat.placeholder.MultiPlaceholder;
import org.by1337.blib.chat.Placeholderable;
import org.by1337.bauction.event.EventType;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.Bukkit;
import org.by1337.bauction.util.common.NumberUtil;
import org.by1337.bauction.Main;
import org.by1337.bauction.util.auction.Sorting;
import org.by1337.bauction.util.auction.Category;
import org.by1337.blib.util.NameKey;
import java.util.Map;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.event.Listener;

public class FileDataBase extends DataBaseCore implements Listener
{
    protected final long removeTime;
    protected final boolean removeExpiredItems;
    private final BukkitTask boostTask;
    protected Runnable sellItemRemChecker;
    protected BukkitTask sellItemRemCheckerTask;
    protected Runnable unsoldItemRemChecker;
    protected BukkitTask unsoldItemRemCheckerTask;
    
    public FileDataBase(final Map<NameKey, Category> categoryMap, final Map<NameKey, Sorting> sortingMap) {
        super(categoryMap, sortingMap);
        this.removeExpiredItems = Main.getCfg().getConfig().getAsBoolean("remove-expired-items.enable");
        this.removeTime = NumberUtil.getTime(Main.getCfg().getConfig().getAsString("remove-expired-items.time"));
        Bukkit.getPluginManager().registerEvents((Listener)this, Main.getInstance());
        this.boostTask = new BukkitRunnable() {
            public void run() {
                Bukkit.getOnlinePlayers().forEach(player -> FileDataBase.this.boostCheck(player.getUniqueId()));
            }
        }.runTaskTimerAsynchronously(Main.getInstance(), 100L, 100L);
        this.expiredChecker();
        this.unsoldItemRemover();
    }
    
    protected void expiredChecker() {
        this.sellItemRemChecker = (() -> {
            final long time = System.currentTimeMillis();
            try {
                long sleep = 250L;
                int removed = 0;
                while (this.getSellItemsSize() > 0) {
                    final SellItem sellItem = this.getFirstSellItem();
                    if (sellItem.getRemovalDate() < time) {
                        this.expiredItem(sellItem);
                        if (++removed >= 30) {
                            break;
                        }
                        else {
                            continue;
                        }
                    }
                    else {
                        sleep = Math.min(sellItem.getRemovalDate() - time + 50L, 5000L);
                        break;
                    }
                }
                if (!this.sellItemRemCheckerTask.isCancelled()) {
                    this.sellItemRemCheckerTask = Bukkit.getScheduler().runTaskLaterAsynchronously(Main.getInstance(), this.sellItemRemChecker, sleep / 50L);
                }
            }
            catch (final Exception e) {
                Main.getMessage().error((Throwable)e);
            }
            return;
        });
        this.sellItemRemCheckerTask = Bukkit.getScheduler().runTaskLaterAsynchronously(Main.getInstance(), this.sellItemRemChecker, 0L);
    }
    
    protected void unsoldItemRemover() {
        if (this.removeExpiredItems) {
            this.unsoldItemRemChecker = (() -> {
                final long time = System.currentTimeMillis();
                try {
                    long sleep = 250L;
                    int removed = 0;
                    while (this.getUnsoldItemsSize() > 0) {
                        final UnsoldItem unsoldItem = this.getFirstUnsoldItem();
                        if (unsoldItem.getDeleteVia() < time) {
                            this.removeUnsoldItem(unsoldItem.getUniqueName());
                            if (++removed >= 30) {
                                break;
                            }
                            else {
                                continue;
                            }
                        }
                        else {
                            sleep = Math.min(unsoldItem.getDeleteVia() - time + 50L, 5000L);
                            break;
                        }
                    }
                    if (!this.unsoldItemRemCheckerTask.isCancelled()) {
                        this.unsoldItemRemCheckerTask = Bukkit.getScheduler().runTaskLaterAsynchronously(Main.getInstance(), this.unsoldItemRemChecker, sleep / 50L);
                    }
                }
                catch (final Exception e) {
                    Main.getMessage().error((Throwable)e);
                }
                return;
            });
            this.unsoldItemRemCheckerTask = Bukkit.getScheduler().runTaskLaterAsynchronously(Main.getInstance(), this.unsoldItemRemChecker, 0L);
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onJoin(final PlayerJoinEvent event) {
        this.getUserOrCreate(event.getPlayer());
        this.boostCheck(event.getPlayer().getUniqueId());
    }
    
    @Override
    protected void expiredItem(final SellItem item) {
        this.removeSellItem(item.getUniqueName());
        final UnsoldItem unsoldItem = new UnsoldItem(item.getItem(), item.getSellerUuid(), item.getRemovalDate(), item.getRemovalDate() + this.removeTime, item.isCompressed());
        this.addUnsoldItem(unsoldItem);
        final Player player = Bukkit.getPlayer(item.getSellerUuid());
        if (player != null) {
            final User user = this.getUserOrCreate(player);
            final Event event1 = new Event(player, EventType.EXPIRED_ITEM, (Placeholderable)new MultiPlaceholder(new Placeholderable[] { (Placeholderable)user, (Placeholderable)item, (Placeholderable)unsoldItem }));
            Main.getEventManager().onEvent(event1);
        }
    }
    
    public void validateAndAddItem(final SellItemEvent event) {
        try {
            this.update();
            final SellItem sellItem = event.getSellItem();
            if (!this.hasUser(event.getUser().getUuid())) {
                throw new IllegalStateException("user non-exist: " + String.valueOf(event.getUser()));
            }
            if (this.hasSellItem(sellItem.getUniqueName())) {
                throw new IllegalStateException("sell item already exist: " + String.valueOf(event.getSellItem()));
            }
            final User user = this.getUser(event.getUser().getUuid());
            final SellItemProcess sellItemProcess = new SellItemProcess(!Bukkit.isPrimaryThread(), user, sellItem);
            Bukkit.getPluginManager().callEvent((org.bukkit.event.Event)sellItemProcess);
            if (sellItemProcess.isCancelled()) {
                event.setValid(false);
                event.setReason(sellItemProcess.getReason());
                return;
            }
            if (sellItem.getItem().getBytes().length > Main.getCfg().getItemMaxSize()) {
                event.setValid(false);
                event.setReason(Lang.getMessage("item-size-limit"));
                return;
            }
            if (sellItem.isCompressed()) {
                final int size = BLib.getApi().getItemStackSerialize().decompress(sellItem.getItem()).getBytes().length;
                if (size > Main.getCfg().getMaximumUncompressedItemSize()) {
                    event.setValid(false);
                    event.setReason(Lang.getMessage("item-size-limit"));
                    return;
                }
            }
            this.writeLock(() -> Main.getCfg().getBoostManager().userUpdate(user));
            if (Main.getCfg().getMaxSlots() <= this.sellItemsCountByUser(user.uuid) - user.getExternalSlots()) {
                event.setValid(false);
                event.setReason(Lang.getMessage("auction_item_limit_reached"));
                return;
            }
            this.addSellItem(sellItem);
            event.setValid(true);
            Bukkit.getPluginManager().callEvent((org.bukkit.event.Event)new EventSellItem(!Bukkit.isPrimaryThread(), user, sellItem));
        }
        catch (final Exception e) {
            Main.getMessage().error((Throwable)e);
            event.setValid(false);
            event.setReason(Lang.getMessage("error_occurred"));
        }
    }
    
    public void validateAndRemoveItem(final TakeItemEvent event) {
        this.update();
        if (!this.hasUser(event.getUser().getUuid())) {
            throw new IllegalStateException("user non-exist: " + String.valueOf(event.getUser()));
        }
        if (!this.hasSellItem(event.getSellItem().getUniqueName())) {
            event.setValid(false);
            event.setReason(Lang.getMessage("item_already_sold_or_removed"));
            return;
        }
        final User user = this.getUser(event.getUser().getUuid());
        final SellItem sellItem = this.getSellItem(event.getSellItem().getUniqueName());
        if (!user.getUuid().equals(sellItem.getSellerUuid())) {
            event.setValid(false);
            event.setReason(Lang.getMessage("not_item_owner"));
            return;
        }
        final TakeItemProcess event2 = new TakeItemProcess(!Bukkit.isPrimaryThread(), user, sellItem);
        Bukkit.getPluginManager().callEvent((org.bukkit.event.Event)event2);
        if (event2.isCancelled()) {
            event.setValid(false);
            event.setReason(event2.getReason());
            return;
        }
        try {
            this.removeSellItem(sellItem.getUniqueName());
            Bukkit.getPluginManager().callEvent((org.bukkit.event.Event)new EventTakeItem(!Bukkit.isPrimaryThread(), user, sellItem));
        }
        catch (final Exception e) {
            Main.getMessage().error((Throwable)e);
            event.setValid(false);
            event.setReason(Lang.getMessage("error_occurred"));
            return;
        }
        event.setValid(true);
    }
    
    public void validateAndRemoveItem(final TakeUnsoldItemEvent event) {
        this.update();
        try {
            if (!this.hasUser(event.getUser().getUuid())) {
                throw new IllegalStateException("user non-exist");
            }
            if (!this.hasUnsoldItem(event.getUnsoldItem().getUniqueName())) {
                throw new IllegalStateException("unsold item non-exist");
            }
            final User user = this.getUser(event.getUser().getUuid());
            final UnsoldItem unsoldItem = this.getUnsoldItem(event.getUnsoldItem().getUniqueName());
            final TakeUnsoldItemProcess event2 = new TakeUnsoldItemProcess(!Bukkit.isPrimaryThread(), user, unsoldItem);
            Bukkit.getPluginManager().callEvent((org.bukkit.event.Event)event2);
            if (event2.isCancelled()) {
                event.setValid(false);
                event.setReason(event2.getReason());
                return;
            }
            if (!user.getUuid().equals(unsoldItem.getSellerUuid())) {
                event.setValid(false);
                event.setReason(Lang.getMessage("not_item_owner"));
                return;
            }
            if (!this.hasUnsoldItem(unsoldItem.getUniqueName())) {
                event.setValid(false);
                event.setReason(Lang.getMessage("item_not_found"));
                return;
            }
            this.removeUnsoldItem(unsoldItem.getUniqueName());
            event.setValid(true);
            Bukkit.getPluginManager().callEvent((org.bukkit.event.Event)new EventTakeUnsoldItem(!Bukkit.isPrimaryThread(), user, unsoldItem));
        }
        catch (final Exception e) {
            Main.getMessage().error((Throwable)e);
            event.setValid(false);
            event.setReason(Lang.getMessage("error_occurred"));
        }
    }
    
    public void validateAndRemoveItem(final BuyItemEvent event) {
        this.update();
        if (!this.hasUser(event.getUser().getUuid())) {
            event.setValid(false);
            event.setReason(Lang.getMessage("error_occurred"));
            return;
        }
        final User user = this.getUser(event.getUser().getUuid());
        final SellItem sellItem = this.getSellItem(event.getSellItem().getUniqueName());
        if (sellItem == null) {
            event.setValid(false);
            event.setReason(Lang.getMessage("item_no_longer_exists"));
            return;
        }
        if (user.getUuid().equals(sellItem.getSellerUuid())) {
            event.setValid(false);
            event.setReason(Lang.getMessage("item_owner"));
            return;
        }
        final BuyItemProcess event2 = new BuyItemProcess(!Bukkit.isPrimaryThread(), user, sellItem);
        Bukkit.getPluginManager().callEvent((org.bukkit.event.Event)event2);
        if (event2.isCancelled()) {
            event.setValid(false);
            event.setReason(event2.getReason());
            return;
        }
        try {
            this.removeSellItem(sellItem.getUniqueName());
            if (this.hasUser(sellItem.getSellerUuid())) {
                final User user2;
                final User owner = user2 = this.getUser(sellItem.getSellerUuid());
                user2.dealSum += sellItem.getPrice();
                final User user3 = owner;
                ++user3.dealCount;
            }
            final User user4 = user;
            ++user4.dealCount;
            final User user5 = user;
            user5.dealSum += sellItem.getPrice();
            Bukkit.getPluginManager().callEvent((org.bukkit.event.Event)new EventBuyItem(!Bukkit.isPrimaryThread(), user, sellItem));
        }
        catch (final Exception e) {
            Main.getMessage().error((Throwable)e);
            event.setValid(false);
            event.setReason(Lang.getMessage("error_occurred"));
            return;
        }
        event.setValid(true);
    }
    
    public void validateAndRemoveItem(final BuyItemCountEvent event) {
        try {
            this.update();
            if (!this.hasUser(event.getUser().getUuid())) {
                throw new IllegalStateException("user non-exist: " + String.valueOf(event.getUser()));
            }
            final User buyer = this.getUser(event.getUser().getUuid());
            final SellItem sellItem = this.getSellItem(event.getSellItem().getUniqueName());
            if (buyer.getUuid().equals(sellItem.getSellerUuid())) {
                event.setValid(false);
                event.setReason(Lang.getMessage("item_owner"));
                return;
            }
            if (!this.hasSellItem(sellItem.getUniqueName())) {
                event.setValid(false);
                event.setReason(Lang.getMessage("item_already_sold_or_removed"));
                return;
            }
            final SellItem updated = this.getSellItem(sellItem.getUniqueName());
            if (updated.getAmount() < event.getCount()) {
                event.setValid(false);
                event.setReason(Lang.getMessage("quantity_limit_exceeded"));
                return;
            }
            final BuyItemCountProcess event2 = new BuyItemCountProcess(!Bukkit.isPrimaryThread(), buyer, sellItem, event.getCount());
            Bukkit.getPluginManager().callEvent((org.bukkit.event.Event)event2);
            if (event2.isCancelled()) {
                event.setValid(false);
                event.setReason(event2.getReason());
                return;
            }
            this.removeSellItem(sellItem.getUniqueName());
            final User user = buyer;
            ++user.dealCount;
            final User user2 = buyer;
            user2.dealSum += updated.priceForOne * event.getCount();
            final User owner = this.getUser(updated.sellerUuid);
            if (owner != null) {
                final User user3 = owner;
                ++user3.dealCount;
                final User user4 = owner;
                user4.dealSum += updated.priceForOne * event.getCount();
            }
            final int newCount = updated.getAmount() - event.getCount();
            final ItemStack itemStack = updated.getItemStack();
            itemStack.setAmount(newCount);
            final Pair<String, Boolean> item = SellItem.serializeItemStack(itemStack);
            if (newCount != 0) {
                final SellItem newItem = SellItem.builder().item((String)item.getLeft()).sellerName(updated.sellerName).sellerUuid(updated.sellerUuid).price(updated.priceForOne * newCount).saleByThePiece(updated.saleByThePiece).tags(updated.tags).timeListedForSale(updated.timeListedForSale).removalDate(updated.removalDate).uniqueName(Main.getUniqueNameGenerator().getNextCombination()).material(updated.material).amount(newCount).priceForOne(updated.priceForOne).sellFor(updated.sellFor).itemStack(itemStack).server(updated.server).compressed((boolean)item.getRight()).build();
                this.addSellItem(newItem);
            }
            Bukkit.getPluginManager().callEvent((org.bukkit.event.Event)new EventBuyItemCount(!Bukkit.isPrimaryThread(), buyer, sellItem, event.getCount()));
        }
        catch (final Exception e) {
            Main.getMessage().error((Throwable)e);
            event.setValid(false);
            event.setReason(Lang.getMessage("error_occurred"));
            return;
        }
        event.setValid(true);
    }
    
    public void load() throws IOException {
        final File home = new File(String.valueOf(Main.getInstance().getDataFolder()) + "/data");
        if (!home.exists()) {
            home.mkdir();
        }
        final File fItems = new File(String.valueOf(home) + "/items.bauc");
        final File fUsers = new File(String.valueOf(home) + "/users.bauc");
        final File fUnsoldItems = new File(String.valueOf(home) + "/unsoldItems.bauc");
        List<SellItem> items;
        if (fItems.exists()) {
            items = FileUtil.read(fItems, SellItem::fromBytes);
        }
        else {
            items = new ArrayList<SellItem>();
        }
        List<User> users;
        if (fUsers.exists()) {
            users = FileUtil.read(fUsers, User::fromBytes);
        }
        else {
            users = new ArrayList<User>();
        }
        List<UnsoldItem> unsoldItems;
        if (fUnsoldItems.exists()) {
            unsoldItems = FileUtil.read(fUnsoldItems, UnsoldItem::fromBytes);
        }
        else {
            unsoldItems = new ArrayList<UnsoldItem>();
        }
        if (!items.isEmpty() || !users.isEmpty() || !unsoldItems.isEmpty()) {
            this.load(items, users, unsoldItems);
        }
    }
    
    public void save() throws IOException {
        final TimeCounter timeCounter = new TimeCounter();
        final File home = new File(String.valueOf(Main.getInstance().getDataFolder()) + "/data");
        if (!home.exists()) {
            home.mkdir();
        }
        final File fItems = new File(String.valueOf(home) + "/items.bauc");
        final File fUsers = new File(String.valueOf(home) + "/users.bauc");
        final File fUnsoldItems = new File(String.valueOf(home) + "/unsoldItems.bauc");
        final Collection<? extends SellItem> items = this.getAllSellItems();
        final Collection<? extends User> users = this.getAllUsers();
        final Collection<? extends UnsoldItem> unsoldItems = this.getAllUnsoldItems();
        for (final File file : List.of(fItems, fUsers, fUnsoldItems)) {
            if (!file.exists()) {
                file.createNewFile();
            }
            else {
                file.delete();
                file.createNewFile();
            }
        }
        if (!items.isEmpty()) {
            FileUtil.write(fItems, items);
        }
        if (!users.isEmpty()) {
            FileUtil.write(fUsers, users);
        }
        if (!unsoldItems.isEmpty()) {
            FileUtil.write(fUnsoldItems, unsoldItems);
        }
        Main.getMessage().logger("saved %s items, %s users and %s unsold items in %s ms", new Object[] { items.size(), users.size(), unsoldItems.size(), timeCounter.getTime() });
    }
    
    @Override
    public void close() {
        this.boostTask.cancel();
        this.sellItemRemCheckerTask.cancel();
        if (this.unsoldItemRemChecker != null) {
            this.unsoldItemRemCheckerTask.cancel();
        }
        HandlerList.unregisterAll((Listener)this);
    }
    
    protected void update() {
    }
}
