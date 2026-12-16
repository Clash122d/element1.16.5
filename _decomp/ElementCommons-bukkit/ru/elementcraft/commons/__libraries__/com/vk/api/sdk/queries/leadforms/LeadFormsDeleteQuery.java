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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.leadforms.responses.DeleteResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class LeadFormsDeleteQuery extends AbstractQueryBuilder<LeadFormsDeleteQuery, DeleteResponse>
{
    public LeadFormsDeleteQuery(final VkApiClient client, final UserActor actor, final Long groupId, final Integer formId) {
        super(client, "leadForms.delete", DeleteResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.formId(formId);
    }
    
    public LeadFormsDeleteQuery(final VkApiClient client, final UserActor actor) {
        super(client, "leadForms.delete", DeleteResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public LeadFormsDeleteQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<LeadFormsDeleteQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("form_id")
    public LeadFormsDeleteQuery formId(final Integer value) {
        return ((AbstractQueryBuilder<LeadFormsDeleteQuery, R>)this).unsafeParam("form_id", (int)value);
    }
    
    @Override
    protected LeadFormsDeleteQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "form_id", "access_token");
    }
}
