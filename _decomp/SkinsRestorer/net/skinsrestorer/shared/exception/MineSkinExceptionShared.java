// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.exception;

import net.skinsrestorer.shared.utils.ComponentString;
import java.util.Optional;
import net.skinsrestorer.shared.subjects.messages.SkinsRestorerLocale;
import net.skinsrestorer.shared.subjects.SRForeign;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.skinsrestorer.shared.subjects.messages.Message;
import net.skinsrestorer.api.exception.MineSkinException;

public class MineSkinExceptionShared extends MineSkinException implements TranslatableException
{
    private final Message message;
    private final TagResolver[] args;
    
    public MineSkinExceptionShared(final Message message, final TagResolver... resolvers) {
        super(message.toString());
        this.message = message;
        this.args = resolvers;
    }
    
    public MineSkinExceptionShared(final MineSkinException cause) {
        this((MineSkinExceptionShared)cause);
    }
    
    public MineSkinExceptionShared(final MineSkinExceptionShared cause) {
        super(cause);
        this.message = cause.message;
        this.args = cause.args;
    }
    
    @Override
    public Optional<ComponentString> getMessageOptional(final SRForeign foreign, final SkinsRestorerLocale locale) {
        return locale.getMessageOptional(foreign, this.message, this.args);
    }
}
