// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.util;

import java.util.function.Function;
import blib.com.mojang.serialization.DataResult;
import org.by1337.blib.chat.util.InvalidCharacters;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import blib.com.mojang.serialization.Codec;

public class NameKey
{
    public static Codec<NameKey> CODEC;
    private final String name;
    
    public NameKey(@NotNull final String name) {
        Objects.requireNonNull(name, "name is null");
        InvalidCharacters.validate(name);
        this.name = name;
    }
    
    public static DataResult<NameKey> validate(final String id) {
        try {
            return DataResult.success(new NameKey(id));
        }
        catch (final IllegalArgumentException e) {
            return DataResult.error(() -> "Not a valid name: " + id + " " + e.getMessage());
        }
    }
    
    @Deprecated
    public NameKey(@NotNull final String name, final boolean isRoot) {
        this(name);
    }
    
    @NotNull
    public String getName() {
        return this.name;
    }
    
    @NotNull
    public String getKey() {
        return this.name;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o instanceof final NameKey nameKey) {
            return Objects.equals(this.getName(), nameKey.getName());
        }
        return false;
    }
    
    public int compareTo(final NameKey nameKey) {
        return this.name.compareTo(nameKey.name);
    }
    
    @Override
    public int hashCode() {
        return this.getName().hashCode();
    }
    
    @Override
    public String toString() {
        return "NameKey{name='" + this.name + "'}";
    }
    
    static {
        NameKey.CODEC = Codec.STRING.comapFlatMap((Function<? super Object, ? extends DataResult<? extends NameKey>>)NameKey::validate, (Function<? super NameKey, ?>)NameKey::getKey);
    }
}
