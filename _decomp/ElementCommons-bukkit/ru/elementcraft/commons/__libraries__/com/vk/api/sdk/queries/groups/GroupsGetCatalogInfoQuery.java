// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses.GetCatalogInfoResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsGetCatalogInfoQuery extends AbstractQueryBuilder<GroupsGetCatalogInfoQuery, GetCatalogInfoResponse>
{
    public GroupsGetCatalogInfoQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.getCatalogInfo", GetCatalogInfoResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("extended")
    public GroupsGetCatalogInfoQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsGetCatalogInfoQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("subcategories")
    public GroupsGetCatalogInfoQuery subcategories(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsGetCatalogInfoQuery, R>)this).unsafeParam("subcategories", (boolean)value);
    }
    
    @Override
    protected GroupsGetCatalogInfoQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
