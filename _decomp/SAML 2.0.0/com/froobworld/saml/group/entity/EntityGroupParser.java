// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.group.entity;

import com.google.gson.JsonObject;

public interface EntityGroupParser<G extends EntityGroup>
{
    G fromJson(final JsonObject p0);
}
