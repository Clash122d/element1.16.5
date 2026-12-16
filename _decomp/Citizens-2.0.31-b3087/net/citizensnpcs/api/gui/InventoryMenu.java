// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.gui;

import java.lang.reflect.Method;
import java.lang.reflect.Field;
import java.lang.reflect.AccessibleObject;
import java.util.Arrays;
import java.lang.annotation.Annotation;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodHandle;
import java.util.WeakHashMap;
import java.lang.reflect.Constructor;
import org.bukkit.event.Event;
import java.util.function.Consumer;
import org.bukkit.inventory.InventoryHolder;
import net.citizensnpcs.api.util.Messaging;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.Inventory;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.entity.HumanEntity;
import java.util.Iterator;
import org.bukkit.event.HandlerList;
import org.bukkit.event.inventory.InventoryAction;
import com.google.common.collect.Maps;
import com.google.common.collect.Queues;
import com.google.common.collect.Lists;
import java.util.Map;
import org.bukkit.inventory.InventoryView;
import java.util.Collection;
import java.util.Deque;
import java.util.List;
import org.bukkit.event.Listener;

public class InventoryMenu implements Listener, Runnable
{
    private final List<Runnable> closeCallbacks;
    private boolean closingViews;
    private boolean delayViewerChanges;
    private PageContext page;
    private int pickupAmount;
    private final Deque<PageContext> stack;
    private boolean transitioning;
    private Collection<InventoryView> views;
    private static Map<Class<? extends InventoryMenuPage>, InventoryMenuInfo> CACHED_INFOS;
    
    public InventoryMenu(final InventoryMenuInfo info, final InventoryMenuPage instance) {
        this.closeCallbacks = Lists.newArrayList();
        this.pickupAmount = -1;
        this.stack = Queues.newArrayDeque();
        this.views = Lists.newArrayList();
        this.transition(info, instance, Maps.newHashMap());
    }
    
    private InventoryMenu(final InventoryMenuInfo info, final Map<String, Object> context) {
        this.closeCallbacks = Lists.newArrayList();
        this.pickupAmount = -1;
        this.stack = Queues.newArrayDeque();
        this.views = Lists.newArrayList();
        this.transition(info, info.createInstance(), context);
    }
    
    private boolean acceptFilter(final InventoryAction needle, final InventoryAction[] haystack) {
        for (final InventoryAction type : haystack) {
            if (needle == type) {
                return true;
            }
        }
        return haystack.length == 0;
    }
    
    private void addCloseCallback(final Runnable run) {
        this.closeCallbacks.add(run);
    }
    
