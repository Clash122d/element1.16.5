// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.net.kyori.adventure.text.serializer;

import lonelibs.org.jetbrains.annotations.Contract;
import lonelibs.org.jetbrains.annotations.Nullable;
import lonelibs.org.jetbrains.annotations.NotNull;
import lonelibs.net.kyori.adventure.text.Component;

public interface ComponentDecoder<S, O extends Component>
{
    @NotNull
    O deserialize(@NotNull final S input);
    
    @Contract(value = "!null -> !null; null -> null", pure = true)
    @Nullable
    default O deserializeOrNull(@Nullable final S input) {
        return this.deserializeOr(input, null);
    }
    
    @Contract(value = "!null, _ -> !null; null, _ -> param2", pure = true)
    @Nullable
    default O deserializeOr(@Nullable final S input, @Nullable final O fallback) {
        if (input == null) {
            return fallback;
        }
        return this.deserialize(input);
    }
}
