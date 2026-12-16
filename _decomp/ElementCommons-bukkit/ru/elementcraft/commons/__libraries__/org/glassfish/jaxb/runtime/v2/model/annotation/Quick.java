// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.annotation;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.runtime.Location;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.annotation.Locatable;
import java.lang.annotation.Annotation;

public abstract class Quick implements Annotation, Locatable, Location
{
    private final Locatable upstream;
    
    protected Quick(final Locatable upstream) {
        this.upstream = upstream;
    }
    
    protected abstract Annotation getAnnotation();
    
    protected abstract Quick newInstance(final Locatable p0, final Annotation p1);
    
    @Override
    public final Location getLocation() {
        return this;
    }
    
    @Override
    public final Locatable getUpstream() {
        return this.upstream;
    }
    
    @Override
    public final String toString() {
        return this.getAnnotation().toString();
    }
}
