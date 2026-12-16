// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.exception;

import net.skinsrestorer.shared.utils.ComponentString;
import java.util.Optional;
import net.skinsrestorer.shared.subjects.messages.SkinsRestorerLocale;
import net.skinsrestorer.shared.subjects.SRForeign;

public interface TranslatableException
{
    Optional<ComponentString> getMessageOptional(final SRForeign foreign, final SkinsRestorerLocale locale);
}
