// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.TableMapping;
import java.util.BitSet;

public final class TableSet
{
    private BitSet bits;
    private Object[] checks;
    
    public void add(final TableMapping tableMapping) {
        if (this.bits == null) {
            this.bits = new BitSet();
        }
        assert this.addForChecks(tableMapping);
        this.bits.set(tableMapping.getRelativePosition());
    }
    
    public boolean isEmpty() {
        return this.bits == null;
    }
    
    public boolean contains(final TableMapping tableMapping) {
        assert this.matchRead(tableMapping);
        return this.bits != null && this.bits.get(tableMapping.getRelativePosition());
    }
    
    private boolean matchRead(final TableMapping tableMapping) {
        if (this.bits != null) {
            final int index = tableMapping.getRelativePosition();
            if (this.bits.get(index)) {
                return this.checks[index] == tableMapping;
            }
        }
        return true;
    }
    
    private boolean addForChecks(final TableMapping tableMapping) {
        final int position = tableMapping.getRelativePosition();
        this.ensureCapacity(position);
        if (this.checks[position] != null && this.checks[position] != tableMapping) {
            return false;
        }
        this.checks[position] = tableMapping;
        return true;
    }
    
    private void ensureCapacity(final int position) {
        final int increments = 3;
        if (this.checks == null) {
            this.checks = new Object[position + 3];
        }
        else if (this.checks.length <= position) {
            this.checks = Arrays.copyOf(this.checks, position + 3);
        }
    }
}
