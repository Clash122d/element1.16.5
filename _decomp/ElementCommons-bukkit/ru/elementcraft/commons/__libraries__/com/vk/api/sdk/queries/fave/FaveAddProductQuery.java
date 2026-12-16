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

public class FaveAddProductQuery extends AbstractQueryBuilder<FaveAddProductQuery, OkResponse>
{
    public FaveAddProductQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer id) {
        super(client, "fave.addProduct", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.id(id);
    }
    
    public FaveAddProductQuery(final VkApiClient client, final UserActor actor) {
        super(client, "fave.addProduct", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public FaveAddProductQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<FaveAddProductQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("id")
    public FaveAddProductQuery id(final Integer value) {
        return ((AbstractQueryBuilder<FaveAddProductQuery, R>)this).unsafeParam("id", (int)value);
    }
    
    @ApiParam("access_key")
    public FaveAddProductQuery accessKey(final String value) {
        return ((AbstractQueryBuilder<FaveAddProductQuery, R>)this).unsafeParam("access_key", value);
    }
    
    @Override
    protected FaveAddProductQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("id", "owner_id", "access_token");
    }
}
