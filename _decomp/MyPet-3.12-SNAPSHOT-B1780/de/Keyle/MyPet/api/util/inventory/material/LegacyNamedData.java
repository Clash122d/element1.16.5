// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.inventory.material;

import com.google.common.base.Objects;

public class LegacyNamedData implements LegacyData
{
    String name;
    short data;
    
    public LegacyNamedData(final String name, final short data) {
        this.name = name.toLowerCase();
        this.data = data;
    }
    
    public String getName() {
        return this.name;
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
        final LegacyNamedData that = (LegacyNamedData)o;
        return this.data == that.data && Objects.equal((Object)this.name, (Object)that.name);
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(new Object[] { this.name, this.data });
    }
}
