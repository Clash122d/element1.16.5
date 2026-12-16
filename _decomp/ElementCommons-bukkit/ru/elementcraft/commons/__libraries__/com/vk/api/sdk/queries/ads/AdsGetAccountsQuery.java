// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads;

import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.responses.GetAccountsResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsGetAccountsQuery extends AbstractQueryBuilder<AdsGetAccountsQuery, List<GetAccountsResponse>>
{
    public AdsGetAccountsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.getAccounts", Utils.buildParametrizedType(List.class, GetAccountsResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @Override
    protected AdsGetAccountsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
