// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java;

import java.lang.reflect.AnnotatedElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.XPackage;

final class JavaXPackage extends JavaXAnnotatedElement implements XPackage
{
    public JavaXPackage(final Package pkg, final JavaReflectionManager factory) {
        super(pkg, factory);
    }
    
    @Override
    public String getName() {
        return ((Package)this.toAnnotatedElement()).getName();
    }
}
