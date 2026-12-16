// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_8to1_9.provider;

import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.protocols.v1_8to1_9.Protocol1_8To1_9;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.platform.providers.Provider;

public class EntityIdProvider implements Provider
{
    public int getEntityId(final UserConnection user) throws Exception {
        return user.getEntityTracker(Protocol1_8To1_9.class).clientEntityId();
    }
}
