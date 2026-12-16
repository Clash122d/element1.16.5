// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.features;

public abstract class AbstractFeature
{
    protected final String name;
    protected boolean enabled;
    
    public AbstractFeature(final String name) {
        this.enabled = false;
        this.name = name;
    }
    
    public boolean isEnabled() {
        return this.enabled;
    }
    
    public boolean toggle() {
        if (this.isEnabled()) {
            this.disable();
        }
        else {
            this.enable();
        }
        return this.isEnabled();
    }
    
    public String getName() {
        return this.name;
    }
    
    public abstract void reload();
    
    public abstract void enable();
    
    public abstract void disable();
    
    public abstract void destroy();
    
    public abstract String getDescription();
}
