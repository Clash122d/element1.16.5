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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.responses.GetTargetGroupsResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsGetTargetGroupsQuery extends AbstractQueryBuilder<AdsGetTargetGroupsQuery, List<GetTargetGroupsResponse>>
{
    public AdsGetTargetGroupsQuery(final VkApiClient client, final UserActor actor, final Integer accountId) {
        super(client, "ads.getTargetGroups", Utils.buildParametrizedType(List.class, GetTargetGroupsResponse.class));
        this.accessToken(actor.getAccessToken());
        this.accountId(accountId);
    }
    
    public AdsGetTargetGroupsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.getTargetGroups", Utils.buildParametrizedType(List.class, GetTargetGroupsResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("account_id")
    public AdsGetTargetGroupsQuery accountId(final Integer value) {
        return ((AbstractQueryBuilder<AdsGetTargetGroupsQuery, R>)this).unsafeParam("account_id", (int)value);
    }
    
    @ApiParam("client_id")
    public AdsGetTargetGroupsQuery clientId(final Integer value) {
        return ((AbstractQueryBuilder<AdsGetTargetGroupsQuery, R>)this).unsafeParam("client_id", (int)value);
    }
    
    @ApiParam("extended")
    public AdsGetTargetGroupsQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<AdsGetTargetGroupsQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @Override
    protected AdsGetTargetGroupsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("account_id", "access_token");
    }
}
