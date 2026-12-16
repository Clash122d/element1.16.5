// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.secure;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;
import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.secure.responses.GetUserLevelResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractSecureQueryBuilder;

public class SecureGetUserLevelQuery extends AbstractSecureQueryBuilder<SecureGetUserLevelQuery, List<GetUserLevelResponse>>
{
    public SecureGetUserLevelQuery(final VkApiClient client, final ServiceActor actor, final Long... userIds) {
        super(client, "secure.getUserLevel", Utils.buildParametrizedType(List.class, GetUserLevelResponse.class));
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.userIds(userIds);
    }
    
    public SecureGetUserLevelQuery(final VkApiClient client, final ServiceActor actor, final List<Long> userIds) {
        super(client, "secure.getUserLevel", Utils.buildParametrizedType(List.class, GetUserLevelResponse.class));
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.userIds(userIds);
    }
    
    public SecureGetUserLevelQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "secure.getUserLevel", Utils.buildParametrizedType(List.class, GetUserLevelResponse.class));
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    @ApiParam("user_ids")
    public SecureGetUserLevelQuery userIds(final Long... value) {
        return ((AbstractQueryBuilder<SecureGetUserLevelQuery, R>)this).unsafeParam("user_ids", value);
    }
    
    @ApiParam("user_ids")
    public SecureGetUserLevelQuery userIds(final List<Long> value) {
        return ((AbstractQueryBuilder<SecureGetUserLevelQuery, R>)this).unsafeParam("user_ids", value);
    }
    
    @Override
    protected SecureGetUserLevelQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("user_ids", "access_token");
    }
}
