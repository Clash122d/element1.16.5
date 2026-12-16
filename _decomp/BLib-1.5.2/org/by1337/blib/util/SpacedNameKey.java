// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.util;

import blib.com.mojang.serialization.DataResult;
import blib.com.mojang.serialization.DynamicOps;
import blib.com.mojang.serialization.codecs.PrimitiveCodec;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import blib.com.mojang.serialization.Codec;

public class SpacedNameKey implements SpacedNamed
{
    public static Codec<SpacedNameKey> CODEC;
    private final NameKey space;
    private final NameKey name;
    
    public SpacedNameKey(@NotNull final NameKey space, @NotNull final NameKey name) {
        Objects.requireNonNull(space, "space is null");
        Objects.requireNonNull(name, "name is null");
        this.space = space;
        this.name = name;
    }
    
    public SpacedNameKey(@NotNull final String space, @NotNull final String name) {
        Objects.requireNonNull(space, "space is null");
        Objects.requireNonNull(name, "name is null");
        this.space = new NameKey(space);
        this.name = new NameKey(name);
    }
    
    public SpacedNameKey(@NotNull final String spacedNameKey) {
        Objects.requireNonNull(spacedNameKey, "spacedNameKey is null");
        if (!spacedNameKey.contains(":")) {
            throw new IllegalArgumentException("Expected <space>:<name>");
        }
        final String[] arr = spacedNameKey.split(":");
        if (arr.length != 2) {
            throw new IllegalArgumentException("Expected <space>:<name>");
        }
        this.space = new NameKey(arr[0]);
        this.name = new NameKey(arr[1]);
    }
    
    public static SpacedNameKey fromString(@NotNull final String spacedName, @NotNull final String defaultSpace) {
        Objects.requireNonNull(spacedName, "spacedName is null");
        Objects.requireNonNull(defaultSpace, "defaultSpace is null");
        if (spacedName.contains(":")) {
            return new SpacedNameKey(spacedName);
        }
        return new SpacedNameKey(defaultSpace, spacedName);
    }
    
    @NotNull
    public NameKey getSpace() {
        return this.space;
    }
    
    @NotNull
    public NameKey getName() {
        return this.name;
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.space.getName() + ":" + this.name.getName();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final SpacedNameKey that = (SpacedNameKey)o;
        return Objects.equals(this.space, that.space) && Objects.equals(this.name, that.name);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.space, this.name);
    }
    
    @NotNull
    @Override
    public SpacedNameKey getSpacedName() {
        return this;
    }
    
    static {
        SpacedNameKey.CODEC = new PrimitiveCodec<SpacedNameKey>() {
            @Override
            public <T> DataResult<SpacedNameKey> read(final DynamicOps<T> ops, final T t) {
                return ops.getStringValue(t).flatMap(s -> {
                    try {
                        return DataResult.success(new SpacedNameKey(s));
                    }
                    catch (final IllegalArgumentException e) {
                        return DataResult.error(() -> "Not a valid spaced name: " + s + " " + e.getMessage());
                    }
                });
            }
            
            @Override
            public <T> T write(final DynamicOps<T> ops, final SpacedNameKey spacedNameKey) {
                return ops.createString(spacedNameKey.toString());
            }
        };
    }
}
