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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.leadforms.responses.GetResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class LeadFormsGetQuery extends AbstractQueryBuilder<LeadFormsGetQuery, GetResponse>
{
    public LeadFormsGetQuery(final VkApiClient client, final UserActor actor, final Long groupId, final Integer formId) {
        super(client, "leadForms.get", GetResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.formId(formId);
    }
    
    public LeadFormsGetQuery(final VkApiClient client, final UserActor actor) {
        super(client, "leadForms.get", GetResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public LeadFormsGetQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<LeadFormsGetQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("form_id")
    public LeadFormsGetQuery formId(final Integer value) {
        return ((AbstractQueryBuilder<LeadFormsGetQuery, R>)this).unsafeParam("form_id", (int)value);
    }
    
    @Override
    protected LeadFormsGetQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "form_id", "access_token");
    }
}
