// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.beanmapper.leafvaluehandler;

import java.util.function.Predicate;
import java.util.Objects;
import java.util.function.Function;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.shadow.configme.utils.TypeInformation;
import java.util.Collections;
import java.util.Arrays;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import java.util.Collection;

public class CombiningLeafValueHandler implements LeafValueHandler
{
    @NotNull
    private final Collection<LeafValueHandler> handlers;
    
    public CombiningLeafValueHandler(@NotNull final LeafValueHandler... handlers) {
        this(Arrays.asList(handlers));
    }
    
    public CombiningLeafValueHandler(@NotNull final Collection<LeafValueHandler> handlers) {
        this.handlers = Collections.unmodifiableCollection((Collection<? extends LeafValueHandler>)handlers);
    }
    
    @Nullable
    @Override
    public Object convert(@NotNull final TypeInformation typeInformation, @Nullable final Object value) {
        return this.getFirstNonNull(t -> t.convert(typeInformation, value));
    }
    
    @Nullable
    @Override
    public Object toExportValue(@Nullable final Object value) {
        return this.getFirstNonNull(t -> t.toExportValue(value));
    }
    
    @NotNull
    protected final Collection<LeafValueHandler> getHandlers() {
        return this.handlers;
    }
    
    @Nullable
    private Object getFirstNonNull(@NotNull final Function<LeafValueHandler, Object> callback) {
        return this.handlers.stream().map((Function<? super LeafValueHandler, ?>)callback).filter(Objects::nonNull).findFirst().orElse(null);
    }
}
