// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft;

import java.util.UUID;

record GameProfile(String name, UUID id, Property[] properties) {
    record Property(String name, String value, String signature) {}
}
