// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.menu.paginated;

import me.lucko.helper.menu.scheme.StandardSchemeMappings;
import me.lucko.helper.item.ItemStackBuilder;
import org.bukkit.Material;
import me.lucko.helper.menu.Item;
import org.bukkit.entity.Player;
import java.util.Objects;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import org.bukkit.inventory.ItemStack;
import java.util.function.Function;
import me.lucko.helper.menu.scheme.MenuScheme;
import java.util.List;
import me.lucko.helper.utils.annotation.NonnullByDefault;

@NonnullByDefault
public class PaginatedGuiBuilder
{
    public static final int DEFAULT_LINES = 6;
    public static final int DEFAULT_NEXT_PAGE_SLOT;
    public static final int DEFAULT_PREVIOUS_PAGE_SLOT;
    public static final List<Integer> DEFAULT_ITEM_SLOTS;
    public static final MenuScheme DEFAULT_SCHEME;
    public static final Function<PageInfo, ItemStack> DEFAULT_NEXT_PAGE_ITEM;
    public static final Function<PageInfo, ItemStack> DEFAULT_PREVIOUS_PAGE_ITEM;
    private int lines;
    private String title;
    private List<Integer> itemSlots;
    private int nextPageSlot;
    private int previousPageSlot;
    private MenuScheme scheme;
    private Function<PageInfo, ItemStack> nextPageItem;
    private Function<PageInfo, ItemStack> previousPageItem;
    
    public static PaginatedGuiBuilder create() {
        return new PaginatedGuiBuilder();
    }
    
    private PaginatedGuiBuilder() {
        this.lines = 6;
        this.itemSlots = PaginatedGuiBuilder.DEFAULT_ITEM_SLOTS;
        this.nextPageSlot = PaginatedGuiBuilder.DEFAULT_NEXT_PAGE_SLOT;
        this.previousPageSlot = PaginatedGuiBuilder.DEFAULT_PREVIOUS_PAGE_SLOT;
        this.scheme = PaginatedGuiBuilder.DEFAULT_SCHEME;
        this.nextPageItem = PaginatedGuiBuilder.DEFAULT_NEXT_PAGE_ITEM;
        this.previousPageItem = PaginatedGuiBuilder.DEFAULT_PREVIOUS_PAGE_ITEM;
    }
    
    public PaginatedGuiBuilder copy() {
        final PaginatedGuiBuilder copy = new PaginatedGuiBuilder();
        copy.lines = this.lines;
        copy.title = this.title;
        copy.itemSlots = this.itemSlots;
        copy.nextPageSlot = this.nextPageSlot;
        copy.previousPageSlot = this.previousPageSlot;
        copy.scheme = this.scheme.copy();
        copy.nextPageItem = this.nextPageItem;
        copy.previousPageItem = this.previousPageItem;
        return copy;
    }
    
    public PaginatedGuiBuilder lines(final int lines) {
        this.lines = lines;
        return this;
    }
    
    public PaginatedGuiBuilder title(final String title) {
        this.title = title;
        return this;
    }
    
    public PaginatedGuiBuilder itemSlots(final List<Integer> itemSlots) {
        this.itemSlots = (List<Integer>)ImmutableList.copyOf((Collection)itemSlots);
        return this;
    }
    
    public PaginatedGuiBuilder nextPageSlot(final int nextPageSlot) {
        this.nextPageSlot = nextPageSlot;
        return this;
    }
    
    public PaginatedGuiBuilder previousPageSlot(final int previousPageSlot) {
        this.previousPageSlot = previousPageSlot;
        return this;
    }
    
    public PaginatedGuiBuilder scheme(final MenuScheme scheme) {
        this.scheme = Objects.requireNonNull(scheme, "scheme");
        return this;
    }
    
    public PaginatedGuiBuilder nextPageItem(final Function<PageInfo, ItemStack> nextPageItem) {
        this.nextPageItem = Objects.requireNonNull(nextPageItem, "nextPageItem");
        return this;
    }
    
    public PaginatedGuiBuilder previousPageItem(final Function<PageInfo, ItemStack> previousPageItem) {
        this.previousPageItem = Objects.requireNonNull(previousPageItem, "previousPageItem");
        return this;
    }
    
    public int getLines() {
        return this.lines;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public List<Integer> getItemSlots() {
        return this.itemSlots;
    }
    
    public int getNextPageSlot() {
        return this.nextPageSlot;
    }
    
    public int getPreviousPageSlot() {
        return this.previousPageSlot;
    }
    
    public MenuScheme getScheme() {
        return this.scheme;
    }
    
    public Function<PageInfo, ItemStack> getNextPageItem() {
        return this.nextPageItem;
    }
    
    public Function<PageInfo, ItemStack> getPreviousPageItem() {
        return this.previousPageItem;
    }
    
    public PaginatedGui build(final Player player, final Function<PaginatedGui, List<Item>> content) {
        Objects.requireNonNull(player, "player");
        Objects.requireNonNull(content, "content");
        Objects.requireNonNull(this.lines, "lines");
        Objects.requireNonNull(this.title, "title");
        Objects.requireNonNull(this.itemSlots, "itemSlots");
        Objects.requireNonNull(this.nextPageSlot, "nextPageSlot");
        Objects.requireNonNull(this.previousPageSlot, "previousPageSlot");
        Objects.requireNonNull(this.scheme, "scheme");
        Objects.requireNonNull(this.nextPageItem, "nextPageItem");
        Objects.requireNonNull(this.previousPageItem, "previousPageItem");
        return new PaginatedGui(content, player, this);
    }
    
    static {
        DEFAULT_NEXT_PAGE_SLOT = new MenuScheme().maskEmpty(5).mask("000000010").getMaskedIndexes().get(0);
        DEFAULT_PREVIOUS_PAGE_SLOT = new MenuScheme().maskEmpty(5).mask("010000000").getMaskedIndexes().get(0);
        DEFAULT_ITEM_SLOTS = (List)new MenuScheme().mask("011111110").mask("011111110").mask("011111110").mask("011111110").mask("011111110").getMaskedIndexesImmutable();
        DEFAULT_SCHEME = new MenuScheme(StandardSchemeMappings.STAINED_GLASS).mask("100000001").mask("100000001").mask("100000001").mask("100000001").mask("100000001").mask("100000001").scheme(3, 3).scheme(3, 3).scheme(3, 3).scheme(3, 3).scheme(3, 3).scheme(3, 3);
        DEFAULT_NEXT_PAGE_ITEM = (pageInfo -> ItemStackBuilder.of(Material.ARROW).name("&b&m--&b>").lore("&fSwitch to the next page.").lore("").lore("&7Currently viewing page &b" + pageInfo.getCurrent() + "&7/&b" + pageInfo.getSize()).build());
        DEFAULT_PREVIOUS_PAGE_ITEM = (pageInfo -> ItemStackBuilder.of(Material.ARROW).name("&b<&b&m--").lore("&fSwitch to the previous page.").lore("").lore("&7Currently viewing page &b" + pageInfo.getCurrent() + "&7/&b" + pageInfo.getSize()).build());
    }
}
