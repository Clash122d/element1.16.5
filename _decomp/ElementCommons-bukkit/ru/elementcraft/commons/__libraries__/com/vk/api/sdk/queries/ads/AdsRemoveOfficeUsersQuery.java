// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.ads;

import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AdsRemoveOfficeUsersQuery extends AbstractQueryBuilder<AdsRemoveOfficeUsersQuery, List<Boolean>>
{
    public AdsRemoveOfficeUsersQuery(final VkApiClient client, final UserActor actor, final Integer accountId, final String ids) {
        super(client, "ads.removeOfficeUsers", Utils.buildParametrizedType(List.class, Boolean.class));
        this.accessToken(actor.getAccessToken());
        this.accountId(accountId);
        this.ids(ids);
    }
    
    public AdsRemoveOfficeUsersQuery(final VkApiClient client, final UserActor actor) {
        super(client, "ads.removeOfficeUsers", Utils.buildParametrizedType(List.class, Boolean.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("account_id")
    public AdsRemoveOfficeUsersQuery accountId(final Integer value) {
        return ((AbstractQueryBuilder<AdsRemoveOfficeUsersQuery, R>)this).unsafeParam("account_id", (int)value);
    }
    
    @ApiParam("ids")
    public AdsRemoveOfficeUsersQuery ids(final String value) {
        return ((AbstractQueryBuilder<AdsRemoveOfficeUsersQuery, R>)this).unsafeParam("ids", value);
    }
    
    @Override
    protected AdsRemoveOfficeUsersQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("ids", "account_id", "access_token");
    }
}
