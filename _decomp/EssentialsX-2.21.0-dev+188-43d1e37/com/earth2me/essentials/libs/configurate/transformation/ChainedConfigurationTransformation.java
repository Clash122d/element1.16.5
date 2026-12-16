// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.transformation;

import com.earth2me.essentials.libs.configurate.ConfigurateException;
import com.earth2me.essentials.libs.configurate.ConfigurationNode;
import java.util.Arrays;

class ChainedConfigurationTransformation implements ConfigurationTransformation
{
    private final ConfigurationTransformation[] transformations;
    
    ChainedConfigurationTransformation(final ConfigurationTransformation[] transformations) {
        this.transformations = Arrays.copyOf(transformations, transformations.length);
    }
    
    @Override
    public void apply(final ConfigurationNode node) throws ConfigurateException {
        ConfigurateException thrown = null;
        for (final ConfigurationTransformation transformation : this.transformations) {
            try {
                transformation.apply(node);
            }
            catch (final ConfigurateException ex) {
                if (thrown == null) {
                    thrown = ex;
                }
                else {
                    thrown.addSuppressed(ex);
                }
            }
        }
        if (thrown != null) {
            throw thrown;
        }
    }
}
