// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.inventory.material;

import com.google.common.base.Objects;

public class LegacyIdData implements LegacyData
{
    int id;
    short data;
    
    public LegacyIdData(final int id, final short data) {
        this.id = id;
        this.data = data;
    }
    
    public int getId() {
        return this.id;
    }
    
    @Override
    public short getData() {
        return this.data;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final LegacyIdData that = (LegacyIdData)o;
        return this.id == that.id && this.data == that.data;
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(new Object[] { this.id, this.data });
    }
}
