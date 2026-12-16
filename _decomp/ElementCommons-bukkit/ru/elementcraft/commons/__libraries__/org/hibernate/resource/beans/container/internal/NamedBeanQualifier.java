// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.internal;

import ru.elementcraft.commons.__libraries__.jakarta.inject.Named;
import jakarta.enterprise.util.AnnotationLiteral;

public class NamedBeanQualifier extends AnnotationLiteral<Named> implements Named
{
    private final String name;
    
    NamedBeanQualifier(final String name) {
        this.name = name;
    }
    
    public String value() {
        return this.name;
    }
}
