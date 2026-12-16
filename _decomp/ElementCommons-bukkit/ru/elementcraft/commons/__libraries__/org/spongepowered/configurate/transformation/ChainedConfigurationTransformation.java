// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.transformation;

import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurateException;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurationNode;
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
