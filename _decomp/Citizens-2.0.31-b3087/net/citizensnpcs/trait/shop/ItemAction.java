// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.shop;

import org.bukkit.entity.HumanEntity;
import net.citizensnpcs.api.gui.InventoryMenuSlot;
import com.google.common.base.Joiner;
import net.citizensnpcs.api.gui.CitizensInventoryClickEvent;
import net.citizensnpcs.api.gui.InputMenus;
import org.bukkit.ChatColor;
import net.citizensnpcs.api.gui.MenuContext;
import java.util.function.Consumer;
import net.citizensnpcs.api.gui.Menu;
import net.citizensnpcs.api.gui.InventoryMenuPage;
import java.util.Iterator;
import net.citizensnpcs.api.jnbt.Tag;
import net.citizensnpcs.api.jnbt.CompoundTag;
import net.citizensnpcs.util.NMS;
import java.util.function.Function;
import java.util.stream.IntStream;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.entity.Entity;
import net.citizensnpcs.util.Util;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.Material;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.BiFunction;
import org.bukkit.inventory.Inventory;
import java.util.Arrays;
import com.google.common.collect.Lists;
import org.bukkit.inventory.ItemStack;
import java.util.List;
import net.citizensnpcs.api.persistence.Persist;

public class ItemAction extends NPCShopAction
{
    @Persist
    public boolean compareSimilarity;
    @Persist
    public List<ItemStack> items;
    @Persist
    public List<String> metaFilter;
    @Persist
    public boolean requireUndamaged;
    
    public ItemAction() {
        this.compareSimilarity = true;
        this.items = Lists.newArrayList();
        this.metaFilter = Lists.newArrayList();
        this.requireUndamaged = true;
    }
    
    public ItemAction(final ItemStack... items) {
        this(Arrays.asList(items));
    }
    
    public ItemAction(final List<ItemStack> items) {
        this.compareSimilarity = true;
        this.items = Lists.newArrayList();
        this.metaFilter = Lists.newArrayList();
        this.requireUndamaged = true;
        this.items = items;
    }
    
    private boolean containsItems(final Inventory source, final int repeats, final BiFunction<ItemStack, Integer, ItemStack> filter) {
        int i = 0;
        final List<Integer> req = this.items.stream().map(i -> i.getAmount() * repeats).collect((Collector<? super Object, ?, List<Integer>>)Collectors.toList());
        ItemStack[] contents;
        ItemStack toMatch;
        int j;
        ItemStack item;
        int remaining;
        int taken;
        ItemStack res;
        for (contents = source.getContents(), i = 0; i < contents.length; ++i) {
            toMatch = contents[i];
            if (toMatch != null) {
                if (toMatch.getType() != Material.AIR) {
                    if (!this.requireUndamaged || !(toMatch.getItemMeta() instanceof Damageable) || ((Damageable)toMatch.getItemMeta()).getDamage() == 0) {
                        for (j = 0; j < this.items.size(); ++j) {
                            item = this.items.get(j);
                            if (req.get(j) > 0) {
                                if (this.matches(item, toMatch)) {
                                    remaining = req.get(j);
                                    taken = ((toMatch.getAmount() > remaining) ? remaining : toMatch.getAmount());
                                    res = filter.apply(toMatch, taken);
                                    if (res == null) {
                                        source.clear(i);
                                    }
                                    else {
                                        source.setItem(i, res);
                                    }
                                    req.set(j, remaining - taken);
                                }
                            }
                        }
                    }
                }
            }
        }
        return req.stream().collect(Collectors.summingInt(n -> n)) <= 0;
    }
    
    @Override
    public String describe() {
        if (this.items.size() == 1) {
            return this.items.get(0).getAmount() + " " + Util.prettyEnum((Enum<?>)this.items.get(0).getType());
        }
        String description = this.items.size() + " items";
        for (int i = 0; i < this.items.size(); ++i) {
            final ItemStack item = this.items.get(i);
            description = description + "\n" + item.getAmount() + " " + Util.prettyEnum((Enum<?>)item.getType());
            if (i == 3) {
                description += "...";
                break;
            }
        }
        return description;
    }
    
