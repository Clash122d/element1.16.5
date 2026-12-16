// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.injector.context;

import java.util.Collection;
import net.skinsrestorer.shadow.injector.exceptions.InjectorException;
import java.util.ArrayList;
import java.util.List;
import net.skinsrestorer.shadow.injector.Injector;

public class ResolutionContext
{
    private final Injector injector;
    private final ObjectIdentifier originalIdentifier;
    private ObjectIdentifier identifier;
    private List<ResolutionContext> parents;
    
    public ResolutionContext(final Injector injector, final ObjectIdentifier identifier) {
        this.parents = new ArrayList<ResolutionContext>();
        this.injector = injector;
        this.originalIdentifier = identifier;
        this.identifier = identifier;
    }
    
    public Injector getInjector() {
        return this.injector;
    }
    
    public ObjectIdentifier getOriginalIdentifier() {
        return this.originalIdentifier;
    }
    
    public ObjectIdentifier getIdentifier() {
        return this.identifier;
    }
    
    public List<ResolutionContext> getParents() {
        return this.parents;
    }
    
    public void setIdentifier(final ObjectIdentifier identifier) {
        if (this.originalIdentifier.getTypeAsClass().isAssignableFrom(identifier.getTypeAsClass())) {
            this.identifier = identifier;
            return;
        }
        throw new InjectorException("New mapped class '" + identifier.getTypeAsClass() + "' is not a child of original class '" + this.originalIdentifier.getTypeAsClass() + "'");
    }
    
    public ResolutionContext createChildContext(final ObjectIdentifier identifier) {
        final ResolutionContext child = new ResolutionContext(this.injector, identifier);
        child.parents.addAll(this.parents);
        child.parents.add(this);
        return child;
    }
}
