// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.leadforms;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.leadforms.responses.CreateResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class LeadFormsUpdateQuery extends AbstractQueryBuilder<LeadFormsUpdateQuery, CreateResponse>
{
    public LeadFormsUpdateQuery(final VkApiClient client, final UserActor actor, final Long groupId, final Integer formId, final String name, final String title, final String description, final String questions, final String policyLinkUrl) {
        super(client, "leadForms.update", CreateResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.formId(formId);
        this.name(name);
        this.title(title);
        this.description(description);
        this.questions(questions);
        this.policyLinkUrl(policyLinkUrl);
    }
    
    public LeadFormsUpdateQuery(final VkApiClient client, final UserActor actor) {
        super(client, "leadForms.update", CreateResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public LeadFormsUpdateQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<LeadFormsUpdateQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("form_id")
    public LeadFormsUpdateQuery formId(final Integer value) {
        return ((AbstractQueryBuilder<LeadFormsUpdateQuery, R>)this).unsafeParam("form_id", (int)value);
    }
    
    @ApiParam("name")
    public LeadFormsUpdateQuery name(final String value) {
        return ((AbstractQueryBuilder<LeadFormsUpdateQuery, R>)this).unsafeParam("name", value);
    }
    
    @ApiParam("title")
    public LeadFormsUpdateQuery title(final String value) {
        return ((AbstractQueryBuilder<LeadFormsUpdateQuery, R>)this).unsafeParam("title", value);
    }
    
    @ApiParam("description")
    public LeadFormsUpdateQuery description(final String value) {
        return ((AbstractQueryBuilder<LeadFormsUpdateQuery, R>)this).unsafeParam("description", value);
    }
    
    @ApiParam("questions")
    public LeadFormsUpdateQuery questions(final String value) {
        return ((AbstractQueryBuilder<LeadFormsUpdateQuery, R>)this).unsafeParam("questions", value);
    }
    
    @ApiParam("policy_link_url")
    public LeadFormsUpdateQuery policyLinkUrl(final String value) {
        return ((AbstractQueryBuilder<LeadFormsUpdateQuery, R>)this).unsafeParam("policy_link_url", value);
    }
    
    @ApiParam("photo")
    public LeadFormsUpdateQuery photo(final String value) {
        return ((AbstractQueryBuilder<LeadFormsUpdateQuery, R>)this).unsafeParam("photo", value);
    }
    
    @ApiParam("confirmation")
    public LeadFormsUpdateQuery confirmation(final String value) {
        return ((AbstractQueryBuilder<LeadFormsUpdateQuery, R>)this).unsafeParam("confirmation", value);
    }
    
    @ApiParam("site_link_url")
    public LeadFormsUpdateQuery siteLinkUrl(final String value) {
        return ((AbstractQueryBuilder<LeadFormsUpdateQuery, R>)this).unsafeParam("site_link_url", value);
    }
    
    @ApiParam("active")
    public LeadFormsUpdateQuery active(final Boolean value) {
        return ((AbstractQueryBuilder<LeadFormsUpdateQuery, R>)this).unsafeParam("active", (boolean)value);
    }
    
    @ApiParam("once_per_user")
    public LeadFormsUpdateQuery oncePerUser(final Boolean value) {
        return ((AbstractQueryBuilder<LeadFormsUpdateQuery, R>)this).unsafeParam("once_per_user", (boolean)value);
    }
    
    @ApiParam("pixel_code")
    public LeadFormsUpdateQuery pixelCode(final String value) {
        return ((AbstractQueryBuilder<LeadFormsUpdateQuery, R>)this).unsafeParam("pixel_code", value);
    }
    
    @ApiParam("notify_admins")
    public LeadFormsUpdateQuery notifyAdmins(final Integer... value) {
        return ((AbstractQueryBuilder<LeadFormsUpdateQuery, R>)this).unsafeParam("notify_admins", value);
    }
    
    @ApiParam("notify_admins")
    public LeadFormsUpdateQuery notifyAdmins(final List<Integer> value) {
        return ((AbstractQueryBuilder<LeadFormsUpdateQuery, R>)this).unsafeParam("notify_admins", value);
    }
    
    @ApiParam("notify_emails")
    public LeadFormsUpdateQuery notifyEmails(final String... value) {
        return ((AbstractQueryBuilder<LeadFormsUpdateQuery, R>)this).unsafeParam("notify_emails", value);
    }
    
    @ApiParam("notify_emails")
    public LeadFormsUpdateQuery notifyEmails(final List<String> value) {
        return ((AbstractQueryBuilder<LeadFormsUpdateQuery, R>)this).unsafeParam("notify_emails", value);
    }
    
    @Override
    protected LeadFormsUpdateQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("policy_link_url", "group_id", "name", "questions", "title", "form_id", "description", "access_token");
    }
}
