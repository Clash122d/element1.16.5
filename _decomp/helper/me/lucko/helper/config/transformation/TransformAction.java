// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.transformation;

import me.lucko.helper.config.ConfigurationNode;

@FunctionalInterface
public interface TransformAction
{
    Object[] visitPath(final ConfigurationTransformation.NodePath inputPath, final ConfigurationNode valueAtPath);
}
