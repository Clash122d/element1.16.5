// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.net.kyori.adventure.text.minimessage.tree;

import lonelibs.org.jetbrains.annotations.Nullable;
import java.util.List;
import lonelibs.org.jetbrains.annotations.NotNull;
import lonelibs.org.jetbrains.annotations.ApiStatus;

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
