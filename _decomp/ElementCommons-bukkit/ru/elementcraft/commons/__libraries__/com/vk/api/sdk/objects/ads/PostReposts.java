// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class PostReposts implements Validable
{
    @SerializedName("count")
    private Integer count;
    @SerializedName("mail_count")
    private Integer mailCount;
    @SerializedName("wall_count")
    private Integer wallCount;
    
    public Integer getCount() {
        return this.count;
    }
    
    public PostReposts setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public Integer getMailCount() {
        return this.mailCount;
    }
    
    public PostReposts setMailCount(final Integer mailCount) {
        this.mailCount = mailCount;
        return this;
    }
    
    public Integer getWallCount() {
        return this.wallCount;
    }
    
    public PostReposts setWallCount(final Integer wallCount) {
        this.wallCount = wallCount;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.wallCount, this.count, this.mailCount);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PostReposts postReposts = (PostReposts)o;
        return Objects.equals(this.mailCount, postReposts.mailCount) && Objects.equals(this.count, postReposts.count) && Objects.equals(this.wallCount, postReposts.wallCount);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("PostReposts{");
        sb.append("mailCount=").append(this.mailCount);
        sb.append(", count=").append(this.count);
        sb.append(", wallCount=").append(this.wallCount);
        sb.append('}');
        return sb.toString();
    }
}
