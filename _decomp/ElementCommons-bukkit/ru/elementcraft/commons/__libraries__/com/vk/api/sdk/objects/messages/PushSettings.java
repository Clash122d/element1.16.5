// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class PushSettings implements Validable
{
    @SerializedName("disabled_forever")
    @Required
    private Boolean disabledForever;
    @SerializedName("disabled_mass_mentions")
    private Boolean disabledMassMentions;
    @SerializedName("disabled_mentions")
    private Boolean disabledMentions;
    @SerializedName("disabled_until")
    private Integer disabledUntil;
    @SerializedName("no_sound")
    @Required
    private Boolean noSound;
    
    public Boolean getDisabledForever() {
        return this.disabledForever;
    }
    
    public PushSettings setDisabledForever(final Boolean disabledForever) {
        this.disabledForever = disabledForever;
        return this;
    }
    
    public Boolean getDisabledMassMentions() {
        return this.disabledMassMentions;
    }
    
    public PushSettings setDisabledMassMentions(final Boolean disabledMassMentions) {
        this.disabledMassMentions = disabledMassMentions;
        return this;
    }
    
    public Boolean getDisabledMentions() {
        return this.disabledMentions;
    }
    
    public PushSettings setDisabledMentions(final Boolean disabledMentions) {
        this.disabledMentions = disabledMentions;
        return this;
    }
    
    public Integer getDisabledUntil() {
        return this.disabledUntil;
    }
    
    public PushSettings setDisabledUntil(final Integer disabledUntil) {
        this.disabledUntil = disabledUntil;
        return this;
    }
    
    public Boolean getNoSound() {
        return this.noSound;
    }
    
    public PushSettings setNoSound(final Boolean noSound) {
        this.noSound = noSound;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.disabledForever, this.noSound, this.disabledMassMentions, this.disabledUntil, this.disabledMentions);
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
        return Objects.equals(this.disabledUntil, pushSettings.disabledUntil) && Objects.equals(this.disabledMassMentions, pushSettings.disabledMassMentions) && Objects.equals(this.disabledForever, pushSettings.disabledForever) && Objects.equals(this.noSound, pushSettings.noSound) && Objects.equals(this.disabledMentions, pushSettings.disabledMentions);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("PushSettings{");
        sb.append("disabledUntil=").append(this.disabledUntil);
        sb.append(", disabledMassMentions=").append(this.disabledMassMentions);
        sb.append(", disabledForever=").append(this.disabledForever);
        sb.append(", noSound=").append(this.noSound);
        sb.append(", disabledMentions=").append(this.disabledMentions);
        sb.append('}');
        return sb.toString();
    }
}
