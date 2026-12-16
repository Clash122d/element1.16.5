// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.jsonFormatVisitors;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonMappingException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JavaType;

public interface JsonFormatVisitable
{
    void acceptJsonFormatVisitor(final JsonFormatVisitorWrapper p0, final JavaType p1) throws JsonMappingException;
}
