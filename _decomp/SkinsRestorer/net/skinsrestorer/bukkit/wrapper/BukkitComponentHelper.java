// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.wrapper;

import net.skinsrestorer.shadow.kyori.adventure.text.serializer.ComponentSerializer;
import net.skinsrestorer.shadow.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import net.skinsrestorer.shadow.kyori.adventure.text.Component;
import net.skinsrestorer.shared.utils.ComponentString;

public class BukkitComponentHelper
{
    public static Component deserialize(final ComponentString messageJson) {
        return ((ComponentSerializer<I, Component, String>)GsonComponentSerializer.gson()).deserialize(messageJson.jsonString());
    }
}
