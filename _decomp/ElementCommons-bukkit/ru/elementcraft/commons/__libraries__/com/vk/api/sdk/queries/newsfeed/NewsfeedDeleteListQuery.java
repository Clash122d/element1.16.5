// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.newsfeed;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class NewsfeedDeleteListQuery extends AbstractQueryBuilder<NewsfeedDeleteListQuery, OkResponse>
{
    public NewsfeedDeleteListQuery(final VkApiClient client, final UserActor actor, final Integer listId) {
        super(client, "newsfeed.deleteList", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.listId(listId);
    }
    
    public NewsfeedDeleteListQuery(final VkApiClient client, final UserActor actor) {
        super(client, "newsfeed.deleteList", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("list_id")
    public NewsfeedDeleteListQuery listId(final Integer value) {
        return ((AbstractQueryBuilder<NewsfeedDeleteListQuery, R>)this).unsafeParam("list_id", (int)value);
    }
    
    @Override
    protected NewsfeedDeleteListQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("list_id", "access_token");
    }
}
