// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.leadforms;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Form implements Validable
{
    @SerializedName("active")
    private BoolInt active;
    @SerializedName("confirmation")
    private String confirmation;
    @SerializedName("description")
    private String description;
    @SerializedName("form_id")
    @Required
    private Integer formId;
    @SerializedName("group_id")
    @Required
    private Long groupId;
    @SerializedName("leads_count")
    @Required
    private Integer leadsCount;
    @SerializedName("name")
    private String name;
    @SerializedName("notify_admins")
    private String notifyAdmins;
    @SerializedName("notify_emails")
    private String notifyEmails;
    @SerializedName("once_per_user")
    private Integer oncePerUser;
    @SerializedName("photo")
    private String photo;
    @SerializedName("pixel_code")
    private String pixelCode;
    @SerializedName("policy_link_url")
    private URI policyLinkUrl;
    @SerializedName("questions")
    private List<QuestionItem> questions;
    @SerializedName("site_link_url")
    private URI siteLinkUrl;
    @SerializedName("title")
    private String title;
    @SerializedName("url")
    @Required
    private URI url;
    
    public boolean isActive() {
        return this.active == BoolInt.YES;
    }
    
    public BoolInt getActive() {
        return this.active;
    }
    
    public String getConfirmation() {
        return this.confirmation;
    }
    
    public Form setConfirmation(final String confirmation) {
        this.confirmation = confirmation;
        return this;
    }
    
    public String getDescription() {
        return this.description;
    }
    
    public Form setDescription(final String description) {
        this.description = description;
        return this;
    }
    
    public Integer getFormId() {
        return this.formId;
    }
    
    public Form setFormId(final Integer formId) {
        this.formId = formId;
        return this;
    }
    
    public Long getGroupId() {
        return this.groupId;
    }
    
    public Form setGroupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }
    
    public Integer getLeadsCount() {
        return this.leadsCount;
    }
    
    public Form setLeadsCount(final Integer leadsCount) {
        this.leadsCount = leadsCount;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public Form setName(final String name) {
        this.name = name;
        return this;
    }
    
    public String getNotifyAdmins() {
        return this.notifyAdmins;
    }
    
    public Form setNotifyAdmins(final String notifyAdmins) {
        this.notifyAdmins = notifyAdmins;
        return this;
    }
    
    public String getNotifyEmails() {
        return this.notifyEmails;
    }
    
    public Form setNotifyEmails(final String notifyEmails) {
        this.notifyEmails = notifyEmails;
        return this;
    }
    
    public Integer getOncePerUser() {
        return this.oncePerUser;
    }
    
    public Form setOncePerUser(final Integer oncePerUser) {
        this.oncePerUser = oncePerUser;
        return this;
    }
    
    public String getPhoto() {
        return this.photo;
    }
    
    public Form setPhoto(final String photo) {
        this.photo = photo;
        return this;
    }
    
    public String getPixelCode() {
        return this.pixelCode;
    }
    
    public Form setPixelCode(final String pixelCode) {
        this.pixelCode = pixelCode;
        return this;
    }
    
    public URI getPolicyLinkUrl() {
        return this.policyLinkUrl;
    }
    
    public Form setPolicyLinkUrl(final URI policyLinkUrl) {
        this.policyLinkUrl = policyLinkUrl;
        return this;
    }
    
    public List<QuestionItem> getQuestions() {
        return this.questions;
    }
    
    public Form setQuestions(final List<QuestionItem> questions) {
        this.questions = questions;
        return this;
    }
    
    public URI getSiteLinkUrl() {
        return this.siteLinkUrl;
    }
    
    public Form setSiteLinkUrl(final URI siteLinkUrl) {
        this.siteLinkUrl = siteLinkUrl;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public Form setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public URI getUrl() {
        return this.url;
    }
    
    public Form setUrl(final URI url) {
        this.url = url;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.formId, this.leadsCount, this.oncePerUser, this.groupId, this.questions, this.active, this.description, this.photo, this.confirmation, this.title, this.notifyAdmins, this.notifyEmails, this.url, this.pixelCode, this.siteLinkUrl, this.name, this.policyLinkUrl);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Form form = (Form)o;
        return Objects.equals(this.formId, form.formId) && Objects.equals(this.questions, form.questions) && Objects.equals(this.active, form.active) && Objects.equals(this.description, form.description) && Objects.equals(this.photo, form.photo) && Objects.equals(this.siteLinkUrl, form.siteLinkUrl) && Objects.equals(this.notifyAdmins, form.notifyAdmins) && Objects.equals(this.confirmation, form.confirmation) && Objects.equals(this.oncePerUser, form.oncePerUser) && Objects.equals(this.pixelCode, form.pixelCode) && Objects.equals(this.title, form.title) && Objects.equals(this.url, form.url) && Objects.equals(this.leadsCount, form.leadsCount) && Objects.equals(this.notifyEmails, form.notifyEmails) && Objects.equals(this.groupId, form.groupId) && Objects.equals(this.name, form.name) && Objects.equals(this.policyLinkUrl, form.policyLinkUrl);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Form{");
        sb.append("formId=").append(this.formId);
        sb.append(", questions=").append(this.questions);
        sb.append(", active=").append(this.active);
        sb.append(", description='").append(this.description).append("'");
        sb.append(", photo='").append(this.photo).append("'");
        sb.append(", siteLinkUrl=").append(this.siteLinkUrl);
        sb.append(", notifyAdmins='").append(this.notifyAdmins).append("'");
        sb.append(", confirmation='").append(this.confirmation).append("'");
        sb.append(", oncePerUser=").append(this.oncePerUser);
        sb.append(", pixelCode='").append(this.pixelCode).append("'");
        sb.append(", title='").append(this.title).append("'");
        sb.append(", url=").append(this.url);
        sb.append(", leadsCount=").append(this.leadsCount);
        sb.append(", notifyEmails='").append(this.notifyEmails).append("'");
        sb.append(", groupId=").append(this.groupId);
        sb.append(", name='").append(this.name).append("'");
        sb.append(", policyLinkUrl=").append(this.policyLinkUrl);
        sb.append('}');
        return sb.toString();
    }
}
