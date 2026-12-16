// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.account;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class PushConversationsItem implements Validable
{
    @SerializedName("disabled_mass_mentions")
    private BoolInt disabledMassMentions;
    @SerializedName("disabled_mentions")
    private BoolInt disabledMentions;
    @SerializedName("disabled_until")
    @Required
    private Integer disabledUntil;
    @SerializedName("peer_id")
    @Required
    private Integer peerId;
    @SerializedName("sound")
    @Required
    private BoolInt sound;
    
    public boolean isDisabledMassMentions() {
        return this.disabledMassMentions == BoolInt.YES;
    }
    
    public BoolInt getDisabledMassMentions() {
        return this.disabledMassMentions;
    }
    
    public boolean isDisabledMentions() {
        return this.disabledMentions == BoolInt.YES;
    }
    
    public BoolInt getDisabledMentions() {
        return this.disabledMentions;
    }
    
    public Integer getDisabledUntil() {
        return this.disabledUntil;
    }
    
    public PushConversationsItem setDisabledUntil(final Integer disabledUntil) {
        this.disabledUntil = disabledUntil;
        return this;
    }
    
    public Integer getPeerId() {
        return this.peerId;
    }
    
    public PushConversationsItem setPeerId(final Integer peerId) {
        this.peerId = peerId;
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
        return Objects.hash(this.peerId, this.sound, this.disabledMassMentions, this.disabledUntil, this.disabledMentions);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PushConversationsItem pushConversationsItem = (PushConversationsItem)o;
        return Objects.equals(this.disabledUntil, pushConversationsItem.disabledUntil) && Objects.equals(this.disabledMassMentions, pushConversationsItem.disabledMassMentions) && Objects.equals(this.sound, pushConversationsItem.sound) && Objects.equals(this.disabledMentions, pushConversationsItem.disabledMentions) && Objects.equals(this.peerId, pushConversationsItem.peerId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("PushConversationsItem{");
        sb.append("disabledUntil=").append(this.disabledUntil);
        sb.append(", disabledMassMentions=").append(this.disabledMassMentions);
        sb.append(", sound=").append(this.sound);
        sb.append(", disabledMentions=").append(this.disabledMentions);
        sb.append(", peerId=").append(this.peerId);
        sb.append('}');
        return sb.toString();
    }
}
