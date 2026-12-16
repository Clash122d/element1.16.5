// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.transformation;

import java.util.List;
import java.util.Arrays;
import java.util.Iterator;
import me.lucko.helper.config.ConfigurationNode;
import java.util.function.Supplier;
import java.util.Map;

class SingleConfigurationTransformation extends ConfigurationTransformation
{
    private final MoveStrategy strategy;
    private final Map<Object[], TransformAction> actions;
    private final ThreadLocal<NodePath> sharedPath;
    
    SingleConfigurationTransformation(final Map<Object[], TransformAction> actions, final MoveStrategy strategy) {
        this.sharedPath = ThreadLocal.withInitial((Supplier<? extends NodePath>)NodePath::new);
        this.actions = actions;
        this.strategy = strategy;
    }
    
    @Override
    public void apply(final ConfigurationNode node) {
        for (final Map.Entry<Object[], TransformAction> ent : this.actions.entrySet()) {
            this.applySingleAction(node, ent.getKey(), 0, node, ent.getValue());
        }
    }
    
    private void applySingleAction(final ConfigurationNode start, final Object[] path, final int startIdx, ConfigurationNode node, final TransformAction action) {
        for (int i = startIdx; i < path.length; ++i) {
            if (path[i] == SingleConfigurationTransformation.WILDCARD_OBJECT) {
                if (node.isList()) {
                    final List<? extends ConfigurationNode> children = node.getChildrenList();
                    for (int di = 0; di < children.size(); ++di) {
                        path[i] = di;
                        this.applySingleAction(start, path, i + 1, (ConfigurationNode)children.get(di), action);
                    }
                    path[i] = SingleConfigurationTransformation.WILDCARD_OBJECT;
                }
                else {
                    if (!node.isMap()) {
                        return;
                    }
                    for (final Map.Entry<Object, ? extends ConfigurationNode> ent : node.getChildrenMap().entrySet()) {
                        path[i] = ent.getKey();
                        this.applySingleAction(start, path, i + 1, (ConfigurationNode)ent.getValue(), action);
                    }
                    path[i] = SingleConfigurationTransformation.WILDCARD_OBJECT;
                }
                return;
            }
            node = node.getNode(path[i]);
            if (node.isVirtual()) {
                return;
            }
        }
        final NodePath nodePath = this.sharedPath.get();
        nodePath.arr = path;
        final Object[] transformedPath = action.visitPath(nodePath, node);
        if (transformedPath != null && !Arrays.equals(path, transformedPath)) {
            this.strategy.move(node, start.getNode(transformedPath));
            node.setValue(null);
        }
    }
}
