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

public class FaveEditTagQuery extends AbstractQueryBuilder<FaveEditTagQuery, OkResponse>
{
    public FaveEditTagQuery(final VkApiClient client, final UserActor actor, final Integer id, final String name) {
        super(client, "fave.editTag", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.id(id);
        this.name(name);
    }
    
    public FaveEditTagQuery(final VkApiClient client, final UserActor actor) {
        super(client, "fave.editTag", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("id")
    public FaveEditTagQuery id(final Integer value) {
        return ((AbstractQueryBuilder<FaveEditTagQuery, R>)this).unsafeParam("id", (int)value);
    }
    
    @ApiParam("name")
    public FaveEditTagQuery name(final String value) {
        return ((AbstractQueryBuilder<FaveEditTagQuery, R>)this).unsafeParam("name", value);
    }
    
    @Override
    protected FaveEditTagQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("id", "name", "access_token");
    }
}
