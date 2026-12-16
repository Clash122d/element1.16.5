// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads;

import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.UserSpecification;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.responses.UpdateOfficeUsersResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsUpdateOfficeUsersQuery extends AbstractQueryBuilder<AdsUpdateOfficeUsersQuery, List<UpdateOfficeUsersResponse>>
{
    public AdsUpdateOfficeUsersQuery(final VkApiClient client, final UserActor actor, final Integer accountId, final UserSpecification... data) {
        super(client, "ads.updateOfficeUsers", Utils.buildParametrizedType(List.class, UpdateOfficeUsersResponse.class));
        this.accessToken(actor.getAccessToken());
        this.accountId(accountId);
        this.data(data);
    }
    
    public AdsUpdateOfficeUsersQuery(final VkApiClient client, final UserActor actor, final Integer accountId, final List<UserSpecification> data) {
        super(client, "ads.updateOfficeUsers", Utils.buildParametrizedType(List.class, UpdateOfficeUsersResponse.class));
        this.accessToken(actor.getAccessToken());
        this.accountId(accountId);
        this.data(data);
    }
    
    public AdsUpdateOfficeUsersQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.updateOfficeUsers", Utils.buildParametrizedType(List.class, UpdateOfficeUsersResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("account_id")
    public AdsUpdateOfficeUsersQuery accountId(final Integer value) {
        return ((AbstractQueryBuilder<AdsUpdateOfficeUsersQuery, R>)this).unsafeParam("account_id", (int)value);
    }
    
    @ApiParam("data")
    public AdsUpdateOfficeUsersQuery data(final UserSpecification... value) {
        return ((AbstractQueryBuilder<AdsUpdateOfficeUsersQuery, R>)this).unsafeParam("data", new Gson().toJson(value));
    }
    
    @ApiParam("data")
    public AdsUpdateOfficeUsersQuery data(final List<UserSpecification> value) {
        return ((AbstractQueryBuilder<AdsUpdateOfficeUsersQuery, R>)this).unsafeParam("data", new Gson().toJson(value));
    }
    
    @Override
    protected AdsUpdateOfficeUsersQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("data", "account_id", "access_token");
    }
}
