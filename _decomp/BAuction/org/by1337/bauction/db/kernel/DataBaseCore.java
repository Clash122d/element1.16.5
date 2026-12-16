// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.db.kernel;

import org.by1337.blib.chat.util.Message;
import java.util.List;
import org.bukkit.entity.Player;
import java.util.function.Supplier;
import org.by1337.blib.util.SupplerPair;
import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.Objects;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import org.by1337.bauction.Main;
import java.util.Iterator;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.by1337.bauction.util.auction.Sorting;
import org.by1337.bauction.util.auction.Category;
import org.by1337.bauction.db.SortingItems;
import org.by1337.blib.util.NameKey;
import java.util.HashSet;
import org.by1337.blib.util.Pair;
import org.by1337.bauction.api.util.UniqueName;
import java.util.TreeSet;
import java.util.UUID;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.javax.annotation.concurrent.ThreadSafe;

@ThreadSafe
public abstract class DataBaseCore
{
    private final Map<UUID, User> users;
    private final TreeSet<SellItem> sortedSellItems;
    private final TreeSet<UnsoldItem> sortedUnsoldItems;
    private final Map<UniqueName, SellItem> sellItemsMap;
    private final Map<UniqueName, UnsoldItem> unsoldItemsMap;
    private final Map<UUID, Pair<HashSet<SellItem>, HashSet<UnsoldItem>>> itemsByOwner;
    private final Map<NameKey, Map<NameKey, SortingItems>> sortedItems;
    protected final Map<NameKey, Category> categoryMap;
    protected final Map<NameKey, Sorting> sortingMap;
    protected final ReentrantReadWriteLock lock;
    
