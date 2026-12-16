// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.stories;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.UserGroupFields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories.responses.GetBannedExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class StoriesGetBannedQueryWithExtended extends AbstractQueryBuilder<StoriesGetBannedQueryWithExtended, GetBannedExtendedResponse>
{
    public StoriesGetBannedQueryWithExtended(final VkApiClient client, final UserActor actor) {
        super(client, "stories.getBanned", GetBannedExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.extended(true);
    }
    
    @ApiParam("extended")
    protected StoriesGetBannedQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<StoriesGetBannedQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("fields")
    public StoriesGetBannedQueryWithExtended fields(final UserGroupFields... value) {
        return ((AbstractQueryBuilder<StoriesGetBannedQueryWithExtended, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public StoriesGetBannedQueryWithExtended fields(final List<UserGroupFields> value) {
        return ((AbstractQueryBuilder<StoriesGetBannedQueryWithExtended, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected StoriesGetBannedQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
