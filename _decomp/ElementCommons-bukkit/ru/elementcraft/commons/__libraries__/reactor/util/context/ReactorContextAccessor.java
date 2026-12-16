// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.util.context;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.Map;
import java.util.function.Predicate;
import io.micrometer.context.ContextAccessor;

public final class ReactorContextAccessor implements ContextAccessor<ContextView, Context>
{
    public Class<? extends ContextView> readableType() {
        return ContextView.class;
    }
    
    public void readValues(final ContextView source, final Predicate<Object> keyPredicate, final Map<Object, Object> target) {
        source.forEach((k, v) -> {
            if (keyPredicate.test(k)) {
                target.put(k, v);
            }
        });
    }
    
    @Nullable
    public <T> T readValue(final ContextView sourceContext, final Object key) {
        return sourceContext.getOrDefault(key, (T)null);
    }
    
    public Class<? extends Context> writeableType() {
        return Context.class;
    }
    
    public Context writeValues(final Map<Object, Object> source, final Context target) {
        return target.putAllMap(source);
    }
}
