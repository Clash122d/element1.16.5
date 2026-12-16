// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.libs.kyori.adventure.text.minimessage.tag.resolver;

import org.jetbrains.annotations.NotNull;
import com.earth2me.essentials.libs.kyori.adventure.text.minimessage.tag.Tag;
import java.util.Map;

interface MappableResolver
{
    boolean contributeToMap(@NotNull final Map<String, Tag> map);
}
