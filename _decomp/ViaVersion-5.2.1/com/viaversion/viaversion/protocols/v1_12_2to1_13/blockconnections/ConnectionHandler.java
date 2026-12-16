// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_12_2to1_13.blockconnections;

import com.viaversion.viaversion.api.minecraft.BlockPosition;
import com.viaversion.viaversion.api.connection.UserConnection;

@FunctionalInterface
public interface ConnectionHandler
{
    int connect(final UserConnection p0, final BlockPosition p1, final int p2);
    
    default int getBlockData(final UserConnection user, final BlockPosition position) {
        return ConnectionData.blockConnectionProvider.getBlockData(user, position.x(), position.y(), position.z());
    }
}
