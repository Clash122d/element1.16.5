// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help.result;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Collection;
import javax.annotation.Nullable;
import java.util.Arrays;
import java.util.Objects;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help.HelpQuery;
import javax.annotation.concurrent.Immutable;
import org.immutables.value.Generated;
import org.apiguardian.api.API;
import javax.annotation.CheckReturnValue;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
@CheckReturnValue
@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
@Generated(from = "IndexCommandResult", generator = "Immutables")
@Immutable
final class IndexCommandResultImpl<C> implements IndexCommandResult<C>
{
    private final HelpQuery<C> query;
    private final List<CommandEntry<C>> entries;
    
    private IndexCommandResultImpl(final HelpQuery<C> query, final Iterable<? extends CommandEntry<C>> entries) {
        this.query = Objects.requireNonNull(query, "query");
        this.entries = createUnmodifiableList(false, createSafeList(entries, true, false));
    }
    
    private IndexCommandResultImpl(final IndexCommandResultImpl<C> original, final HelpQuery<C> query, final List<CommandEntry<C>> entries) {
        this.query = query;
        this.entries = entries;
    }
    
    @Override
    public HelpQuery<C> query() {
        return this.query;
    }
    
    @Override
    public List<CommandEntry<C>> entries() {
        return this.entries;
    }
    
    public final IndexCommandResultImpl<C> withQuery(final HelpQuery<C> value) {
        if (this.query == value) {
            return this;
        }
        final HelpQuery<C> newValue = Objects.requireNonNull(value, "query");
        return new IndexCommandResultImpl<C>(this, newValue, this.entries);
    }
    
    @SafeVarargs
    public final IndexCommandResultImpl<C> withEntries(final CommandEntry<C>... elements) {
        final List<CommandEntry<C>> newValue = createUnmodifiableList(false, createSafeList((Iterable<? extends CommandEntry<C>>)Arrays.asList(elements), true, false));
        return new IndexCommandResultImpl<C>(this, this.query, newValue);
    }
    
    public final IndexCommandResultImpl<C> withEntries(final Iterable<? extends CommandEntry<C>> elements) {
        if (this.entries == elements) {
            return this;
        }
        final List<CommandEntry<C>> newValue = createUnmodifiableList(false, createSafeList(elements, true, false));
        return new IndexCommandResultImpl<C>(this, this.query, newValue);
    }
    
    @Override
    public boolean equals(@Nullable final Object another) {
        return this == another || (another instanceof IndexCommandResultImpl && this.equalTo(0, (IndexCommandResultImpl<?>)another));
    }
    
    private boolean equalTo(final int synthetic, final IndexCommandResultImpl<?> another) {
        return this.query.equals(another.query) && this.entries.equals(another.entries);
    }
    
    @Override
    public int hashCode() {
        int h = 5381;
        h += (h << 5) + this.query.hashCode();
        h += (h << 5) + this.entries.hashCode();
        return h;
    }
    
    @Override
    public String toString() {
        return "IndexCommandResult{query=" + this.query + ", entries=" + this.entries + "}";
    }
    
    public static <C> IndexCommandResultImpl<C> of(final HelpQuery<C> query, final List<CommandEntry<C>> entries) {
        return of(query, (Iterable<? extends CommandEntry<C>>)entries);
    }
    
    public static <C> IndexCommandResultImpl<C> of(final HelpQuery<C> query, final Iterable<? extends CommandEntry<C>> entries) {
        return new IndexCommandResultImpl<C>(query, entries);
    }
    
    public static <C> IndexCommandResultImpl<C> copyOf(final IndexCommandResult<C> instance) {
        if (instance instanceof IndexCommandResultImpl) {
            return (IndexCommandResultImpl)instance;
        }
        return of(instance.query(), instance.entries());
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
