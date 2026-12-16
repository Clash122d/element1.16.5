// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.serializer;

import org.jetbrains.annotations.Contract;
import net.kyori.adventure.text.Component;

public interface ComponentSerializer<I extends Component, O extends Component, R>
{
    O deserialize(final R input);
    
    @Contract(value = "!null -> !null; null -> null", pure = true)
    default O deseializeOrNull(final R input) {
        return this.deserializeOr(input, null);
    }
    
    @Contract(value = "!null, _ -> !null; null, _ -> param2", pure = true)
    default O deserializeOr(final R input, final O fallback) {
        if (input == null) {
            return fallback;
        }
        return this.deserialize(input);
    }
    
    R serialize(final I component);
    
    @Contract(value = "!null -> !null; null -> null", pure = true)
    default R serializeOrNull(final I component) {
        return this.serializeOr(component, null);
    }
    
    @Contract(value = "!null, _ -> !null; null, _ -> param2", pure = true)
    default R serializeOr(final I component, final R fallback) {
        if (component == null) {
            return fallback;
        }
        return this.serialize(component);
    }
}
