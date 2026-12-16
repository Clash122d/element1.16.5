// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Keyboard implements Validable
{
    @SerializedName("author_id")
    private Long authorId;
    @SerializedName("buttons")
    @Required
    private List<List<KeyboardButton>> buttons;
    @SerializedName("inline")
    private Boolean inline;
    @SerializedName("one_time")
    @Required
    private Boolean oneTime;
    
    public Long getAuthorId() {
        return this.authorId;
    }
    
    public Keyboard setAuthorId(final Long authorId) {
        this.authorId = authorId;
        return this;
    }
    
    public List<List<KeyboardButton>> getButtons() {
        return this.buttons;
    }
    
    public Keyboard setButtons(final List<List<KeyboardButton>> buttons) {
        this.buttons = buttons;
        return this;
    }
    
    public Boolean getInline() {
        return this.inline;
    }
    
    public Keyboard setInline(final Boolean inline) {
        this.inline = inline;
        return this;
    }
    
    public Boolean getOneTime() {
        return this.oneTime;
    }
    
    public Keyboard setOneTime(final Boolean oneTime) {
        this.oneTime = oneTime;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.buttons, this.inline, this.authorId, this.oneTime);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Keyboard keyboard = (Keyboard)o;
        return Objects.equals(this.buttons, keyboard.buttons) && Objects.equals(this.inline, keyboard.inline) && Objects.equals(this.authorId, keyboard.authorId) && Objects.equals(this.oneTime, keyboard.oneTime);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Keyboard{");
        sb.append("buttons=").append(this.buttons);
        sb.append(", inline=").append(this.inline);
        sb.append(", authorId=").append(this.authorId);
        sb.append(", oneTime=").append(this.oneTime);
        sb.append('}');
        return sb.toString();
    }
}
