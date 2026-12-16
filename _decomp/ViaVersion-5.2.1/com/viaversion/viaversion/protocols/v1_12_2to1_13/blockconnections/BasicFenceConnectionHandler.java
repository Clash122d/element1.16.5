// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_12_2to1_13.blockconnections;

import java.util.ArrayList;
import java.util.List;

public class BasicFenceConnectionHandler extends AbstractFenceConnectionHandler
{
    static List<ConnectionData.ConnectorInitAction> init() {
        final List<ConnectionData.ConnectorInitAction> actions = new ArrayList<ConnectionData.ConnectorInitAction>();
        actions.add(new BasicFenceConnectionHandler("fence").getInitAction("minecraft:oak_fence"));
        actions.add(new BasicFenceConnectionHandler("fence").getInitAction("minecraft:birch_fence"));
        actions.add(new BasicFenceConnectionHandler("fence").getInitAction("minecraft:jungle_fence"));
        actions.add(new BasicFenceConnectionHandler("fence").getInitAction("minecraft:dark_oak_fence"));
        actions.add(new BasicFenceConnectionHandler("fence").getInitAction("minecraft:acacia_fence"));
        actions.add(new BasicFenceConnectionHandler("fence").getInitAction("minecraft:spruce_fence"));
        return actions;
    }
    
    public BasicFenceConnectionHandler(final String blockConnections) {
        super(blockConnections);
    }
}
