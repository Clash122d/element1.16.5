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

public class LeadFormsCreateQuery extends AbstractQueryBuilder<LeadFormsCreateQuery, CreateResponse>
{
    public LeadFormsCreateQuery(final VkApiClient client, final UserActor actor, final Long groupId, final String name, final String title, final String description, final String questions, final String policyLinkUrl) {
        super(client, "leadForms.create", CreateResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.name(name);
        this.title(title);
        this.description(description);
        this.questions(questions);
        this.policyLinkUrl(policyLinkUrl);
    }
    
    public LeadFormsCreateQuery(final VkApiClient client, final UserActor actor) {
        super(client, "leadForms.create", CreateResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public LeadFormsCreateQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<LeadFormsCreateQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("name")
    public LeadFormsCreateQuery name(final String value) {
        return ((AbstractQueryBuilder<LeadFormsCreateQuery, R>)this).unsafeParam("name", value);
    }
    
    @ApiParam("title")
    public LeadFormsCreateQuery title(final String value) {
        return ((AbstractQueryBuilder<LeadFormsCreateQuery, R>)this).unsafeParam("title", value);
    }
    
    @ApiParam("description")
    public LeadFormsCreateQuery description(final String value) {
        return ((AbstractQueryBuilder<LeadFormsCreateQuery, R>)this).unsafeParam("description", value);
    }
    
    @ApiParam("questions")
    public LeadFormsCreateQuery questions(final String value) {
        return ((AbstractQueryBuilder<LeadFormsCreateQuery, R>)this).unsafeParam("questions", value);
    }
    
    @ApiParam("policy_link_url")
    public LeadFormsCreateQuery policyLinkUrl(final String value) {
        return ((AbstractQueryBuilder<LeadFormsCreateQuery, R>)this).unsafeParam("policy_link_url", value);
    }
    
    @ApiParam("photo")
    public LeadFormsCreateQuery photo(final String value) {
        return ((AbstractQueryBuilder<LeadFormsCreateQuery, R>)this).unsafeParam("photo", value);
    }
    
    @ApiParam("confirmation")
    public LeadFormsCreateQuery confirmation(final String value) {
        return ((AbstractQueryBuilder<LeadFormsCreateQuery, R>)this).unsafeParam("confirmation", value);
    }
    
    @ApiParam("site_link_url")
    public LeadFormsCreateQuery siteLinkUrl(final String value) {
        return ((AbstractQueryBuilder<LeadFormsCreateQuery, R>)this).unsafeParam("site_link_url", value);
    }
    
    @ApiParam("active")
    public LeadFormsCreateQuery active(final Boolean value) {
        return ((AbstractQueryBuilder<LeadFormsCreateQuery, R>)this).unsafeParam("active", (boolean)value);
    }
    
    @ApiParam("once_per_user")
    public LeadFormsCreateQuery oncePerUser(final Boolean value) {
        return ((AbstractQueryBuilder<LeadFormsCreateQuery, R>)this).unsafeParam("once_per_user", (boolean)value);
    }
    
    @ApiParam("pixel_code")
    public LeadFormsCreateQuery pixelCode(final String value) {
        return ((AbstractQueryBuilder<LeadFormsCreateQuery, R>)this).unsafeParam("pixel_code", value);
    }
    
    @ApiParam("notify_admins")
    public LeadFormsCreateQuery notifyAdmins(final Integer... value) {
        return ((AbstractQueryBuilder<LeadFormsCreateQuery, R>)this).unsafeParam("notify_admins", value);
    }
    
    @ApiParam("notify_admins")
    public LeadFormsCreateQuery notifyAdmins(final List<Integer> value) {
        return ((AbstractQueryBuilder<LeadFormsCreateQuery, R>)this).unsafeParam("notify_admins", value);
    }
    
    @ApiParam("notify_emails")
    public LeadFormsCreateQuery notifyEmails(final String... value) {
        return ((AbstractQueryBuilder<LeadFormsCreateQuery, R>)this).unsafeParam("notify_emails", value);
    }
    
    @ApiParam("notify_emails")
    public LeadFormsCreateQuery notifyEmails(final List<String> value) {
        return ((AbstractQueryBuilder<LeadFormsCreateQuery, R>)this).unsafeParam("notify_emails", value);
    }
    
    @Override
    protected LeadFormsCreateQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("policy_link_url", "group_id", "name", "questions", "title", "description", "access_token");
    }
}
