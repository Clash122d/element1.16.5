// 
// Decompiled by Procyon v0.6.0
// 

package me.clip.placeholderapi.replacer;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import java.util.function.Function;
import org.jetbrains.annotations.Nullable;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;

public interface Replacer
{
    @NotNull
    String apply(@NotNull final String p0, @Nullable final OfflinePlayer p1, @NotNull final Function<String, PlaceholderExpansion> p2);
    
    public enum Closure
    {
        BRACKET('{', '}'), 
        PERCENT('%', '%');
        
        public final char head;
        public final char tail;
        
        private Closure(final char head, final char tail) {
            this.head = head;
            this.tail = tail;
        }
    }
}
