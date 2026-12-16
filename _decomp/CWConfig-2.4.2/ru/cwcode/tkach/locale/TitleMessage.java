// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale;

import ru.cwcode.tkach.locale.platform.MiniLocale;
import net.kyori.adventure.text.Component;
import ru.cwcode.tkach.locale.wrapper.adventure.AudienceWrapper;
import net.kyori.adventure.audience.Audience;
import java.io.Serializable;

public class TitleMessage implements Serializable
{
    private static final long serialVersionUID = 1L;
    Message title;
    Message subtitle;
    int fadeIn;
    int stay;
    int fadeOut;
    
    public TitleMessage() {
        this.fadeIn = 100;
        this.stay = 1500;
        this.fadeOut = 300;
    }
    
    public TitleMessage(final Message title, final Message subtitle) {
        this.fadeIn = 100;
        this.stay = 1500;
        this.fadeOut = 300;
        this.title = title;
        this.subtitle = subtitle;
    }
    
    public TitleMessage(final String title, final String subtitle) {
        this.fadeIn = 100;
        this.stay = 1500;
        this.fadeOut = 300;
        this.title = new Message(title);
        this.subtitle = new Message(subtitle);
    }
    
    public void show(final Audience audience) {
        this.showTitle(audience, this.title.get(audience), this.subtitle.get(audience));
    }
    
    public void show(final Audience audience, final Placeholders placeholders) {
        this.showTitle(audience, this.title.get(audience, placeholders), this.subtitle.get(audience, placeholders));
    }
    
    public void broadcast(final Placeholders placeholders) {
        this.show(AudienceWrapper.onlinePlayers(), placeholders);
    }
    
    public void broadcast() {
        this.show(AudienceWrapper.onlinePlayers());
    }
    
    private void showTitle(final Audience audience, final Component title, final Component subtitle) {
        MiniLocale.getInstance().showTitle(audience, title, subtitle, this.fadeIn, this.stay, this.fadeOut);
    }
}
