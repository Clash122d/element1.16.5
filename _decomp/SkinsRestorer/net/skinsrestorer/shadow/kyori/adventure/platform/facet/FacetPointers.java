// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.platform.facet;

import net.skinsrestorer.shadow.kyori.adventure.key.Key;
import net.skinsrestorer.shadow.kyori.adventure.pointer.Pointer;
import net.skinsrestorer.shadow.jbannotations.ApiStatus;

@ApiStatus.Internal
public final class FacetPointers
{
    private static final String NAMESPACE = "adventure_platform";
    public static final Pointer<String> SERVER;
    public static final Pointer<Key> WORLD;
    public static final Pointer<Type> TYPE;
    
    private FacetPointers() {
    }
    
    static {
        SERVER = Pointer.pointer(String.class, Key.key("adventure_platform", "server"));
        WORLD = Pointer.pointer(Key.class, Key.key("adventure_platform", "world"));
        TYPE = Pointer.pointer(Type.class, Key.key("adventure_platform", "type"));
    }
    
    public enum Type
    {
        PLAYER, 
        CONSOLE, 
        OTHER;
    }
}
