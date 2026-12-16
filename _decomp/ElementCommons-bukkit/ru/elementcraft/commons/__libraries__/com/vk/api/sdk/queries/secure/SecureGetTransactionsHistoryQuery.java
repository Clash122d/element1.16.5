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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.secure.responses.GetTransactionsHistoryResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractSecureQueryBuilder;

public class SecureGetTransactionsHistoryQuery extends AbstractSecureQueryBuilder<SecureGetTransactionsHistoryQuery, List<GetTransactionsHistoryResponse>>
{
    public SecureGetTransactionsHistoryQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "secure.getTransactionsHistory", Utils.buildParametrizedType(List.class, GetTransactionsHistoryResponse.class));
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    @ApiParam("type")
    public SecureGetTransactionsHistoryQuery type(final Integer value) {
        return ((AbstractQueryBuilder<SecureGetTransactionsHistoryQuery, R>)this).unsafeParam("type", (int)value);
    }
    
    @ApiParam("uid_from")
    public SecureGetTransactionsHistoryQuery uidFrom(final Long value) {
        return ((AbstractQueryBuilder<SecureGetTransactionsHistoryQuery, R>)this).unsafeParam("uid_from", value);
    }
    
    @ApiParam("uid_to")
    public SecureGetTransactionsHistoryQuery uidTo(final Long value) {
        return ((AbstractQueryBuilder<SecureGetTransactionsHistoryQuery, R>)this).unsafeParam("uid_to", value);
    }
    
    @ApiParam("date_from")
    public SecureGetTransactionsHistoryQuery dateFrom(final Integer value) {
        return ((AbstractQueryBuilder<SecureGetTransactionsHistoryQuery, R>)this).unsafeParam("date_from", (int)value);
    }
    
    @ApiParam("date_to")
    public SecureGetTransactionsHistoryQuery dateTo(final Integer value) {
        return ((AbstractQueryBuilder<SecureGetTransactionsHistoryQuery, R>)this).unsafeParam("date_to", (int)value);
    }
    
    @ApiParam("limit")
    public SecureGetTransactionsHistoryQuery limit(final Integer value) {
        return ((AbstractQueryBuilder<SecureGetTransactionsHistoryQuery, R>)this).unsafeParam("limit", (int)value);
    }
    
    @Override
    protected SecureGetTransactionsHistoryQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
