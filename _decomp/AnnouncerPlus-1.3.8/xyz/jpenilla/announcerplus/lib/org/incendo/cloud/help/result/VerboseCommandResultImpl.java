// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help.result;

import javax.annotation.Nullable;
import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help.HelpQuery;
import javax.annotation.concurrent.Immutable;
import org.immutables.value.Generated;
import org.apiguardian.api.API;
import javax.annotation.CheckReturnValue;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
@CheckReturnValue
@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
@Generated(from = "VerboseCommandResult", generator = "Immutables")
@Immutable
final class VerboseCommandResultImpl<C> implements VerboseCommandResult<C>
{
    private final HelpQuery<C> query;
    private final CommandEntry<C> entry;
    
    private VerboseCommandResultImpl(final HelpQuery<C> query, final CommandEntry<C> entry) {
        this.query = Objects.requireNonNull(query, "query");
        this.entry = Objects.requireNonNull(entry, "entry");
    }
    
    private VerboseCommandResultImpl(final VerboseCommandResultImpl<C> original, final HelpQuery<C> query, final CommandEntry<C> entry) {
        this.query = query;
        this.entry = entry;
    }
    
    @Override
    public HelpQuery<C> query() {
        return this.query;
    }
    
    @Override
    public CommandEntry<C> entry() {
        return this.entry;
    }
    
    public final VerboseCommandResultImpl<C> withQuery(final HelpQuery<C> value) {
        if (this.query == value) {
            return this;
        }
        final HelpQuery<C> newValue = Objects.requireNonNull(value, "query");
        return new VerboseCommandResultImpl<C>(this, newValue, this.entry);
    }
    
    public final VerboseCommandResultImpl<C> withEntry(final CommandEntry<C> value) {
        if (this.entry == value) {
            return this;
        }
        final CommandEntry<C> newValue = Objects.requireNonNull(value, "entry");
        return new VerboseCommandResultImpl<C>(this, this.query, newValue);
    }
    
    @Override
    public boolean equals(@Nullable final Object another) {
        return this == another || (another instanceof VerboseCommandResultImpl && this.equalTo(0, (VerboseCommandResultImpl<?>)another));
    }
    
    private boolean equalTo(final int synthetic, final VerboseCommandResultImpl<?> another) {
        return this.query.equals(another.query) && this.entry.equals(another.entry);
    }
    
    @Override
    public int hashCode() {
        int h = 5381;
        h += (h << 5) + this.query.hashCode();
        h += (h << 5) + this.entry.hashCode();
        return h;
    }
    
    @Override
    public String toString() {
        return "VerboseCommandResult{query=" + this.query + ", entry=" + this.entry + "}";
    }
    
    public static <C> VerboseCommandResultImpl<C> of(final HelpQuery<C> query, final CommandEntry<C> entry) {
        return new VerboseCommandResultImpl<C>(query, entry);
    }
    
    public static <C> VerboseCommandResultImpl<C> copyOf(final VerboseCommandResult<C> instance) {
        if (instance instanceof VerboseCommandResultImpl) {
            return (VerboseCommandResultImpl)instance;
        }
        return of(instance.query(), instance.entry());
    }
}
