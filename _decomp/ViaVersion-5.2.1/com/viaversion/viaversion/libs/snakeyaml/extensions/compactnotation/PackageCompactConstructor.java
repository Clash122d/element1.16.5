// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.snakeyaml.extensions.compactnotation;

import com.viaversion.viaversion.libs.snakeyaml.LoaderOptions;

public class PackageCompactConstructor extends CompactConstructor
{
    private final String packageName;
    
    public PackageCompactConstructor(final String packageName) {
        super(new LoaderOptions());
        this.packageName = packageName;
    }
    
    @Override
    protected Class<?> getClassForName(final String name) throws ClassNotFoundException {
        if (name.indexOf(46) < 0) {
            try {
                final Class<?> clazz = Class.forName(this.packageName + "." + name);
                return clazz;
            }
            catch (final ClassNotFoundException ex) {}
        }
        return super.getClassForName(name);
    }
}
