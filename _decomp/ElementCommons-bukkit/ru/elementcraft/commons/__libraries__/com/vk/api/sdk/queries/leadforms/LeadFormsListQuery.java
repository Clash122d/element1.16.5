// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.leadforms;

import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.leadforms.responses.ListResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class LeadFormsListQuery extends AbstractQueryBuilder<LeadFormsListQuery, List<ListResponse>>
{
    public LeadFormsListQuery(final VkApiClient client, final UserActor actor, final Long groupId) {
        super(client, "leadForms.list", Utils.buildParametrizedType(List.class, ListResponse.class));
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
    }
    
    public LeadFormsListQuery(final VkApiClient client, final UserActor actor) {
        super(client, "leadForms.list", Utils.buildParametrizedType(List.class, ListResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public LeadFormsListQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<LeadFormsListQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @Override
    protected LeadFormsListQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "access_token");
    }
}
