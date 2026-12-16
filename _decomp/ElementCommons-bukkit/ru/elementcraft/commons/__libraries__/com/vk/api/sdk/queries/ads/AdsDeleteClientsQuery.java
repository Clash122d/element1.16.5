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
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsDeleteClientsQuery extends AbstractQueryBuilder<AdsDeleteClientsQuery, List<Integer>>
{
    public AdsDeleteClientsQuery(final VkApiClient client, final UserActor actor, final Integer accountId, final String ids) {
        super(client, "ads.deleteClients", Utils.buildParametrizedType(List.class, Integer.class));
        this.accessToken(actor.getAccessToken());
        this.accountId(accountId);
        this.ids(ids);
    }
    
    public AdsDeleteClientsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.deleteClients", Utils.buildParametrizedType(List.class, Integer.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("account_id")
    public AdsDeleteClientsQuery accountId(final Integer value) {
        return ((AbstractQueryBuilder<AdsDeleteClientsQuery, R>)this).unsafeParam("account_id", (int)value);
    }
    
    @ApiParam("ids")
    public AdsDeleteClientsQuery ids(final String value) {
        return ((AbstractQueryBuilder<AdsDeleteClientsQuery, R>)this).unsafeParam("ids", value);
    }
    
    @Override
    protected AdsDeleteClientsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("ids", "account_id", "access_token");
    }
}
