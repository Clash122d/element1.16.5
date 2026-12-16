// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.rewriter.entitydata;

import com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectFunction;
import com.viaversion.viaversion.rewriter.EntityRewriter;
import java.util.Objects;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityData;
import com.google.common.base.Preconditions;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityDataType;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;

record EntityDataFilter(EntityType type, boolean filterFamily, EntityDataType dataType, int index, EntityDataHandler handler) {
    public EntityDataFilter {
        Preconditions.checkNotNull((Object)handler, (Object)"EntityDataHandler cannot be null");
    }
    
    public boolean isFiltered(final EntityType type, final EntityData entityData) {
        return (this.index == -1 || entityData.id() == this.index) && (this.type == null || this.matchesType(type)) && (this.dataType == null || entityData.dataType() == this.dataType);
    }
    
    private boolean matchesType(final EntityType type) {
        return type != null && (this.filterFamily ? type.isOrHasParent(this.type) : (this.type == type));
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final EntityDataFilter that = (EntityDataFilter)o;
        return this.index == that.index && this.filterFamily == that.filterFamily && this.handler.equals(that.handler) && Objects.equals(this.dataType, that.dataType) && Objects.equals(this.type, that.type);
    }
    
    @Override
    public int hashCode() {
        int result = this.handler.hashCode();
        result = 31 * result + ((this.type != null) ? this.type.hashCode() : 0);
        result = 31 * result + ((this.dataType != null) ? this.dataType.hashCode() : 0);
        result = 31 * result + this.index;
        result = 31 * result + (this.filterFamily ? 1 : 0);
        return result;
    }
    
    @Override
    public String toString() {
        return "EntityDataFilter{type=" + this.type + ", filterFamily=" + this.filterFamily + ", dataType=" + this.dataType + ", index=" + this.index + ", handler=" + this.handler;
    }
    
    public static final class Builder
    {
        private final EntityRewriter<?, ?> rewriter;
        private EntityType type;
        private EntityDataType dataType;
        private int index;
        private boolean filterFamily;
        private EntityDataHandler handler;
        
        public Builder(final EntityRewriter<?, ?> rewriter) {
            this.index = -1;
            this.rewriter = rewriter;
        }
        
        public Builder dataType(final EntityDataType dataType) {
            Preconditions.checkArgument(this.dataType == null);
            this.dataType = dataType;
            return this;
        }
        
        public Builder type(final EntityType type) {
            Preconditions.checkArgument(this.type == null);
            this.type = type;
            this.filterFamily = true;
            return this;
        }
        
        public Builder exactType(final EntityType type) {
            Preconditions.checkArgument(this.type == null);
            this.type = type;
            this.filterFamily = false;
            return this;
        }
        
        public Builder index(final int index) {
            Preconditions.checkArgument(this.index == -1);
            this.index = index;
            return this;
        }
        
        public Builder handlerNoRegister(final EntityDataHandler handler) {
            Preconditions.checkArgument(this.handler == null);
            this.handler = handler;
            return this;
        }
        
        public void handler(final EntityDataHandler handler) {
            Preconditions.checkArgument(this.handler == null);
            this.handler = handler;
            this.register();
        }
        
        public void mapDataType(final Int2ObjectFunction<EntityDataType> updateFunction) {
            this.handler((event, data) -> {
                final EntityDataType mappedType = updateFunction.apply(data.dataType().typeId());
                if (mappedType != null) {
                    data.setDataType(mappedType);
                }
                else {
                    event.cancel();
                }
            });
        }
        
        public void cancel(final int index) {
            this.index = index;
            this.handler((event, data) -> event.cancel());
        }
        
        public void toIndex(final int newIndex) {
            Preconditions.checkArgument(this.index != -1);
            this.handler((event, data) -> event.setIndex(newIndex));
        }
        
        public void addIndex(final int index) {
            Preconditions.checkArgument(this.index == -1);
            this.handler((event, data) -> {
                if (event.index() >= index) {
                    event.setIndex(event.index() + 1);
                }
            });
        }
        
        public void removeIndex(final int index) {
            Preconditions.checkArgument(this.index == -1);
            this.handler((event, data) -> {
                final int dataIndex = event.index();
                if (dataIndex == index) {
                    event.cancel();
                }
                else if (dataIndex > index) {
                    event.setIndex(dataIndex - 1);
                }
            });
        }
        
        public void register() {
            this.rewriter.registerFilter(this.build());
        }
        
        public EntityDataFilter build() {
            return new EntityDataFilter(this.type, this.filterFamily, this.dataType, this.index, this.handler);
        }
    }
}
