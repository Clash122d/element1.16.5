// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UserFull;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ViewersItem implements Validable
{
    @SerializedName("is_liked")
    @Required
    private Boolean isLiked;
    @SerializedName("user")
    private UserFull user;
    @SerializedName("user_id")
    @Required
    private Long userId;
    
    public Boolean getIsLiked() {
        return this.isLiked;
    }
    
    public ViewersItem setIsLiked(final Boolean isLiked) {
        this.isLiked = isLiked;
        return this;
    }
    
    public UserFull getUser() {
        return this.user;
    }
    
    public ViewersItem setUser(final UserFull user) {
        this.user = user;
        return this;
    }
    
    public Long getUserId() {
        return this.userId;
    }
    
    public ViewersItem setUserId(final Long userId) {
        this.userId = userId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.isLiked, this.userId, this.user);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ViewersItem viewersItem = (ViewersItem)o;
        return Objects.equals(this.userId, viewersItem.userId) && Objects.equals(this.user, viewersItem.user) && Objects.equals(this.isLiked, viewersItem.isLiked);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ViewersItem{");
        sb.append("userId=").append(this.userId);
        sb.append(", user=").append(this.user);
        sb.append(", isLiked=").append(this.isLiked);
        sb.append('}');
        return sb.toString();
    }
}
