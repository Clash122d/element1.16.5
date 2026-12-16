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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.responses.CreateTargetGroupResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsCreateTargetGroupQuery extends AbstractQueryBuilder<AdsCreateTargetGroupQuery, CreateTargetGroupResponse>
{
    public AdsCreateTargetGroupQuery(final VkApiClient client, final UserActor actor, final Integer accountId, final String name, final Integer lifetime) {
        super(client, "ads.createTargetGroup", CreateTargetGroupResponse.class);
        this.accessToken(actor.getAccessToken());
        this.accountId(accountId);
        this.name(name);
        this.lifetime(lifetime);
    }
    
    public AdsCreateTargetGroupQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.createTargetGroup", CreateTargetGroupResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("account_id")
    public AdsCreateTargetGroupQuery accountId(final Integer value) {
        return ((AbstractQueryBuilder<AdsCreateTargetGroupQuery, R>)this).unsafeParam("account_id", (int)value);
    }
    
    @ApiParam("client_id")
    public AdsCreateTargetGroupQuery clientId(final Integer value) {
        return ((AbstractQueryBuilder<AdsCreateTargetGroupQuery, R>)this).unsafeParam("client_id", (int)value);
    }
    
    @ApiParam("name")
    public AdsCreateTargetGroupQuery name(final String value) {
        return ((AbstractQueryBuilder<AdsCreateTargetGroupQuery, R>)this).unsafeParam("name", value);
    }
    
    @ApiParam("lifetime")
    public AdsCreateTargetGroupQuery lifetime(final Integer value) {
        return ((AbstractQueryBuilder<AdsCreateTargetGroupQuery, R>)this).unsafeParam("lifetime", (int)value);
    }
    
    @ApiParam("target_pixel_id")
    public AdsCreateTargetGroupQuery targetPixelId(final Integer value) {
        return ((AbstractQueryBuilder<AdsCreateTargetGroupQuery, R>)this).unsafeParam("target_pixel_id", (int)value);
    }
    
    @ApiParam("target_pixel_rules")
    public AdsCreateTargetGroupQuery targetPixelRules(final String value) {
        return ((AbstractQueryBuilder<AdsCreateTargetGroupQuery, R>)this).unsafeParam("target_pixel_rules", value);
    }
    
    @Override
    protected AdsCreateTargetGroupQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("lifetime", "name", "account_id", "access_token");
    }
}
