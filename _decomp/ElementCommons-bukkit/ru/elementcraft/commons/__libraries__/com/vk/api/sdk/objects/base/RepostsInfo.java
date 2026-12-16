// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class RepostsInfo implements Validable
{
    @SerializedName("count")
    @Required
    private Integer count;
    @SerializedName("mail_count")
    private Integer mailCount;
    @SerializedName("user_reposted")
    private BoolInt userReposted;
    @SerializedName("wall_count")
    private Integer wallCount;
    
    public Integer getCount() {
        return this.count;
    }
    
    public RepostsInfo setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public Integer getMailCount() {
        return this.mailCount;
    }
    
    public RepostsInfo setMailCount(final Integer mailCount) {
        this.mailCount = mailCount;
        return this;
    }
    
    public boolean isUserReposted() {
        return this.userReposted == BoolInt.YES;
    }
    
    public BoolInt getUserReposted() {
        return this.userReposted;
    }
    
    public Integer getWallCount() {
        return this.wallCount;
    }
    
    public RepostsInfo setWallCount(final Integer wallCount) {
        this.wallCount = wallCount;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.wallCount, this.count, this.mailCount, this.userReposted);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final RepostsInfo repostsInfo = (RepostsInfo)o;
        return Objects.equals(this.mailCount, repostsInfo.mailCount) && Objects.equals(this.count, repostsInfo.count) && Objects.equals(this.userReposted, repostsInfo.userReposted) && Objects.equals(this.wallCount, repostsInfo.wallCount);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("RepostsInfo{");
        sb.append("mailCount=").append(this.mailCount);
        sb.append(", count=").append(this.count);
        sb.append(", userReposted=").append(this.userReposted);
        sb.append(", wallCount=").append(this.wallCount);
        sb.append('}');
        return sb.toString();
    }
}
