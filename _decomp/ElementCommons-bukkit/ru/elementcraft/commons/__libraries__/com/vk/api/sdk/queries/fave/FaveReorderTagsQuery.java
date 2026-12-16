// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.fave;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class FaveReorderTagsQuery extends AbstractQueryBuilder<FaveReorderTagsQuery, OkResponse>
{
    public FaveReorderTagsQuery(final VkApiClient client, final UserActor actor, final Integer... ids) {
        super(client, "fave.reorderTags", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ids(ids);
    }
    
    public FaveReorderTagsQuery(final VkApiClient client, final UserActor actor, final List<Integer> ids) {
        super(client, "fave.reorderTags", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ids(ids);
    }
    
    public FaveReorderTagsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "fave.reorderTags", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("ids")
    public FaveReorderTagsQuery ids(final Integer... value) {
        return ((AbstractQueryBuilder<FaveReorderTagsQuery, R>)this).unsafeParam("ids", value);
    }
    
    @ApiParam("ids")
    public FaveReorderTagsQuery ids(final List<Integer> value) {
        return ((AbstractQueryBuilder<FaveReorderTagsQuery, R>)this).unsafeParam("ids", value);
    }
    
    @Override
    protected FaveReorderTagsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("ids", "access_token");
    }
}
