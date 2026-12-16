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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.responses.ShareTargetGroupResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsShareTargetGroupQuery extends AbstractQueryBuilder<AdsShareTargetGroupQuery, ShareTargetGroupResponse>
{
    public AdsShareTargetGroupQuery(final VkApiClient client, final UserActor actor, final Integer accountId, final Integer targetGroupId) {
        super(client, "ads.shareTargetGroup", ShareTargetGroupResponse.class);
        this.accessToken(actor.getAccessToken());
        this.accountId(accountId);
        this.targetGroupId(targetGroupId);
    }
    
    public AdsShareTargetGroupQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.shareTargetGroup", ShareTargetGroupResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("account_id")
    public AdsShareTargetGroupQuery accountId(final Integer value) {
        return ((AbstractQueryBuilder<AdsShareTargetGroupQuery, R>)this).unsafeParam("account_id", (int)value);
    }
    
    @ApiParam("client_id")
    public AdsShareTargetGroupQuery clientId(final Integer value) {
        return ((AbstractQueryBuilder<AdsShareTargetGroupQuery, R>)this).unsafeParam("client_id", (int)value);
    }
    
    @ApiParam("target_group_id")
    public AdsShareTargetGroupQuery targetGroupId(final Integer value) {
        return ((AbstractQueryBuilder<AdsShareTargetGroupQuery, R>)this).unsafeParam("target_group_id", (int)value);
    }
    
    @ApiParam("share_with_client_id")
    public AdsShareTargetGroupQuery shareWithClientId(final Integer value) {
        return ((AbstractQueryBuilder<AdsShareTargetGroupQuery, R>)this).unsafeParam("share_with_client_id", (int)value);
    }
    
    @Override
    protected AdsShareTargetGroupQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("target_group_id", "account_id", "access_token");
    }
}
