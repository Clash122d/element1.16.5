// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.net.kyori.adventure.text.event;

import lonelibs.org.jetbrains.annotations.NotNull;
import lonelibs.net.kyori.adventure.audience.Audience;
import java.util.function.Supplier;
import lonelibs.net.kyori.adventure.util.Services;
import lonelibs.net.kyori.adventure.util.TriState;
import lonelibs.net.kyori.adventure.permission.PermissionChecker;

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
