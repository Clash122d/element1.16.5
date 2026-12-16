// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.osgi.service.component.annotations;

public enum ConfigurationPolicy
{
    OPTIONAL("optional"), 
    REQUIRE("require"), 
    IGNORE("ignore");
    
    private final String value;
    
    private ConfigurationPolicy(final String value) {
        this.value = value;
    }
    
    @Override
    public String toString() {
        return this.value;
    }
}
