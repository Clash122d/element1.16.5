// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.subjects.messages;

import net.skinsrestorer.shadow.javax.inject.Inject;
import java.util.EnumMap;
import java.util.Optional;
import java.util.HashMap;
import java.util.Map;
import java.util.Locale;

public class LocaleManager
{
    public static final Locale BASE_LOCALE;
    private final Map<Message, Map<Locale, String>> messages;
    
    public void addMessage(final Message key, final Locale locale, final String message) {
        this.messages.computeIfAbsent(key, k -> new HashMap()).put(locale, message);
    }
    
    public void verifyValid() {
        for (final Message message : Message.values()) {
            if (!this.messages.containsKey(message)) {
                throw new IllegalStateException(String.format("Message %s not found", message.name()));
            }
        }
        for (final Message message : Message.values()) {
            final Map<Locale, String> localeMap = this.messages.get(message);
            if (!localeMap.containsKey(LocaleManager.BASE_LOCALE)) {
                throw new IllegalStateException(String.format("Message %s does not have a default translation", message.name()));
            }
        }
    }
    
    public String getMessage(final Locale locale, final Message key) {
        final Map<Locale, String> localeMap = this.messages.get(key);
        return Optional.ofNullable(localeMap.get(new Locale(locale.getLanguage(), locale.getCountry()))).orElseGet(() -> Optional.ofNullable((String)localeMap.get(new Locale(locale.getLanguage()))).orElse(localeMap.get(LocaleManager.BASE_LOCALE)));
    }
    
    @Inject
    public LocaleManager() {
        this.messages = new EnumMap<Message, Map<Locale, String>>(Message.class);
    }
    
    static {
        BASE_LOCALE = Locale.ENGLISH;
    }
}
