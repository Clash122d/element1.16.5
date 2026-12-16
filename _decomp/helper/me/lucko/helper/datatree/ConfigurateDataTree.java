// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.datatree;

import me.lucko.helper.config.Types;
import java.util.stream.StreamSupport;
import java.util.Spliterators;
import java.util.Iterator;
import java.util.function.Function;
import com.google.common.collect.Maps;
import com.google.common.base.Preconditions;
import java.util.Map;
import java.util.stream.Stream;
import javax.annotation.Nonnull;
import java.util.Objects;
import me.lucko.helper.config.ConfigurationNode;

public class ConfigurateDataTree implements DataTree
{
    private final ConfigurationNode node;
    
    public ConfigurateDataTree(final ConfigurationNode node) {
        this.node = Objects.requireNonNull(node, "node");
    }
    
    public ConfigurationNode getNode() {
        return this.node;
    }
    
    @Nonnull
    @Override
    public ConfigurateDataTree resolve(@Nonnull final Object... path) {
        return new ConfigurateDataTree(this.node.getNode(path));
    }
    
    @Nonnull
    @Override
    public Stream<Map.Entry<String, ConfigurateDataTree>> asObject() {
        Preconditions.checkState(this.node.hasMapChildren(), (Object)"node does not have map children");
        return this.node.getChildrenMap().entrySet().stream().map(entry -> Maps.immutableEntry((Object)entry.getKey().toString(), (Object)new ConfigurateDataTree(entry.getValue())));
    }
    
    @Nonnull
    @Override
    public Stream<ConfigurateDataTree> asArray() {
        Preconditions.checkState(this.node.hasListChildren(), (Object)"node does not have list children");
        return this.node.getChildrenList().stream().map((Function<? super Object, ? extends ConfigurateDataTree>)ConfigurateDataTree::new);
    }
    
    @Nonnull
    @Override
    public Stream<Map.Entry<Integer, ConfigurateDataTree>> asIndexedArray() {
        Preconditions.checkState(this.node.hasListChildren(), (Object)"node does not have list children");
        return StreamSupport.stream(Spliterators.spliteratorUnknownSize((Iterator<? extends Map.Entry<Integer, ConfigurateDataTree>>)new Iterator<Map.Entry<Integer, ConfigurateDataTree>>() {
            private final Iterator<? extends ConfigurationNode> iterator = ConfigurateDataTree.this.node.getChildrenList().iterator();
            private int index = 0;
            
            @Override
            public boolean hasNext() {
                return this.iterator.hasNext();
            }
            
            @Override
            public Map.Entry<Integer, ConfigurateDataTree> next() {
                return Maps.immutableEntry((Object)(this.index++), (Object)new ConfigurateDataTree((ConfigurationNode)this.iterator.next()));
            }
        }, 1040), false);
    }
    
    @Nonnull
    @Override
    public String asString() {
        return this.node.getValue(Types::asString);
    }
    
    @Nonnull
    @Override
    public Number asNumber() {
        return this.node.getValue(Types::asDouble);
    }
    
    @Override
    public int asInt() {
        return this.node.getValue(Types::asInt);
    }
    
    @Override
    public double asDouble() {
        return this.node.getValue(Types::asDouble);
    }
    
    @Override
    public boolean asBoolean() {
        return this.node.getValue(Types::asBoolean);
    }
}
