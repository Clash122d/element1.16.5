// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.config.message;

import xyz.jpenilla.announcerplus.lib.org.koin.core.Koin;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.org.koin.core.component.KoinComponent;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\t" }, d2 = { "Lxyz/jpenilla/announcerplus/config/message/MessageElement;", "Lxyz/jpenilla/announcerplus/lib/org/koin/core/component/KoinComponent;", "isEnabled", "", "display", "", "player", "Lorg/bukkit/entity/Player;", "displayIfEnabled", "AnnouncerPlus" })
public interface MessageElement extends KoinComponent
{
    boolean isEnabled();
    
    void display(@NotNull final Player p0);
    
    void displayIfEnabled(@NotNull final Player p0);
    
    @Metadata(mv = { 2, 0, 0 }, k = 3, xi = 48)
    public static final class DefaultImpls
    {
        public static void displayIfEnabled(@NotNull final MessageElement $this, @NotNull final Player player) {
            Intrinsics.checkNotNullParameter(player, "player");
            if ($this.isEnabled()) {
                $this.display(player);
            }
        }
        
        @NotNull
        public static Koin getKoin(@NotNull final MessageElement $this) {
            return KoinComponent.DefaultImpls.getKoin($this);
        }
    }
}
