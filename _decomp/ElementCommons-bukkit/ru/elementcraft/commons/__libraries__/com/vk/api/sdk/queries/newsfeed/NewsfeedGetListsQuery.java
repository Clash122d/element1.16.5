// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.newsfeed;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed.responses.GetListsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class NewsfeedGetListsQuery extends AbstractQueryBuilder<NewsfeedGetListsQuery, GetListsResponse>
{
    public NewsfeedGetListsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "newsfeed.getLists", GetListsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("extended")
    public NewsfeedGetListsQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<NewsfeedGetListsQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("list_ids")
    public NewsfeedGetListsQuery listIds(final Integer... value) {
        return ((AbstractQueryBuilder<NewsfeedGetListsQuery, R>)this).unsafeParam("list_ids", value);
    }
    
    @ApiParam("list_ids")
    public NewsfeedGetListsQuery listIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<NewsfeedGetListsQuery, R>)this).unsafeParam("list_ids", value);
    }
    
    @Override
    protected NewsfeedGetListsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
