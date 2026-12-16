// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.datatree;

import java.util.Map;
import java.util.stream.Stream;
import me.lucko.helper.config.ConfigurationNode;
import javax.annotation.Nonnull;
import com.google.gson.JsonElement;

public interface DataTree
{
    @Nonnull
    default GsonDataTree from(@Nonnull final JsonElement element) {
        return new GsonDataTree(element);
    }
    
    @Nonnull
    default ConfigurateDataTree from(@Nonnull final ConfigurationNode node) {
        return new ConfigurateDataTree(node);
    }
    
    @Nonnull
    DataTree resolve(@Nonnull final Object... p0);
    
    @Nonnull
    Stream<? extends Map.Entry<String, ? extends DataTree>> asObject();
    
    @Nonnull
    Stream<? extends DataTree> asArray();
    
    @Nonnull
    Stream<? extends Map.Entry<Integer, ? extends DataTree>> asIndexedArray();
    
    @Nonnull
    String asString();
    
    @Nonnull
    Number asNumber();
    
    int asInt();
    
    double asDouble();
    
    boolean asBoolean();
}
