// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api;

import org.bukkit.event.inventory.ClickType;
import java.util.logging.Level;
import java.util.Iterator;
import ru.boomearo.menuinv.api.frames.PagedIconsImpl;
import ru.boomearo.menuinv.api.icon.ItemIconImpl;
import java.util.HashMap;
import ru.boomearo.menuinv.api.session.InventorySession;
import org.bukkit.entity.Player;
import java.util.List;
import ru.boomearo.menuinv.api.frames.PagedElementBuilderUpdatable;
import ru.boomearo.menuinv.api.frames.Frame;
import ru.boomearo.menuinv.api.frames.PagedElementBuilder;
import ru.boomearo.menuinv.api.icon.ElementBuilderUpdatable;
import ru.boomearo.menuinv.api.icon.ElementBuilder;
import com.google.common.base.Preconditions;
import ru.boomearo.menuinv.api.icon.IconHandlerFactory;
import ru.boomearo.menuinv.api.frames.FramedIconsTemplate;
import ru.boomearo.menuinv.api.icon.ItemIconTemplate;
import java.util.Map;
import ru.boomearo.menuinv.api.icon.BottomInventoryClickHandler;
import ru.boomearo.menuinv.api.icon.UpdateExceptionHandler;
import ru.boomearo.menuinv.api.icon.ClickExceptionHandler;
import org.bukkit.plugin.Plugin;

public class TemplatePageImpl implements TemplatePage
{
    private final Plugin plugin;
    private final String name;
    private final PluginTemplatePagesImpl pluginTemplatePages;
    private MenuType menuType;
    private InventoryTitleHandler inventoryTitleHandler;
    private InventoryReopenHandler inventoryReopenHandler;
    private ClickExceptionHandler clickExceptionHandler;
    private UpdateExceptionHandler updateExceptionHandler;
    private InventoryCloseHandler inventoryCloseHandler;
    private Delayable<InventoryPage> globalUpdateDelay;
    private BottomInventoryClickHandler bottomInventoryClickHandler;
    private StructureHolder[] structure;
    private final Map<Integer, ItemIconTemplate> itemIcons;
    private final Map<String, FramedIconsTemplate> pagedItems;
    private IconHandlerFactory background;
    
    @Override
    public MenuType getMenuType() {
        return this.menuType;
    }
    
    @Override
    public TemplatePage setMenuType(final MenuType type) {
        Preconditions.checkArgument(type != null, (Object)"type is null!");
        this.menuType = type;
        return this;
    }
    
    @Override
    public InventoryTitleHandler getInventoryTitle() {
        return this.inventoryTitleHandler;
    }
    
    @Override
    public TemplatePage setInventoryTitle(final InventoryTitleHandler inventoryTitleHandler) {
        Preconditions.checkArgument(inventoryTitleHandler != null, (Object)"inventoryCreationHandler is null!");
        this.inventoryTitleHandler = inventoryTitleHandler;
        return this;
    }
    
    @Override
    public InventoryReopenHandler getInventoryReopen() {
        return this.inventoryReopenHandler;
    }
    
    @Override
    public TemplatePage setInventoryReopen(final InventoryReopenHandler inventoryReopenHandler) {
        Preconditions.checkArgument(inventoryReopenHandler != null, (Object)"inventoryReopenHandler is null!");
        this.inventoryReopenHandler = inventoryReopenHandler;
        return this;
    }
    
    @Override
    public UpdateExceptionHandler getUpdateExceptionHandler() {
        return this.updateExceptionHandler;
    }
    
    @Override
    public TemplatePage setUpdateExceptionHandler(final UpdateExceptionHandler updateExceptionHandler) {
        Preconditions.checkArgument(updateExceptionHandler != null, (Object)"updateExceptionHandler is null!");
        this.updateExceptionHandler = updateExceptionHandler;
        return this;
    }
    
    @Override
    public InventoryCloseHandler getInventoryCloseHandler() {
        return this.inventoryCloseHandler;
    }
    
    @Override
    public TemplatePage setInventoryCloseHandler(final InventoryCloseHandler inventoryCloseHandler) {
        Preconditions.checkArgument(inventoryCloseHandler != null, (Object)"inventoryCloseHandler is null!");
        this.inventoryCloseHandler = inventoryCloseHandler;
        return this;
    }
    
    @Override
    public Delayable<InventoryPage> getGlobalUpdateDelay() {
        return this.globalUpdateDelay;
    }
    
