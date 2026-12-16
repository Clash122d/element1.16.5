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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed.responses.GetListsExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class NewsfeedGetListsQueryWithExtended extends AbstractQueryBuilder<NewsfeedGetListsQueryWithExtended, GetListsExtendedResponse>
{
    public NewsfeedGetListsQueryWithExtended(final VkApiClient client, final UserActor actor) {
        super(client, "newsfeed.getLists", GetListsExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.extended(true);
    }
    
    @ApiParam("extended")
    protected NewsfeedGetListsQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<NewsfeedGetListsQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("list_ids")
    public NewsfeedGetListsQueryWithExtended listIds(final Integer... value) {
        return ((AbstractQueryBuilder<NewsfeedGetListsQueryWithExtended, R>)this).unsafeParam("list_ids", value);
    }
    
    @ApiParam("list_ids")
    public NewsfeedGetListsQueryWithExtended listIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<NewsfeedGetListsQueryWithExtended, R>)this).unsafeParam("list_ids", value);
    }
    
    @Override
    protected NewsfeedGetListsQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
