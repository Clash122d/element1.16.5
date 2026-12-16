// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.transformation;

import me.lucko.helper.config.ConfigurationNode;
import java.util.Arrays;

class ChainedConfigurationTransformation extends ConfigurationTransformation
{
    private final ConfigurationTransformation[] transformations;
    
    ChainedConfigurationTransformation(final ConfigurationTransformation[] transformations) {
        this.transformations = Arrays.copyOf(transformations, transformations.length);
    }
    
    @Override
    public void apply(final ConfigurationNode node) {
        for (final ConfigurationTransformation transformation : this.transformations) {
            transformation.apply(node);
        }
    }
}
