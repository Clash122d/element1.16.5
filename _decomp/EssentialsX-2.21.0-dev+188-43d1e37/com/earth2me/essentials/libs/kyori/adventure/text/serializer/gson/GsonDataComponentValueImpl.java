// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.kyori.adventure.text.serializer.gson;

import com.google.gson.JsonNull;
import com.earth2me.essentials.libs.kyori.adventure.text.event.DataComponentValue;
import java.util.Objects;
import org.jetbrains.annotations.Nullable;
import com.earth2me.essentials.libs.kyori.examination.Examinable;
import com.earth2me.essentials.libs.kyori.adventure.internal.Internals;
import com.earth2me.essentials.libs.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import org.jetbrains.annotations.NotNull;
import com.google.gson.JsonElement;

class GsonDataComponentValueImpl implements GsonDataComponentValue
{
    private final JsonElement element;
    
    GsonDataComponentValueImpl(@NotNull final JsonElement element) {
        this.element = element;
    }
    
    @NotNull
    @Override
    public JsonElement element() {
        return this.element;
    }
    
    @NotNull
    @Override
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("element", this.element));
    }
    
    @Override
    public String toString() {
        return Internals.toString(this);
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || this.getClass() != other.getClass()) {
            return false;
        }
        final GsonDataComponentValueImpl that = (GsonDataComponentValueImpl)other;
        return Objects.equals(this.element, that.element);
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(this.element);
    }
    
    static final class RemovedGsonComponentValueImpl extends GsonDataComponentValueImpl implements DataComponentValue.Removed
    {
        static final RemovedGsonComponentValueImpl INSTANCE;
        
        private RemovedGsonComponentValueImpl() {
            super((JsonElement)JsonNull.INSTANCE);
        }
        
        static {
            INSTANCE = new RemovedGsonComponentValueImpl();
        }
    }
}
