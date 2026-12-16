// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.transformation;

import java.util.function.Consumer;
import java.util.Map;
import java.util.Comparator;
import java.util.TreeMap;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.NodePath;
import java.util.NavigableMap;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurateException;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurationNode;
import java.util.Objects;

@FunctionalInterface
public interface ConfigurationTransformation
{
    public static final Object WILDCARD_OBJECT = new Object();
    
    default ConfigurationTransformation empty() {
        return node -> {};
    }
    
    default Builder builder() {
        return new Builder();
    }
    
    default VersionedBuilder versionedBuilder() {
        return new VersionedBuilder();
    }
    
    default ConfigurationTransformation chain(final ConfigurationTransformation... transformations) {
        if (Objects.requireNonNull(transformations, "transformations").length == 0) {
            throw new IllegalArgumentException("Cannot chain an empty array of transformations!");
        }
        if (transformations.length == 1) {
            return transformations[0];
        }
        return new ChainedConfigurationTransformation(transformations);
    }
    
    void apply(final ConfigurationNode node) throws ConfigurateException;
    
    public static final class Builder
    {
        private MoveStrategy strategy;
        private final NavigableMap<NodePath, TransformAction> actions;
        
        Builder() {
            this.strategy = MoveStrategy.OVERWRITE;
            this.actions = new TreeMap<NodePath, TransformAction>(NodePathComparator.INSTANCE);
        }
        
        public Builder addAction(final NodePath path, final TransformAction action) {
            this.actions.put(Objects.requireNonNull(path, "path"), Objects.requireNonNull(action, "action"));
            return this;
        }
        
        public MoveStrategy moveStrategy() {
            return this.strategy;
        }
        
        public Builder moveStrategy(final MoveStrategy strategy) {
            this.strategy = Objects.requireNonNull(strategy, "strategy");
            return this;
        }
        
        public ConfigurationTransformation build() {
            if (this.actions.isEmpty()) {
                throw new IllegalArgumentException("At least one action must be specified to build a transformation");
            }
            return new SingleConfigurationTransformation(this.actions, this.strategy);
        }
    }
    
    public static final class VersionedBuilder
    {
        private NodePath versionKey;
        private final NavigableMap<Integer, ConfigurationTransformation> versions;
        
        VersionedBuilder() {
            this.versionKey = NodePath.path("version");
            this.versions = new TreeMap<Integer, ConfigurationTransformation>();
        }
        
        public VersionedBuilder versionKey(final Object... versionKey) {
            this.versionKey = NodePath.of(versionKey);
            return this;
        }
        
        public VersionedBuilder addVersion(final int version, final ConfigurationTransformation transformation) {
            if (version < 0) {
                throw new IllegalArgumentException("Version must be at least 0");
            }
            if (this.versions.putIfAbsent(version, Objects.requireNonNull(transformation, "transformation")) != null) {
                throw new IllegalArgumentException("Version '" + version + "' has been specified multiple times.");
            }
            return this;
        }
        
        public VersionedBuilder addVersion(final int version, final ConfigurationTransformation... transformations) {
            return this.addVersion(version, ConfigurationTransformation.chain(transformations));
        }
        
        public VersionedBuilder makeVersion(final int version, final Consumer<? super Builder> maker) {
            final Builder builder = ConfigurationTransformation.builder();
            maker.accept(builder);
            return this.addVersion(version, builder.build());
        }
        
        public Versioned build() {
            if (this.versions.isEmpty()) {
                throw new IllegalArgumentException("At least one version must be specified to build a transformation");
            }
            return new VersionedTransformation(this.versionKey, this.versions);
        }
    }
    
    public interface Versioned extends ConfigurationTransformation
    {
        public static final int VERSION_UNKNOWN = -1;
        
        NodePath versionKey();
        
        int latestVersion();
        
        default int version(final ConfigurationNode node) {
            return node.node(this.versionKey()).getInt(-1);
        }
    }
}
