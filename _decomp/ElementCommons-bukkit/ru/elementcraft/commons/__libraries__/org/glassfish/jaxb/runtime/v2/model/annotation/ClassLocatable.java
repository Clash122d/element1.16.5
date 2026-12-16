// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.annotation;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.runtime.Location;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.nav.Navigator;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.annotation.Locatable;

public class ClassLocatable<C> implements Locatable
{
    private final Locatable upstream;
    private final C clazz;
    private final Navigator<?, C, ?, ?> nav;
    
    public ClassLocatable(final Locatable upstream, final C clazz, final Navigator<?, C, ?, ?> nav) {
        this.upstream = upstream;
        this.clazz = clazz;
        this.nav = nav;
    }
    
    @Override
    public Locatable getUpstream() {
        return this.upstream;
    }
    
    @Override
    public Location getLocation() {
        return this.nav.getClassLocation(this.clazz);
    }
}
