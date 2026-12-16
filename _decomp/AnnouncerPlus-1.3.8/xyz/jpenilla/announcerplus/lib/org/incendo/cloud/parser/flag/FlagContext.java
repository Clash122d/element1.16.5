// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.flag;

import java.util.Collections;
import java.util.Collection;
import java.util.Optional;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public final class FlagContext
{
    public static final Object FLAG_PRESENCE_VALUE;
    private final Map<String, List> flagValues;
    
    private FlagContext() {
        this.flagValues = new HashMap<String, List>();
    }
    
    public static FlagContext create() {
        return new FlagContext();
    }
    
    public void addPresenceFlag(final CommandFlag<?> flag) {
        this.flagValues.computeIfAbsent(flag.name(), $ -> new ArrayList()).add(FlagContext.FLAG_PRESENCE_VALUE);
    }
    
    public <T> void addValueFlag(final CommandFlag<T> flag, final T value) {
        this.flagValues.computeIfAbsent(flag.name(), $ -> new ArrayList()).add(value);
    }
    
    @API(status = API.Status.STABLE)
    public <T> int count(final CommandFlag<T> flag) {
        return this.getAll(flag).size();
    }
    
    @API(status = API.Status.STABLE)
    public int count(final String flag) {
        return this.getAll(flag).size();
    }
    
    public boolean isPresent(final String flag) {
        final List value = this.flagValues.get(flag);
        return value != null && !value.isEmpty();
    }
    
    @API(status = API.Status.STABLE)
    public boolean isPresent(final CommandFlag<Void> flag) {
        return this.isPresent(flag.name());
    }
    
    @API(status = API.Status.STABLE)
    public <T> Optional<T> getValue(final String name) {
        final List value = this.flagValues.get(name);
        if (value == null || value.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(value.get(0));
    }
    
    @API(status = API.Status.STABLE)
    public <T> Optional<T> getValue(final CommandFlag<T> flag) {
        return this.getValue(flag.name());
    }
    
    public <T> T getValue(final String name, final T defaultValue) {
        return this.getValue(name).orElse(defaultValue);
    }
    
    @API(status = API.Status.STABLE)
    public <T> T getValue(final CommandFlag<T> name, final T defaultValue) {
        return this.getValue(name).orElse(defaultValue);
    }
    
    @API(status = API.Status.STABLE)
    public boolean hasFlag(final String name) {
        return this.getValue(name).isPresent();
    }
    
    @API(status = API.Status.STABLE)
    public boolean hasFlag(final CommandFlag<?> flag) {
        return this.getValue(flag).isPresent();
    }
    
    @API(status = API.Status.STABLE)
    public boolean contains(final String name) {
        return this.hasFlag(name);
    }
    
    @API(status = API.Status.STABLE)
    public boolean contains(final CommandFlag<?> flag) {
        return this.hasFlag(flag);
    }
    
    @API(status = API.Status.STABLE)
    public <T> T get(final String name) {
        return this.getValue(name).orElse(null);
    }
    
    @API(status = API.Status.STABLE)
    public <T> T get(final CommandFlag<T> flag) {
        return this.getValue(flag).orElse(null);
    }
    
    @API(status = API.Status.STABLE)
    public <T> Collection<T> getAll(final CommandFlag<T> flag) {
        final List values = this.flagValues.get(flag.name());
        if (values != null) {
            return (Collection<T>)Collections.unmodifiableList((List<?>)values);
        }
        return (Collection<T>)Collections.emptyList();
    }
    
    @API(status = API.Status.STABLE)
    public <T> Collection<T> getAll(final String flag) {
        final List values = this.flagValues.get(flag);
        if (values != null) {
            return (Collection<T>)Collections.unmodifiableList((List<?>)values);
        }
        return (Collection<T>)Collections.emptyList();
    }
    
    static {
        FLAG_PRESENCE_VALUE = new Object();
    }
}
