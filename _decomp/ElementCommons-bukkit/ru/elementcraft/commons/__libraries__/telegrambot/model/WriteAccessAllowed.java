// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Objects;
import java.io.Serializable;

public class WriteAccessAllowed implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Boolean from_request;
    private String web_app_name;
    private Boolean from_attachment_menu;
    
    public Boolean fromRequest() {
        return this.from_request != null && this.from_request;
    }
    
    public String webAppName() {
        return this.web_app_name;
    }
    
    public Boolean fromAttachmentMenu() {
        return this.from_attachment_menu != null && this.from_attachment_menu;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final WriteAccessAllowed that = (WriteAccessAllowed)o;
        return Objects.equals(this.from_request, that.from_request) && Objects.equals(this.web_app_name, that.web_app_name) && Objects.equals(this.from_attachment_menu, that.from_attachment_menu);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.from_request, this.web_app_name, this.from_attachment_menu);
    }
    
    @Override
    public String toString() {
        return "WriteAccessAllowed{from_request=" + this.from_request + ", web_app_name='" + this.web_app_name + '\'' + ", from_attachment_menu=" + this.from_attachment_menu + '}';
    }
}
