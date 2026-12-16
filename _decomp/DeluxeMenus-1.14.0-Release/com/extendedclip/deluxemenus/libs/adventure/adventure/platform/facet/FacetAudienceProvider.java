// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.adventure.adventure.platform.facet;

import java.util.function.Consumer;
import java.util.NoSuchElementException;
import java.util.function.Function;
import java.util.Iterator;
import com.extendedclip.deluxemenus.libs.adventure.adventure.key.Key;
import com.extendedclip.deluxemenus.libs.adventure.adventure.util.TriState;
import com.extendedclip.deluxemenus.libs.adventure.adventure.permission.PermissionChecker;
import java.util.function.Predicate;
import com.extendedclip.deluxemenus.libs.adventure.adventure.identity.Identity;
import java.util.Collection;
import java.util.Collections;
import com.extendedclip.deluxemenus.libs.adventure.adventure.pointer.Pointers;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import java.util.Set;
import java.util.UUID;
import java.util.Map;
import com.extendedclip.deluxemenus.libs.adventure.adventure.audience.Audience;
import com.extendedclip.deluxemenus.libs.adventure.adventure.pointer.Pointered;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.renderer.ComponentRenderer;
import java.util.Locale;
import org.jetbrains.annotations.ApiStatus;
import com.extendedclip.deluxemenus.libs.adventure.adventure.audience.ForwardingAudience;
import com.extendedclip.deluxemenus.libs.adventure.adventure.platform.AudienceProvider;

@ApiStatus.Internal
public abstract class FacetAudienceProvider<V, A extends FacetAudience<V>> implements AudienceProvider, ForwardingAudience
{
    protected static final Locale DEFAULT_LOCALE;
    protected final ComponentRenderer<Pointered> componentRenderer;
    private final Audience console;
    private final Audience player;
    protected final Map<V, A> viewers;
    private final Map<UUID, A> players;
    private final Set<A> consoles;
    private A empty;
    private volatile boolean closed;
    
    protected FacetAudienceProvider(@NotNull final ComponentRenderer<Pointered> componentRenderer) {
        this.componentRenderer = Objects.requireNonNull(componentRenderer, "component renderer");
        this.viewers = new ConcurrentHashMap<V, A>();
        this.players = new ConcurrentHashMap<UUID, A>();
        this.consoles = new CopyOnWriteArraySet<A>();
        this.console = new ForwardingAudience() {
            @NotNull
            @Override
            public Iterable<? extends Audience> audiences() {
                return FacetAudienceProvider.this.consoles;
            }
            
            @NotNull
            @Override
            public Pointers pointers() {
                if (FacetAudienceProvider.this.consoles.size() == 1) {
                    return FacetAudienceProvider.this.consoles.iterator().next().pointers();
                }
                return Pointers.empty();
            }
        };
        this.player = Audience.audience(this.players.values());
        this.closed = false;
    }
    
    public void addViewer(@NotNull final V viewer) {
        if (this.closed) {
            return;
        }
        final A audience = this.viewers.computeIfAbsent(Objects.requireNonNull(viewer, "viewer"), v -> this.createAudience(Collections.singletonList(v)));
        final FacetPointers.Type type = audience.getOrDefault(FacetPointers.TYPE, FacetPointers.Type.OTHER);
        if (type == FacetPointers.Type.PLAYER) {
            final UUID id = audience.getOrDefault(Identity.UUID, null);
            if (id != null) {
                this.players.putIfAbsent(id, audience);
            }
        }
        else if (type == FacetPointers.Type.CONSOLE) {
            this.consoles.add(audience);
        }
    }
    
    public void removeViewer(@NotNull final V viewer) {
        final A audience = this.viewers.remove(viewer);
        if (audience == null) {
            return;
        }
        final FacetPointers.Type type = audience.getOrDefault(FacetPointers.TYPE, FacetPointers.Type.OTHER);
        if (type == FacetPointers.Type.PLAYER) {
            final UUID id = audience.getOrDefault(Identity.UUID, null);
            if (id != null) {
                this.players.remove(id);
            }
        }
        else if (type == FacetPointers.Type.CONSOLE) {
            this.consoles.remove(audience);
        }
        audience.close();
    }
    
