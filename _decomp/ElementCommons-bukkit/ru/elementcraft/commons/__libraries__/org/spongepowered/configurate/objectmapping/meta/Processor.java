// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.meta;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.ResourceBundle;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.CommentedConfigurationNodeIntermediary;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurationNode;

@FunctionalInterface
public interface Processor<V>
{
    void process(final V value, final ConfigurationNode destination);
    
    default Factory<Comment, Object> comments() {
        return (data, fieldType) -> (value, destination) -> {
            if (destination instanceof CommentedConfigurationNodeIntermediary) {
                final CommentedConfigurationNodeIntermediary commented = (CommentedConfigurationNodeIntermediary)destination;
                if (data.override()) {
                    commented.comment(data.value());
                }
                else {
                    commented.commentIfAbsent(data.value());
                }
            }
        };
    }
    
    default Factory<Comment, Object> localizedComments(final ResourceBundle source) {
        return (data, fieldType) -> {
            final String translated = Localization.key(source, data.value());
            return (value, destination) -> {
                if (destination instanceof CommentedConfigurationNodeIntermediary) {
                    final CommentedConfigurationNodeIntermediary commented = (CommentedConfigurationNodeIntermediary)destination;
                    if (data.override()) {
                        commented.comment(translated);
                    }
                    else {
                        commented.commentIfAbsent(translated);
                    }
                }
            };
        };
    }
    
    @FunctionalInterface
    public interface Factory<A extends Annotation, T>
    {
        Processor<T> make(final A data, final Type value);
    }
}
