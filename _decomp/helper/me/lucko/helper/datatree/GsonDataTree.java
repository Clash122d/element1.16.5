// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.datatree;

import java.util.Spliterators;
import java.util.Iterator;
import java.util.function.Function;
import java.util.Spliterator;
import java.util.stream.StreamSupport;
import com.google.common.collect.Maps;
import java.util.Map;
import java.util.stream.Stream;
import com.google.gson.JsonObject;
import javax.annotation.Nonnull;
import java.util.Objects;
import com.google.gson.JsonElement;

public class GsonDataTree implements DataTree
{
    private final JsonElement element;
    
    public GsonDataTree(final JsonElement element) {
        this.element = Objects.requireNonNull(element, "element");
    }
    
    public JsonElement getElement() {
        return this.element;
    }
    
    @Nonnull
    @Override
    public GsonDataTree resolve(@Nonnull final Object... path) {
        if (path.length == 0) {
            return this;
        }
        JsonElement o = this.element;
        for (int i = 0; i < path.length; ++i) {
            final Object p = path[i];
            if (p instanceof String) {
                final String memberName = (String)p;
                final JsonObject obj = o.getAsJsonObject();
                if (!obj.has(memberName)) {
                    throw new IllegalArgumentException("Object " + obj + " does not have member: " + memberName);
                }
                o = obj.get(memberName);
            }
            else {
                if (!(p instanceof Number)) {
                    throw new IllegalArgumentException("Unknown path node at index " + i + ": " + p);
                }
                o = o.getAsJsonArray().get(((Number)p).intValue());
            }
        }
        return new GsonDataTree(o);
    }
    
    @Nonnull
    @Override
    public Stream<Map.Entry<String, GsonDataTree>> asObject() {
        return this.element.getAsJsonObject().entrySet().stream().map(entry -> Maps.immutableEntry((Object)entry.getKey(), (Object)new GsonDataTree(entry.getValue())));
    }
    
    @Nonnull
    @Override
    public Stream<GsonDataTree> asArray() {
        return StreamSupport.stream((Spliterator<Object>)this.element.getAsJsonArray().spliterator(), false).map((Function<? super Object, ? extends GsonDataTree>)GsonDataTree::new);
    }
    
    @Nonnull
    @Override
    public Stream<Map.Entry<Integer, GsonDataTree>> asIndexedArray() {
        return StreamSupport.stream(Spliterators.spliteratorUnknownSize((Iterator<? extends Map.Entry<Integer, GsonDataTree>>)new Iterator<Map.Entry<Integer, GsonDataTree>>() {
            private final Iterator<JsonElement> iterator = GsonDataTree.this.element.getAsJsonArray().iterator();
            private int index = 0;
            
            @Override
            public boolean hasNext() {
                return this.iterator.hasNext();
            }
            
            @Override
            public Map.Entry<Integer, GsonDataTree> next() {
                return Maps.immutableEntry((Object)(this.index++), (Object)new GsonDataTree(this.iterator.next()));
            }
        }, 1040), false);
    }
    
    @Nonnull
    @Override
    public String asString() {
        return this.element.getAsString();
    }
    
    @Nonnull
    @Override
    public Number asNumber() {
        return this.element.getAsNumber();
    }
    
    @Override
    public int asInt() {
        return this.element.getAsInt();
    }
    
    @Override
    public double asDouble() {
        return this.element.getAsDouble();
    }
    
    @Override
    public boolean asBoolean() {
        return this.element.getAsBoolean();
    }
}
