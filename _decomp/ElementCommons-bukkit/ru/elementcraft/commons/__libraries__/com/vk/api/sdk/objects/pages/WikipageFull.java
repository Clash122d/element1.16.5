// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.pages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class WikipageFull implements Validable
{
    @SerializedName("created")
    @Required
    private Integer created;
    @SerializedName("creator_id")
    private Long creatorId;
    @SerializedName("current_user_can_edit")
    private BoolInt currentUserCanEdit;
    @SerializedName("current_user_can_edit_access")
    private BoolInt currentUserCanEditAccess;
    @SerializedName("edited")
    @Required
    private Integer edited;
    @SerializedName("editor_id")
    private Long editorId;
    @SerializedName("group_id")
    @Required
    private Long groupId;
    @SerializedName("html")
    private String html;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("owner_id")
    private Long ownerId;
    @SerializedName("parent")
    private String parent;
    @SerializedName("parent2")
    private String parent2;
    @SerializedName("source")
    private String source;
    @SerializedName("title")
    @Required
    private String title;
    @SerializedName("url")
    private URI url;
    @SerializedName("view_url")
    @Required
    private URI viewUrl;
    @SerializedName("views")
    @Required
    private Integer views;
    @SerializedName("who_can_edit")
    @Required
    private PrivacySettings whoCanEdit;
    @SerializedName("who_can_view")
    @Required
    private PrivacySettings whoCanView;
    
    public Integer getCreated() {
        return this.created;
    }
    
    public WikipageFull setCreated(final Integer created) {
        this.created = created;
        return this;
    }
    
    public Long getCreatorId() {
        return this.creatorId;
    }
    
    public WikipageFull setCreatorId(final Long creatorId) {
        this.creatorId = creatorId;
        return this;
    }
    
    public boolean isCurrentUserCanEdit() {
        return this.currentUserCanEdit == BoolInt.YES;
    }
    
    public BoolInt getCurrentUserCanEdit() {
        return this.currentUserCanEdit;
    }
    
    public boolean isCurrentUserCanEditAccess() {
        return this.currentUserCanEditAccess == BoolInt.YES;
    }
    
    public BoolInt getCurrentUserCanEditAccess() {
        return this.currentUserCanEditAccess;
    }
    
    public Integer getEdited() {
        return this.edited;
    }
    
    public WikipageFull setEdited(final Integer edited) {
        this.edited = edited;
        return this;
    }
    
    public Long getEditorId() {
        return this.editorId;
    }
    
    public WikipageFull setEditorId(final Long editorId) {
        this.editorId = editorId;
        return this;
    }
    
    public Long getGroupId() {
        return this.groupId;
    }
    
    public WikipageFull setGroupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }
    
    public String getHtml() {
        return this.html;
    }
    
    public WikipageFull setHtml(final String html) {
        this.html = html;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public WikipageFull setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public WikipageFull setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public String getParent() {
        return this.parent;
    }
    
    public WikipageFull setParent(final String parent) {
        this.parent = parent;
        return this;
    }
    
    public String getParent2() {
        return this.parent2;
    }
    
    public WikipageFull setParent2(final String parent2) {
        this.parent2 = parent2;
        return this;
    }
    
    public String getSource() {
        return this.source;
    }
    
    public WikipageFull setSource(final String source) {
        this.source = source;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public WikipageFull setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public URI getUrl() {
        return this.url;
    }
    
    public WikipageFull setUrl(final URI url) {
        this.url = url;
        return this;
    }
    
    public URI getViewUrl() {
        return this.viewUrl;
    }
    
    public WikipageFull setViewUrl(final URI viewUrl) {
        this.viewUrl = viewUrl;
        return this;
    }
    
    public Integer getViews() {
        return this.views;
    }
    
    public WikipageFull setViews(final Integer views) {
        this.views = views;
        return this;
    }
    
    public PrivacySettings getWhoCanEdit() {
        return this.whoCanEdit;
    }
    
    public WikipageFull setWhoCanEdit(final PrivacySettings whoCanEdit) {
        this.whoCanEdit = whoCanEdit;
        return this;
    }
    
    public PrivacySettings getWhoCanView() {
        return this.whoCanView;
    }
    
    public WikipageFull setWhoCanView(final PrivacySettings whoCanView) {
        this.whoCanView = whoCanView;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.parent, this.editorId, this.edited, this.whoCanView, this.created, this.currentUserCanEditAccess, this.groupId, this.creatorId, this.source, this.ownerId, this.title, this.url, this.whoCanEdit, this.viewUrl, this.currentUserCanEdit, this.html, this.id, this.parent2, this.views);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final WikipageFull wikipageFull = (WikipageFull)o;
        return Objects.equals(this.parent, wikipageFull.parent) && Objects.equals(this.whoCanView, wikipageFull.whoCanView) && Objects.equals(this.edited, wikipageFull.edited) && Objects.equals(this.created, wikipageFull.created) && Objects.equals(this.ownerId, wikipageFull.ownerId) && Objects.equals(this.editorId, wikipageFull.editorId) && Objects.equals(this.source, wikipageFull.source) && Objects.equals(this.title, wikipageFull.title) && Objects.equals(this.url, wikipageFull.url) && Objects.equals(this.whoCanEdit, wikipageFull.whoCanEdit) && Objects.equals(this.currentUserCanEdit, wikipageFull.currentUserCanEdit) && Objects.equals(this.groupId, wikipageFull.groupId) && Objects.equals(this.creatorId, wikipageFull.creatorId) && Objects.equals(this.viewUrl, wikipageFull.viewUrl) && Objects.equals(this.html, wikipageFull.html) && Objects.equals(this.id, wikipageFull.id) && Objects.equals(this.currentUserCanEditAccess, wikipageFull.currentUserCanEditAccess) && Objects.equals(this.parent2, wikipageFull.parent2) && Objects.equals(this.views, wikipageFull.views);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("WikipageFull{");
        sb.append("parent='").append(this.parent).append("'");
        sb.append(", whoCanView=").append(this.whoCanView);
        sb.append(", edited=").append(this.edited);
        sb.append(", created=").append(this.created);
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", editorId=").append(this.editorId);
        sb.append(", source='").append(this.source).append("'");
        sb.append(", title='").append(this.title).append("'");
        sb.append(", url=").append(this.url);
        sb.append(", whoCanEdit=").append(this.whoCanEdit);
        sb.append(", currentUserCanEdit=").append(this.currentUserCanEdit);
        sb.append(", groupId=").append(this.groupId);
        sb.append(", creatorId=").append(this.creatorId);
        sb.append(", viewUrl=").append(this.viewUrl);
        sb.append(", html='").append(this.html).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", currentUserCanEditAccess=").append(this.currentUserCanEditAccess);
        sb.append(", parent2='").append(this.parent2).append("'");
        sb.append(", views=").append(this.views);
        sb.append('}');
        return sb.toString();
    }
}
