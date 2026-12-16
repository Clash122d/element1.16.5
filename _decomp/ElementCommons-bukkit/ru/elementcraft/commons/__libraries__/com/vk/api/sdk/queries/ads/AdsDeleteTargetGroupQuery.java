// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsDeleteTargetGroupQuery extends AbstractQueryBuilder<AdsDeleteTargetGroupQuery, OkResponse>
{
    public AdsDeleteTargetGroupQuery(final VkApiClient client, final UserActor actor, final Integer accountId, final Integer targetGroupId) {
        super(client, "ads.deleteTargetGroup", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.accountId(accountId);
        this.targetGroupId(targetGroupId);
    }
    
    public AdsDeleteTargetGroupQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.deleteTargetGroup", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("account_id")
    public AdsDeleteTargetGroupQuery accountId(final Integer value) {
        return ((AbstractQueryBuilder<AdsDeleteTargetGroupQuery, R>)this).unsafeParam("account_id", (int)value);
    }
    
    @ApiParam("client_id")
    public AdsDeleteTargetGroupQuery clientId(final Integer value) {
        return ((AbstractQueryBuilder<AdsDeleteTargetGroupQuery, R>)this).unsafeParam("client_id", (int)value);
    }
    
    @ApiParam("target_group_id")
    public AdsDeleteTargetGroupQuery targetGroupId(final Integer value) {
        return ((AbstractQueryBuilder<AdsDeleteTargetGroupQuery, R>)this).unsafeParam("target_group_id", (int)value);
    }
    
    @Override
    protected AdsDeleteTargetGroupQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("target_group_id", "account_id", "access_token");
    }
}
