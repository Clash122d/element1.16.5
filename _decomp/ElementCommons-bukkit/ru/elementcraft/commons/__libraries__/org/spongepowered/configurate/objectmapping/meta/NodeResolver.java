// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.meta;

import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ScopedConfigurationNode;
import java.lang.reflect.AnnotatedElement;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.BasicConfigurationNode;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurationNode;

public interface NodeResolver
{
    public static final NodeResolver SKIP_FIELD = parent -> null;
    
    ConfigurationNode resolve(final ConfigurationNode parent);
    
    default Factory nodeKey() {
        return (name, element) -> {
            if (element.isAnnotationPresent(NodeKey.class)) {
                return node -> ((ScopedConfigurationNode<NodeResolver>)BasicConfigurationNode.root(node.options())).raw(node.key());
            }
            else {
                return null;
            }
        };
    }
    
    default Factory keyFromSetting() {
        return (name, element) -> {
            if (element.isAnnotationPresent(Setting.class)) {
                final String key = element.getAnnotation(Setting.class).value();
                if (!key.isEmpty()) {
                    return node -> node.node(key);
                }
            }
            return null;
        };
    }
    
    default Factory onlyWithAnnotation(final Class<? extends Annotation> annotation) {
        return (name, element) -> {
            if (!element.isAnnotationPresent(annotation)) {
                return NodeResolver.SKIP_FIELD;
            }
            else {
                return null;
            }
        };
    }
    
    default Factory onlyWithSetting() {
        return onlyWithAnnotation(Setting.class);
    }
    
    default Factory nodeFromParent() {
        return (name, element) -> {
            final Setting setting = element.getAnnotation(Setting.class);
            if (setting != null && setting.nodeFromParent()) {
                return node -> node;
            }
            else {
                return null;
            }
        };
    }
    
    public interface Factory
    {
        NodeResolver make(final String name, final AnnotatedElement element);
    }
}
