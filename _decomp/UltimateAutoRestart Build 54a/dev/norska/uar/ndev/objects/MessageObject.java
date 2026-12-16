// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar.ndev.objects;

import java.util.List;

public class MessageObject
{
    private Boolean chatMessageEnabled;
    private Boolean chatMessageCentered;
    private Boolean actionbarEnabled;
    private Boolean titleEnabled;
    private String actionbarContent;
    private String titleContent;
    private String subtitleContent;
    private List<String> chatMessageContent;
    
    public Boolean getChatMessageEnabled() {
        return this.chatMessageEnabled;
    }
    
    public Boolean getChatMessageCentered() {
        return this.chatMessageCentered;
    }
    
    public Boolean getActionbarEnabled() {
        return this.actionbarEnabled;
    }
    
    public Boolean getTitleEnabled() {
        return this.titleEnabled;
    }
    
    public String getActionbarContent() {
        return this.actionbarContent;
    }
    
    public String getTitleContent() {
        return this.titleContent;
    }
    
    public String getSubtitleContent() {
        return this.subtitleContent;
    }
    
    public List<String> getChatMessageContent() {
        return this.chatMessageContent;
    }
    
    public void setChatMessageEnabled(final Boolean chatMessageEnabled) {
        this.chatMessageEnabled = chatMessageEnabled;
    }
    
    public void setChatMessageCentered(final Boolean chatMessageCentered) {
        this.chatMessageCentered = chatMessageCentered;
    }
    
    public void setActionbarEnabled(final Boolean actionbarEnabled) {
        this.actionbarEnabled = actionbarEnabled;
    }
    
    public void setTitleEnabled(final Boolean titleEnabled) {
        this.titleEnabled = titleEnabled;
    }
    
    public void setActionbarContent(final String actionbarContent) {
        this.actionbarContent = actionbarContent;
    }
    
    public void setTitleContent(final String titleContent) {
        this.titleContent = titleContent;
    }
    
    public void setSubtitleContent(final String subtitleContent) {
        this.subtitleContent = subtitleContent;
    }
    
    public void setChatMessageContent(final List<String> chatMessageContent) {
        this.chatMessageContent = chatMessageContent;
    }
}
