// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ChatPushSettings implements Validable
{
    @SerializedName("disabled_until")
    private Integer disabledUntil;
    @SerializedName("sound")
    private BoolInt sound;
    
    public Integer getDisabledUntil() {
        return this.disabledUntil;
    }
    
    public ChatPushSettings setDisabledUntil(final Integer disabledUntil) {
        this.disabledUntil = disabledUntil;
        return this;
    }
    
    public boolean isSound() {
        return this.sound == BoolInt.YES;
    }
    
    public BoolInt getSound() {
        return this.sound;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.sound, this.disabledUntil);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ChatPushSettings chatPushSettings = (ChatPushSettings)o;
        return Objects.equals(this.disabledUntil, chatPushSettings.disabledUntil) && Objects.equals(this.sound, chatPushSettings.sound);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ChatPushSettings{");
        sb.append("disabledUntil=").append(this.disabledUntil);
        sb.append(", sound=").append(this.sound);
        sb.append('}');
        return sb.toString();
    }
}
