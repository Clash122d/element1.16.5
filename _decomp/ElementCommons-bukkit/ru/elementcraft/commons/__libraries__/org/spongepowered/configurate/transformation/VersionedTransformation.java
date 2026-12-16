// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.transformation;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurateException;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurationNode;
import java.util.NavigableMap;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.NodePath;

class VersionedTransformation implements ConfigurationTransformation.Versioned
{
    private final NodePath versionPath;
    private final NavigableMap<Integer, ConfigurationTransformation> versionTransformations;
    
    VersionedTransformation(final NodePath versionPath, final NavigableMap<Integer, ConfigurationTransformation> versionTransformations) {
        this.versionPath = versionPath;
        this.versionTransformations = versionTransformations;
    }
    
    @Override
    public void apply(final ConfigurationNode node) throws ConfigurateException {
        ConfigurateException thrown = null;
        final ConfigurationNode versionNode = node.node(this.versionPath);
        int currentVersion = versionNode.getInt(-1);
        for (final Map.Entry<Integer, ConfigurationTransformation> entry : this.versionTransformations.entrySet()) {
            if (entry.getKey() <= currentVersion) {
                continue;
            }
            try {
                entry.getValue().apply(node);
            }
            catch (final ConfigurateException ex) {
                if (thrown == null) {
                    thrown = ex;
                }
                else {
                    thrown.addSuppressed(ex);
                }
            }
            currentVersion = entry.getKey();
        }
        if (thrown != null) {
            throw thrown;
        }
        versionNode.set(currentVersion);
    }
    
    @Override
    public NodePath versionKey() {
        return this.versionPath;
    }
    
    @Override
    public int latestVersion() {
        return this.versionTransformations.lastKey();
    }
}
