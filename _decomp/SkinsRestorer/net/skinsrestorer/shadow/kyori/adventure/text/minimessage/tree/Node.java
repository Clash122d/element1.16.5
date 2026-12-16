// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tree;

import net.skinsrestorer.shadow.jbannotations.Nullable;
import java.util.List;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.jbannotations.ApiStatus;

@ApiStatus.NonExtendable
public interface Node
{
    @NotNull
    String toString();
    
    @NotNull
    List<? extends Node> children();
    
    @Nullable
    Node parent();
    
    @ApiStatus.NonExtendable
    public interface Root extends Node
    {
        @NotNull
        String input();
    }
}
