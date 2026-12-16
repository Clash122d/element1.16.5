// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.fave;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class FaveRemoveTagQuery extends AbstractQueryBuilder<FaveRemoveTagQuery, OkResponse>
{
    public FaveRemoveTagQuery(final VkApiClient client, final UserActor actor, final Integer id) {
        super(client, "fave.removeTag", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.id(id);
    }
    
    public FaveRemoveTagQuery(final VkApiClient client, final UserActor actor) {
        super(client, "fave.removeTag", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("id")
    public FaveRemoveTagQuery id(final Integer value) {
        return ((AbstractQueryBuilder<FaveRemoveTagQuery, R>)this).unsafeParam("id", (int)value);
    }
    
    @Override
    protected FaveRemoveTagQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("id", "access_token");
    }
}
