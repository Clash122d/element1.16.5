// 
// Decompiled by Procyon v0.6.0
// 

package org.objectweb.asm.commons;

import java.util.Collections;
import java.util.Map;

public class SimpleRemapper extends Remapper
{
    private final Map<String, String> mapping;
    
    public SimpleRemapper(final Map<String, String> mapping) {
        this.mapping = mapping;
    }
    
    public SimpleRemapper(final String oldName, final String newName) {
        this.mapping = Collections.singletonMap(oldName, newName);
    }
    
    @Override
    public String mapMethodName(final String owner, final String name, final String descriptor) {
        final String remappedName = this.map(owner + '.' + name + descriptor);
        return (remappedName == null) ? name : remappedName;
    }
    
    @Override
    public String mapInvokeDynamicMethodName(final String name, final String descriptor) {
        final String remappedName = this.map('.' + name + descriptor);
        return (remappedName == null) ? name : remappedName;
    }
    
    @Override
    public String mapAnnotationAttributeName(final String descriptor, final String name) {
        final String remappedName = this.map(descriptor + '.' + name);
        return (remappedName == null) ? name : remappedName;
    }
    
    @Override
    public String mapFieldName(final String owner, final String name, final String descriptor) {
        final String remappedName = this.map(owner + '.' + name);
        return (remappedName == null) ? name : remappedName;
    }
    
    @Override
    public String map(final String key) {
        return this.mapping.get(key);
    }
}
