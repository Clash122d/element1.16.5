// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.WebAppInfo;
import java.io.Serializable;

public class InlineQueryResultsButton implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String text;
    private WebAppInfo web_app;
    private String start_parameter;
    
    public InlineQueryResultsButton(final String text, final WebAppInfo webApp) {
        this.text = text;
        this.web_app = webApp;
    }
    
    public InlineQueryResultsButton(final String text, final String startParameter) {
        this.text = text;
        this.start_parameter = startParameter;
    }
    
    public String text() {
        return this.text;
    }
    
    public WebAppInfo webApp() {
        return this.web_app;
    }
    
    public String startParameter() {
        return this.start_parameter;
    }
}
