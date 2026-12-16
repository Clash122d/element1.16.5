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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.responses.GetTargetPixelsResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsGetTargetPixelsQuery extends AbstractQueryBuilder<AdsGetTargetPixelsQuery, List<GetTargetPixelsResponse>>
{
    public AdsGetTargetPixelsQuery(final VkApiClient client, final UserActor actor, final Integer accountId) {
        super(client, "ads.getTargetPixels", Utils.buildParametrizedType(List.class, GetTargetPixelsResponse.class));
        this.accessToken(actor.getAccessToken());
        this.accountId(accountId);
    }
    
    public AdsGetTargetPixelsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.getTargetPixels", Utils.buildParametrizedType(List.class, GetTargetPixelsResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("account_id")
    public AdsGetTargetPixelsQuery accountId(final Integer value) {
        return ((AbstractQueryBuilder<AdsGetTargetPixelsQuery, R>)this).unsafeParam("account_id", (int)value);
    }
    
    @ApiParam("client_id")
    public AdsGetTargetPixelsQuery clientId(final Integer value) {
        return ((AbstractQueryBuilder<AdsGetTargetPixelsQuery, R>)this).unsafeParam("client_id", (int)value);
    }
    
    @Override
    protected AdsGetTargetPixelsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("account_id", "access_token");
    }
}
