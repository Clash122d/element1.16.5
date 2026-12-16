// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.subjects;

import net.skinsrestorer.shadow.jbannotations.NotNull;
import java.util.Optional;
import net.skinsrestorer.shared.utils.ComponentString;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.skinsrestorer.shared.subjects.messages.Message;
import net.skinsrestorer.shared.config.MessageConfig;
import java.util.Locale;
import net.skinsrestorer.shared.subjects.messages.SkinsRestorerLocale;
import lombok.NonNull;
import net.skinsrestorer.shadow.configme.SettingsManager;

public abstract class AbstractSRCommandSender implements SRCommandSender
{
    @NonNull
    protected final SettingsManager settings;
    @NonNull
    protected final SkinsRestorerLocale locale;
    
    @Override
    public Locale getLocale() {
        return this.settings.getProperty(MessageConfig.LOCALE);
    }
    
    @Override
    public void sendMessage(final Message key, final TagResolver... resolvers) {
        final Optional<ComponentString> translatedMessage = this.locale.getMessageOptional(this, key, resolvers);
        if (translatedMessage.isPresent() ^ true) {
            return;
        }
        this.sendMessage(translatedMessage.get());
    }
    
    protected AbstractSRCommandSender(final AbstractSRCommandSenderBuilder<?, ?> b) {
        this.settings = b.settings;
        if (this.settings == null) {
            throw new NullPointerException("settings is marked non-null but is null");
        }
        this.locale = b.locale;
        if (this.locale == null) {
            throw new NullPointerException("locale is marked non-null but is null");
        }
    }
    
    public abstract static class AbstractSRCommandSenderBuilder<C extends AbstractSRCommandSender, B extends AbstractSRCommandSenderBuilder<C, B>>
    {
        SettingsManager settings;
        SkinsRestorerLocale locale;
        
        @NotNull
        public B settings(@NonNull final SettingsManager settings) {
            if (settings == null) {
                throw new NullPointerException("settings is marked non-null but is null");
            }
            this.settings = settings;
            return this.self();
        }
        
        @NotNull
        public B locale(@NonNull final SkinsRestorerLocale locale) {
            if (locale == null) {
                throw new NullPointerException("locale is marked non-null but is null");
            }
            this.locale = locale;
            return this.self();
        }
        
        protected abstract B self();
        
        public abstract C build();
        
        @NotNull
        @Override
        public String toString() {
            return "AbstractSRCommandSender.AbstractSRCommandSenderBuilder(settings=" + this.settings + ", locale=" + this.locale + ")";
        }
    }
}