    @Override
    public TemplatePage setGlobalUpdateDelay(final Delayable<InventoryPage> globalUpdateDelay) {
        Preconditions.checkArgument(globalUpdateDelay != null, (Object)"globalUpdateDelay is null!");
        this.globalUpdateDelay = globalUpdateDelay;
        return this;
    }
    
    @Override
    public ClickExceptionHandler getClickExceptionHandler() {
        return this.clickExceptionHandler;
    }
    
    @Override
    public TemplatePage setClickExceptionHandler(final ClickExceptionHandler clickExceptionHandler) {
        Preconditions.checkArgument(clickExceptionHandler != null, (Object)"clickExceptionHandle is null!");
        this.clickExceptionHandler = clickExceptionHandler;
        return this;
    }
    
    @Override
    public TemplatePage setBottomInventoryClickHandler(final BottomInventoryClickHandler bottomInventoryClickHandler) {
        Preconditions.checkArgument(bottomInventoryClickHandler != null, (Object)"bottomInventoryClickHandler is null!");
        this.bottomInventoryClickHandler = bottomInventoryClickHandler;
        return this;
    }
    
    @Override
    public TemplatePage setIcon(final int slot, final ElementBuilder elementBuilder) {
        Preconditions.checkArgument(elementBuilder != null, (Object)"elementBuilder is null!");
        final ItemIconTemplate tmp = this.itemIcons.get(slot);
        if (tmp != null) {
            throw new IllegalStateException("Button on slot '" + slot + "' already added!");
        }
        this.addItem(new ItemIconTemplate(slot, elementBuilder.build()));
        return this;
    }
    
    @Override
    public TemplatePage setImmutableIcon(final int slot, final ElementBuilder elementBuilder) {
        if (elementBuilder instanceof ElementBuilderUpdatable) {
            final ElementBuilderUpdatable<?> elementBuilderUpdatable = (ElementBuilderUpdatable<?>)elementBuilder;
            elementBuilderUpdatable.setUpdateDelay(new InfinityUpdateDelay<InventoryPage>(true));
        }
        return this.setIcon(slot, elementBuilder);
    }
    
    @Override
    public TemplatePage setPagedIcons(final String name, final InventoryLocation first, final int width, final int height, final PagedElementBuilder pagedIconsBuilder) {
        Preconditions.checkArgument(name != null, (Object)"name is null!");
        Preconditions.checkArgument(first != null, (Object)"first is null!");
        Preconditions.checkArgument(pagedIconsBuilder != null, (Object)"pagedItemsBuilder is null!");
        final FramedIconsTemplate tli = new FramedIconsTemplate(name, first, width, height, pagedIconsBuilder.build(), pagedIconsBuilder.getFrameIterationHandler(), pagedIconsBuilder.getCacheHandler());
        this.checkPagedItemsBorder(tli);
        this.pagedItems.put(name, tli);
        return this;
    }
    
    @Override
    public TemplatePage setPagedIcons(final String name, final InventoryLocation first, final InventoryLocation second, final PagedElementBuilder pagedIconsBuilder) {
        Preconditions.checkArgument(name != null, (Object)"name is null!");
        Preconditions.checkArgument(first != null, (Object)"first is null!");
        Preconditions.checkArgument(second != null, (Object)"second is null!");
        Preconditions.checkArgument(pagedIconsBuilder != null, (Object)"pagedItemsBuilder is null!");
        final FramedIconsTemplate tli = new FramedIconsTemplate(name, first, second, pagedIconsBuilder.build(), pagedIconsBuilder.getFrameIterationHandler(), pagedIconsBuilder.getCacheHandler());
        this.checkPagedItemsBorder(tli);
        this.pagedItems.put(name, tli);
        return this;
    }
    
    @Override
    public TemplatePage setPagedIconsIngredients(final String name, final char first, final char second, final PagedElementBuilder pagedIconsBuilder) {
        Preconditions.checkArgument(this.structure != null, (Object)"structure is not set!");
        InventoryLocation firstLocation = InventoryLocation.of(0, 0);
        InventoryLocation secondLocation = InventoryLocation.of(0, 0);
        for (final StructureHolder holder : this.structure) {
            if (holder.getValue() == first) {
                firstLocation = InventoryLocation.of(holder.getX(), holder.getZ());
            }
            if (holder.getValue() == second) {
                secondLocation = InventoryLocation.of(holder.getX() + 1, holder.getZ() + 1);
            }
        }
        return this.setPagedIcons(name, firstLocation, secondLocation, pagedIconsBuilder);
    }
    
