// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.subjects.messages;

import net.skinsrestorer.shadow.kyori.adventure.text.ComponentLike;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.skinsrestorer.shared.subjects.SRPlayer;
import net.skinsrestorer.shared.subjects.SRCommandSender;
import java.util.function.Function;
import java.util.Optional;
import net.skinsrestorer.shared.utils.ComponentHelper;
import java.util.function.Supplier;
import net.skinsrestorer.shadow.kyori.adventure.text.Component;
import net.skinsrestorer.shared.utils.ComponentString;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.skinsrestorer.shared.config.MessageConfig;
import java.util.Locale;
import net.skinsrestorer.shared.subjects.SRForeign;
import net.skinsrestorer.shadow.configme.SettingsManager;
import net.skinsrestorer.shadow.javax.inject.Inject;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.MiniMessage;

public class SkinsRestorerLocale
{
    private final MiniMessage miniMessage;
    @Inject
    private LocaleManager localeManager;
    @Inject
    private SettingsManager settings;
    private final SRForeign defaultForeign;
    
    public SkinsRestorerLocale() {
        this.miniMessage = MiniMessage.miniMessage();
        this.defaultForeign = (() -> this.settings.getProperty(MessageConfig.LOCALE));
    }
    
    public ComponentString getMessageRequired(final SRForeign foreign, final Message key, final TagResolver... tagResolver) {
        return ComponentHelper.convertToJsonString(this.getMessageInternal(foreign, key, TagResolver.resolver(tagResolver)).orElseGet(Component::empty));
    }
    
    public Optional<ComponentString> getMessageOptional(final SRForeign foreign, final Message key, final TagResolver... tagResolver) {
        return this.getMessageInternal(foreign, key, TagResolver.resolver(tagResolver)).map((Function<? super Component, ? extends ComponentString>)ComponentHelper::convertToJsonString);
    }
    
    private Optional<Component> getMessageInternal(final SRForeign foreign, final Message key, final TagResolver tagResolver) {
        final SRForeign target = this.settings.getProperty(MessageConfig.PER_ISSUER_LOCALE) ? foreign : this.defaultForeign;
        final boolean isConsole = foreign instanceof SRCommandSender && !(foreign instanceof SRPlayer);
        final Locale locale = isConsole ? this.settings.getProperty(MessageConfig.CONSOLE_LOCALE) : target.getLocale();
        final String message = this.localeManager.getMessage(locale, key);
        if (message == null) {
            throw new IllegalStateException(String.format("Message %s not found", key.name()));
        }
        if (message.isEmpty()) {
            return Optional.empty();
        }
        final Component component = this.miniMessage.deserialize(message, tagResolver);
        final Message parent = key.getParent();
        if (parent != null && parent != Message.PREFIX_FORMAT && !this.settings.getProperty(MessageConfig.DISABLE_PREFIX)) {
            return this.getMessageInternal(target, Message.PREFIX_FORMAT, TagResolver.resolver(tagResolver, Placeholder.component("message", component)));
        }
        return Optional.of(component);
    }
    
    public SRForeign getDefaultForeign() {
        return this.defaultForeign;
    }
}
