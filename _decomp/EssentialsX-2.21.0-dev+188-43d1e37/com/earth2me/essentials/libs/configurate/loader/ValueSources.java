// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.loader;

import com.earth2me.essentials.libs.configurate.serialize.SerializationException;
import com.earth2me.essentials.libs.kyori.option.Option;
import java.util.regex.Pattern;
import java.util.Objects;
import com.earth2me.essentials.libs.kyori.option.value.ValueSource;
import com.earth2me.essentials.libs.configurate.ConfigurationNode;

final class ValueSources
{
    private ValueSources() {
    }
    
    public static ValueSource node(final ConfigurationNode node) {
        return new Node(Objects.requireNonNull(node, "node"));
    }
    
    static final class Node implements ValueSource
    {
        private static final Pattern PATH_SPLIT;
        private final ConfigurationNode source;
        
        Node(final ConfigurationNode source) {
            this.source = source;
        }
        
        @Override
        public <T> T value(final Option<T> option) {
            final String[] path = Node.PATH_SPLIT.split(option.id(), -1);
            try {
                return this.source.node((Object[])path).get(option.valueType().type());
            }
            catch (final SerializationException ex) {
                throw new IllegalArgumentException(ex);
            }
        }
        
        static {
            PATH_SPLIT = Pattern.compile("[:/]");
        }
    }
}
