// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsonFormatVisitors;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.SerializerProvider;

public interface JsonFormatVisitorWithSerializerProvider
{
    SerializerProvider getProvider();
    
    void setProvider(final SerializerProvider p0);
}
