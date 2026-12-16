// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help;

import javax.annotation.Nullable;
import java.util.Objects;
import javax.annotation.concurrent.Immutable;
import org.immutables.value.Generated;
import org.apiguardian.api.API;
import javax.annotation.CheckReturnValue;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
@CheckReturnValue
@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
@Generated(from = "HelpQuery", generator = "Immutables")
@Immutable
final class HelpQueryImpl<C> implements HelpQuery<C>
{
    private final C sender;
    private final String query;
    
    private HelpQueryImpl(final C sender, final String query) {
        this.sender = Objects.requireNonNull(sender, "sender");
        this.query = Objects.requireNonNull(query, "query");
    }
    
    private HelpQueryImpl(final HelpQueryImpl<C> original, final C sender, final String query) {
        this.sender = sender;
        this.query = query;
    }
    
    @Override
    public C sender() {
        return this.sender;
    }
    
    @Override
    public String query() {
        return this.query;
    }
    
    public final HelpQueryImpl<C> withSender(final C value) {
        if (this.sender == value) {
            return this;
        }
        final C newValue = Objects.requireNonNull(value, "sender");
        return new HelpQueryImpl<C>(this, newValue, this.query);
    }
    
    public final HelpQueryImpl<C> withQuery(final String value) {
        final String newValue = Objects.requireNonNull(value, "query");
        if (this.query.equals(newValue)) {
            return this;
        }
        return new HelpQueryImpl<C>(this, this.sender, newValue);
    }
    
    @Override
    public boolean equals(@Nullable final Object another) {
        return this == another || (another instanceof HelpQueryImpl && this.equalTo(0, (HelpQueryImpl<?>)another));
    }
    
    private boolean equalTo(final int synthetic, final HelpQueryImpl<?> another) {
        return this.sender.equals(another.sender) && this.query.equals(another.query);
    }
    
    @Override
    public int hashCode() {
        int h = 5381;
        h += (h << 5) + this.sender.hashCode();
        h += (h << 5) + this.query.hashCode();
        return h;
    }
    
    @Override
    public String toString() {
        return "HelpQuery{sender=" + this.sender + ", query=" + this.query + "}";
    }
    
    public static <C> HelpQueryImpl<C> of(final C sender, final String query) {
        return new HelpQueryImpl<C>(sender, query);
    }
    
    public static <C> HelpQueryImpl<C> copyOf(final HelpQuery<C> instance) {
        if (instance instanceof HelpQueryImpl) {
            return (HelpQueryImpl)instance;
        }
        return of(instance.sender(), instance.query());
    }
}
