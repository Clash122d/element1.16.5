// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.resolver;

import java.util.function.Supplier;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.Tag;
import net.skinsrestorer.shadow.jbannotations.ApiStatus;

@ApiStatus.NonExtendable
public interface ArgumentQueue
{
    Tag.Argument pop();
    
    Tag.Argument popOr(@NotNull final String errorMessage);
    
    Tag.Argument popOr(@NotNull final Supplier<String> errorMessage);
    
    Tag.Argument peek();
    
    boolean hasNext();
    
    void reset();
}
