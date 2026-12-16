// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.internal.bytebuddy;

import java.io.IOException;
import java.util.Objects;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.ClassFileLocator;

final class OverridingClassFileLocator implements ClassFileLocator
{
    private final ThreadLocal<HashMap<String, Resolution>> registeredResolutions;
    private final ClassFileLocator parent;
    
    OverridingClassFileLocator(final ClassFileLocator parent) {
        this.registeredResolutions = ThreadLocal.withInitial(() -> new HashMap());
        this.parent = Objects.requireNonNull(parent);
    }
    
    @Override
    public Resolution locate(final String name) throws IOException {
        final Resolution resolution = this.getLocalMap().get(name);
        if (resolution != null) {
            return resolution;
        }
        return this.parent.locate(name);
    }
    
    private HashMap<String, Resolution> getLocalMap() {
        return this.registeredResolutions.get();
    }
    
    @Override
    public void close() {
        this.registeredResolutions.remove();
    }
    
    void put(final String className, final Resolution.Explicit explicit) {
        this.getLocalMap().put(className, explicit);
    }
    
    void remove(final String className) {
        this.getLocalMap().remove(className);
    }
}
