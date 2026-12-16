// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.types.families;

import java.util.Objects;
import blib.com.mojang.datafixers.FamilyOptic;
import blib.com.mojang.datafixers.TypedOptic;
import java.util.function.IntFunction;
import blib.com.mojang.datafixers.types.Type;

public interface TypeFamily
{
    Type<?> apply(final int p0);
    
    default <A, B> FamilyOptic<A, B> familyOptic(final IntFunction<TypedOptic<?, ?, A, B>> optics) {
        Objects.requireNonNull(optics);
        return optics::apply;
    }
}
