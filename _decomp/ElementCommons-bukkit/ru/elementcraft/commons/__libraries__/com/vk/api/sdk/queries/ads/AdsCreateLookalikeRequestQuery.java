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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.responses.CreateLookalikeRequestResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsCreateLookalikeRequestQuery extends AbstractQueryBuilder<AdsCreateLookalikeRequestQuery, CreateLookalikeRequestResponse>
{
    public AdsCreateLookalikeRequestQuery(final VkApiClient client, final UserActor actor, final Integer accountId, final String sourceType) {
        super(client, "ads.createLookalikeRequest", CreateLookalikeRequestResponse.class);
        this.accessToken(actor.getAccessToken());
        this.accountId(accountId);
        this.sourceType(sourceType);
    }
    
    public AdsCreateLookalikeRequestQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.createLookalikeRequest", CreateLookalikeRequestResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("account_id")
    public AdsCreateLookalikeRequestQuery accountId(final Integer value) {
        return ((AbstractQueryBuilder<AdsCreateLookalikeRequestQuery, R>)this).unsafeParam("account_id", (int)value);
    }
    
    @ApiParam("client_id")
    public AdsCreateLookalikeRequestQuery clientId(final Integer value) {
        return ((AbstractQueryBuilder<AdsCreateLookalikeRequestQuery, R>)this).unsafeParam("client_id", (int)value);
    }
    
    @ApiParam("source_type")
    public AdsCreateLookalikeRequestQuery sourceType(final String value) {
        return ((AbstractQueryBuilder<AdsCreateLookalikeRequestQuery, R>)this).unsafeParam("source_type", value);
    }
    
    @ApiParam("retargeting_group_id")
    public AdsCreateLookalikeRequestQuery retargetingGroupId(final Integer value) {
        return ((AbstractQueryBuilder<AdsCreateLookalikeRequestQuery, R>)this).unsafeParam("retargeting_group_id", (int)value);
    }
    
    @Override
    protected AdsCreateLookalikeRequestQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("account_id", "access_token", "source_type");
    }
}
