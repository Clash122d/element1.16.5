// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.snakeyaml.constructor;

import us.ajg0702.leaderboards.libs.snakeyaml.error.YAMLException;
import us.ajg0702.leaderboards.libs.snakeyaml.nodes.Node;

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
