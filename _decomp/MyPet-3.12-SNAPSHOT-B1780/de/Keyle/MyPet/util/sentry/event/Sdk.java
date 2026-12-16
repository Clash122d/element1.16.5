// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.event;

import java.util.Set;
import java.io.Serializable;

public class Sdk implements Serializable
{
    private String name;
    private String version;
    private Set<String> integrations;
    
    public Sdk(final String name, final String version, final Set<String> integrations) {
        this.name = name;
        this.version = version;
        this.integrations = integrations;
    }
    
    public String getName() {
        return this.name;
    }
    
    public String getVersion() {
        return this.version;
    }
    
    public Set<String> getIntegrations() {
        return this.integrations;
    }
}
