// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.util.json;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonMappingException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationContext;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.ResolvableDeserializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.deser.std.StdDeserializer;

public abstract class DefaultBasedDeserializer<T> extends StdDeserializer<T> implements ResolvableDeserializer
{
    protected final JsonDeserializer<?> defaultDeserializer;
    private final Class<T> target;
    
    public DefaultBasedDeserializer(final Class<T> target, final JsonDeserializer<?> defaultDeserializer) {
        super((Class)target);
        this.target = target;
        this.defaultDeserializer = defaultDeserializer;
    }
    
    public Class<T> getTarget() {
        return this.target;
    }
    
    public void resolve(final DeserializationContext context) throws JsonMappingException {
        ((ResolvableDeserializer)this.defaultDeserializer).resolve(context);
    }
}
