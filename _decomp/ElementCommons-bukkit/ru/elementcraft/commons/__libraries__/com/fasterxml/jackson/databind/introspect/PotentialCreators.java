// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect;

import java.util.Collections;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.cfg.MapperConfig;
import java.util.List;

public class PotentialCreators
{
    public PotentialCreator propertiesBased;
    private List<PotentialCreator> explicitDelegating;
    private List<PotentialCreator> implicitDelegatingConstructors;
    private List<PotentialCreator> implicitDelegatingFactories;
    
    public void setPropertiesBased(final MapperConfig<?> config, final PotentialCreator ctor, final String mode) {
        if (this.propertiesBased != null) {
            throw new IllegalArgumentException(String.format("Conflicting property-based creators: already had %s creator %s, encountered another: %s", mode, this.propertiesBased.creator(), ctor.creator()));
        }
        this.propertiesBased = ctor.introspectParamNames(config);
    }
    
    public void addExplicitDelegating(final PotentialCreator ctor) {
        if (this.explicitDelegating == null) {
            this.explicitDelegating = new ArrayList<PotentialCreator>();
        }
        this.explicitDelegating.add(ctor);
    }
    
    public void setImplicitDelegating(final List<PotentialCreator> implicitConstructors, final List<PotentialCreator> implicitFactories) {
        this.implicitDelegatingConstructors = implicitConstructors;
        this.implicitDelegatingFactories = implicitFactories;
    }
    
    public boolean hasDelegating() {
        return this.explicitDelegating != null && !this.explicitDelegating.isEmpty();
    }
    
    public boolean hasPropertiesBased() {
        return this.propertiesBased != null;
    }
    
    public boolean hasPropertiesBasedOrDelegating() {
        return this.propertiesBased != null || (this.explicitDelegating != null && !this.explicitDelegating.isEmpty());
    }
    
    public List<PotentialCreator> getExplicitDelegating() {
        return (this.explicitDelegating == null) ? Collections.emptyList() : this.explicitDelegating;
    }
    
    public List<PotentialCreator> getImplicitDelegatingFactories() {
        return (this.implicitDelegatingFactories == null) ? Collections.emptyList() : this.implicitDelegatingFactories;
    }
    
    public List<PotentialCreator> getImplicitDelegatingConstructors() {
        return (this.implicitDelegatingConstructors == null) ? Collections.emptyList() : this.implicitDelegatingConstructors;
    }
}
