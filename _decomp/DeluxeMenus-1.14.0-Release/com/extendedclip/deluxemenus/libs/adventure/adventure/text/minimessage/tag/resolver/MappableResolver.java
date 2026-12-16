// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.tag.resolver;

import org.jetbrains.annotations.NotNull;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.minimessage.tag.Tag;
import java.util.Map;

interface MappableResolver
{
    boolean contributeToMap(@NotNull final Map<String, Tag> map);
}
