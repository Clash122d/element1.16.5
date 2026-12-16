// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.AbstractList;

class MethodInfoGenerator extends AbstractList<MethodInfo>
{
    private final MethodInternal[] methods;
    private final ClassInfo clazz;
    private final byte[] positions;
    
    public MethodInfoGenerator(final ClassInfo clazz, final MethodInternal[] methods, final byte[] positions) {
        this.clazz = clazz;
        this.methods = methods;
        this.positions = positions;
    }
    
    @Override
    public MethodInfo get(final int i) {
        final MethodInternal method = (this.positions.length > 0) ? this.methods[this.positions[i] & 0xFF] : this.methods[i];
        return new MethodInfo(this.clazz, method);
    }
    
    @Override
    public int size() {
        return this.methods.length;
    }
}
