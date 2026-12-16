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
@Generated(from = "MultipleCommandResult", generator = "Immutables")
@Immutable
final class MultipleCommandResultImpl<C> implements MultipleCommandResult<C>
{
    private final HelpQuery<C> query;
    private final String longestPath;
    private final List<String> childSuggestions;
    
    private MultipleCommandResultImpl(final HelpQuery<C> query, final String longestPath, final Iterable<String> childSuggestions) {
        this.query = Objects.requireNonNull(query, "query");
        this.longestPath = Objects.requireNonNull(longestPath, "longestPath");
        this.childSuggestions = createUnmodifiableList(false, createSafeList((Iterable<? extends String>)childSuggestions, true, false));
    }
    
    private MultipleCommandResultImpl(final MultipleCommandResultImpl<C> original, final HelpQuery<C> query, final String longestPath, final List<String> childSuggestions) {
        this.query = query;
        this.longestPath = longestPath;
        this.childSuggestions = childSuggestions;
    }
    
    @Override
    public HelpQuery<C> query() {
        return this.query;
    }
    
    @Override
    public String longestPath() {
        return this.longestPath;
    }
    
    @Override
    public List<String> childSuggestions() {
        return this.childSuggestions;
    }
    
    public final MultipleCommandResultImpl<C> withQuery(final HelpQuery<C> value) {
        if (this.query == value) {
            return this;
        }
        final HelpQuery<C> newValue = Objects.requireNonNull(value, "query");
        return new MultipleCommandResultImpl<C>(this, newValue, this.longestPath, this.childSuggestions);
    }
    
    public final MultipleCommandResultImpl<C> withLongestPath(final String value) {
        final String newValue = Objects.requireNonNull(value, "longestPath");
        if (this.longestPath.equals(newValue)) {
            return this;
        }
        return new MultipleCommandResultImpl<C>(this, this.query, newValue, this.childSuggestions);
    }
    
    public final MultipleCommandResultImpl<C> withChildSuggestions(final String... elements) {
        final List<String> newValue = createUnmodifiableList(false, createSafeList((Iterable<? extends String>)Arrays.asList(elements), true, false));
        return new MultipleCommandResultImpl<C>(this, this.query, this.longestPath, newValue);
    }
    
    public final MultipleCommandResultImpl<C> withChildSuggestions(final Iterable<String> elements) {
        if (this.childSuggestions == elements) {
            return this;
        }
        final List<String> newValue = createUnmodifiableList(false, createSafeList((Iterable<? extends String>)elements, true, false));
        return new MultipleCommandResultImpl<C>(this, this.query, this.longestPath, newValue);
    }
    
    @Override
    public boolean equals(@Nullable final Object another) {
        return this == another || (another instanceof MultipleCommandResultImpl && this.equalTo(0, (MultipleCommandResultImpl<?>)another));
    }
    
    private boolean equalTo(final int synthetic, final MultipleCommandResultImpl<?> another) {
        return this.query.equals(another.query) && this.longestPath.equals(another.longestPath) && this.childSuggestions.equals(another.childSuggestions);
    }
    
    @Override
    public int hashCode() {
        int h = 5381;
        h += (h << 5) + this.query.hashCode();
        h += (h << 5) + this.longestPath.hashCode();
        h += (h << 5) + this.childSuggestions.hashCode();
        return h;
    }
    
    @Override
    public String toString() {
        return "MultipleCommandResult{query=" + this.query + ", longestPath=" + this.longestPath + ", childSuggestions=" + this.childSuggestions + "}";
    }
    
    public static <C> MultipleCommandResultImpl<C> of(final HelpQuery<C> query, final String longestPath, final List<String> childSuggestions) {
        return of(query, longestPath, (Iterable<String>)childSuggestions);
    }
    
    public static <C> MultipleCommandResultImpl<C> of(final HelpQuery<C> query, final String longestPath, final Iterable<String> childSuggestions) {
        return new MultipleCommandResultImpl<C>(query, longestPath, childSuggestions);
    }
    
    public static <C> MultipleCommandResultImpl<C> copyOf(final MultipleCommandResult<C> instance) {
        if (instance instanceof MultipleCommandResultImpl) {
            return (MultipleCommandResultImpl)instance;
        }
        return of(instance.query(), instance.longestPath(), instance.childSuggestions());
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
