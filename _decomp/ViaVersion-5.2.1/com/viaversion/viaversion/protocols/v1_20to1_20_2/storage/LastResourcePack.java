// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_20to1_20_2.storage;

import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.api.connection.StorableObject;

record LastResourcePack(String url, String hash, boolean required, JsonElement prompt) implements StorableObject {
    @Override
    public boolean clearOnServerSwitch() {
        return false;
    }
}
