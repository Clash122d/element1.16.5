// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale.translatable;

import ru.cwcode.tkach.locale.platform.MiniLocale;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.audience.Audience;
import ru.cwcode.tkach.locale.Placeholders;
import ru.cwcode.tkach.locale.Mode;
import java.util.HashMap;
import ru.cwcode.tkach.locale.Message;

public class TranslatableMessage extends Message
{
    HashMap<String, String> translates;
    
    public TranslatableMessage() {
        this.translates = new HashMap<String, String>();
    }
    
    public TranslatableMessage(final String... message) {
        super(message);
        this.translates = new HashMap<String, String>();
    }
    
    public TranslatableMessage(final Mode mode, final String... message) {
        super(mode, message);
        this.translates = new HashMap<String, String>();
    }
    
    public TranslatableMessage(final String message) {
        super(message);
        this.translates = new HashMap<String, String>();
    }
    
    public TranslatableMessage(final String message, final Mode mode) {
        super(message, mode);
        this.translates = new HashMap<String, String>();
    }
    
    public HashMap<String, String> getTranslates() {
        return this.translates;
    }
    
    public void setTranslates(final HashMap<String, String> translates) {
        this.translates = translates;
    }
    
    @Override
    public Component get(final Placeholders placeholders, final Audience receiver) {
        final MiniLocale ml = MiniLocale.getInstance();
        return ml.miniMessageWrapper().deserialize(ml.messagePreprocessor().preprocess(this.getMessage(receiver), receiver), placeholders);
    }
    
    @Override
    public Component get(final Audience receiver) {
        final MiniLocale ml = MiniLocale.getInstance();
        return ml.miniMessageWrapper().deserialize(ml.messagePreprocessor().preprocess(this.getMessage(receiver), receiver));
    }
    
    private String getMessage(final Audience receiver) {
        final String lang = MiniLocale.getInstance().getLanguage(receiver);
        if (lang != null && this.translates.containsKey(lang)) {
            return this.translates.get(lang);
        }
        return this.message;
    }
}
