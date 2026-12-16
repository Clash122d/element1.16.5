// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.AbstractList;

class RecordComponentInfoGenerator extends AbstractList<RecordComponentInfo>
{
    private final RecordComponentInternal[] recordComponents;
    private final ClassInfo clazz;
    private final byte[] positions;
    
    public RecordComponentInfoGenerator(final ClassInfo clazz, final RecordComponentInternal[] recordComponents, final byte[] positions) {
        this.clazz = clazz;
        this.recordComponents = recordComponents;
        this.positions = positions;
    }
    
    @Override
    public RecordComponentInfo get(final int i) {
        final RecordComponentInternal recordComponent = (this.positions.length > 0) ? this.recordComponents[this.positions[i] & 0xFF] : this.recordComponents[i];
        return new RecordComponentInfo(this.clazz, recordComponent);
    }
    
    @Override
    public int size() {
        return this.recordComponents.length;
    }
}
