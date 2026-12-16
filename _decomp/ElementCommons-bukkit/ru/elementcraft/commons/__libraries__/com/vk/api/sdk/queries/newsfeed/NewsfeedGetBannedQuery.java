// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.newsfeed;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.NameCase;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed.responses.GetBannedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class NewsfeedGetBannedQuery extends AbstractQueryBuilder<NewsfeedGetBannedQuery, GetBannedResponse>
{
    public NewsfeedGetBannedQuery(final VkApiClient client, final UserActor actor) {
        super(client, "newsfeed.getBanned", GetBannedResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("extended")
    public NewsfeedGetBannedQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<NewsfeedGetBannedQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("name_case")
    public NewsfeedGetBannedQuery nameCase(final NameCase value) {
        return ((AbstractQueryBuilder<NewsfeedGetBannedQuery, R>)this).unsafeParam("name_case", (EnumParam)value);
    }
    
    @ApiParam("fields")
    public NewsfeedGetBannedQuery fields(final Fields... value) {
        return ((AbstractQueryBuilder<NewsfeedGetBannedQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public NewsfeedGetBannedQuery fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<NewsfeedGetBannedQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected NewsfeedGetBannedQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
