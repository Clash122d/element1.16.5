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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups.responses.GetCatalogInfoExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsGetCatalogInfoQueryWithExtended extends AbstractQueryBuilder<GroupsGetCatalogInfoQueryWithExtended, GetCatalogInfoExtendedResponse>
{
    public GroupsGetCatalogInfoQueryWithExtended(final VkApiClient client, final UserActor actor) {
        super(client, "groups.getCatalogInfo", GetCatalogInfoExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.extended(true);
    }
    
    @ApiParam("extended")
    protected GroupsGetCatalogInfoQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsGetCatalogInfoQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("subcategories")
    public GroupsGetCatalogInfoQueryWithExtended subcategories(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsGetCatalogInfoQueryWithExtended, R>)this).unsafeParam("subcategories", (boolean)value);
    }
    
    @Override
    protected GroupsGetCatalogInfoQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