    public void close() {
        HandlerList.unregisterAll((Listener)this);
        this.closingViews = true;
        this.runViewerModifier(() -> {
            this.views.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final InventoryView view = iterator.next();
                if (this.page != null) {
                    this.page.page.onClose(view.getPlayer());
                }
                view.close();
            }
            this.views.clear();
            this.closingViews = false;
        });
    }
    
    public void close(final HumanEntity entity) {
        this.closingViews = true;
        this.runViewerModifier(() -> {
            final Iterator<InventoryView> itr = this.views.iterator();
            while (itr.hasNext()) {
                final InventoryView view = itr.next();
                if (view.getPlayer() == entity) {
                    view.close();
                    itr.remove();
                }
            }
            this.closingViews = false;
        });
    }
    
    private InventoryMenuSlot createSlot(final int pos, final MenuSlot slotInfo) {
        final InventoryMenuSlot slot = this.page.ctx.getSlot(pos);
        slot.initialise(slotInfo);
        return slot;
    }
    
    private InventoryMenuTransition createTransition(final int pos, final MenuTransition transitionInfo) {
        final InventoryMenuSlot slot = this.page.ctx.getSlot(pos);
        final InventoryMenuTransition transition = new InventoryMenuTransition(slot, transitionInfo.value());
        return transition;
    }
    
    private int getInventorySize(final InventoryType type, final int[] dim) {
        switch (type) {
            case CHEST: {
                int size = dim[0] * dim[1];
                if (size % 9 != 0) {
                    size += 9 - size % 9;
                }
                dim[0] = Math.min(54, size) / 9;
                dim[1] = 9;
                return Math.max(9, Math.min(54, size));
            }
            case ANVIL:
            case BLAST_FURNACE:
            case CARTOGRAPHY:
            case FURNACE:
            case GRINDSTONE:
            case SMITHING:
            case SMOKER: {
                dim[0] = 0;
                return dim[1] = 3;
            }
            case BARREL:
            case ENDER_CHEST:
            case SHULKER_BOX: {
                dim[0] = 3;
                dim[1] = 9;
                return 27;
            }
            case BEACON:
            case LECTERN: {
                dim[0] = 0;
                return dim[1] = 1;
            }
            case BREWING:
            case HOPPER: {
                dim[0] = 0;
                return dim[1] = 5;
            }
            case DISPENSER:
            case DROPPER: {
                dim[0] = 0;
                return dim[1] = 9;
            }
            case ENCHANTING:
            case STONECUTTER: {
                dim[0] = 0;
                return dim[1] = 2;
            }
            case LOOM: {
                dim[0] = 0;
                return dim[1] = 4;
            }
            case PLAYER: {
                dim[0] = 4;
                dim[1] = 9;
                return 41;
            }
            case WORKBENCH: {
                dim[0] = 0;
                return dim[1] = 10;
            }
            default: {
                throw new UnsupportedOperationException();
            }
        }
    }
    
    private void handleClick(final InventoryClickEvent event) {
        final Inventory clicked = (event.getClickedInventory() != null) ? event.getClickedInventory() : event.getInventory();
        if (event.getAction() == InventoryAction.MOVE_TO_OTHER_INVENTORY) {
            if (!this.views.stream().anyMatch(v -> event.getWhoClicked().equals(v.getPlayer()))) {
                return;
            }
            event.setCancelled(true);
            final Inventory dest = (Inventory)((event.getInventory() == event.getClickedInventory()) ? event.getWhoClicked().getInventory() : this.page.ctx.getInventory());
            final boolean toNPC = dest == this.page.ctx.getInventory();
            this.handleShiftClick(event, dest, toNPC);
        }
        else {
            if (!this.isOurInventory(clicked)) {
                return;
            }
            switch (event.getAction()) {
                case COLLECT_TO_CURSOR: {
                    event.setCancelled(true);
                }
                case UNKNOWN:
                case DROP_ONE_CURSOR:
                case DROP_ALL_CURSOR: {
                    return;
                }
                default: {
                    if (event.getSlot() < 0) {
                        return;
                    }
                    final InventoryMenuSlot slot = this.page.ctx.getSlot(event.getSlot());
                    final CitizensInventoryClickEvent ev = new CitizensInventoryClickEvent(event, this.pickupAmount);
                    final PageContext pg = this.page;
                    slot.onClick(ev);
                    this.pickupAmount = -1;
                    pg.page.onClick(slot, event);
                    if (pg != this.page) {
                        event.setCancelled(true);
                    }
                    if (event.isCancelled()) {
                        return;
                    }
                    for (final InventoryMenuTransition transition : this.page.transitions) {
                        final Class<? extends InventoryMenuPage> next = transition.accept(slot);
                        if (next != null) {
                            event.setCancelled(true);
                            this.transition(next);
                            break;
                        }
                    }
                }
            }
        }
    }
    
    private void handleShiftClick(final InventoryClickEvent event, final Inventory dest, final boolean toNPC) {
        if (event.getCurrentItem() == null) {
            return;
        }
        int amount = event.getCurrentItem().getAmount();
        final ItemStack merging = new ItemStack(event.getCurrentItem().clone());
        final ItemStack[] contents = dest.getContents();
        final PageContext pg = this.page;
        for (int i = 0; i < contents.length; ++i) {
            if (pg != this.page) {
                break;
            }
            if (contents[i] == null || contents[i].getType() == Material.AIR) {
                merging.setAmount(amount);
                if (toNPC) {
                    event.getView().setCursor(merging);
                }
                final InventoryClickEvent e = new InventoryClickEvent(event.getView(), event.getSlotType(), toNPC ? i : event.getRawSlot(), event.getClick(), toNPC ? InventoryAction.PLACE_ALL : InventoryAction.PICKUP_ALL);
                this.onInventoryClick(e);
                if (toNPC) {
                    event.getView().setCursor((ItemStack)null);
                }
                if (!e.isCancelled()) {
                    dest.setItem(i, merging);
                    event.setCurrentItem((ItemStack)null);
                    break;
                }
                if (dest.getItem(i) != null && dest.getItem(i).isSimilar(merging)) {
                    break;
                }
            }
            else if (contents[i].isSimilar(event.getCurrentItem())) {
                final ItemStack stack = contents[i].clone();
                merging.setAmount(Math.min(amount, stack.getType().getMaxStackSize() - stack.getAmount()));
                InventoryAction action;
                if (toNPC) {
                    event.getView().setCursor(merging);
                    action = ((amount - merging.getAmount() <= 0) ? InventoryAction.PLACE_ALL : InventoryAction.PLACE_SOME);
                }
                else {
                    action = ((amount - merging.getAmount() <= 0) ? InventoryAction.PICKUP_ALL : InventoryAction.PICKUP_SOME);
                    this.pickupAmount = merging.getAmount();
                }
                final InventoryClickEvent e2 = new InventoryClickEvent(event.getView(), event.getSlotType(), toNPC ? i : event.getRawSlot(), event.getClick(), action);
                this.onInventoryClick(e2);
                if (toNPC) {
                    event.getView().setCursor((ItemStack)null);
                }
                if (!e2.isCancelled()) {
                    stack.setAmount(stack.getAmount() + merging.getAmount());
                    dest.setItem(i, stack);
                    amount -= merging.getAmount();
                    event.getCurrentItem().setAmount(amount);
                    if (amount <= 0) {
                        break;
                    }
                }
            }
        }
    }
    
    private boolean isOurInventory(final Inventory other) {
        return (other instanceof ForwardingInventory && ((ForwardingInventory)other).getWrapped().equals(this.page.ctx.getInventory())) || other.equals(this.page.ctx.getInventory());
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onInventoryClick(final InventoryClickEvent event) {
        if (this.page == null || this.transitioning || this.closingViews) {
            if (this.transitioning && this.isOurInventory((event.getClickedInventory() != null) ? event.getClickedInventory() : event.getInventory())) {
                event.setCancelled(true);
            }
            return;
        }
        this.delayViewerChanges = true;
        try {
            this.handleClick(event);
        }
        catch (final Exception ex) {
            ex.printStackTrace();
            event.getWhoClicked().closeInventory();
        }
        this.delayViewerChanges = false;
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onInventoryClose(final InventoryCloseEvent event) {
        if (this.page == null || !this.isOurInventory(event.getInventory()) || this.closingViews) {
            return;
        }
        this.delayViewerChanges = true;
        this.transitionBack();
        this.delayViewerChanges = false;
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onInventoryDrag(final InventoryDragEvent event) {
        if (this.page != null && this.isOurInventory(event.getInventory())) {
            event.setCancelled(true);
        }
    }
    
    private InventoryView openInventory(final HumanEntity player, final Inventory inventory, final String title) {
        if (inventory.getType() == InventoryType.ANVIL) {
            return CitizensAPI.getNMSHelper().openAnvilInventory((Player)player, inventory, title);
        }
        return player.openInventory(inventory);
    }
    
    private InventoryMenuPattern parsePattern(final int[] dim, final List<InventoryMenuTransition> transitions, final Bindable<MenuPattern> patternInfo) {
        final String pattern = patternInfo.data.value();
        final Map<Character, MenuSlot> slotMap = Maps.newHashMap();
        for (final MenuSlot slot : patternInfo.data.slots()) {
            slotMap.put(slot.pat(), slot);
        }
        final Map<Character, MenuTransition> transitionMap = Maps.newHashMap();
        for (final MenuTransition transition : patternInfo.data.transitions()) {
            transitionMap.put(transition.pat(), transition);
        }
        final List<InventoryMenuSlot> patternSlots = Lists.newArrayList();
        final List<InventoryMenuTransition> patternTransitions = Lists.newArrayList();
        int row = 0;
        int col = 0;
        for (int i = 0; i < pattern.length(); ++i) {
            final char c = pattern.charAt(i);
            if (c == '\n' || (c == '\\' && i + 1 < pattern.length() && pattern.charAt(i + 1) == 'n')) {
                if (c != '\n') {
                    ++i;
                }
                ++row;
                col = 0;
            }
            else {
                final int[] offset;
                final int[] pos = offset = patternInfo.data.offset();
                final int n = 0;
                offset[n] += row;
                final int[] array = pos;
                final int n2 = 1;
                array[n2] += col;
                final MenuSlot slot2 = slotMap.get(c);
                if (slot2 != null) {
                    patternSlots.add(this.createSlot(this.posToIndex(dim, pos), slot2));
                }
                final MenuTransition transition2 = transitionMap.get(c);
                if (transition2 != null) {
                    final InventoryMenuTransition concreteTransition = this.createTransition(this.posToIndex(dim, pos), transition2);
                    patternTransitions.add(concreteTransition);
                    transitions.add(concreteTransition);
                }
                ++col;
            }
        }
        return new InventoryMenuPattern(patternInfo.data, patternSlots, patternTransitions);
    }
    
    private int posToIndex(final int[] dim, final int[] pos) {
        return pos[0] * dim[1] + pos[1];
    }
    
    public void present(final HumanEntity player) {
        this.views.add(this.openInventory(player, this.page.ctx.getInventory(), this.page.ctx.getTitle()));
    }
    
    public void run() {
        if (this.page == null || this.transitioning) {
            return;
        }
        this.page.page.run();
    }
    
    private void runViewerModifier(final Runnable run) {
        if (this.delayViewerChanges) {
            Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), run);
        }
        else {
            run.run();
        }
    }
    
    public void transition(final Class<? extends InventoryMenuPage> clazz) {
        this.transition(clazz, Maps.newHashMap());
    }
    
    public void transition(final Class<? extends InventoryMenuPage> clazz, final Map<String, Object> context) {
        if (!InventoryMenu.CACHED_INFOS.containsKey(clazz)) {
            cacheInfo(clazz);
        }
        final InventoryMenuInfo info = InventoryMenu.CACHED_INFOS.get(clazz);
        this.transition(info, info.createInstance(), context);
    }
    
    private void transition(final InventoryMenuInfo info, final InventoryMenuPage instance, final Map<String, Object> context) {
        if (this.page != null) {
            for (final Map.Entry<String, Object> entry : this.page.ctx.data().entrySet()) {
                context.putIfAbsent(entry.getKey(), entry.getValue());
            }
            this.page.ctx.data().clear();
            this.stack.addLast(this.page);
        }
        (this.page = new PageContext()).page = instance;
        final int[] dim = info.menuAnnotation.dimensions();
        final String title = Messaging.parseComponents(Messaging.tryTranslate(context.containsKey("title") ? context.get("title") : info.menuAnnotation.title()));
        Inventory inventory = instance.createInventory(title);
        if (inventory == null) {
            final InventoryType type = info.menuAnnotation.type();
            final int size = this.getInventorySize(type, dim);
            if (type == InventoryType.CHEST || type == null) {
                inventory = Bukkit.createInventory((InventoryHolder)null, size, title);
            }
            else {
                inventory = Bukkit.createInventory((InventoryHolder)null, type, title);
            }
        }
        else {
            final InventoryType type = inventory.getType();
            final int size = this.getInventorySize(type, dim);
        }
        final List<InventoryMenuTransition> transitions = Lists.newArrayList();
        final InventoryMenuSlot[] slots = new InventoryMenuSlot[inventory.getSize()];
        this.page.patterns = new InventoryMenuPattern[info.patterns.length];
        this.page.ctx = new MenuContext(this, slots, inventory, title, context);
        for (int i = 0; i < info.slots.length; ++i) {
            final Bindable<MenuSlot> slotInfo = info.slots[i];
            final int pos = this.posToIndex(dim, slotInfo.data.slot());
            final InventoryMenuSlot slot = this.createSlot(pos, slotInfo.data);
            slotInfo.bind(this.page.page, slot);
        }
        for (int i = 0; i < info.transitions.length; ++i) {
            final Bindable<MenuTransition> transitionInfo = info.transitions[i];
            final int pos = this.posToIndex(dim, transitionInfo.data.pos());
            final InventoryMenuTransition transition = this.createTransition(pos, transitionInfo.data);
            transitionInfo.bind(this.page.page, transition);
            transitions.add(transition);
        }
        for (int i = 0; i < info.patterns.length; ++i) {
            final Bindable<MenuPattern> patternInfo = info.patterns[i];
            final InventoryMenuPattern pattern = this.parsePattern(dim, transitions, patternInfo);
            patternInfo.bind(this.page.page, pattern);
            this.page.patterns[i] = pattern;
        }
        this.page.transitions = transitions.toArray(new InventoryMenuTransition[transitions.size()]);
        info.inject(this.page.page, this.page.ctx.data());
        this.page.page.initialise(this.page.ctx);
        for (final Invokable<ClickHandler> invokable : info.clickHandlers) {
            final int idx = this.posToIndex(dim, ((ClickHandler)((Invokable<Object>)invokable).data).slot());
            final InventoryMenuSlot slot2 = this.page.ctx.getSlot(idx);
            slot2.addClickHandler(new Consumer<CitizensInventoryClickEvent>() {
                @Override
                public void accept(final CitizensInventoryClickEvent event) {
                    if (event.getSlot() != idx) {
                        return;
                    }
                    if (InventoryMenu.this.acceptFilter(event.getAction(), invokable.data.filter())) {
                        try {
                            invokable.method.invoke(InventoryMenu.this.page.page, slot2, event);
                        }
                        catch (final Throwable e) {
                            e.printStackTrace();
                        }
                        return;
                    }
                    event.setCancelled(true);
                    event.setResult(Event.Result.DENY);
                }
            });
        }
        this.transitionViewersToInventory(inventory);
    }
    
    public void transition(final InventoryMenuPage instance) {
        this.transition(instance, Maps.newHashMap());
    }
    
    public void transition(final InventoryMenuPage instance, final Map<String, Object> context) {
        final Class<? extends InventoryMenuPage> clazz = instance.getClass();
        if (!InventoryMenu.CACHED_INFOS.containsKey(clazz)) {
            cacheInfo(clazz);
        }
        final InventoryMenuInfo info = InventoryMenu.CACHED_INFOS.get(clazz);
        this.transition(info, instance, context);
    }
    
    public void transitionBack() {
        if (this.page == null) {
            return;
        }
        for (final InventoryView view : this.views) {
            this.page.page.onClose(view.getPlayer());
        }
        final Map<String, Object> data = this.page.ctx.data();
        this.page = this.stack.pollLast();
        if (this.page != null) {
            this.page.ctx.data().putAll(data);
            this.page.page.initialise(this.page.ctx);
        }
        data.clear();
        this.transitionViewersToInventory((this.page == null) ? null : this.page.ctx.getInventory());
        if (this.page == null) {
            for (final Runnable callback : this.closeCallbacks) {
                callback.run();
            }
        }
    }
    
    private void transitionViewersToInventory(final Inventory inventory) {
        if (this.views.size() == 0) {
            return;
        }
        this.transitioning = true;
        this.runViewerModifier(() -> {
            final Collection<InventoryView> old = this.views;
            this.views = Lists.newArrayListWithExpectedSize(old.size());
            old.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final InventoryView view = iterator.next();
                view.close();
                if (view.getPlayer().isValid()) {
                    if (inventory == null) {
                        continue;
                    }
                    else {
                        this.views.add(this.openInventory(view.getPlayer(), inventory, this.page.ctx.getTitle()));
                    }
                }
            }
            this.transitioning = false;
        });
    }
    
    void updateTitle(final String newTitle) {
        for (final InventoryView view : this.views) {
            CitizensAPI.getNMSHelper().updateInventoryTitle((Player)view.getPlayer(), view, newTitle);
        }
    }
    
    private static void cacheInfo(final Class<? extends InventoryMenuPage> clazz) {
        final InventoryMenuInfo info = new InventoryMenuInfo(clazz);
        info.menuAnnotation = clazz.getAnnotation(Menu.class);
        if (info.menuAnnotation == null) {
            throw new IllegalArgumentException("Missing menu annotation");
        }
        try {
            final Constructor<? extends InventoryMenuPage> found = clazz.getDeclaredConstructor((Class<?>[])new Class[0]);
            found.setAccessible(true);
            info.constructor = found;
        }
        catch (final NoSuchMethodException ex) {}
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
        InventoryMenu.CACHED_INFOS.put(clazz, info);
    }
    
    public static InventoryMenu create(final Class<? extends InventoryMenuPage> clazz) {
        return createWithContext(clazz, Maps.newHashMap());
    }
    
    public static InventoryMenu create(final InventoryMenuPage instance) {
        final Class<? extends InventoryMenuPage> clazz = instance.getClass();
        if (!InventoryMenu.CACHED_INFOS.containsKey(clazz)) {
            cacheInfo(clazz);
        }
        return new InventoryMenu(InventoryMenu.CACHED_INFOS.get(clazz), instance);
    }
    
    public static InventoryMenu createSelfRegistered(final Class<? extends InventoryMenuPage> clazz) {
        final InventoryMenu menu = create(clazz);
        Bukkit.getPluginManager().registerEvents((Listener)menu, CitizensAPI.getPlugin());
        menu.addCloseCallback(() -> HandlerList.unregisterAll((Listener)menu));
        return menu;
    }
    
    public static InventoryMenu createSelfRegistered(final InventoryMenuPage instance) {
        final InventoryMenu menu = create(instance);
        Bukkit.getPluginManager().registerEvents((Listener)menu, CitizensAPI.getPlugin());
        menu.addCloseCallback(() -> HandlerList.unregisterAll((Listener)menu));
        return menu;
    }
    
    public static InventoryMenu createWithContext(final Class<? extends InventoryMenuPage> clazz, final Map<String, Object> context) {
        if (!InventoryMenu.CACHED_INFOS.containsKey(clazz)) {
            cacheInfo(clazz);
        }
        return new InventoryMenu(InventoryMenu.CACHED_INFOS.get(clazz), context);
    }
    
    static {
        InventoryMenu.CACHED_INFOS = new WeakHashMap<Class<? extends InventoryMenuPage>, InventoryMenuInfo>();
    }
    
    private static class Bindable<T>
    {
        MethodHandle bind;
        T data;
        
        public Bindable(final MethodHandle bind, final T data) {
            this.bind = bind;
            this.data = data;
        }
        
        public void bind(final Object instance, final Object value) {
            if (this.bind == null) {
                return;
            }
            try {
                this.bind.invoke(instance, value);
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
    }
    
    private static class InventoryMenuInfo
    {
        final Invokable<ClickHandler>[] clickHandlers;
        Constructor<? extends InventoryMenuPage> constructor;
        final Map<String, MethodHandle> injectables;
        Menu menuAnnotation;
        final Bindable<MenuPattern>[] patterns;
        final Bindable<MenuSlot>[] slots;
        final Bindable<MenuTransition>[] transitions;
        private static MethodHandles.Lookup LOOKUP;
        
        public InventoryMenuInfo(final Class<?> clazz) {
            this.patterns = this.getBindables(clazz, MenuPattern.class, InventoryMenuPattern.class);
            this.slots = this.getBindables(clazz, MenuSlot.class, InventoryMenuSlot.class);
            this.transitions = this.getBindables(clazz, MenuTransition.class, InventoryMenuTransition.class);
            this.clickHandlers = this.getClickHandlers(clazz);
            this.injectables = this.getInjectables(clazz);
        }
        
        public InventoryMenuPage createInstance() {
            if (this.constructor == null) {
                throw new RuntimeException("no constructor provided");
            }
            try {
                return (InventoryMenuPage)this.constructor.newInstance(new Object[0]);
            }
            catch (final Exception e) {
                throw new RuntimeException(e);
            }
        }
        
        private <T extends Annotation> Bindable<T>[] getBindables(final Class<?> clazz, final Class<T> annotationType, final Class<?> concreteType) {
            final List<Bindable<T>> bindables = Lists.newArrayList();
            for (final Field field : clazz.getDeclaredFields()) {
                field.setAccessible(true);
                final T[] annotations = field.getAnnotationsByType(annotationType);
                MethodHandle bind = null;
                if (field.getType() == concreteType) {
                    try {
                        bind = InventoryMenuInfo.LOOKUP.unreflectSetter(field);
                    }
                    catch (final IllegalAccessException e) {
                        e.printStackTrace();
                    }
                }
                for (final T t : annotations) {
                    bindables.add(new Bindable<T>(bind, t));
                }
            }
            final List<AccessibleObject> reflect = Lists.newArrayList();
            reflect.addAll(Arrays.asList(clazz.getDeclaredConstructors()));
            reflect.addAll(Arrays.asList(clazz.getDeclaredMethods()));
            for (final AccessibleObject object : reflect) {
                object.setAccessible(true);
                for (final T t2 : object.getAnnotationsByType(annotationType)) {
                    bindables.add(new Bindable<T>(null, t2));
                }
            }
            for (final T t3 : clazz.getAnnotationsByType(annotationType)) {
                bindables.add(new Bindable<T>(null, t3));
            }
            return bindables.toArray(new Bindable[bindables.size()]);
        }
        
        private Invokable<ClickHandler>[] getClickHandlers(final Class<?> clazz) {
            final List<Invokable<ClickHandler>> invokables = Lists.newArrayList();
            for (final Method method : clazz.getDeclaredMethods()) {
                method.setAccessible(true);
                for (final ClickHandler handler : method.getAnnotationsByType(ClickHandler.class)) {
                    try {
                        invokables.add(new Invokable<ClickHandler>(handler, InventoryMenuInfo.LOOKUP.unreflect(method)));
                    }
                    catch (final IllegalAccessException e) {
                        e.printStackTrace();
                    }
                }
                for (final MenuSlot slot : method.getAnnotationsByType(MenuSlot.class)) {
                    try {
                        invokables.add(new Invokable<ClickHandler>(new ClickHandler() {
                            @Override
                            public Class<? extends Annotation> annotationType() {
                                return ClickHandler.class;
                            }
                            
                            @Override
                            public InventoryAction[] filter() {
                                return new InventoryAction[0];
                            }
                            
                            @Override
                            public int[] slot() {
                                return slot.slot();
                            }
                        }, InventoryMenuInfo.LOOKUP.unreflect(method)));
                    }
                    catch (final IllegalAccessException e) {
                        e.printStackTrace();
                    }
                }
            }
            return invokables.toArray(new Invokable[invokables.size()]);
        }
        
        private Map<String, MethodHandle> getInjectables(final Class<?> clazz) {
            final Map<String, MethodHandle> injectables = Maps.newHashMap();
            for (final Field field : clazz.getDeclaredFields()) {
                field.setAccessible(true);
                if (field.isAnnotationPresent(InjectContext.class)) {
                    try {
                        injectables.put(field.getName(), InventoryMenuInfo.LOOKUP.unreflectSetter(field));
                    }
                    catch (final IllegalAccessException e) {
                        e.printStackTrace();
                    }
                }
            }
            return injectables;
        }
        
        public void inject(final Object instance, final Map<String, Object> data) {
            for (final Map.Entry<String, MethodHandle> entry : this.injectables.entrySet()) {
                final Object raw = data.get(entry.getKey());
                if (raw != null) {
                    try {
                        entry.getValue().invoke(instance, raw);
                    }
                    catch (final Throwable e) {
                        e.printStackTrace();
                    }
                }
            }
        }
        
        static {
            InventoryMenuInfo.LOOKUP = MethodHandles.lookup();
        }
    }
    
    private static class Invokable<T>
    {
        private final T data;
        private final MethodHandle method;
        
        public Invokable(final T data, final MethodHandle invoke) {
            this.data = data;
            this.method = invoke;
        }
    }
    
    private static class PageContext
    {
        private MenuContext ctx;
        private InventoryMenuPage page;
        private InventoryMenuPattern[] patterns;
        private InventoryMenuTransition[] transitions;
    }
}
