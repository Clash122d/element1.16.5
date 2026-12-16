// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.polls;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Poll implements Validable
{
    @SerializedName("anonymous")
    private Boolean anonymous;
    @SerializedName("answer_id")
    private Long answerId;
    @SerializedName("answer_ids")
    private List<Long> answerIds;
    @SerializedName("answers")
    @Required
    private List<Answer> answers;
    @SerializedName("author_id")
    private Integer authorId;
    @SerializedName("background")
    private Background background;
    @SerializedName("can_edit")
    @Required
    private Boolean canEdit;
    @SerializedName("can_report")
    @Required
    private Boolean canReport;
    @SerializedName("can_share")
    @Required
    private Boolean canShare;
    @SerializedName("can_vote")
    @Required
    private Boolean canVote;
    @SerializedName("closed")
    @Required
    private Boolean closed;
    @SerializedName("created")
    @Required
    private Integer created;
    @SerializedName("disable_unvote")
    @Required
    private Boolean disableUnvote;
    @SerializedName("embed_hash")
    private String embedHash;
    @SerializedName("end_date")
    @Required
    private Integer endDate;
    @SerializedName("friends")
    private List<Friend> friends;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("is_board")
    @Required
    private Boolean isBoard;
    @SerializedName("multiple")
    @Required
    private Boolean multiple;
    @SerializedName("owner_id")
    @Required
    private Long ownerId;
    @SerializedName("photo")
    private Background photo;
    @SerializedName("question")
    @Required
    private String question;
    @SerializedName("votes")
    @Required
    private Integer votes;
    
    public Boolean getAnonymous() {
        return this.anonymous;
    }
    
    public Poll setAnonymous(final Boolean anonymous) {
        this.anonymous = anonymous;
        return this;
    }
    
    public Long getAnswerId() {
        return this.answerId;
    }
    
    public Poll setAnswerId(final Long answerId) {
        this.answerId = answerId;
        return this;
    }
    
    public List<Long> getAnswerIds() {
        return this.answerIds;
    }
    
    public Poll setAnswerIds(final List<Long> answerIds) {
        this.answerIds = answerIds;
        return this;
    }
    
    public List<Answer> getAnswers() {
        return this.answers;
    }
    
    public Poll setAnswers(final List<Answer> answers) {
        this.answers = answers;
        return this;
    }
    
    public Integer getAuthorId() {
        return this.authorId;
    }
    
    public Poll setAuthorId(final Integer authorId) {
        this.authorId = authorId;
        return this;
    }
    
    public Background getBackground() {
        return this.background;
    }
    
    public Poll setBackground(final Background background) {
        this.background = background;
        return this;
    }
    
    public Boolean getCanEdit() {
        return this.canEdit;
    }
    
    public Poll setCanEdit(final Boolean canEdit) {
        this.canEdit = canEdit;
        return this;
    }
    
    public Boolean getCanReport() {
        return this.canReport;
    }
    
    public Poll setCanReport(final Boolean canReport) {
        this.canReport = canReport;
        return this;
    }
    
    public Boolean getCanShare() {
        return this.canShare;
    }
    
    public Poll setCanShare(final Boolean canShare) {
        this.canShare = canShare;
        return this;
    }
    
    public Boolean getCanVote() {
        return this.canVote;
    }
    
    public Poll setCanVote(final Boolean canVote) {
        this.canVote = canVote;
        return this;
    }
    
    public Boolean getClosed() {
        return this.closed;
    }
    
    public Poll setClosed(final Boolean closed) {
        this.closed = closed;
        return this;
    }
    
    public Integer getCreated() {
        return this.created;
    }
    
    public Poll setCreated(final Integer created) {
        this.created = created;
        return this;
    }
    
    public Boolean getDisableUnvote() {
        return this.disableUnvote;
    }
    
    public Poll setDisableUnvote(final Boolean disableUnvote) {
        this.disableUnvote = disableUnvote;
        return this;
    }
    
    public String getEmbedHash() {
        return this.embedHash;
    }
    
    public Poll setEmbedHash(final String embedHash) {
        this.embedHash = embedHash;
        return this;
    }
    
    public Integer getEndDate() {
        return this.endDate;
    }
    
    public Poll setEndDate(final Integer endDate) {
        this.endDate = endDate;
        return this;
    }
    
    public List<Friend> getFriends() {
        return this.friends;
    }
    
    public Poll setFriends(final List<Friend> friends) {
        this.friends = friends;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public Poll setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Boolean getIsBoard() {
        return this.isBoard;
    }
    
    public Poll setIsBoard(final Boolean isBoard) {
        this.isBoard = isBoard;
        return this;
    }
    
    public Boolean getMultiple() {
        return this.multiple;
    }
    
    public Poll setMultiple(final Boolean multiple) {
        this.multiple = multiple;
        return this;
    }
    
    public Long getOwnerId() {
        return this.ownerId;
    }
    
    public Poll setOwnerId(final Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    
    public Background getPhoto() {
        return this.photo;
    }
    
    public Poll setPhoto(final Background photo) {
        this.photo = photo;
        return this;
    }
    
    public String getQuestion() {
        return this.question;
    }
    
    public Poll setQuestion(final String question) {
        this.question = question;
        return this;
    }
    
    public Integer getVotes() {
        return this.votes;
    }
    
    public Poll setVotes(final Integer votes) {
        this.votes = votes;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.answerId, this.canReport, this.question, this.endDate, this.created, this.canShare, this.canEdit, this.answers, this.multiple, this.photo, this.answerIds, this.ownerId, this.authorId, this.friends, this.background, this.embedHash, this.disableUnvote, this.anonymous, this.closed, this.votes, this.id, this.isBoard, this.canVote);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Poll poll = (Poll)o;
        return Objects.equals(this.endDate, poll.endDate) && Objects.equals(this.embedHash, poll.embedHash) && Objects.equals(this.answerIds, poll.answerIds) && Objects.equals(this.question, poll.question) && Objects.equals(this.created, poll.created) && Objects.equals(this.ownerId, poll.ownerId) && Objects.equals(this.answers, poll.answers) && Objects.equals(this.canShare, poll.canShare) && Objects.equals(this.multiple, poll.multiple) && Objects.equals(this.canEdit, poll.canEdit) && Objects.equals(this.photo, poll.photo) && Objects.equals(this.isBoard, poll.isBoard) && Objects.equals(this.answerId, poll.answerId) && Objects.equals(this.canVote, poll.canVote) && Objects.equals(this.friends, poll.friends) && Objects.equals(this.canReport, poll.canReport) && Objects.equals(this.background, poll.background) && Objects.equals(this.anonymous, poll.anonymous) && Objects.equals(this.closed, poll.closed) && Objects.equals(this.votes, poll.votes) && Objects.equals(this.id, poll.id) && Objects.equals(this.authorId, poll.authorId) && Objects.equals(this.disableUnvote, poll.disableUnvote);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Poll{");
        sb.append("endDate=").append(this.endDate);
        sb.append(", embedHash='").append(this.embedHash).append("'");
        sb.append(", answerIds=").append(this.answerIds);
        sb.append(", question='").append(this.question).append("'");
        sb.append(", created=").append(this.created);
        sb.append(", ownerId=").append(this.ownerId);
        sb.append(", answers=").append(this.answers);
        sb.append(", canShare=").append(this.canShare);
        sb.append(", multiple=").append(this.multiple);
        sb.append(", canEdit=").append(this.canEdit);
        sb.append(", photo=").append(this.photo);
        sb.append(", isBoard=").append(this.isBoard);
        sb.append(", answerId=").append(this.answerId);
        sb.append(", canVote=").append(this.canVote);
        sb.append(", friends=").append(this.friends);
        sb.append(", canReport=").append(this.canReport);
        sb.append(", background=").append(this.background);
        sb.append(", anonymous=").append(this.anonymous);
        sb.append(", closed=").append(this.closed);
        sb.append(", votes=").append(this.votes);
        sb.append(", id=").append(this.id);
        sb.append(", authorId=").append(this.authorId);
        sb.append(", disableUnvote=").append(this.disableUnvote);
        sb.append('}');
        return sb.toString();
    }
}
