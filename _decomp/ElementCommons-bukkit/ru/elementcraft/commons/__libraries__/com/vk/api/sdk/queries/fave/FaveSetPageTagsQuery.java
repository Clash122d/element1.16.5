// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.fave;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class FaveSetPageTagsQuery extends AbstractQueryBuilder<FaveSetPageTagsQuery, OkResponse>
{
    public FaveSetPageTagsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "fave.setPageTags", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_id")
    public FaveSetPageTagsQuery userId(final Long value) {
        return ((AbstractQueryBuilder<FaveSetPageTagsQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("group_id")
    public FaveSetPageTagsQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<FaveSetPageTagsQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("tag_ids")
    public FaveSetPageTagsQuery tagIds(final Integer... value) {
        return ((AbstractQueryBuilder<FaveSetPageTagsQuery, R>)this).unsafeParam("tag_ids", value);
    }
    
    @ApiParam("tag_ids")
    public FaveSetPageTagsQuery tagIds(final List<Integer> value) {
        return ((AbstractQueryBuilder<FaveSetPageTagsQuery, R>)this).unsafeParam("tag_ids", value);
    }
    
    @Override
    protected FaveSetPageTagsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
