// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.leadforms;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.leadforms.responses.GetLeadsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class LeadFormsGetLeadsQuery extends AbstractQueryBuilder<LeadFormsGetLeadsQuery, GetLeadsResponse>
{
    public LeadFormsGetLeadsQuery(final VkApiClient client, final UserActor actor, final Long groupId, final Integer formId) {
        super(client, "leadForms.getLeads", GetLeadsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.formId(formId);
    }
    
    public LeadFormsGetLeadsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "leadForms.getLeads", GetLeadsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public LeadFormsGetLeadsQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<LeadFormsGetLeadsQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("form_id")
    public LeadFormsGetLeadsQuery formId(final Integer value) {
        return ((AbstractQueryBuilder<LeadFormsGetLeadsQuery, R>)this).unsafeParam("form_id", (int)value);
    }
    
    @ApiParam("limit")
    public LeadFormsGetLeadsQuery limit(final Integer value) {
        return ((AbstractQueryBuilder<LeadFormsGetLeadsQuery, R>)this).unsafeParam("limit", (int)value);
    }
    
    @ApiParam("next_page_token")
    public LeadFormsGetLeadsQuery nextPageToken(final String value) {
        return ((AbstractQueryBuilder<LeadFormsGetLeadsQuery, R>)this).unsafeParam("next_page_token", value);
    }
    
    @Override
    protected LeadFormsGetLeadsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "form_id", "access_token");
    }
}
