// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsonFormatVisitors;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonParser;

public interface JsonIntegerFormatVisitor extends JsonValueFormatVisitor
{
    void numberType(final JsonParser.NumberType p0);
    
    public static class Base extends JsonValueFormatVisitor.Base implements JsonIntegerFormatVisitor
    {
        @Override
        public void numberType(final JsonParser.NumberType type) {
        }
    }
}
