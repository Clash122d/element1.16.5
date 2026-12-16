// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import com.viaversion.viaversion.api.type.types.ArrayType;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.nbt.tag.Tag;

public final class FilterableComponent extends Filterable<Tag>
{
    public static final Type<FilterableComponent> TYPE;
    public static final Type<FilterableComponent[]> ARRAY_TYPE;
    
    public FilterableComponent(final Tag raw, final Tag filtered) {
        super(raw, filtered);
    }
    
    static {
        TYPE = new FilterableType<Tag, FilterableComponent>((Type)Types.OPTIONAL_TAG, (Class)FilterableComponent.class) {
            @Override
            protected FilterableComponent create(final Tag raw, final Tag filtered) {
                return new FilterableComponent(raw, filtered);
            }
        };
        ARRAY_TYPE = new ArrayType((Type<Object>)FilterableComponent.TYPE);
    }
}
