// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.network.redirect;

import java.util.Map;
import javax.annotation.Nonnull;
import me.lucko.helper.profiles.Profile;

public interface RedirectParameterProvider
{
    @Nonnull
    Map<String, String> provide(@Nonnull final Profile p0, @Nonnull final String p1);
}
