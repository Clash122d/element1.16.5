// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads;

import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.responses.GetClientsResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsGetClientsQuery extends AbstractQueryBuilder<AdsGetClientsQuery, List<GetClientsResponse>>
{
    public AdsGetClientsQuery(final VkApiClient client, final UserActor actor, final Integer accountId) {
        super(client, "ads.getClients", Utils.buildParametrizedType(List.class, GetClientsResponse.class));
        this.accessToken(actor.getAccessToken());
        this.accountId(accountId);
    }
    
    public AdsGetClientsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.getClients", Utils.buildParametrizedType(List.class, GetClientsResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("account_id")
    public AdsGetClientsQuery accountId(final Integer value) {
        return ((AbstractQueryBuilder<AdsGetClientsQuery, R>)this).unsafeParam("account_id", (int)value);
    }
    
    @Override
    protected AdsGetClientsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("account_id", "access_token");
    }
}
