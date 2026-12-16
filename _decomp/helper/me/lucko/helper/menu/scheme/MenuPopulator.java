// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.menu.scheme;

import me.lucko.helper.menu.Item;
import me.lucko.helper.menu.Slot;
import java.util.function.Consumer;
import java.util.LinkedList;
import java.util.Collection;
import com.google.common.base.Preconditions;
import java.util.Objects;
import java.util.List;
import com.google.common.collect.ImmutableList;
import me.lucko.helper.menu.Gui;
import me.lucko.helper.utils.annotation.NonnullByDefault;

@NonnullByDefault
public class MenuPopulator
{
    private final Gui gui;
    private final ImmutableList<Integer> slots;
    protected List<Integer> remainingSlots;
    
    public MenuPopulator(final Gui gui, final MenuScheme scheme) {
        Objects.requireNonNull(gui, "gui");
        Objects.requireNonNull(scheme, "scheme");
        this.remainingSlots = scheme.getMaskedIndexes();
        Preconditions.checkArgument(this.remainingSlots.size() > 0, (Object)"no slots in scheme");
        this.gui = gui;
        this.slots = (ImmutableList<Integer>)ImmutableList.copyOf((Collection)this.remainingSlots);
    }
    
    public MenuPopulator(final Gui gui, final List<Integer> slots) {
        Objects.requireNonNull(gui, "gui");
        Objects.requireNonNull(slots, "slots");
        Preconditions.checkArgument(slots.size() > 0, (Object)"no slots in list");
        this.gui = gui;
        this.slots = (ImmutableList<Integer>)ImmutableList.copyOf((Collection)slots);
        this.reset();
    }
    
    private MenuPopulator(final MenuPopulator other) {
        this.gui = other.gui;
        this.slots = other.slots;
        this.reset();
    }
    
    public ImmutableList<Integer> getSlots() {
        return this.slots;
    }
    
    public void reset() {
        this.remainingSlots = new LinkedList<Integer>((Collection<? extends Integer>)this.slots);
    }
    
    public MenuPopulator consume(final Consumer<Slot> action) {
        if (this.tryConsume(action)) {
            return this;
        }
        throw new IllegalStateException("No more slots");
    }
    
    public MenuPopulator consumeIfSpace(final Consumer<Slot> action) {
        this.tryConsume(action);
        return this;
    }
    
    public boolean tryConsume(final Consumer<Slot> action) {
        Objects.requireNonNull(action, "action");
        if (this.remainingSlots.isEmpty()) {
            return false;
        }
        final int slot = this.remainingSlots.remove(0);
        action.accept(this.gui.getSlot(slot));
        return true;
    }
    
    public MenuPopulator accept(final Item item) {
        return this.consume(s -> s.applyFromItem(item));
    }
    
    public MenuPopulator acceptIfSpace(final Item item) {
        return this.consumeIfSpace(s -> s.applyFromItem(item));
    }
    
    public boolean placeIfSpace(final Item item) {
        return this.tryConsume(s -> s.applyFromItem(item));
    }
    
    public int getRemainingSpace() {
        return this.remainingSlots.size();
    }
    
    public boolean hasSpace() {
        return !this.remainingSlots.isEmpty();
    }
    
    public MenuPopulator copy() {
        return new MenuPopulator(this);
    }
}
