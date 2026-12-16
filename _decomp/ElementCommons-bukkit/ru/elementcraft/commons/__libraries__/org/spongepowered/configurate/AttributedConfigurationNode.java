// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate;

import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.util.CheckedConsumer;

public interface AttributedConfigurationNode extends CommentedConfigurationNodeIntermediary<AttributedConfigurationNode>
{
    public static final String TAG_ROOT = "root";
    
    default ConfigurationNodeFactory<AttributedConfigurationNode> factory() {
        return options -> root("root", options);
    }
    
    default AttributedConfigurationNode root() {
        return root("root", ConfigurationOptions.defaults());
    }
    
    default <E extends Exception> AttributedConfigurationNode root(final CheckedConsumer<? super AttributedConfigurationNode, E> action) throws E, Exception {
        return root().act(action);
    }
    
    default AttributedConfigurationNode root(final String tagName) {
        return root(tagName, ConfigurationOptions.defaults());
    }
    
    default <E extends Exception> AttributedConfigurationNode root(final String tagName, final CheckedConsumer<? super AttributedConfigurationNode, E> action) throws E, Exception {
        return root(tagName).act(action);
    }
    
    default AttributedConfigurationNode root(final String tagName, final ConfigurationOptions options) {
        return new AttributedConfigurationNodeImpl(tagName, null, null, options);
    }
    
    default <E extends Exception> AttributedConfigurationNode root(final String tagName, final ConfigurationOptions options, final CheckedConsumer<? super AttributedConfigurationNode, E> action) throws E, Exception {
        return root(tagName, options).act(action);
    }
    
    String tagName();
    
    AttributedConfigurationNode tagName(final String name);
    
    AttributedConfigurationNode addAttribute(final String name, final String value);
    
    AttributedConfigurationNode removeAttribute(final String name);
    
    AttributedConfigurationNode attributes(final Map<String, String> attributes);
    
    Map<String, String> attributes();
    
    boolean hasAttributes();
    
    String attribute(final String name);
}
