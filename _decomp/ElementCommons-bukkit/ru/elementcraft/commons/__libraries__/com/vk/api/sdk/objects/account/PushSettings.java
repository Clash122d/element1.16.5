// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.account;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class PushSettings implements Validable
{
    @SerializedName("conversations")
    private PushConversations conversations;
    @SerializedName("disabled")
    private BoolInt disabled;
    @SerializedName("disabled_until")
    private Integer disabledUntil;
    @SerializedName("settings")
    private PushParams settings;
    
    public PushConversations getConversations() {
        return this.conversations;
    }
    
    public PushSettings setConversations(final PushConversations conversations) {
        this.conversations = conversations;
        return this;
    }
    
    public boolean isDisabled() {
        return this.disabled == BoolInt.YES;
    }
    
    public BoolInt getDisabled() {
        return this.disabled;
    }
    
    public Integer getDisabledUntil() {
        return this.disabledUntil;
    }
    
    public PushSettings setDisabledUntil(final Integer disabledUntil) {
        this.disabledUntil = disabledUntil;
        return this;
    }
    
    public PushParams getSettings() {
        return this.settings;
    }
    
    public PushSettings setSettings(final PushParams settings) {
        this.settings = settings;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.settings, this.disabledUntil, this.disabled, this.conversations);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PushSettings pushSettings = (PushSettings)o;
        return Objects.equals(this.settings, pushSettings.settings) && Objects.equals(this.disabledUntil, pushSettings.disabledUntil) && Objects.equals(this.disabled, pushSettings.disabled) && Objects.equals(this.conversations, pushSettings.conversations);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("PushSettings{");
        sb.append("settings=").append(this.settings);
        sb.append(", disabledUntil=").append(this.disabledUntil);
        sb.append(", disabled=").append(this.disabled);
        sb.append(", conversations=").append(this.conversations);
        sb.append('}');
        return sb.toString();
    }
}
