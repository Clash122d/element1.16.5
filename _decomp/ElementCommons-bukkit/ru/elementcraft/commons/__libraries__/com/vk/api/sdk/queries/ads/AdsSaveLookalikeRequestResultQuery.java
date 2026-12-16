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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.responses.SaveLookalikeRequestResultResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsSaveLookalikeRequestResultQuery extends AbstractQueryBuilder<AdsSaveLookalikeRequestResultQuery, SaveLookalikeRequestResultResponse>
{
    public AdsSaveLookalikeRequestResultQuery(final VkApiClient client, final UserActor actor, final Integer accountId, final Integer requestId, final Integer level) {
        super(client, "ads.saveLookalikeRequestResult", SaveLookalikeRequestResultResponse.class);
        this.accessToken(actor.getAccessToken());
        this.accountId(accountId);
        this.requestId(requestId);
        this.level(level);
    }
    
    public AdsSaveLookalikeRequestResultQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.saveLookalikeRequestResult", SaveLookalikeRequestResultResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("account_id")
    public AdsSaveLookalikeRequestResultQuery accountId(final Integer value) {
        return ((AbstractQueryBuilder<AdsSaveLookalikeRequestResultQuery, R>)this).unsafeParam("account_id", (int)value);
    }
    
    @ApiParam("client_id")
    public AdsSaveLookalikeRequestResultQuery clientId(final Integer value) {
        return ((AbstractQueryBuilder<AdsSaveLookalikeRequestResultQuery, R>)this).unsafeParam("client_id", (int)value);
    }
    
    @ApiParam("request_id")
    public AdsSaveLookalikeRequestResultQuery requestId(final Integer value) {
        return ((AbstractQueryBuilder<AdsSaveLookalikeRequestResultQuery, R>)this).unsafeParam("request_id", (int)value);
    }
    
    @ApiParam("level")
    public AdsSaveLookalikeRequestResultQuery level(final Integer value) {
        return ((AbstractQueryBuilder<AdsSaveLookalikeRequestResultQuery, R>)this).unsafeParam("level", (int)value);
    }
    
    @Override
    protected AdsSaveLookalikeRequestResultQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("level", "request_id", "account_id", "access_token");
    }
}
