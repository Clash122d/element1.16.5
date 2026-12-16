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

public class AdsUpdateTargetGroupQuery extends AbstractQueryBuilder<AdsUpdateTargetGroupQuery, OkResponse>
{
    public AdsUpdateTargetGroupQuery(final VkApiClient client, final UserActor actor, final Integer accountId, final Integer targetGroupId, final String name, final Integer lifetime) {
        super(client, "ads.updateTargetGroup", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.accountId(accountId);
        this.targetGroupId(targetGroupId);
        this.name(name);
        this.lifetime(lifetime);
    }
    
    public AdsUpdateTargetGroupQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.updateTargetGroup", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("account_id")
    public AdsUpdateTargetGroupQuery accountId(final Integer value) {
        return ((AbstractQueryBuilder<AdsUpdateTargetGroupQuery, R>)this).unsafeParam("account_id", (int)value);
    }
    
    @ApiParam("client_id")
    public AdsUpdateTargetGroupQuery clientId(final Integer value) {
        return ((AbstractQueryBuilder<AdsUpdateTargetGroupQuery, R>)this).unsafeParam("client_id", (int)value);
    }
    
    @ApiParam("target_group_id")
    public AdsUpdateTargetGroupQuery targetGroupId(final Integer value) {
        return ((AbstractQueryBuilder<AdsUpdateTargetGroupQuery, R>)this).unsafeParam("target_group_id", (int)value);
    }
    
    @ApiParam("name")
    public AdsUpdateTargetGroupQuery name(final String value) {
        return ((AbstractQueryBuilder<AdsUpdateTargetGroupQuery, R>)this).unsafeParam("name", value);
    }
    
    @ApiParam("domain")
    public AdsUpdateTargetGroupQuery domain(final String value) {
        return ((AbstractQueryBuilder<AdsUpdateTargetGroupQuery, R>)this).unsafeParam("domain", value);
    }
    
    @ApiParam("lifetime")
    public AdsUpdateTargetGroupQuery lifetime(final Integer value) {
        return ((AbstractQueryBuilder<AdsUpdateTargetGroupQuery, R>)this).unsafeParam("lifetime", (int)value);
    }
    
    @ApiParam("target_pixel_id")
    public AdsUpdateTargetGroupQuery targetPixelId(final Integer value) {
        return ((AbstractQueryBuilder<AdsUpdateTargetGroupQuery, R>)this).unsafeParam("target_pixel_id", (int)value);
    }
    
    @ApiParam("target_pixel_rules")
    public AdsUpdateTargetGroupQuery targetPixelRules(final String value) {
        return ((AbstractQueryBuilder<AdsUpdateTargetGroupQuery, R>)this).unsafeParam("target_pixel_rules", value);
    }
    
    @Override
    protected AdsUpdateTargetGroupQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("lifetime", "target_group_id", "name", "account_id", "access_token");
    }
}
