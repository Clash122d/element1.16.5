// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.player.hidder;

import java.util.Iterator;
import java.util.Collections;
import java.util.Collection;
import java.util.HashSet;
import java.util.function.Predicate;
import java.util.LinkedList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import java.util.Map;

public final class HideOptions<Option extends HideOption>
{
    private final Map<UUID, List<Option>> hiddenPlayers;
    
    public HideOptions() {
        this.hiddenPlayers = new HashMap<UUID, List<Option>>();
    }
    
    public boolean hasOptions(final UUID hidden) {
        return !this.getHideOptions(hidden).isEmpty();
    }
    
    public void hide(final UUID hidden, final Option option) {
        this.hiddenPlayers.computeIfAbsent(hidden, k -> new LinkedList()).add(option);
    }
    
    public void show(final UUID hidden, final Predicate<Option> showIf) {
        final List<Option> hideOptions = this.getHideOptions(hidden);
        hideOptions.removeIf(showIf);
        if (hideOptions.isEmpty()) {
            this.hiddenPlayers.remove(hidden);
        }
    }
    
    public void show(final UUID hidden) {
        this.show(hidden, option -> true);
    }
    
    public boolean isEmpty(final UUID hidden) {
        return this.getHideOptions(hidden).isEmpty();
    }
    
    public boolean isEmpty() {
        return this.hiddenPlayers.isEmpty();
    }
    
    public List<Option> getHideOptions(final UUID hidden) {
        final List<Option> hideOptions = this.getOptions(hidden);
        hideOptions.removeIf(option -> !option.isValid());
        if (hideOptions.isEmpty()) {
            this.hiddenPlayers.remove(hidden);
        }
        return hideOptions;
    }
    
    public Map<UUID, List<Option>> getHideOptions() {
        if (this.hiddenPlayers.isEmpty()) {
            return Map.of();
        }
        final Map<UUID, List<Option>> hiddenPlayers = new HashMap<UUID, List<Option>>();
        for (final UUID hidden : new HashSet(this.hiddenPlayers.keySet())) {
            hiddenPlayers.computeIfAbsent(hidden, k -> new LinkedList()).addAll(this.getHideOptions(hidden));
        }
        return Collections.unmodifiableMap((Map<? extends UUID, ? extends List<Option>>)hiddenPlayers);
    }
    
    private List<Option> getOptions(final UUID hidden) {
        final List<Option> options = this.hiddenPlayers.getOrDefault(hidden, new LinkedList<Option>());
        if (this.hiddenPlayers.containsKey(hidden) && options.isEmpty()) {
            this.hiddenPlayers.remove(hidden);
        }
        return options;
    }
}