    protected DataBaseCore(final Map<NameKey, Category> categoryMap, final Map<NameKey, Sorting> sortingMap) {
        this.users = new HashMap<UUID, User>();
        this.sellItemsMap = new HashMap<UniqueName, SellItem>();
        this.unsoldItemsMap = new HashMap<UniqueName, UnsoldItem>();
        this.itemsByOwner = new HashMap<UUID, Pair<HashSet<SellItem>, HashSet<UnsoldItem>>>();
        this.sortedItems = new HashMap<NameKey, Map<NameKey, SortingItems>>();
        this.lock = new ReentrantReadWriteLock();
        this.categoryMap = categoryMap;
        this.sortingMap = sortingMap;
        this.sortedSellItems = new TreeSet<SellItem>((o, o1) -> {
            final int res = Long.compare(o.removalDate, o1.removalDate);
            if (res == 0) {
                return Integer.compare(o.hashCode(), o1.hashCode());
            }
            else {
                return res;
            }
        });
        this.sortedUnsoldItems = new TreeSet<UnsoldItem>((o, o1) -> {
            final int res2 = Long.compare(o.deleteVia, o1.deleteVia);
            if (res2 == 0) {
                return Integer.compare(o.hashCode(), o1.hashCode());
            }
            else {
                return res2;
            }
        });
        this.writeLock(() -> {
            categoryMap.values().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Category category = iterator.next();
                final Map<NameKey, SortingItems> map = new HashMap<NameKey, SortingItems>();
                sortingMap.values().iterator();
                final Iterator iterator2;
                while (iterator2.hasNext()) {
                    final Sorting sorting = iterator2.next();
                    map.put(sorting.nameKey(), new SortingItems(sorting));
                }
                this.sortedItems.put(category.nameKey(), map);
            }
        });
    }
    
    protected void boostCheck(final UUID uuid) {
        if (this.hasUser(uuid)) {
            this.writeLock(() -> Main.getCfg().getBoostManager().userUpdate(this.getUser(uuid)));
        }
    }
    
    protected void addSellItem0(final SellItem sellItem) {
        this.isWriteLock();
        if (this.hasSellItem(sellItem.uniqueName)) {
            throw new IllegalStateException("item already exist");
        }
        this.sellItemsMap.put(sellItem.uniqueName, sellItem);
        this.sortedSellItems.add(sellItem);
        final Pair<HashSet<SellItem>, HashSet<UnsoldItem>> pair = this.getValue(this.itemsByOwner, sellItem.sellerUuid, () -> {
            new Pair((Object)new HashSet(), (Object)new HashSet());
            return;
        });
        ((HashSet)pair.getLeft()).add(sellItem);
        this.itemsByOwner.put(sellItem.sellerUuid, pair);
        this.sortedItems.forEach((key, value) -> {
            final Category category = this.categoryMap.get(key);
            if (category == null) {
                throw new IllegalStateException("unknown category: " + String.valueOf(key));
            }
            else if (category.matches(sellItem)) {
                value.values().forEach(sort -> sort.addItem(sellItem));
            }
        });
    }
    
    protected void removeSellItem0(final SellItem sellItem) {
        this.isWriteLock();
        if (!this.hasSellItem(sellItem.uniqueName)) {
            throw new IllegalStateException("item " + String.valueOf(sellItem.uniqueName) + " non-exist");
        }
        this.sellItemsMap.remove(sellItem.uniqueName);
        this.sortedSellItems.remove(sellItem);
        final Pair<HashSet<SellItem>, HashSet<UnsoldItem>> pair = this.getValue(this.itemsByOwner, sellItem.sellerUuid, () -> {
            new Pair((Object)new HashSet(), (Object)new HashSet());
            return;
        });
        ((HashSet)pair.getLeft()).remove(sellItem);
        this.itemsByOwner.put(sellItem.sellerUuid, pair);
        this.removeIf(sellItem);
    }
    
    protected void addUnsoldItem0(final UnsoldItem unsoldItem) {
        this.isWriteLock();
        if (this.hasUnsoldItem(unsoldItem.uniqueName)) {
            throw new IllegalStateException("item already exist");
        }
        this.unsoldItemsMap.put(unsoldItem.uniqueName, unsoldItem);
        this.sortedUnsoldItems.add(unsoldItem);
        final Pair<HashSet<SellItem>, HashSet<UnsoldItem>> pair = this.getValue(this.itemsByOwner, unsoldItem.sellerUuid, () -> {
            new Pair((Object)new HashSet(), (Object)new HashSet());
            return;
        });
        ((HashSet)pair.getRight()).add(unsoldItem);
        this.itemsByOwner.put(unsoldItem.sellerUuid, pair);
    }
    
    protected void removeUnsoldItem0(final UnsoldItem unsoldItem) {
        this.isWriteLock();
        if (!this.hasUnsoldItem(unsoldItem.uniqueName)) {
            throw new IllegalStateException("unsold item " + String.valueOf(unsoldItem.getUniqueName()) + " non-exist");
        }
        this.unsoldItemsMap.remove(unsoldItem.uniqueName);
        this.sortedUnsoldItems.remove(unsoldItem);
        final Pair<HashSet<SellItem>, HashSet<UnsoldItem>> pair = this.getValue(this.itemsByOwner, unsoldItem.sellerUuid, () -> {
            new Pair((Object)new HashSet(), (Object)new HashSet());
            return;
        });
        ((HashSet)pair.getRight()).remove(unsoldItem);
        this.itemsByOwner.put(unsoldItem.sellerUuid, pair);
    }
    
    protected User addUser(final User user) {
        this.isWriteLock();
        if (this.hasUser(user.uuid)) {
            throw new IllegalStateException("user already exist!");
        }
        this.users.put(user.uuid, user);
        return user;
    }
    
    protected void replaceUser(final User user) {
        this.isWriteLock();
        if (!this.hasUser(user.uuid)) {
            throw new IllegalStateException("user non-exist!");
        }
        this.users.replace(user.uuid, user);
    }
    
    public void addSellItem(@NotNull final SellItem sellItem) {
        this.writeLock(() -> {
            if (this.hasSellItem(sellItem.getUniqueName())) {
                throw new IllegalStateException("sell item already exist!");
            }
            else {
                this.addSellItem0(sellItem);
            }
        });
    }
    
    public UnsoldItem removeUnsoldItem(final UniqueName name) {
        return this.writeLock(() -> {
            final UnsoldItem item1 = this.getUnsoldItem(name);
            if (item1 == null) {
                throw new IllegalStateException("unsold " + String.valueOf(name) + " non-exist");
            }
            else {
                this.removeUnsoldItem0(item1);
                return item1;
            }
        });
    }
    
    public void addUnsoldItem(final UnsoldItem unsoldItem) {
        this.writeLock(() -> {
            if (this.hasUnsoldItem(unsoldItem.getUniqueName())) {
                throw new IllegalStateException("unsold item " + String.valueOf(unsoldItem.getUniqueName()) + " already exist!");
            }
            else {
                this.addUnsoldItem0(unsoldItem);
            }
        });
    }
    
    public SellItem removeSellItem(final UniqueName name) {
        return this.writeLock(() -> {
            final SellItem item1 = this.getSellItem(name);
            if (item1 == null) {
                throw new IllegalStateException("sell item " + String.valueOf(name) + " non-exist");
            }
            else {
                this.removeSellItem0(item1);
                return item1;
            }
        });
    }
    
    private void removeIf(final SellItem item) {
        this.isWriteLock();
        this.sortedItems.values().forEach(map -> map.values().forEach(sortingItems -> sortingItems.remove(item)));
    }
    
    @Nullable
    public User getUser(final UUID uuid) {
        return this.readLock(() -> this.users.get(uuid));
    }
    
    @NotNull
    public Collection<? extends User> getAllUsers() {
        final Map<UUID, User> users = this.users;
        Objects.requireNonNull(users);
        return this.readLock(users::values);
    }
    
    @NotNull
    protected Collection<? extends UnsoldItem> getAllUnsoldItems() {
        return this.readLock(() -> this.sortedUnsoldItems);
    }
    
    public int getUnsoldItemsSize() {
        final TreeSet<UnsoldItem> sortedUnsoldItems = this.sortedUnsoldItems;
        Objects.requireNonNull(sortedUnsoldItems);
        return this.readLock(sortedUnsoldItems::size);
    }
    
    public void forEachUnsoldItems(final Consumer<? super UnsoldItem> action) {
        this.readLock(() -> this.sortedUnsoldItems.forEach(action));
    }
    
    @Nullable
    public UnsoldItem getUnsoldItem(final UniqueName name) {
        return this.readLock(() -> this.unsoldItemsMap.get(name));
    }
    
    public boolean hasUnsoldItem(final UniqueName name) {
        return this.readLock(() -> this.unsoldItemsMap.containsKey(name));
    }
    
    public boolean hasSellItem(final UniqueName name) {
        return this.readLock(() -> this.sellItemsMap.containsKey(name));
    }
    
    @Nullable
    public SellItem getSellItem(final UniqueName name) {
        return this.readLock(() -> this.sellItemsMap.get(name));
    }
    
    public void forEachSellItemsBy(final Consumer<? super SellItem> action, final NameKey category, final NameKey sorting) {
        this.readLock(() -> {
            final Map<NameKey, SortingItems> map = this.sortedItems.get(category);
            if (map == null) {
                throw new IllegalStateException("unknown category: " + category.getName());
            }
            else {
                final SortingItems sortingItems = map.get(sorting);
                if (sortingItems == null) {
                    throw new IllegalStateException("unknown sorting: " + sorting.getName());
                }
                else {
                    sortingItems.getItems().forEach(action);
                }
            }
        });
    }
    
    public int getCountItemsByCategory(@NotNull final NameKey category) {
        return this.readLock(() -> {
            final Map<NameKey, SortingItems> map = this.sortedItems.get(category);
            if (map == null) {
                throw new IllegalStateException("unknown category: " + category.getName());
            }
            else {
                map.values().iterator();
                final Iterator iterator;
                if (iterator.hasNext()) {
                    final SortingItems value = iterator.next();
                    return value.size();
                }
                else {
                    return 0;
                }
            }
        });
    }
    
    public boolean hasUser(final UUID uuid) {
        return this.readLock(() -> this.users.containsKey(uuid));
    }
    
    public int getSellItemsSize() {
        final TreeSet<SellItem> sortedSellItems = this.sortedSellItems;
        Objects.requireNonNull(sortedSellItems);
        return this.readLock(sortedSellItems::size);
    }
    
    @NotNull
    protected Collection<? extends SellItem> getAllSellItems() {
        return (Collection)this.readLock(() -> new ArrayList(this.sortedSellItems));
    }
    
    public void forEachSellItems(final Consumer<? super SellItem> action) {
        this.readLock(() -> this.sortedSellItems.forEach(action));
    }
    
    public void forEachSellItemsByUser(final Consumer<? super SellItem> action, @NotNull final UUID uuid) {
        this.readLock(() -> {
            final Pair<HashSet<SellItem>, HashSet<UnsoldItem>> pair = this.getValue(this.itemsByOwner, uuid, () -> new SupplerPair((Supplier)HashSet::new, (Supplier)HashSet::new));
            ((HashSet)pair.getKey()).forEach(action);
        });
    }
    
    public void forEachUnsoldItemsByUser(final Consumer<? super UnsoldItem> action, @NotNull final UUID uuid) {
        this.readLock(() -> {
            final Pair<HashSet<SellItem>, HashSet<UnsoldItem>> pair = this.getValue(this.itemsByOwner, uuid, () -> new SupplerPair((Supplier)HashSet::new, (Supplier)HashSet::new));
            ((HashSet)pair.getRight()).forEach(action);
        });
    }
    
    public int sellItemsCountByUser(@NotNull final UUID uuid) {
        return this.readLock(() -> {
            final Pair pair = this.getValue(this.itemsByOwner, uuid, () -> new SupplerPair((Supplier)HashSet::new, (Supplier)HashSet::new));
            return ((HashSet)pair.getKey()).size();
        });
    }
    
    public int unsoldItemsCountByUser(@NotNull final UUID uuid) {
        return this.readLock(() -> {
            final Pair pair = this.getValue(this.itemsByOwner, uuid, () -> new SupplerPair((Supplier)HashSet::new, (Supplier)HashSet::new));
            return ((HashSet)pair.getRight()).size();
        });
    }
    
    @NotNull
    public User getUserOrCreate(final String nickName, final UUID uuid) {
        if (this.hasUser(uuid)) {
            return this.getUser(uuid);
        }
        return this.writeLock(() -> this.addUser(new User(nickName, uuid)));
    }
    
    public SellItem getFirstSellItem() {
        final TreeSet<SellItem> sortedSellItems = this.sortedSellItems;
        Objects.requireNonNull(sortedSellItems);
        return this.readLock((Supplier<SellItem>)sortedSellItems::first);
    }
    
    public UnsoldItem getFirstUnsoldItem() {
        final TreeSet<UnsoldItem> sortedUnsoldItems = this.sortedUnsoldItems;
        Objects.requireNonNull(sortedUnsoldItems);
        return this.readLock((Supplier<UnsoldItem>)sortedUnsoldItems::first);
    }
    
    @NotNull
    public User getUserOrCreate(final Player player) {
        return this.getUserOrCreate(player.getName(), player.getUniqueId());
    }
    
    protected abstract void expiredItem(final SellItem sellItem);
    
    protected void load(final List<SellItem> items, final List<User> users, final List<UnsoldItem> unsoldItems) {
        this.writeLock(() -> {
            final Message message = Main.getMessage();
            users.removeIf(user -> {
                if (user == null || !user.isValid()) {
                    message.error("cannot be load user %s", new Object[] { String.valueOf(user) });
                    return true;
                }
                else {
                    return false;
                }
            });
            items.removeIf(item -> {
                if (item == null || !item.isValid()) {
                    message.error("cannot be load item %s", new Object[] { String.valueOf(item) });
                    return true;
                }
                else {
                    return false;
                }
            });
            unsoldItems.removeIf(item -> {
                if (item == null || !item.isValid()) {
                    message.error("cannot be load item %s", new Object[] { String.valueOf(item) });
                    return true;
                }
                else {
                    return false;
                }
            });
            users.forEach(user -> this.users.put(user.uuid, user));
            items.forEach(sellItem -> {
                this.sellItemsMap.put(sellItem.uniqueName, sellItem);
                this.sortedSellItems.add(sellItem);
                final Pair<HashSet<SellItem>, HashSet<UnsoldItem>> pair = this.getValue(this.itemsByOwner, sellItem.sellerUuid, () -> {
                    new Pair((Object)new HashSet(), (Object)new HashSet());
                    final Pair pair2;
                    return (Pair<HashSet<SellItem>, HashSet<UnsoldItem>>)pair2;
                });
                ((HashSet)pair.getLeft()).add(sellItem);
                this.itemsByOwner.put(sellItem.sellerUuid, pair);
                this.sortedItems.forEach((key, value) -> {
                    final Category category = this.categoryMap.get(key);
                    if (category == null) {
                        throw new IllegalStateException("unknown category: " + String.valueOf(key));
                    }
                    else if (category.matches(sellItem)) {
                        value.values().forEach(sort -> sort.addItem(sellItem));
                    }
                });
                return;
            });
            unsoldItems.forEach(unsoldItem -> {
                this.unsoldItemsMap.put(unsoldItem.uniqueName, unsoldItem);
                this.sortedUnsoldItems.add(unsoldItem);
                final Pair<HashSet<SellItem>, HashSet<UnsoldItem>> pair3 = this.getValue(this.itemsByOwner, unsoldItem.sellerUuid, () -> {
                    new Pair((Object)new HashSet(), (Object)new HashSet());
                    final Pair pair4;
                    return (Pair<HashSet<SellItem>, HashSet<UnsoldItem>>)pair4;
                });
                ((HashSet)pair3.getRight()).add(unsoldItem);
                this.itemsByOwner.put(unsoldItem.sellerUuid, pair3);
            });
        });
    }
    
    public abstract void close();
    
    protected <K, V> V getValue(final Map<K, V> map, @NotNull final K key, final Supplier<V> supplier) {
        final V val = map.get(key);
        if (val == null) {
            return supplier.get();
        }
        return val;
    }
    
    protected void isWriteLock() {
        if (!this.lock.isWriteLockedByCurrentThread()) {
            throw new IllegalStateException("Current thread does not hold the write lock");
        }
    }
    
    protected <T> T writeLock(final Supplier<T> task) {
        this.lock.writeLock().lock();
        try {
            return task.get();
        }
        finally {
            this.lock.writeLock().unlock();
        }
    }
    
    protected void writeLock(final Runnable task) {
        this.lock.writeLock().lock();
        try {
            task.run();
        }
        finally {
            this.lock.writeLock().unlock();
        }
    }
    
    protected <T> T readLock(final Supplier<T> task) {
        this.lock.readLock().lock();
        try {
            return task.get();
        }
        finally {
            this.lock.readLock().unlock();
        }
    }
    
    protected void readLock(final Runnable task) {
        this.lock.readLock().lock();
        try {
            task.run();
        }
        finally {
            this.lock.readLock().unlock();
        }
    }
    
    public void clear() {
        this.writeLock(() -> {
            this.users.clear();
            this.itemsByOwner.clear();
            this.sortedSellItems.clear();
            this.sortedUnsoldItems.clear();
            this.sellItemsMap.clear();
            this.unsoldItemsMap.clear();
            this.sortedItems.values().forEach(map -> map.values().forEach(SortingItems::clear));
        });
    }
}