    @Override
    public int getMaxRepeats(final Entity entity) {
        if (!(entity instanceof InventoryHolder)) {
            return 0;
        }
        final Inventory source = ((InventoryHolder)entity).getInventory();
        int i = 0;
        final List<Integer> req = this.items.stream().map(i -> i.getAmount()).collect((Collector<? super Object, ?, List<Integer>>)Collectors.toList());
        final List<Integer> has = this.items.stream().map(i -> 0).collect((Collector<? super Object, ?, List<Integer>>)Collectors.toList());
        ItemStack[] contents;
        ItemStack toMatch;
        int j;
        for (contents = source.getContents(), i = 0; i < contents.length; ++i) {
            toMatch = contents[i];
            if (toMatch != null) {
                if (toMatch.getType() != Material.AIR) {
                    if (!this.requireUndamaged || !(toMatch.getItemMeta() instanceof Damageable) || ((Damageable)toMatch.getItemMeta()).getDamage() == 0) {
                        for (j = 0; j < this.items.size(); ++j) {
                            if (this.matches(this.items.get(j), toMatch)) {
                                has.set(j, has.get(j) + toMatch.getAmount());
                            }
                        }
                    }
                }
            }
        }
        return IntStream.range(0, req.size()).map(i -> (req.get(i) == 0) ? 0 : (has.get(i) / req.get(i))).reduce(Math::min).orElse(0);
    }
    
    @Override
    public Transaction grant(final Entity entity, final int repeats) {
        if (!(entity instanceof InventoryHolder)) {
            return Transaction.fail();
        }
        final Inventory source = ((InventoryHolder)entity).getInventory();
        return Transaction.create(() -> {
            int free = 0;
            source.getContents();
            final ItemStack[] array;
            int i = 0;
            for (int length = array.length; i < length; ++i) {
                final ItemStack stack = array[i];
                if (stack == null || stack.getType() == Material.AIR) {
                    ++free;
                }
            }
            return Boolean.valueOf(free >= this.items.size() * repeats);
        }, () -> {
            for (int j = 0; j < repeats; ++j) {
                source.addItem((ItemStack[])this.items.stream().map((Function<? super Object, ?>)ItemStack::clone).toArray(ItemStack[]::new));
            }
        }, () -> {
            for (int k = 0; k < repeats; ++k) {
                source.removeItem((ItemStack[])this.items.stream().map((Function<? super Object, ?>)ItemStack::clone).toArray(ItemStack[]::new));
            }
        });
    }
    
    private boolean matches(final ItemStack a, final ItemStack b) {
        return a.getType() == b.getType() && (this.metaFilter.size() <= 0 || this.metaMatches(a, b, this.metaFilter)) && (!this.compareSimilarity || a.isSimilar(b));
    }
    
