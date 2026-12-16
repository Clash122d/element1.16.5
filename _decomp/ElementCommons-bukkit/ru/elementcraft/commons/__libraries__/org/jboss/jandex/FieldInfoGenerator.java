// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.AbstractList;

class FieldInfoGenerator extends AbstractList<FieldInfo>
{
    private final FieldInternal[] fields;
    private final ClassInfo clazz;
    private final byte[] positions;
    
    public FieldInfoGenerator(final ClassInfo clazz, final FieldInternal[] fields, final byte[] positions) {
        this.clazz = clazz;
        this.fields = fields;
        this.positions = positions;
    }
    
    @Override
    public FieldInfo get(final int i) {
        final FieldInternal field = (this.positions.length > 0) ? this.fields[this.positions[i] & 0xFF] : this.fields[i];
        return new FieldInfo(this.clazz, field);
    }
    
    @Override
    public int size() {
        return this.fields.length;
    }
}
