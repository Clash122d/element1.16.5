// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class KeyboardButtonActionOpenApp implements KeyboardButtonPropertyAction, Validable
{
    @SerializedName("app_id")
    @Required
    private Integer appId;
    @SerializedName("hash")
    private String hash;
    @SerializedName("label")
    @Required
    private String label;
    @SerializedName("owner_id")
    @Required
    private Long ownerId;
    @SerializedName("payload")
    private String payload;
    @SerializedName("type")
    @Required
    private KeyboardButtonActionOpenAppType type;
    
    public Integer getAppId() {
        return this.appId;
    }
    
    public KeyboardButtonActionOpenApp setAppId(final Integer appId) {
        this.appId = appId;
        return this;
    }
    
    public String getHash() {
        return this.hash;
    }
    
    public KeyboardButtonActionOpenApp setHash(final String hash) {
        this.hash = hash;
        return this;
    }
    
    public String getLabel() {
        return this.label;
    }
    
    public KeyboardButtonActionOpenApp setLabel(final String label) {
        this.label = label;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public KeyboardButtonActionOpenApp setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public String getPayload() {
        return this.payload;
    }
    
    public KeyboardButtonActionOpenApp setPayload(final String payload) {
        this.payload = payload;
        return this;
    }
    
    public KeyboardButtonActionOpenAppType getType() {
        return this.type;
    }
    
    public KeyboardButtonActionOpenApp setType(final KeyboardButtonActionOpenAppType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.payload, this.appId, this.label, this.ownerId, this.type, this.hash);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final KeyboardButtonActionOpenApp keyboardButtonActionOpenApp = (KeyboardButtonActionOpenApp)o;
        return Objects.equals(this.payload, keyboardButtonActionOpenApp.payload) && Objects.equals(this.ownerId, keyboardButtonActionOpenApp.ownerId) && Objects.equals(this.label, keyboardButtonActionOpenApp.label) && Objects.equals(this.type, keyboardButtonActionOpenApp.type) && Objects.equals(this.appId, keyboardButtonActionOpenApp.appId) && Objects.equals(this.hash, keyboardButtonActionOpenApp.hash);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("KeyboardButtonActionOpenApp{");
        sb.append("payload='").append(this.payload).append("'");
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", label='").append(this.label).append("'");
        sb.append(", type='").append(this.type).append("'");
        sb.append(", appId=").append(this.appId);
        sb.append(", hash='").append(this.hash).append("'");
        sb.append('}');
        return sb.toString();
    }
}
