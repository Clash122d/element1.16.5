// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.expression;

import java.util.OptionalDouble;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.HashMap;
import java.util.Map;

public class SlotTable
{
    private final Map<String, LocalSlot> slots;
    
    public SlotTable() {
        this.slots = new HashMap<String, LocalSlot>();
    }
    
    public Set<String> keySet() {
        return this.slots.keySet();
    }
    
    public void putSlot(final String name, final LocalSlot slot) {
        this.slots.put(name, slot);
    }
    
    public boolean containsSlot(final String name) {
        return this.slots.containsKey(name);
    }
    
    public Optional<LocalSlot.Variable> initVariable(final String name) {
        this.slots.computeIfAbsent(name, n -> new LocalSlot.Variable(0.0));
        return this.getVariable(name);
    }
    
    public Optional<LocalSlot> getSlot(final String name) {
        return Optional.ofNullable(this.slots.get(name));
    }
    
    public Optional<LocalSlot.Variable> getVariable(final String name) {
        final Optional<LocalSlot> slot = this.getSlot(name);
        final Class<LocalSlot.Variable> obj = LocalSlot.Variable.class;
        Objects.requireNonNull(obj);
        final Optional<LocalSlot> filter = slot.filter(obj::isInstance);
        final Class<LocalSlot.Variable> obj2 = LocalSlot.Variable.class;
        Objects.requireNonNull(obj2);
        return (Optional<LocalSlot.Variable>)filter.map((Function<? super LocalSlot, ?>)obj2::cast);
    }
    
    public OptionalDouble getSlotValue(final String name) {
        final LocalSlot slot = this.slots.get(name);
        return (slot == null) ? OptionalDouble.empty() : OptionalDouble.of(slot.getValue());
    }
}