    @Override
    public TemplatePage setImmutablePagedIcons(final String name, final InventoryLocation first, final int width, final int height, final PagedElementBuilder pagedIconsBuilder) {
        if (pagedIconsBuilder instanceof PagedElementBuilderUpdatable) {
            final PagedElementBuilderUpdatable<?> elementBuilderUpdatable = (PagedElementBuilderUpdatable<?>)pagedIconsBuilder;
            elementBuilderUpdatable.setUpdateDelay(new InfinityUpdateDelay<InventoryPage>(true));
        }
        pagedIconsBuilder.setCacheHandler(new InfinityUpdateDelay<InventoryPage>(true));
        return this.setPagedIcons(name, first, width, height, pagedIconsBuilder);
    }
    
    @Override
    public TemplatePage setImmutablePagedIcons(final String name, final InventoryLocation first, final InventoryLocation second, final PagedElementBuilder pagedIconsBuilder) {
        if (pagedIconsBuilder instanceof PagedElementBuilderUpdatable) {
            final PagedElementBuilderUpdatable<?> elementBuilderUpdatable = (PagedElementBuilderUpdatable<?>)pagedIconsBuilder;
            elementBuilderUpdatable.setUpdateDelay(new InfinityUpdateDelay<InventoryPage>(true));
        }
        pagedIconsBuilder.setCacheHandler(new InfinityUpdateDelay<InventoryPage>(true));
        return this.setPagedIcons(name, first, second, pagedIconsBuilder);
    }
    
    @Override
    public TemplatePage setImmutablePagedIconsIngredients(final String name, final char first, final char second, final PagedElementBuilder pagedIconsBuilder) {
        if (pagedIconsBuilder instanceof PagedElementBuilderUpdatable) {
            final PagedElementBuilderUpdatable<?> elementBuilderUpdatable = (PagedElementBuilderUpdatable<?>)pagedIconsBuilder;
            elementBuilderUpdatable.setUpdateDelay(new InfinityUpdateDelay<InventoryPage>(true));
        }
        pagedIconsBuilder.setCacheHandler(new InfinityUpdateDelay<InventoryPage>(true));
        return this.setPagedIconsIngredients(name, first, second, pagedIconsBuilder);
    }
    
    private void checkPagedItemsBorder(final Frame frame) {
        if (frame.getFirst().getX() < 0 || frame.getFirst().getZ() < 0) {
            throw new IllegalStateException("Paged items with name '" + frame.getName() + "' went out of the area having a negative value of coordinates. (x: " + frame.getFirst().getX() + " z: " + frame.getFirst().getZ() + ")");
        }
        if (frame.getFirst().getX() + frame.getWidth() > this.menuType.getWidth()) {
            throw new IllegalStateException("Paged items with name '" + frame.getName() + "' went beyond the maximum area size (x: " + (frame.getFirst().getX() + frame.getWidth()) + " > width: " + this.menuType.getWidth() + ")");
        }
        if (frame.getFirst().getZ() + frame.getHeight() > this.menuType.getHeight()) {
            throw new IllegalStateException("Paged items with name '" + frame.getName() + "' went beyond the maximum area size (z: " + (frame.getFirst().getZ() + frame.getHeight()) + " > height: " + this.menuType.getHeight() + ")");
        }
    }
    
    @Override
    public TemplatePage setBackground(final ElementBuilder elementBuilder) {
        Preconditions.checkArgument(elementBuilder != null, (Object)"elementBuilder is null!");
        this.background = elementBuilder.build();
        return this;
    }
    
    @Override
    public TemplatePage setImmutableBackground(final ElementBuilder elementBuilder) {
        if (elementBuilder instanceof ElementBuilderUpdatable) {
            final ElementBuilderUpdatable<?> elementBuilderUpdatable = (ElementBuilderUpdatable<?>)elementBuilder;
            elementBuilderUpdatable.setUpdateDelay(new InfinityUpdateDelay<InventoryPage>(true));
        }
        return this.setBackground(elementBuilder);
    }
    
