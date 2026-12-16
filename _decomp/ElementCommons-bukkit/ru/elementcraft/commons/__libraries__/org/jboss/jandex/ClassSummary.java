// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.Set;

public final class ClassSummary
{
    private final DotName name;
    private final DotName superclassName;
    private final Set<DotName> annotations;
    
    ClassSummary(final DotName name, final DotName superclassName, final Set<DotName> annotations) {
        this.name = name;
        this.superclassName = superclassName;
        this.annotations = annotations;
    }
    
    public DotName name() {
        return this.name;
    }
    
    public DotName superclassName() {
        return this.superclassName;
    }
    
    public Set<DotName> annotations() {
        return this.annotations;
    }
    
    public int annotationsCount() {
        return this.annotations.size();
    }
}
