// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.signature.model;

import com.viaversion.viaversion.libs.gson.JsonObject;
import com.viaversion.viaversion.libs.gson.JsonElement;

public class DecoratableMessage
{
    private final String plain;
    private final JsonElement decorated;
    
    public DecoratableMessage(final String plain) {
        this(plain, createLiteralText(plain));
    }
    
    public DecoratableMessage(final String plain, final JsonElement decorated) {
        this.plain = plain;
        this.decorated = decorated;
    }
    
    public String plain() {
        return this.plain;
    }
    
    public JsonElement decorated() {
        return this.decorated;
    }
    
    public boolean isDecorated() {
        return !this.decorated.equals(createLiteralText(this.plain));
    }
    
    private static JsonElement createLiteralText(final String text) {
        final JsonObject object = new JsonObject();
        object.addProperty("text", text);
        return object;
    }
}
