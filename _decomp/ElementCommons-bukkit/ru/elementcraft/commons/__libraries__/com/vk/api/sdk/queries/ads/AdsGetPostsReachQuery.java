// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads;

import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.GetPostsReachIdsType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.responses.GetPostsReachResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsGetPostsReachQuery extends AbstractQueryBuilder<AdsGetPostsReachQuery, List<GetPostsReachResponse>>
{
    public AdsGetPostsReachQuery(final VkApiClient client, final UserActor actor, final Integer accountId, final GetPostsReachIdsType idsType, final String ids) {
        super(client, "ads.getPostsReach", Utils.buildParametrizedType(List.class, GetPostsReachResponse.class));
        this.accessToken(actor.getAccessToken());
        this.accountId(accountId);
        this.idsType(idsType);
        this.ids(ids);
    }
    
    public AdsGetPostsReachQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.getPostsReach", Utils.buildParametrizedType(List.class, GetPostsReachResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("account_id")
    public AdsGetPostsReachQuery accountId(final Integer value) {
        return ((AbstractQueryBuilder<AdsGetPostsReachQuery, R>)this).unsafeParam("account_id", (int)value);
    }
    
    @ApiParam("ids_type")
    public AdsGetPostsReachQuery idsType(final GetPostsReachIdsType value) {
        return ((AbstractQueryBuilder<AdsGetPostsReachQuery, R>)this).unsafeParam("ids_type", (EnumParam)value);
    }
    
    @ApiParam("ids")
    public AdsGetPostsReachQuery ids(final String value) {
        return ((AbstractQueryBuilder<AdsGetPostsReachQuery, R>)this).unsafeParam("ids", value);
    }
    
    @Override
    protected AdsGetPostsReachQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("ids_type", "ids", "account_id", "access_token");
    }
}
