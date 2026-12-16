// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.schemagen;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.schemagen.xmlschema.Particle;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.schemagen.xmlschema.ContentModelContainer;

enum GroupKind
{
    ALL("all"), 
    SEQUENCE("sequence"), 
    CHOICE("choice");
    
    private final String name;
    
    private GroupKind(final String name) {
        this.name = name;
    }
    
    Particle write(final ContentModelContainer parent) {
        return parent._element(this.name, Particle.class);
    }
}
