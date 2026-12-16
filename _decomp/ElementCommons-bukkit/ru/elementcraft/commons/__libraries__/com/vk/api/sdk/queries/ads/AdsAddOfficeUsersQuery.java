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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads.UserSpecificationCutted;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsAddOfficeUsersQuery extends AbstractQueryBuilder<AdsAddOfficeUsersQuery, List<Boolean>>
{
    public AdsAddOfficeUsersQuery(final VkApiClient client, final UserActor actor, final Integer accountId, final UserSpecificationCutted... data) {
        super(client, "ads.addOfficeUsers", Utils.buildParametrizedType(List.class, Boolean.class));
        this.accessToken(actor.getAccessToken());
        this.accountId(accountId);
        this.data(data);
    }
    
    public AdsAddOfficeUsersQuery(final VkApiClient client, final UserActor actor, final Integer accountId, final List<UserSpecificationCutted> data) {
        super(client, "ads.addOfficeUsers", Utils.buildParametrizedType(List.class, Boolean.class));
        this.accessToken(actor.getAccessToken());
        this.accountId(accountId);
        this.data(data);
    }
    
    public AdsAddOfficeUsersQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.addOfficeUsers", Utils.buildParametrizedType(List.class, Boolean.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("account_id")
    public AdsAddOfficeUsersQuery accountId(final Integer value) {
        return ((AbstractQueryBuilder<AdsAddOfficeUsersQuery, R>)this).unsafeParam("account_id", (int)value);
    }
    
    @ApiParam("data")
    public AdsAddOfficeUsersQuery data(final UserSpecificationCutted... value) {
        return ((AbstractQueryBuilder<AdsAddOfficeUsersQuery, R>)this).unsafeParam("data", new Gson().toJson(value));
    }
    
    @ApiParam("data")
    public AdsAddOfficeUsersQuery data(final List<UserSpecificationCutted> value) {
        return ((AbstractQueryBuilder<AdsAddOfficeUsersQuery, R>)this).unsafeParam("data", new Gson().toJson(value));
    }
    
    @Override
    protected AdsAddOfficeUsersQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("data", "account_id", "access_token");
    }
}
