// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.pages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Wikipage implements Validable
{
    @SerializedName("creator_id")
    private Integer creatorId;
    @SerializedName("creator_name")
    private String creatorName;
    @SerializedName("editor_id")
    private Integer editorId;
    @SerializedName("editor_name")
    private String editorName;
    @SerializedName("group_id")
    @Required
    private Long groupId;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("title")
    @Required
    private String title;
    @SerializedName("views")
    @Required
    private Integer views;
    @SerializedName("who_can_edit")
    @Required
    private PrivacySettings whoCanEdit;
    @SerializedName("who_can_view")
    @Required
    private PrivacySettings whoCanView;
    
    public Integer getCreatorId() {
        return this.creatorId;
    }
    
    public Wikipage setCreatorId(final Integer creatorId) {
        this.creatorId = creatorId;
        return this;
    }
    
    public String getCreatorName() {
        return this.creatorName;
    }
    
    public Wikipage setCreatorName(final String creatorName) {
        this.creatorName = creatorName;
        return this;
    }
    
    public Integer getEditorId() {
        return this.editorId;
    }
    
    public Wikipage setEditorId(final Integer editorId) {
        this.editorId = editorId;
        return this;
    }
    
    public String getEditorName() {
        return this.editorName;
    }
    
    public Wikipage setEditorName(final String editorName) {
        this.editorName = editorName;
        return this;
    }
    
    public Long getGroupId() {
        return this.groupId;
    }
    
    public Wikipage setGroupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public Wikipage setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public Wikipage setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public Integer getViews() {
        return this.views;
    }
    
    public Wikipage setViews(final Integer views) {
        this.views = views;
        return this;
    }
    
    public PrivacySettings getWhoCanEdit() {
        return this.whoCanEdit;
    }
    
    public Wikipage setWhoCanEdit(final PrivacySettings whoCanEdit) {
        this.whoCanEdit = whoCanEdit;
        return this;
    }
    
    public PrivacySettings getWhoCanView() {
        return this.whoCanView;
    }
    
    public Wikipage setWhoCanView(final PrivacySettings whoCanView) {
        this.whoCanView = whoCanView;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.editorName, this.editorId, this.whoCanEdit, this.whoCanView, this.groupId, this.creatorId, this.creatorName, this.id, this.title, this.views);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Wikipage wikipage = (Wikipage)o;
        return Objects.equals(this.editorName, wikipage.editorName) && Objects.equals(this.whoCanEdit, wikipage.whoCanEdit) && Objects.equals(this.whoCanView, wikipage.whoCanView) && Objects.equals(this.groupId, wikipage.groupId) && Objects.equals(this.creatorId, wikipage.creatorId) && Objects.equals(this.creatorName, wikipage.creatorName) && Objects.equals(this.editorId, wikipage.editorId) && Objects.equals(this.id, wikipage.id) && Objects.equals(this.title, wikipage.title) && Objects.equals(this.views, wikipage.views);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Wikipage{");
        sb.append("editorName='").append(this.editorName).append("'");
        sb.append(", whoCanEdit=").append(this.whoCanEdit);
        sb.append(", whoCanView=").append(this.whoCanView);
        sb.append(", groupId=").append(this.groupId);
        sb.append(", creatorId=").append(this.creatorId);
        sb.append(", creatorName='").append(this.creatorName).append("'");
        sb.append(", editorId=").append(this.editorId);
        sb.append(", id=").append(this.id);
        sb.append(", title='").append(this.title).append("'");
        sb.append(", views=").append(this.views);
        sb.append('}');
        return sb.toString();
    }
}
