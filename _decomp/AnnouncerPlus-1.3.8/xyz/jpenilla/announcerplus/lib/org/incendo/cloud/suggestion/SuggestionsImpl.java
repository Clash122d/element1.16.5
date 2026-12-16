// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Collection;
import javax.annotation.Nullable;
import java.util.Arrays;
import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import javax.annotation.concurrent.Immutable;
import org.immutables.value.Generated;
import org.apiguardian.api.API;
import javax.annotation.CheckReturnValue;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
@CheckReturnValue
@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
@Generated(from = "Suggestions", generator = "Immutables")
@Immutable
final class SuggestionsImpl<C, S extends Suggestion> implements Suggestions<C, S>
{
    private final CommandContext<C> commandContext;
    private final List<S> list;
    private final CommandInput commandInput;
    
    private SuggestionsImpl(final CommandContext<C> commandContext, final Iterable<? extends S> list, final CommandInput commandInput) {
        this.commandContext = Objects.requireNonNull(commandContext, "commandContext");
        this.list = createUnmodifiableList(false, createSafeList(list, true, false));
        this.commandInput = Objects.requireNonNull(commandInput, "commandInput");
    }
    
    private SuggestionsImpl(final SuggestionsImpl<C, S> original, final CommandContext<C> commandContext, final List<S> list, final CommandInput commandInput) {
        this.commandContext = commandContext;
        this.list = list;
        this.commandInput = commandInput;
    }
    
    @Override
    public CommandContext<C> commandContext() {
        return this.commandContext;
    }
    
    @Override
    public List<S> list() {
        return this.list;
    }
    
    @Override
    public CommandInput commandInput() {
        return this.commandInput;
    }
    
    public final SuggestionsImpl<C, S> withCommandContext(final CommandContext<C> value) {
        if (this.commandContext == value) {
            return this;
        }
        final CommandContext<C> newValue = Objects.requireNonNull(value, "commandContext");
        return new SuggestionsImpl<C, S>(this, newValue, this.list, this.commandInput);
    }
    
    @SafeVarargs
    public final SuggestionsImpl<C, S> withList(final S... elements) {
        final List<S> newValue = createUnmodifiableList(false, createSafeList((Iterable<? extends S>)Arrays.asList(elements), true, false));
        return new SuggestionsImpl<C, S>(this, this.commandContext, newValue, this.commandInput);
    }
    
    public final SuggestionsImpl<C, S> withList(final Iterable<? extends S> elements) {
        if (this.list == elements) {
            return this;
        }
        final List<S> newValue = createUnmodifiableList(false, createSafeList(elements, true, false));
        return new SuggestionsImpl<C, S>(this, this.commandContext, newValue, this.commandInput);
    }
    
    public final SuggestionsImpl<C, S> withCommandInput(final CommandInput value) {
        if (this.commandInput == value) {
            return this;
        }
        final CommandInput newValue = Objects.requireNonNull(value, "commandInput");
        return new SuggestionsImpl<C, S>(this, this.commandContext, this.list, newValue);
    }
    
    @Override
    public boolean equals(@Nullable final Object another) {
        return this == another || (another instanceof SuggestionsImpl && this.equalTo(0, (SuggestionsImpl<?, ?>)another));
    }
    
    private boolean equalTo(final int synthetic, final SuggestionsImpl<?, ?> another) {
        return this.commandContext.equals(another.commandContext) && this.list.equals(another.list) && this.commandInput.equals(another.commandInput);
    }
    
    @Override
    public int hashCode() {
        int h = 5381;
        h += (h << 5) + this.commandContext.hashCode();
        h += (h << 5) + this.list.hashCode();
        h += (h << 5) + this.commandInput.hashCode();
        return h;
    }
    
    @Override
    public String toString() {
        return "Suggestions{commandContext=" + this.commandContext + ", list=" + this.list + ", commandInput=" + this.commandInput + "}";
    }
    
    public static <C, S extends Suggestion> SuggestionsImpl<C, S> of(final CommandContext<C> commandContext, final List<S> list, final CommandInput commandInput) {
        return of(commandContext, (Iterable<? extends S>)list, commandInput);
    }
    
    public static <C, S extends Suggestion> SuggestionsImpl<C, S> of(final CommandContext<C> commandContext, final Iterable<? extends S> list, final CommandInput commandInput) {
        return new SuggestionsImpl<C, S>(commandContext, list, commandInput);
    }
    
    public static <C, S extends Suggestion> SuggestionsImpl<C, S> copyOf(final Suggestions<C, S> instance) {
        if (instance instanceof SuggestionsImpl) {
            return (SuggestionsImpl)instance;
        }
        return of(instance.commandContext(), instance.list(), instance.commandInput());
    }
    
    private static <T> List<T> createSafeList(final Iterable<? extends T> iterable, final boolean checkNulls, final boolean skipNulls) {
        ArrayList<T> list;
        if (iterable instanceof Collection) {
            final int size = ((Collection)iterable).size();
            if (size == 0) {
                return Collections.emptyList();
            }
            list = new ArrayList<T>(size);
        }
        else {
            list = new ArrayList<T>();
        }
        for (final T element : iterable) {
            if (skipNulls && element == null) {
                continue;
            }
            if (checkNulls) {
                Objects.requireNonNull(element, "element");
            }
            list.add(element);
        }
        return list;
    }
    
    private static <T> List<T> createUnmodifiableList(final boolean clone, final List<T> list) {
        switch (list.size()) {
            case 0: {
                return Collections.emptyList();
            }
            case 1: {
                return Collections.singletonList(list.get(0));
            }
            default: {
                if (clone) {
                    return Collections.unmodifiableList((List<? extends T>)new ArrayList<T>((Collection<? extends T>)list));
                }
                if (list instanceof ArrayList) {
                    ((ArrayList)list).trimToSize();
                }
                return Collections.unmodifiableList((List<? extends T>)list);
            }
        }
    }
}
