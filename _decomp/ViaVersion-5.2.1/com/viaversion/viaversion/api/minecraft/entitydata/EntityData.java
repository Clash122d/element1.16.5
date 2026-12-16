// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.entitydata;

import java.util.Objects;
import com.google.common.base.Preconditions;

public final class EntityData
{
    private int id;
    private EntityDataType dataType;
    private Object value;
    
    public EntityData(final int id, final EntityDataType dataType, final Object value) {
        this.id = id;
        this.dataType = dataType;
        this.value = this.checkValue(dataType, value);
    }
    
    public int id() {
        return this.id;
    }
    
    public void setId(final int id) {
        this.id = id;
    }
    
    public EntityDataType dataType() {
        return this.dataType;
    }
    
    public void setDataType(final EntityDataType dataType) {
        this.checkValue(dataType, this.value);
        this.dataType = dataType;
    }
    
    public <T> T value() {
        return (T)this.value;
    }
    
    public Object getValue() {
        return this.value;
    }
    
    public void setValue(final Object value) {
        this.value = this.checkValue(this.dataType, value);
    }
    
    public void setTypeAndValue(final EntityDataType dataType, final Object value) {
        this.value = this.checkValue(dataType, value);
        this.dataType = dataType;
    }
    
    private Object checkValue(final EntityDataType dataType, final Object value) {
        Preconditions.checkNotNull((Object)dataType);
        if (value != null && !dataType.type().getOutputClass().isAssignableFrom(value.getClass())) {
            throw new IllegalArgumentException("Entity data value and dataType are incompatible. Type=" + dataType + ", value=" + value + " (" + value.getClass().getSimpleName());
        }
        return value;
    }
    
    @Deprecated
    public void setDataTypeUnsafe(final EntityDataType type) {
        this.dataType = type;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final EntityData entityData = (EntityData)o;
        return this.id == entityData.id && this.dataType == entityData.dataType && Objects.equals(this.value, entityData.value);
    }
    
    @Override
    public int hashCode() {
        int result = this.id;
        result = 31 * result + this.dataType.hashCode();
        result = 31 * result + ((this.value != null) ? this.value.hashCode() : 0);
        return result;
    }
    
    @Override
    public String toString() {
        return "EntityData{id=" + this.id + ", dataType=" + this.dataType + ", value=" + this.value;
    }
}
