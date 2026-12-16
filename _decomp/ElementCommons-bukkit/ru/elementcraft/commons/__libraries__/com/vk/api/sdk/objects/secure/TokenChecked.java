// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.secure;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class TokenChecked implements Validable
{
    @SerializedName("date")
    private Integer date;
    @SerializedName("expire")
    private Integer expire;
    @SerializedName("success")
    private Integer success;
    @SerializedName("user_id")
    private Long userId;
    
    public Integer getDate() {
        return this.date;
    }
    
    public TokenChecked setDate(final Integer date) {
        this.date = date;
        return this;
    }
    
    public Integer getExpire() {
        return this.expire;
    }
    
    public TokenChecked setExpire(final Integer expire) {
        this.expire = expire;
        return this;
    }
    
    public Integer getSuccess() {
        return this.success;
    }
    
    public TokenChecked setSuccess(final Integer success) {
        this.success = success;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public TokenChecked setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.date, this.success, this.expire, this.userId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final TokenChecked tokenChecked = (TokenChecked)o;
        return Objects.equals(this.date, tokenChecked.date) && Objects.equals(this.userId, tokenChecked.userId) && Objects.equals(this.success, tokenChecked.success) && Objects.equals(this.expire, tokenChecked.expire);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("TokenChecked{");
        sb.append("date=").append(this.date);
        sb.append(", userId=").append(this.userId);
        sb.append(", success=").append(this.success);
        sb.append(", expire=").append(this.expire);
        sb.append('}');
        return sb.toString();
    }
}
