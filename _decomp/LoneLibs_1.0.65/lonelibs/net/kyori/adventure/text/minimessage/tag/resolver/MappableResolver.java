// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.net.kyori.adventure.text.minimessage.tag.resolver;

import lonelibs.org.jetbrains.annotations.NotNull;
import lonelibs.net.kyori.adventure.text.minimessage.tag.Tag;
import java.util.Map;

interface MappableResolver
{
    boolean contributeToMap(@NotNull final Map<String, Tag> map);
}
