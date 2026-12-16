// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.velocity.wrapper;

import net.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import net.kyori.adventure.text.Component;
import net.skinsrestorer.shared.utils.ComponentString;

public class VelocityComponentHelper
{
    public static Component deserialize(final ComponentString messageJson) {
        return GsonComponentSerializer.gson().deserialize((Object)messageJson.jsonString());
    }
}
