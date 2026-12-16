// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.item.data;

import com.viaversion.viaversion.api.type.types.ArrayType;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.type.Type;

public final class FilterableString extends Filterable<String>
{
    public static final Type<FilterableString> TYPE;
    public static final Type<FilterableString[]> ARRAY_TYPE;
    
    public FilterableString(final String raw, final String filtered) {
        super(raw, filtered);
    }
    
    static {
        TYPE = new FilterableType<String, FilterableString>((Type)Types.OPTIONAL_STRING, (Class)FilterableString.class) {
            @Override
            protected FilterableString create(final String raw, final String filtered) {
                return new FilterableString(raw, filtered);
            }
        };
        ARRAY_TYPE = new ArrayType((Type<Object>)FilterableString.TYPE);
    }
}
