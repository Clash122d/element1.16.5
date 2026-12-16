// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.menu.paginated;

import java.util.Iterator;
import me.lucko.helper.menu.Slot;
import java.util.function.Consumer;
import me.lucko.helper.item.ItemStackBuilder;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import org.bukkit.entity.Player;
import me.lucko.helper.menu.Item;
import org.bukkit.inventory.ItemStack;
import java.util.function.Function;
import java.util.List;
import me.lucko.helper.menu.scheme.MenuScheme;
import me.lucko.helper.utils.annotation.NonnullByDefault;
import me.lucko.helper.menu.Gui;

@NonnullByDefault
public class PaginatedGui extends Gui
{
    private final MenuScheme scheme;
    private final List<Integer> itemSlots;
    private final int nextPageSlot;
    private final int previousPageSlot;
    private final Function<PageInfo, ItemStack> nextPageItem;
    private final Function<PageInfo, ItemStack> previousPageItem;
    private List<Item> content;
    private int page;
    
    public PaginatedGui(final Function<PaginatedGui, List<Item>> content, final Player player, final PaginatedGuiBuilder model) {
        super(player, model.getLines(), model.getTitle());
        this.content = (List<Item>)ImmutableList.copyOf((Collection)content.apply(this));
        this.page = 1;
        this.scheme = model.getScheme();
        this.itemSlots = (List<Integer>)ImmutableList.copyOf((Collection)model.getItemSlots());
        this.nextPageSlot = model.getNextPageSlot();
        this.previousPageSlot = model.getPreviousPageSlot();
        this.nextPageItem = model.getNextPageItem();
        this.previousPageItem = model.getPreviousPageItem();
    }
    
    @Override
    public void redraw() {
        this.scheme.apply(this);
        final List<Integer> slots = new ArrayList<Integer>(this.itemSlots);
        final List<List<Item>> pages = Lists.partition((List)this.content, slots.size());
        if (this.page < 1) {
            this.page = 1;
        }
        else if (this.page > pages.size()) {
            this.page = Math.max(1, pages.size());
        }
        final List<Item> page = pages.isEmpty() ? new ArrayList<Item>() : pages.get(this.page - 1);
        if (this.page == 1) {
            final Slot slot = this.getSlot(this.previousPageSlot);
            slot.clearBindings();
            if (slot.hasItem() && slot.getItem().getType() == this.previousPageItem.apply(PageInfo.create(0, 0)).getType()) {
                slot.clearItem();
            }
        }
        else {
            this.setItem(this.previousPageSlot, ItemStackBuilder.of(this.previousPageItem.apply(PageInfo.create(this.page, pages.size()))).build(() -> {
                --this.page;
                this.redraw();
                return;
            }));
        }
        if (this.page >= pages.size()) {
            final Slot slot = this.getSlot(this.nextPageSlot);
            slot.clearBindings();
            if (slot.hasItem() && slot.getItem().getType() == this.nextPageItem.apply(PageInfo.create(0, 0)).getType()) {
                slot.clearItem();
            }
        }
        else {
            this.setItem(this.nextPageSlot, ItemStackBuilder.of(this.nextPageItem.apply(PageInfo.create(this.page, pages.size()))).build(() -> {
                ++this.page;
                this.redraw();
                return;
            }));
        }
        if (!this.isFirstDraw()) {
            slots.forEach(this::removeItem);
        }
        for (final Item item : page) {
            final int index = slots.remove(0);
            this.setItem(index, item);
        }
    }
    
    public void updateContent(final List<Item> content) {
        this.content = (List<Item>)ImmutableList.copyOf((Collection)content);
    }
}
