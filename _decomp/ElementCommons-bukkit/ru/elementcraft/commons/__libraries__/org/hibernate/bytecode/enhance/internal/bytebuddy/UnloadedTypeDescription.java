// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.bytebuddy;

import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.UnloadedClass;

class UnloadedTypeDescription implements UnloadedClass
{
    private final TypeDescription typeDescription;
    
    UnloadedTypeDescription(final TypeDescription typeDescription) {
        this.typeDescription = typeDescription;
    }
    
    @Override
    public boolean hasAnnotation(final Class<? extends Annotation> annotationType) {
        return this.typeDescription.getDeclaredAnnotations().isAnnotationPresent(annotationType);
    }
    
    @Override
    public String getName() {
        return this.typeDescription.getName();
    }
}
