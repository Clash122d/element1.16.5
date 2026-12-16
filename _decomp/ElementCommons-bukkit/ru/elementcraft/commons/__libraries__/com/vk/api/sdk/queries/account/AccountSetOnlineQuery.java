// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.account;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AccountSetOnlineQuery extends AbstractQueryBuilder<AccountSetOnlineQuery, OkResponse>
{
    public AccountSetOnlineQuery(final VkApiClient client, final UserActor actor) {
        super(client, "account.setOnline", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("voip")
    public AccountSetOnlineQuery voip(final Boolean value) {
        return ((AbstractQueryBuilder<AccountSetOnlineQuery, R>)this).unsafeParam("voip", (boolean)value);
    }
    
    @Override
    protected AccountSetOnlineQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
