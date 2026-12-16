// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.entitydata;

import com.google.common.base.Preconditions;
import com.viaversion.viaversion.api.type.Type;

public interface EntityDataType
{
    Type type();
    
    int typeId();
    
    default EntityDataType create(final int typeId, final Type<?> type) {
        return new EntityDataTypeImpl(typeId, type);
    }
    
    public static final class EntityDataTypeImpl implements EntityDataType
    {
        private final int typeId;
        private final Type<?> type;
        
        EntityDataTypeImpl(final int typeId, final Type<?> type) {
            Preconditions.checkNotNull((Object)type);
            this.typeId = typeId;
            this.type = type;
        }
        
        @Override
        public int typeId() {
            return this.typeId;
        }
        
        @Override
        public Type<?> type() {
            return this.type;
        }
        
        @Override
        public String toString() {
            return "EntityDataTypeImpl{typeId=" + this.typeId + ", type=" + this.type;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final EntityDataTypeImpl dataType = (EntityDataTypeImpl)o;
            return this.typeId == dataType.typeId && this.type.equals(dataType.type);
        }
        
        @Override
        public int hashCode() {
            int result = this.typeId;
            result = 31 * result + this.type.hashCode();
            return result;
        }
    }
}