    @Override
    public TemplatePage setStructure(String... value) {
        value = removeEmptyChars(value);
        final int height = value.length;
        if (height > this.menuType.getHeight()) {
            throw new IllegalStateException("Structure height is more than " + this.menuType.getHeight());
        }
        int width = 0;
        final StringBuilder sb = new StringBuilder();
        for (final String data : value) {
            if (data.length() > this.menuType.getWidth()) {
                throw new IllegalStateException("Structure width is more than " + this.menuType.getWidth());
            }
            width = data.length();
            sb.append(data);
        }
        final String readyValue = sb.toString();
        this.structure = new StructureHolder[width * height];
        for (int i = 0; i < this.structure.length; ++i) {
            final char c = readyValue.charAt(i);
            final int x = i % width;
            final int z = i / width;
            this.structure[i] = new StructureHolder(i, x, z, c);
        }
        return this;
    }
    
    @Override
    public TemplatePage setStructure(final List<String> value) {
        return this.setStructure((String[])value.toArray(new String[0]));
    }
    
    @Override
    public TemplatePage setIngredient(final char value, final ElementBuilder elementBuilder) {
        for (final StructureHolder holder : this.structure) {
            if (holder.getValue() == value) {
                holder.setElementBuilder(elementBuilder);
            }
        }
        return this;
    }
    
    @Override
    public TemplatePage setImmutableIngredient(final char value, final ElementBuilder elementBuilder) {
        if (elementBuilder instanceof ElementBuilderUpdatable) {
            final ElementBuilderUpdatable<?> elementBuilderUpdatable = (ElementBuilderUpdatable<?>)elementBuilder;
            elementBuilderUpdatable.setUpdateDelay(new InfinityUpdateDelay<InventoryPage>(true));
        }
        return this.setIngredient(value, elementBuilder);
    }
    
    private void addItem(final ItemIconTemplate icon) {
        final int slot = icon.getSlot();
        if (slot < 0) {
            throw new IllegalStateException("Button on slot '" + icon.getSlot() + "' is outside 0! (slot: " + slot + ")");
        }
        final int maxSlot = this.menuType.getSize() - 1;
        if (slot > maxSlot) {
            throw new IllegalStateException("Button on slot '" + icon.getSlot() + "' is more than possible! (slot: " + slot + "/" + maxSlot + ")");
        }
        this.itemIcons.put(icon.getSlot(), icon);
    }
    
    public InventoryPageImpl createNewInventoryPage(final Player player, final InventorySession session) {
        final Map<Integer, ItemIconImpl> itemIconsActive = new HashMap<Integer, ItemIconImpl>();
        if (this.structure != null) {
            for (final StructureHolder holder : this.structure) {
                final ElementBuilder elementBuilder = holder.getElementBuilder();
                if (elementBuilder != null) {
                    itemIconsActive.put(holder.getSlot(), new ItemIconImpl(holder.getSlot(), elementBuilder.build().create()));
                }
            }
        }
        for (final ItemIconTemplate tii : this.itemIcons.values()) {
            itemIconsActive.put(tii.getSlot(), new ItemIconImpl(tii.getSlot(), tii.getFactory().create()));
        }
        final Map<String, PagedIconsImpl> pagedIconsActive = new HashMap<String, PagedIconsImpl>();
        for (final FramedIconsTemplate tli : this.pagedItems.values()) {
            pagedIconsActive.put(tli.getName(), new PagedIconsImpl(tli.getName(), tli.getFirst(), tli.getSecond(), tli.getIconsFactory().create(), tli.getIterationHandler(), tli.getCacheHandler()));
        }
        return new InventoryPageImpl(this.plugin, this.name, this.menuType, itemIconsActive, pagedIconsActive, this.inventoryTitleHandler, this.inventoryReopenHandler, this.clickExceptionHandler, this.updateExceptionHandler, this.inventoryCloseHandler, this.globalUpdateDelay, this.bottomInventoryClickHandler, this.background, player, session, this);
    }
    
    private static String[] removeEmptyChars(final String[] value) {
        final String[] newValue = new String[value.length];
        for (int i = 0; i < newValue.length; ++i) {
            newValue[i] = value[i].replace(" ", "");
        }
        return newValue;
    }
    
