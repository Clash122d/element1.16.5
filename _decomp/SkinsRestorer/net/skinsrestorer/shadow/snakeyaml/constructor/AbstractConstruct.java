// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.snakeyaml.constructor;

import net.skinsrestorer.shadow.snakeyaml.error.YAMLException;
import net.skinsrestorer.shadow.snakeyaml.nodes.Node;

public abstract class AbstractConstruct implements Construct
{
    @Override
    public void construct2ndStep(final Node node, final Object data) {
        if (node.isTwoStepsConstruction()) {
            throw new IllegalStateException("Not Implemented in " + this.getClass().getName());
        }
        throw new YAMLException("Unexpected recursive structure for Node: " + node);
    }
}
