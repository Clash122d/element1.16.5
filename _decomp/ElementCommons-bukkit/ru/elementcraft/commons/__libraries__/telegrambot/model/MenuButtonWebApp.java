// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Objects;
import java.io.Serializable;

public class MenuButtonWebApp extends MenuButton implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String text;
    private WebAppInfo web_app;
    
    public MenuButtonWebApp(final String text, final WebAppInfo webAppInfo) {
        super("web_app");
        this.text = text;
        this.web_app = webAppInfo;
    }
    
    MenuButtonWebApp() {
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
        final MenuButtonWebApp that = (MenuButtonWebApp)o;
        return Objects.equals(this.text, that.text) && Objects.equals(this.web_app, that.web_app);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), this.text, this.web_app);
    }
    
    @Override
    public String toString() {
        return "MenuButtonWebApp{text='" + this.text + '\'' + ", web_app=" + this.web_app + '}';
    }
}
