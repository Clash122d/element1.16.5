// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.snakeyaml.constructor;

import com.sekwah.advancedportals.shadowed.snakeyaml.error.YAMLException;
import com.sekwah.advancedportals.shadowed.snakeyaml.nodes.Node;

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
