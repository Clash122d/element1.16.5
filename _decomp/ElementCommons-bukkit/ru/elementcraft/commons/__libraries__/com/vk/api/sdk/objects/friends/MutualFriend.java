// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.friends;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class MutualFriend implements Validable
{
    @SerializedName("common_count")
    private Integer commonCount;
    @SerializedName("common_friends")
    private List<Long> commonFriends;
    @SerializedName("id")
    private Long id;
    
    public Integer getCommonCount() {
        return this.commonCount;
    }
    
    public MutualFriend setCommonCount(final Integer commonCount) {
        this.commonCount = commonCount;
        return this;
    }
    
    public List<Long> getCommonFriends() {
        return this.commonFriends;
    }
    
    public MutualFriend setCommonFriends(final List<Long> commonFriends) {
        this.commonFriends = commonFriends;
        return this;
    }
    
    public Long getId() {
        return this.id;
    }
    
    public MutualFriend setId(final Long id) {
        this.id = id;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.commonFriends, this.id, this.commonCount);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MutualFriend mutualFriend = (MutualFriend)o;
        return Objects.equals(this.commonCount, mutualFriend.commonCount) && Objects.equals(this.commonFriends, mutualFriend.commonFriends) && Objects.equals(this.id, mutualFriend.id);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("MutualFriend{");
        sb.append("commonCount=").append(this.commonCount);
        sb.append(", commonFriends=").append(this.commonFriends);
        sb.append(", id=").append(this.id);
        sb.append('}');
        return sb.toString();
    }
}
