// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.transformation;

import java.util.List;
import java.util.Arrays;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurateException;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.ConfigurationNode;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.NodePath;
import java.util.Map;

final class SingleConfigurationTransformation implements ConfigurationTransformation
{
    private final MoveStrategy strategy;
    private final Map<NodePath, TransformAction> actions;
    private final ThreadLocal<MutableNodePath> sharedPath;
    
    SingleConfigurationTransformation(final Map<NodePath, TransformAction> actions, final MoveStrategy strategy) {
        this.sharedPath = ThreadLocal.withInitial((Supplier<? extends MutableNodePath>)MutableNodePath::new);
        this.actions = actions;
        this.strategy = strategy;
    }
    
    @Override
    public void apply(final ConfigurationNode node) throws ConfigurateException {
        ConfigurateException thrown = null;
        for (final Map.Entry<NodePath, TransformAction> ent : this.actions.entrySet()) {
            try {
                this.applySingleAction(node, ent.getKey().array(), 0, node, ent.getValue());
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
    
    private void applySingleAction(final ConfigurationNode start, final Object[] path, final int startIdx, ConfigurationNode node, final TransformAction action) throws ConfigurateException {
        ConfigurateException thrown = null;
        for (int i = startIdx; i < path.length; ++i) {
            if (path[i] == SingleConfigurationTransformation.WILDCARD_OBJECT) {
                if (node.isList()) {
                    final List<? extends ConfigurationNode> children = node.childrenList();
                    for (int di = 0; di < children.size(); ++di) {
                        path[i] = di;
                        try {
                            this.applySingleAction(start, path, i + 1, (ConfigurationNode)children.get(di), action);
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
                    path[i] = SingleConfigurationTransformation.WILDCARD_OBJECT;
                }
                else {
                    if (!node.isMap()) {
                        return;
                    }
                    for (final Map.Entry<Object, ? extends ConfigurationNode> ent : node.childrenMap().entrySet()) {
                        path[i] = ent.getKey();
                        try {
                            this.applySingleAction(start, path, i + 1, (ConfigurationNode)ent.getValue(), action);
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
                    path[i] = SingleConfigurationTransformation.WILDCARD_OBJECT;
                }
                return;
            }
            node = node.node(path[i]);
            if (node.virtual()) {
                return;
            }
        }
        final MutableNodePath nodePath = this.sharedPath.get();
        nodePath.arr = path;
        final Object[] transformedPath = action.visitPath(nodePath, node);
        if (transformedPath != null && !Arrays.equals(path, transformedPath)) {
            this.strategy.move(node, start.node(transformedPath));
            node.raw(null);
        }
    }
}