    public void refreshViewer(@NotNull final V viewer) {
        final A audience = this.viewers.get(viewer);
        if (audience != null) {
            audience.refresh();
        }
    }
    
    @NotNull
    protected abstract A createAudience(@NotNull final Collection<V> viewers);
    
    @NotNull
    @Override
    public Iterable<? extends Audience> audiences() {
        return this.viewers.values();
    }
    
    @NotNull
    @Override
    public Audience all() {
        return this;
    }
    
    @NotNull
    @Override
    public Audience console() {
        return this.console;
    }
    
    @NotNull
    @Override
    public Audience players() {
        return this.player;
    }
    
    @NotNull
    @Override
    public Audience player(@NotNull final UUID playerId) {
        return this.players.getOrDefault(playerId, this.empty());
    }
    
    @NotNull
    private A empty() {
        if (this.empty == null) {
            this.empty = this.createAudience(Collections.emptyList());
        }
        return this.empty;
    }
    
    @NotNull
    public Audience filter(@NotNull final Predicate<V> predicate) {
        return Audience.audience((Iterable<? extends Audience>)filter(this.viewers.entrySet(), entry -> predicate.test(entry.getKey()), Map.Entry::getValue));
    }
    
    @NotNull
    private Audience filterPointers(@NotNull final Predicate<Pointered> predicate) {
        return Audience.audience((Iterable<? extends Audience>)filter(this.viewers.entrySet(), entry -> predicate.test(entry.getValue()), Map.Entry::getValue));
    }
    
    @NotNull
    @Override
    public Audience permission(@NotNull final String permission) {
        return this.filterPointers(pointers -> pointers.get(PermissionChecker.POINTER).orElse(PermissionChecker.always(TriState.FALSE)).test(permission));
    }
    
    @NotNull
    @Override
    public Audience world(@NotNull final Key world) {
        return this.filterPointers(pointers -> world.equals(pointers.getOrDefault(FacetPointers.WORLD, null)));
    }
    
    @NotNull
    @Override
    public Audience server(@NotNull final String serverName) {
        return this.filterPointers(pointers -> serverName.equals(pointers.getOrDefault(FacetPointers.SERVER, null)));
    }
    
    @Override
    public void close() {
        this.closed = true;
        for (final V viewer : this.viewers.keySet()) {
            this.removeViewer(viewer);
        }
    }
    
    @NotNull
    private static <T, V> Iterable<V> filter(@NotNull final Iterable<T> input, @NotNull final Predicate<T> filter, @NotNull final Function<T, V> transformer) {
        return new Iterable<V>() {
            @NotNull
            @Override
            public Iterator<V> iterator() {
                return new Iterator<V>() {
                    private final Iterator<T> parent = input.iterator();
                    private V next;
                    
                    {
                        this.populate();
                    }
                    
                    private void populate() {
                        this.next = null;
                        while (this.parent.hasNext()) {
                            final T next = this.parent.next();
                            if (filter.test(next)) {
                                this.next = transformer.apply(next);
                            }
                        }
                    }
                    
                    @Override
                    public boolean hasNext() {
                        return this.next != null;
                    }
                    
                    @Override
                    public V next() {
                        if (this.next == null) {
                            throw new NoSuchElementException();
                        }
                        final V next = this.next;
                        this.populate();
                        return next;
                    }
                };
            }
            
            @Override
            public void forEach(final Consumer<? super V> action) {
                for (final T each : input) {
                    if (filter.test(each)) {
                        action.accept(transformer.apply(each));
                    }
                }
            }
        };
    }
    
    static {
        DEFAULT_LOCALE = Locale.US;
    }
}
