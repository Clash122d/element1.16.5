// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.WallComment;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.WallpostCommentsDonut;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class CommentsInfo implements Validable
{
    @SerializedName("can_close")
    private BoolInt canClose;
    @SerializedName("can_open")
    private BoolInt canOpen;
    @SerializedName("can_post")
    private BoolInt canPost;
    @SerializedName("can_view")
    private BoolInt canView;
    @SerializedName("count")
    private Integer count;
    @SerializedName("donut")
    private WallpostCommentsDonut donut;
    @SerializedName("groups_can_post")
    private Boolean groupsCanPost;
    @SerializedName("list")
    private List<WallComment> list;
    
    public boolean canClose() {
        return this.canClose == BoolInt.YES;
    }
    
    public BoolInt getCanClose() {
        return this.canClose;
    }
    
    public boolean canOpen() {
        return this.canOpen == BoolInt.YES;
    }
    
    public BoolInt getCanOpen() {
        return this.canOpen;
    }
    
    public boolean canPost() {
        return this.canPost == BoolInt.YES;
    }
    
    public BoolInt getCanPost() {
        return this.canPost;
    }
    
    public boolean canView() {
        return this.canView == BoolInt.YES;
    }
    
    public BoolInt getCanView() {
        return this.canView;
    }
    
    public Integer getCount() {
        return this.count;
    }
    
    public CommentsInfo setCount(final Integer count) {
        this.count = count;
        return this;
    }
    
    public WallpostCommentsDonut getDonut() {
        return this.donut;
    }
    
    public CommentsInfo setDonut(final WallpostCommentsDonut donut) {
        this.donut = donut;
        return this;
    }
    
    public Boolean getGroupsCanPost() {
        return this.groupsCanPost;
    }
    
    public CommentsInfo setGroupsCanPost(final Boolean groupsCanPost) {
        this.groupsCanPost = groupsCanPost;
        return this;
    }
    
    public List<WallComment> getList() {
        return this.list;
    }
    
    public CommentsInfo setList(final List<WallComment> list) {
        this.list = list;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.canClose, this.canView, this.canPost, this.donut, this.count, this.canOpen, this.groupsCanPost, this.list);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CommentsInfo commentsInfo = (CommentsInfo)o;
        return Objects.equals(this.canClose, commentsInfo.canClose) && Objects.equals(this.canView, commentsInfo.canView) && Objects.equals(this.donut, commentsInfo.donut) && Objects.equals(this.count, commentsInfo.count) && Objects.equals(this.groupsCanPost, commentsInfo.groupsCanPost) && Objects.equals(this.canPost, commentsInfo.canPost) && Objects.equals(this.list, commentsInfo.list) && Objects.equals(this.canOpen, commentsInfo.canOpen);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("CommentsInfo{");
        sb.append("canClose=").append(this.canClose);
        sb.append(", canView=").append(this.canView);
        sb.append(", donut=").append(this.donut);
        sb.append(", count=").append(this.count);
        sb.append(", groupsCanPost=").append(this.groupsCanPost);
        sb.append(", canPost=").append(this.canPost);
        sb.append(", list=").append(this.list);
        sb.append(", canOpen=").append(this.canOpen);
        sb.append('}');
        return sb.toString();
    }
}
