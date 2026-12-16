// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.chatbackground;

import java.util.Objects;

public class BackgroundTypeChatTheme extends BackgroundType
{
    public static final String TYPE = "chat_theme";
    private String theme_name;
    
    public BackgroundTypeChatTheme(final String themeName) {
        super("chat_theme");
        this.theme_name = themeName;
    }
    
    public String themeName() {
        return this.theme_name;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final BackgroundTypeChatTheme that = (BackgroundTypeChatTheme)o;
        return Objects.equals(this.theme_name, that.theme_name);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), this.theme_name);
    }
    
    @Override
    public String toString() {
        return "BackgroundTypeChatTheme{type='" + this.type() + '\'' + ", theme_name=" + this.theme_name + '}';
    }
}
