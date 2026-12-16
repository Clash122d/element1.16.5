// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.gifts;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Gift implements Validable
{
    @SerializedName("date")
    private Integer date;
    @SerializedName("from_id")
    private Long fromId;
    @SerializedName("gift")
    private Layout gift;
    @SerializedName("gift_hash")
    private String giftHash;
    @SerializedName("id")
    private Integer id;
    @SerializedName("message")
    private String message;
    @SerializedName("privacy")
    private GiftPrivacy privacy;
    
    public Integer getDate() {
        return this.date;
    }
    
    public Gift setDate(final Integer date) {
        this.date = date;
        return this;
    }
    
    public Long getFromId() {
        return this.fromId;
    }
    
    public Gift setFromId(final Long fromId) {
        this.fromId = fromId;
        return this;
    }
    
    public Layout getGift() {
        return this.gift;
    }
    
    public Gift setGift(final Layout gift) {
        this.gift = gift;
        return this;
    }
    
    public String getGiftHash() {
        return this.giftHash;
    }
    
    public Gift setGiftHash(final String giftHash) {
        this.giftHash = giftHash;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public Gift setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public String getMessage() {
        return this.message;
    }
    
    public Gift setMessage(final String message) {
        this.message = message;
        return this;
    }
    
    public GiftPrivacy getPrivacy() {
        return this.privacy;
    }
    
    public Gift setPrivacy(final GiftPrivacy privacy) {
        this.privacy = privacy;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.gift, this.giftHash, this.privacy, this.id, this.message, this.fromId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Gift gift = (Gift)o;
        return Objects.equals(this.date, gift.date) && Objects.equals(gift, gift.gift) && Objects.equals(this.giftHash, gift.giftHash) && Objects.equals(this.fromId, gift.fromId) && Objects.equals(this.privacy, gift.privacy) && Objects.equals(this.id, gift.id) && Objects.equals(this.message, gift.message);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Gift{");
        sb.append("date=").append(this.date);
        sb.append(", gift=").append(this.gift);
        sb.append(", giftHash='").append(this.giftHash).append("'");
        sb.append(", fromId=").append(this.fromId);
        sb.append(", privacy=").append(this.privacy);
        sb.append(", id=").append(this.id);
        sb.append(", message='").append(this.message).append("'");
        sb.append('}');
        return sb.toString();
    }
}
