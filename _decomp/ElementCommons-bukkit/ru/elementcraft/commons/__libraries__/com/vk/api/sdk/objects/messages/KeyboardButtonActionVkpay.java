// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class KeyboardButtonActionVkpay implements KeyboardButtonPropertyAction, Validable
{
    @SerializedName("hash")
    @Required
    private String hash;
    @SerializedName("payload")
    private String payload;
    @SerializedName("type")
    @Required
    private KeyboardButtonActionVkpayType type;
    
    public String getHash() {
        return this.hash;
    }
    
    public KeyboardButtonActionVkpay setHash(final String hash) {
        this.hash = hash;
        return this;
    }
    
    public String getPayload() {
        return this.payload;
    }
    
    public KeyboardButtonActionVkpay setPayload(final String payload) {
        this.payload = payload;
        return this;
    }
    
    public KeyboardButtonActionVkpayType getType() {
        return this.type;
    }
    
    public KeyboardButtonActionVkpay setType(final KeyboardButtonActionVkpayType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.payload, this.type, this.hash);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final KeyboardButtonActionVkpay keyboardButtonActionVkpay = (KeyboardButtonActionVkpay)o;
        return Objects.equals(this.payload, keyboardButtonActionVkpay.payload) && Objects.equals(this.type, keyboardButtonActionVkpay.type) && Objects.equals(this.hash, keyboardButtonActionVkpay.hash);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("KeyboardButtonActionVkpay{");
        sb.append("payload='").append(this.payload).append("'");
        sb.append(", type='").append(this.type).append("'");
        sb.append(", hash='").append(this.hash).append("'");
        sb.append('}');
        return sb.toString();
    }
}
