// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.kyori.adventure.text.event;

import org.jetbrains.annotations.NotNull;
import us.ajg0702.leaderboards.libs.kyori.adventure.audience.Audience;
import java.util.function.Supplier;
import us.ajg0702.leaderboards.libs.kyori.adventure.util.Services;
import us.ajg0702.leaderboards.libs.kyori.adventure.util.TriState;
import us.ajg0702.leaderboards.libs.kyori.adventure.permission.PermissionChecker;

final class ClickCallbackInternals
{
    static final PermissionChecker ALWAYS_FALSE;
    static final ClickCallback.Provider PROVIDER;
    
    private ClickCallbackInternals() {
    }
    
    static {
        ALWAYS_FALSE = PermissionChecker.always(TriState.FALSE);
        PROVIDER = Services.service(ClickCallback.Provider.class).orElseGet(Fallback::new);
    }
    
    static final class Fallback implements ClickCallback.Provider
    {
        @NotNull
        @Override
        public ClickEvent create(@NotNull final ClickCallback<Audience> callback, final ClickCallback.Options options) {
            return ClickEvent.suggestCommand("Callbacks are not supported on this platform!");
        }
    }
}
