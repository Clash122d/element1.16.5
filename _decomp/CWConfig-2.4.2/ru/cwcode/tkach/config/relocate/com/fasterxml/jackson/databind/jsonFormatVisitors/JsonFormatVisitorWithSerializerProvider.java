// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsonFormatVisitors;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.SerializerProvider;

public interface JsonFormatVisitorWithSerializerProvider
{
    SerializerProvider getProvider();
    
    void setProvider(final SerializerProvider p0);
}
