// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.io.Serializable;

public class WebAppInfo implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String url;
    
    public WebAppInfo(final String url) {
        this.url = url;
    }
    
    WebAppInfo() {
    }
    
    public String url() {
        return this.url;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final WebAppInfo webAppInfo = (WebAppInfo)o;
        return (this.url != null) ? this.url.equals(webAppInfo.url) : (webAppInfo.url == null);
    }
    
    @Override
    public int hashCode() {
        return (this.url != null) ? this.url.hashCode() : 0;
    }
    
    @Override
    public String toString() {
        return "WebAppInfo{url='" + this.url + '\'' + '}';
    }
}
