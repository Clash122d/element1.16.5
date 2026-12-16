// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft;

import com.viaversion.viaversion.api.connection.StorableObject;

public class ClientWorld implements StorableObject
{
    private Environment environment;
    
    public ClientWorld() {
        this.environment = Environment.NORMAL;
    }
    
    public ClientWorld(final Environment environment) {
        this.environment = Environment.NORMAL;
        this.environment = environment;
    }
    
    public Environment getEnvironment() {
        return this.environment;
    }
    
    public boolean setEnvironment(final int environmentId) {
        final int previousEnvironmentId = this.environment.id();
        this.environment = Environment.getEnvironmentById(environmentId);
        return previousEnvironmentId != environmentId;
    }
}
