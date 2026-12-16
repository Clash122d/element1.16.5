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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.responses.CreateClientsResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsCreateClientsQuery extends AbstractQueryBuilder<AdsCreateClientsQuery, List<CreateClientsResponse>>
{
    public AdsCreateClientsQuery(final VkApiClient client, final UserActor actor, final Integer accountId, final String data) {
        super(client, "ads.createClients", Utils.buildParametrizedType(List.class, CreateClientsResponse.class));
        this.accessToken(actor.getAccessToken());
        this.accountId(accountId);
        this.data(data);
    }
    
    public AdsCreateClientsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.createClients", Utils.buildParametrizedType(List.class, CreateClientsResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("account_id")
    public AdsCreateClientsQuery accountId(final Integer value) {
        return ((AbstractQueryBuilder<AdsCreateClientsQuery, R>)this).unsafeParam("account_id", (int)value);
    }
    
    @ApiParam("data")
    public AdsCreateClientsQuery data(final String value) {
        return ((AbstractQueryBuilder<AdsCreateClientsQuery, R>)this).unsafeParam("data", value);
    }
    
    @Override
    protected AdsCreateClientsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("data", "account_id", "access_token");
    }
}
