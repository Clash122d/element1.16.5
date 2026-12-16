// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class TestingGroup implements Validable
{
    @SerializedName("group_id")
    @Required
    private Long groupId;
    @SerializedName("name")
    private String name;
    @SerializedName("platforms")
    private List<String> platforms;
    @SerializedName("user_ids")
    @Required
    private List<Long> userIds;
    @SerializedName("webview")
    private String webview;
    
    public Long getGroupId() {
        return this.groupId;
    }
    
    public TestingGroup setGroupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public TestingGroup setName(final String name) {
        this.name = name;
        return this;
    }
    
    public List<String> getPlatforms() {
        return this.platforms;
    }
    
    public TestingGroup setPlatforms(final List<String> platforms) {
        this.platforms = platforms;
        return this;
    }
    
    public List<Long> getUserIds() {
        return this.userIds;
    }
    
    public TestingGroup setUserIds(final List<Long> userIds) {
        this.userIds = userIds;
        return this;
    }
    
    public String getWebview() {
        return this.webview;
    }
    
    public TestingGroup setWebview(final String webview) {
        this.webview = webview;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.webview, this.groupId, this.userIds, this.name, this.platforms);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final TestingGroup testingGroup = (TestingGroup)o;
        return Objects.equals(this.webview, testingGroup.webview) && Objects.equals(this.groupId, testingGroup.groupId) && Objects.equals(this.userIds, testingGroup.userIds) && Objects.equals(this.name, testingGroup.name) && Objects.equals(this.platforms, testingGroup.platforms);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("TestingGroup{");
        sb.append("webview='").append(this.webview).append("'");
        sb.append(", groupId=").append(this.groupId);
        sb.append(", userIds=").append(this.userIds);
        sb.append(", name='").append(this.name).append("'");
        sb.append(", platforms='").append(this.platforms).append("'");
        sb.append('}');
        return sb.toString();
    }
}