    public TemplatePageImpl(final Plugin plugin, final String name, final PluginTemplatePagesImpl pluginTemplatePages) {
        this.menuType = MenuType.CHEST_9X6;
        this.inventoryTitleHandler = (inventoryPage -> "Default page");
        this.inventoryReopenHandler = ((inventoryPage, force) -> false);
        this.clickExceptionHandler = ((inventoryPage, player, clickType, exception) -> {
            inventoryPage.close(true);
            inventoryPage.getTemplatePage().getPluginTemplatePages().getPlugin().getLogger().log(Level.SEVERE, "Exception on icon click. Player: " + player.getName() + ". ClickType: " + clickType + ". Closing menu now.", exception);
            return;
        });
        this.updateExceptionHandler = ((inventoryPage, player, exception) -> {
            inventoryPage.close(true);
            inventoryPage.getTemplatePage().getPluginTemplatePages().getPlugin().getLogger().log(Level.SEVERE, "Exception on icon update. Player: " + player.getName() + ". Closing menu now.", exception);
            return;
        });
        this.inventoryCloseHandler = ((inventoryPage, player) -> {});
        this.globalUpdateDelay = new DefaultUpdateDelay<InventoryPage>();
        this.bottomInventoryClickHandler = ((inventoryPage, player, slot, clickType) -> true);
        this.structure = null;
        this.itemIcons = new HashMap<Integer, ItemIconTemplate>();
        this.pagedItems = new HashMap<String, FramedIconsTemplate>();
        this.background = null;
        this.plugin = plugin;
        this.name = name;
        this.pluginTemplatePages = pluginTemplatePages;
    }
    
    public Plugin getPlugin() {
        return this.plugin;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public PluginTemplatePagesImpl getPluginTemplatePages() {
        return this.pluginTemplatePages;
    }
    
    public InventoryTitleHandler getInventoryTitleHandler() {
        return this.inventoryTitleHandler;
    }
    
    public InventoryReopenHandler getInventoryReopenHandler() {
        return this.inventoryReopenHandler;
    }
    
    public BottomInventoryClickHandler getBottomInventoryClickHandler() {
        return this.bottomInventoryClickHandler;
    }
    
    public StructureHolder[] getStructure() {
        return this.structure;
    }
    
    public Map<Integer, ItemIconTemplate> getItemIcons() {
        return this.itemIcons;
    }
    
    public Map<String, FramedIconsTemplate> getPagedItems() {
        return this.pagedItems;
    }
    
    public IconHandlerFactory getBackground() {
        return this.background;
    }
    
    private static class StructureHolder
    {
        private final int slot;
        private final int x;
        private final int z;
        private final char value;
        private ElementBuilder elementBuilder;
        
        public int getSlot() {
            return this.slot;
        }
        
        public int getX() {
            return this.x;
        }
        
        public int getZ() {
            return this.z;
        }
        
        public char getValue() {
            return this.value;
        }
        
        public ElementBuilder getElementBuilder() {
            return this.elementBuilder;
        }
        
        public void setElementBuilder(final ElementBuilder elementBuilder) {
            this.elementBuilder = elementBuilder;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof StructureHolder)) {
                return false;
            }
            final StructureHolder other = (StructureHolder)o;
            if (!other.canEqual(this)) {
                return false;
            }
            if (this.getSlot() != other.getSlot()) {
                return false;
            }
            if (this.getX() != other.getX()) {
                return false;
            }
            if (this.getZ() != other.getZ()) {
                return false;
            }
            if (this.getValue() != other.getValue()) {
                return false;
            }
            final Object this$elementBuilder = this.getElementBuilder();
            final Object other$elementBuilder = other.getElementBuilder();
            if (this$elementBuilder == null) {
                if (other$elementBuilder == null) {
                    return true;
                }
            }
            else if (this$elementBuilder.equals(other$elementBuilder)) {
                return true;
            }
            return false;
        }
        
        protected boolean canEqual(final Object other) {
            return other instanceof StructureHolder;
        }
        
        @Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            result = result * 59 + this.getSlot();
            result = result * 59 + this.getX();
            result = result * 59 + this.getZ();
            result = result * 59 + this.getValue();
            final Object $elementBuilder = this.getElementBuilder();
            result = result * 59 + (($elementBuilder == null) ? 43 : $elementBuilder.hashCode());
            return result;
        }
        
        @Override
        public String toString() {
            return "TemplatePageImpl.StructureHolder(slot=" + this.getSlot() + ", x=" + this.getX() + ", z=" + this.getZ() + ", value=" + this.getValue() + ", elementBuilder=" + this.getElementBuilder() + ")";
        }
        
        public StructureHolder(final int slot, final int x, final int z, final char value) {
            this.slot = slot;
            this.x = x;
            this.z = z;
            this.value = value;
        }
    }
}
