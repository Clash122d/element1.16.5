// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.secure;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;
import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.secure.responses.GetSMSHistoryResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractSecureQueryBuilder;

public class SecureGetSMSHistoryQuery extends AbstractSecureQueryBuilder<SecureGetSMSHistoryQuery, List<GetSMSHistoryResponse>>
{
    public SecureGetSMSHistoryQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "secure.getSMSHistory", Utils.buildParametrizedType(List.class, GetSMSHistoryResponse.class));
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    @ApiParam("user_id")
    public SecureGetSMSHistoryQuery userId(final Long value) {
        return ((AbstractQueryBuilder<SecureGetSMSHistoryQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("date_from")
    public SecureGetSMSHistoryQuery dateFrom(final Integer value) {
        return ((AbstractQueryBuilder<SecureGetSMSHistoryQuery, R>)this).unsafeParam("date_from", (int)value);
    }
    
    @ApiParam("date_to")
    public SecureGetSMSHistoryQuery dateTo(final Integer value) {
        return ((AbstractQueryBuilder<SecureGetSMSHistoryQuery, R>)this).unsafeParam("date_to", (int)value);
    }
    
    @ApiParam("limit")
    public SecureGetSMSHistoryQuery limit(final Integer value) {
        return ((AbstractQueryBuilder<SecureGetSMSHistoryQuery, R>)this).unsafeParam("limit", (int)value);
    }
    
    @Override
    protected SecureGetSMSHistoryQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
