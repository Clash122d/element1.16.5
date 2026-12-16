// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.configurate.loader;

import com.earth2me.essentials.libs.kyori.option.OptionState;
import java.net.URL;
import com.earth2me.essentials.libs.configurate.ConfigurationNode;
import java.nio.file.Path;
import com.earth2me.essentials.libs.configurate.util.UnmodifiableCollections;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import com.earth2me.essentials.libs.configurate.ScopedConfigurationNode;

public abstract class AbstractConfigurationFormat<N extends ScopedConfigurationNode<N>, L extends AbstractConfigurationLoader<N>, B extends AbstractConfigurationLoader.Builder<B, L>> implements ConfigurationFormat
{
    private final String id;
    private final Supplier<B> builderMaker;
    private final Set<String> supportedExtensions;
    
    protected AbstractConfigurationFormat(final String id, final Supplier<B> builderMaker, final Set<String> supportedExtensions) {
        this.id = Objects.requireNonNull(id, "id");
        this.builderMaker = Objects.requireNonNull(builderMaker, "builderMaker");
        this.supportedExtensions = UnmodifiableCollections.copyOf((Set<String>)Objects.requireNonNull((Set<E>)supportedExtensions, "supportedExtensions"));
    }
    
    @Override
    public String id() {
        return this.id;
    }
    
    @Override
    public Set<String> supportedExtensions() {
        return this.supportedExtensions;
    }
    
    @Override
    public ConfigurationLoader<?> create(final Path file) {
        return ((AbstractConfigurationLoader.Builder<AbstractConfigurationLoader.Builder<AbstractConfigurationLoader.Builder<AbstractConfigurationLoader.Builder<AbstractConfigurationLoader.Builder<T, ConfigurationLoader<?>>, ConfigurationLoader<?>>, ConfigurationLoader<?>>, ConfigurationLoader<?>>, AbstractConfigurationLoader>)this.builderMaker.get()).path(file).build();
    }
    
    @Override
    public ConfigurationLoader<?> create(final Path file, final ConfigurationNode options) {
        return ((AbstractConfigurationLoader.Builder<T, ConfigurationLoader<?>>)((AbstractConfigurationLoader.Builder<AbstractConfigurationLoader.Builder<B, L>, L>)this.builderMaker.get()).editOptions(opts -> opts.values(ValueSources.node(options))).path(file)).build();
    }
    
    @Override
    public ConfigurationLoader<?> create(final URL url) {
        return ((AbstractConfigurationLoader.Builder<AbstractConfigurationLoader.Builder<AbstractConfigurationLoader.Builder<AbstractConfigurationLoader.Builder<AbstractConfigurationLoader.Builder<T, ConfigurationLoader<?>>, ConfigurationLoader<?>>, ConfigurationLoader<?>>, ConfigurationLoader<?>>, AbstractConfigurationLoader>)this.builderMaker.get()).url(url).build();
    }
    
    @Override
    public ConfigurationLoader<?> create(final URL url, final ConfigurationNode options) {
        return ((AbstractConfigurationLoader.Builder<T, ConfigurationLoader<?>>)((AbstractConfigurationLoader.Builder<AbstractConfigurationLoader.Builder<B, L>, L>)this.builderMaker.get()).editOptions(opts -> opts.values(ValueSources.node(options))).url(url)).build();
    }
}
