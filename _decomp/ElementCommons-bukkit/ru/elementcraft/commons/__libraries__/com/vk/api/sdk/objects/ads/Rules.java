// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonPrimitive;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Rules implements Validable
{
    @SerializedName("content_html")
    private String contentHtml;
    @SerializedName("help_chat")
    private Boolean helpChat;
    @SerializedName("help_label")
    private String helpLabel;
    @SerializedName("help_url")
    private JsonPrimitive helpUrl;
    
    public String getContentHtml() {
        return this.contentHtml;
    }
    
    public Rules setContentHtml(final String contentHtml) {
        this.contentHtml = contentHtml;
        return this;
    }
    
    public Boolean getHelpChat() {
        return this.helpChat;
    }
    
    public Rules setHelpChat(final Boolean helpChat) {
        this.helpChat = helpChat;
        return this;
    }
    
    public String getHelpLabel() {
        return this.helpLabel;
    }
    
    public Rules setHelpLabel(final String helpLabel) {
        this.helpLabel = helpLabel;
        return this;
    }
    
    public JsonPrimitive getHelpUrl() {
        return this.helpUrl;
    }
    
    public Rules setHelpUrl(final JsonPrimitive helpUrl) {
        this.helpUrl = helpUrl;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.helpLabel, this.helpUrl, this.helpChat, this.contentHtml);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Rules rules = (Rules)o;
        return Objects.equals(this.helpUrl, rules.helpUrl) && Objects.equals(this.helpChat, rules.helpChat) && Objects.equals(this.helpLabel, rules.helpLabel) && Objects.equals(this.contentHtml, rules.contentHtml);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Rules{");
        sb.append("helpUrl=").append(this.helpUrl);
        sb.append(", helpChat=").append(this.helpChat);
        sb.append(", helpLabel='").append(this.helpLabel).append("'");
        sb.append(", contentHtml='").append(this.contentHtml).append("'");
        sb.append('}');
        return sb.toString();
    }
}
