// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.adventure.adventure.text.serializer.json;

import java.util.function.Function;
import java.util.function.Supplier;
import com.extendedclip.deluxemenus.libs.adventure.adventure.util.Services;
import java.util.Optional;

final class JSONComponentSerializerAccessor
{
    private static final Optional<JSONComponentSerializer.Provider> SERVICE;
    
    private JSONComponentSerializerAccessor() {
    }
    
    static {
        SERVICE = Services.serviceWithFallback(JSONComponentSerializer.Provider.class);
    }
    
    static final class Instances
    {
        static final JSONComponentSerializer INSTANCE;
        static final Supplier<JSONComponentSerializer.Builder> BUILDER_SUPPLIER;
        
        static {
            INSTANCE = JSONComponentSerializerAccessor.SERVICE.map(JSONComponentSerializer.Provider::instance).orElse(DummyJSONComponentSerializer.INSTANCE);
            BUILDER_SUPPLIER = JSONComponentSerializerAccessor.SERVICE.map(JSONComponentSerializer.Provider::builder).orElse((Supplier<JSONComponentSerializer.Builder>)DummyJSONComponentSerializer.BuilderImpl::new);
        }
    }
}
