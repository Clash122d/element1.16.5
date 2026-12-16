// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.store;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.store.responses.GetFavoriteStickersResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class StoreGetFavoriteStickersQuery extends AbstractQueryBuilder<StoreGetFavoriteStickersQuery, GetFavoriteStickersResponse>
{
    public StoreGetFavoriteStickersQuery(final VkApiClient client, final UserActor actor) {
        super(client, "store.getFavoriteStickers", GetFavoriteStickersResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @Override
    protected StoreGetFavoriteStickersQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