    private boolean metaMatches(final ItemStack needle, final ItemStack haystack, final List<String> meta) {
        final CompoundTag source = NMS.getNBT(needle);
        final CompoundTag compare = NMS.getNBT(haystack);
        for (final String nbt : meta) {
            final String[] parts = nbt.split("\\.");
            Tag acc = source;
            Tag cmp = compare;
            for (int i = 0; i < parts.length; ++i) {
                if (acc == null) {
                    return false;
                }
                if (cmp == null) {
                    return false;
                }
                if (i < parts.length - 1) {
                    if (!(acc instanceof CompoundTag) || !(cmp instanceof CompoundTag)) {
                        return false;
                    }
                    if (!parts[i].equals(acc.getName()) || !acc.getName().equals(cmp.getName())) {
                        acc = ((CompoundTag)acc).getValue().get(parts[i]);
                        cmp = ((CompoundTag)cmp).getValue().get(parts[i]);
                    }
                }
                else {
                    if (!acc.getName().equals(parts[i]) || !cmp.getName().equals(parts[i])) {
                        return false;
                    }
                    if (!acc.getValue().equals(cmp.getValue())) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
    
    @Override
    public Transaction take(final Entity entity, final int repeats) {
        if (!(entity instanceof InventoryHolder)) {
            return Transaction.fail();
        }
        final Inventory source = ((InventoryHolder)entity).getInventory();
        return Transaction.create(() -> this.containsItems(source, repeats, (stack, taken) -> stack), () -> this.containsItems(source, repeats, (stack, taken) -> {
            if (stack.getAmount() == taken) {
                return null;
            }
            else {
                stack.setAmount(stack.getAmount() - taken);
                return stack;
            }
        }), () -> source.addItem((ItemStack[])this.items.stream().map((Function<? super Object, ?>)ItemStack::clone).toArray(ItemStack[]::new)));
    }
    
    @Menu(title = "Item editor", dimensions = { 4, 9 })
    public static class ItemActionEditor extends InventoryMenuPage
    {
        private ItemAction base;
        private Consumer<NPCShopAction> callback;
        private MenuContext ctx;
        
        public ItemActionEditor() {
        }
        
        public ItemActionEditor(final ItemAction base, final Consumer<NPCShopAction> callback) {
            this.base = base;
            this.callback = callback;
        }
        
        @Override
        public void initialise(final MenuContext ctx) {
            this.ctx = ctx;
            for (int i = 0; i < 27; ++i) {
                final InventoryMenuSlot slot = ctx.getSlot(i);
                slot.clear();
                if (i < this.base.items.size()) {
                    slot.setItemStack(this.base.items.get(i).clone());
                }
                slot.setClickHandler(event -> {
                    event.setCurrentItem(event.getCursorNonNull());
                    event.setCancelled(true);
                    return;
                });
            }
            ctx.getSlot(28).setItemStack(new ItemStack(Material.ANVIL), "Must have no damage", this.base.requireUndamaged ? (ChatColor.GREEN + "On") : (ChatColor.RED + "Off"));
            ctx.getSlot(28).addClickHandler(InputMenus.toggler(res -> this.base.requireUndamaged = res, this.base.requireUndamaged));
            ctx.getSlot(29).setItemStack(new ItemStack(Util.getFallbackMaterial("COMPARATOR", "REDSTONE_COMPARATOR")), "Compare item similarity", this.base.compareSimilarity ? (ChatColor.GREEN + "On") : (ChatColor.RED + "Off"));
            ctx.getSlot(29).addClickHandler(InputMenus.toggler(res -> this.base.compareSimilarity = res, this.base.compareSimilarity));
            ctx.getSlot(30).setItemStack(new ItemStack(Material.BOOK), "NBT comparison filter", Joiner.on("\n").join((Iterable)this.base.metaFilter));
            ctx.getSlot(30).addClickHandler(event -> ctx.getMenu().transition(InputMenus.stringSetter(() -> Joiner.on(',').join((Iterable)this.base.metaFilter), res -> this.base.metaFilter = ((res == null) ? null : Arrays.asList(res.split(","))))));
        }
        
        @Override
        public void onClose(final HumanEntity player) {
            final List<ItemStack> items = Lists.newArrayList();
            for (int i = 0; i < 27; ++i) {
                if (this.ctx.getSlot(i).getCurrentItem() != null) {
                    items.add(this.ctx.getSlot(i).getCurrentItem().clone());
                }
            }
            this.base.items = items;
            this.callback.accept(items.isEmpty() ? null : this.base);
        }
    }
    
    public static class ItemActionGUI implements GUI
    {
        @Override
        public InventoryMenuPage createEditor(final NPCShopAction previous, final Consumer<NPCShopAction> callback) {
            return new ItemActionEditor((previous == null) ? new ItemAction() : ((ItemAction)previous), callback);
        }
        
        @Override
        public ItemStack createMenuItem(final NPCShopAction previous) {
            String description = null;
            if (previous != null) {
                final ItemAction old = (ItemAction)previous;
                description = old.describe();
            }
            return Util.createItem(Material.CHEST, "Item", description);
        }
        
        @Override
        public boolean manages(final NPCShopAction action) {
            return action instanceof ItemAction;
        }
    }
}
