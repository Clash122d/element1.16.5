// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.bugtracker;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Bugreport implements Validable
{
    @SerializedName("can_bookmark")
    private Boolean canBookmark;
    @SerializedName("can_change_product")
    private Boolean canChangeProduct;
    @SerializedName("can_change_status")
    private Boolean canChangeStatus;
    @SerializedName("can_edit")
    private Boolean canEdit;
    @SerializedName("can_remove")
    private Boolean canRemove;
    @SerializedName("can_restore")
    private Boolean canRestore;
    @SerializedName("clones_count")
    private Integer clonesCount;
    @SerializedName("comments_count")
    private Integer commentsCount;
    @SerializedName("company_id")
    @Required
    private Integer companyId;
    @SerializedName("created")
    @Required
    private Integer created;
    @SerializedName("description")
    private String description;
    @SerializedName("hidden_docs")
    private Boolean hiddenDocs;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("is_bookmarked")
    private Boolean isBookmarked;
    @SerializedName("is_deleted")
    private Boolean isDeleted;
    @SerializedName("is_severity_by_moderator")
    private Boolean isSeverityByModerator;
    @SerializedName("is_vulnerability")
    private Boolean isVulnerability;
    @SerializedName("moderated")
    private Integer moderated;
    @SerializedName("moderator_user_id")
    private Long moderatorUserId;
    @SerializedName("original_id")
    private Integer originalId;
    @SerializedName("owner_id")
    @Required
    private Long ownerId;
    @SerializedName("phone")
    private String phone;
    @SerializedName("private_comment")
    private String privateComment;
    @SerializedName("state_actual")
    private String stateActual;
    @SerializedName("state_supposed")
    private String stateSupposed;
    @SerializedName("title")
    @Required
    private String title;
    @SerializedName("tournament_score")
    private Integer tournamentScore;
    @SerializedName("updated")
    @Required
    private Integer updated;
    
    public Boolean getCanBookmark() {
        return this.canBookmark;
    }
    
    public Bugreport setCanBookmark(final Boolean canBookmark) {
        this.canBookmark = canBookmark;
        return this;
    }
    
    public Boolean getCanChangeProduct() {
        return this.canChangeProduct;
    }
    
    public Bugreport setCanChangeProduct(final Boolean canChangeProduct) {
        this.canChangeProduct = canChangeProduct;
        return this;
    }
    
    public Boolean getCanChangeStatus() {
        return this.canChangeStatus;
    }
    
    public Bugreport setCanChangeStatus(final Boolean canChangeStatus) {
        this.canChangeStatus = canChangeStatus;
        return this;
    }
    
    public Boolean getCanEdit() {
        return this.canEdit;
    }
    
    public Bugreport setCanEdit(final Boolean canEdit) {
        this.canEdit = canEdit;
        return this;
    }
    
    public Boolean getCanRemove() {
        return this.canRemove;
    }
    
    public Bugreport setCanRemove(final Boolean canRemove) {
        this.canRemove = canRemove;
        return this;
    }
    
    public Boolean getCanRestore() {
        return this.canRestore;
    }
    
    public Bugreport setCanRestore(final Boolean canRestore) {
        this.canRestore = canRestore;
        return this;
    }
    
    public Integer getClonesCount() {
        return this.clonesCount;
    }
    
    public Bugreport setClonesCount(final Integer clonesCount) {
        this.clonesCount = clonesCount;
        return this;
    }
    
    public Integer getCommentsCount() {
        return this.commentsCount;
    }
    
    public Bugreport setCommentsCount(final Integer commentsCount) {
        this.commentsCount = commentsCount;
        return this;
    }
    
    public Integer getCompanyId() {
        return this.companyId;
    }
    
    public Bugreport setCompanyId(final Integer companyId) {
        this.companyId = companyId;
        return this;
    }
    
    public Integer getCreated() {
        return this.created;
    }
    
    public Bugreport setCreated(final Integer created) {
        this.created = created;
        return this;
    }
    
    public String getDescription() {
        return this.description;
    }
    
    public Bugreport setDescription(final String description) {
        this.description = description;
        return this;
    }
    
    public Boolean getHiddenDocs() {
        return this.hiddenDocs;
    }
    
    public Bugreport setHiddenDocs(final Boolean hiddenDocs) {
        this.hiddenDocs = hiddenDocs;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public Bugreport setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Boolean getIsBookmarked() {
        return this.isBookmarked;
    }
    
    public Bugreport setIsBookmarked(final Boolean isBookmarked) {
        this.isBookmarked = isBookmarked;
        return this;
    }
    
    public Boolean getIsDeleted() {
        return this.isDeleted;
    }
    
    public Bugreport setIsDeleted(final Boolean isDeleted) {
        this.isDeleted = isDeleted;
        return this;
    }
    
    public Boolean getIsSeverityByModerator() {
        return this.isSeverityByModerator;
    }
    
    public Bugreport setIsSeverityByModerator(final Boolean isSeverityByModerator) {
        this.isSeverityByModerator = isSeverityByModerator;
        return this;
    }
    
    public Boolean getIsVulnerability() {
        return this.isVulnerability;
    }
    
    public Bugreport setIsVulnerability(final Boolean isVulnerability) {
        this.isVulnerability = isVulnerability;
        return this;
    }
    
    public Integer getModerated() {
        return this.moderated;
    }
    
    public Bugreport setModerated(final Integer moderated) {
        this.moderated = moderated;
        return this;
    }
    
    public Long getModeratorUserId() {
        return this.moderatorUserId;
    }
    
    public Bugreport setModeratorUserId(final Long moderatorUserId) {
        this.moderatorUserId = moderatorUserId;
        return this;
    }
    
    public Integer getOriginalId() {
        return this.originalId;
    }
    
    public Bugreport setOriginalId(final Integer originalId) {
        this.originalId = originalId;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public Bugreport setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public String getPhone() {
        return this.phone;
    }
    
    public Bugreport setPhone(final String phone) {
        this.phone = phone;
        return this;
    }
    
    public String getPrivateComment() {
        return this.privateComment;
    }
    
    public Bugreport setPrivateComment(final String privateComment) {
        this.privateComment = privateComment;
        return this;
    }
    
    public String getStateActual() {
        return this.stateActual;
    }
    
    public Bugreport setStateActual(final String stateActual) {
        this.stateActual = stateActual;
        return this;
    }
    
    public String getStateSupposed() {
        return this.stateSupposed;
    }
    
    public Bugreport setStateSupposed(final String stateSupposed) {
        this.stateSupposed = stateSupposed;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public Bugreport setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public Integer getTournamentScore() {
        return this.tournamentScore;
    }
    
    public Bugreport setTournamentScore(final Integer tournamentScore) {
        this.tournamentScore = tournamentScore;
        return this;
    }
    
    public Integer getUpdated() {
        return this.updated;
    }
    
    public Bugreport setUpdated(final Integer updated) {
        this.updated = updated;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.canChangeStatus, this.isBookmarked, this.moderated, this.canChangeProduct, this.canEdit, this.description, this.ownerId, this.title, this.hiddenDocs, this.canRemove, this.isDeleted, this.stateSupposed, this.id, this.stateActual, this.isSeverityByModerator, this.isVulnerability, this.created, this.canRestore, this.canBookmark, this.clonesCount, this.moderatorUserId, this.tournamentScore, this.privateComment, this.companyId, this.phone, this.commentsCount, this.originalId, this.updated);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Bugreport bugreport = (Bugreport)o;
        return Objects.equals(this.canRemove, bugreport.canRemove) && Objects.equals(this.moderated, bugreport.moderated) && Objects.equals(this.ownerId, bugreport.ownerId) && Objects.equals(this.stateActual, bugreport.stateActual) && Objects.equals(this.canChangeStatus, bugreport.canChangeStatus) && Objects.equals(this.description, bugreport.description) && Objects.equals(this.title, bugreport.title) && Objects.equals(this.canBookmark, bugreport.canBookmark) && Objects.equals(this.isDeleted, bugreport.isDeleted) && Objects.equals(this.isBookmarked, bugreport.isBookmarked) && Objects.equals(this.id, bugreport.id) && Objects.equals(this.tournamentScore, bugreport.tournamentScore) && Objects.equals(this.hiddenDocs, bugreport.hiddenDocs) && Objects.equals(this.isSeverityByModerator, bugreport.isSeverityByModerator) && Objects.equals(this.companyId, bugreport.companyId) && Objects.equals(this.privateComment, bugreport.privateComment) && Objects.equals(this.created, bugreport.created) && Objects.equals(this.canEdit, bugreport.canEdit) && Objects.equals(this.isVulnerability, bugreport.isVulnerability) && Objects.equals(this.canChangeProduct, bugreport.canChangeProduct) && Objects.equals(this.clonesCount, bugreport.clonesCount) && Objects.equals(this.phone, bugreport.phone) && Objects.equals(this.commentsCount, bugreport.commentsCount) && Objects.equals(this.canRestore, bugreport.canRestore) && Objects.equals(this.moderatorUserId, bugreport.moderatorUserId) && Objects.equals(this.originalId, bugreport.originalId) && Objects.equals(this.updated, bugreport.updated) && Objects.equals(this.stateSupposed, bugreport.stateSupposed);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Bugreport{");
        sb.append("canRemove=").append(this.canRemove);
        sb.append(", moderated=").append(this.moderated);
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", stateActual='").append(this.stateActual).append("'");
        sb.append(", canChangeStatus=").append(this.canChangeStatus);
        sb.append(", description='").append(this.description).append("'");
        sb.append(", title='").append(this.title).append("'");
        sb.append(", canBookmark=").append(this.canBookmark);
        sb.append(", isDeleted=").append(this.isDeleted);
        sb.append(", isBookmarked=").append(this.isBookmarked);
        sb.append(", id=").append(this.id);
        sb.append(", tournamentScore=").append(this.tournamentScore);
        sb.append(", hiddenDocs=").append(this.hiddenDocs);
        sb.append(", isSeverityByModerator=").append(this.isSeverityByModerator);
        sb.append(", companyId=").append(this.companyId);
        sb.append(", privateComment='").append(this.privateComment).append("'");
        sb.append(", created=").append(this.created);
        sb.append(", canEdit=").append(this.canEdit);
        sb.append(", isVulnerability=").append(this.isVulnerability);
        sb.append(", canChangeProduct=").append(this.canChangeProduct);
        sb.append(", clonesCount=").append(this.clonesCount);
        sb.append(", phone='").append(this.phone).append("'");
        sb.append(", commentsCount=").append(this.commentsCount);
        sb.append(", canRestore=").append(this.canRestore);
        sb.append(", moderatorUserId=").append(this.moderatorUserId);
        sb.append(", originalId=").append(this.originalId);
        sb.append(", updated=").append(this.updated);
        sb.append(", stateSupposed='").append(this.stateSupposed).append("'");
        sb.append('}');
        return sb.toString();
    }
}
