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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories.responses.GetV5113Response;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class StoriesSearchQueryWithV5113 extends AbstractQueryBuilder<StoriesSearchQueryWithV5113, GetV5113Response>
{
    public StoriesSearchQueryWithV5113(final VkApiClient client, final UserActor actor) {
        super(client, "stories.search", GetV5113Response.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("q")
    public StoriesSearchQueryWithV5113 q(final String value) {
        return ((AbstractQueryBuilder<StoriesSearchQueryWithV5113, R>)this).unsafeParam("q", value);
    }
    
    @ApiParam("place_id")
    public StoriesSearchQueryWithV5113 placeId(final Integer value) {
        return ((AbstractQueryBuilder<StoriesSearchQueryWithV5113, R>)this).unsafeParam("place_id", (int)value);
    }
    
    @ApiParam("latitude")
    public StoriesSearchQueryWithV5113 latitude(final Number value) {
        return ((AbstractQueryBuilder<StoriesSearchQueryWithV5113, R>)this).unsafeParam("latitude", new Number[] { value });
    }
    
    @ApiParam("longitude")
    public StoriesSearchQueryWithV5113 longitude(final Number value) {
        return ((AbstractQueryBuilder<StoriesSearchQueryWithV5113, R>)this).unsafeParam("longitude", new Number[] { value });
    }
    
    @ApiParam("radius")
    public StoriesSearchQueryWithV5113 radius(final Integer value) {
        return ((AbstractQueryBuilder<StoriesSearchQueryWithV5113, R>)this).unsafeParam("radius", (int)value);
    }
    
    @ApiParam("mentioned_id")
    public StoriesSearchQueryWithV5113 mentionedId(final Integer value) {
        return ((AbstractQueryBuilder<StoriesSearchQueryWithV5113, R>)this).unsafeParam("mentioned_id", (int)value);
    }
    
    @ApiParam("count")
    public StoriesSearchQueryWithV5113 count(final Integer value) {
        return ((AbstractQueryBuilder<StoriesSearchQueryWithV5113, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("extended")
    public StoriesSearchQueryWithV5113 extended(final Boolean value) {
        return ((AbstractQueryBuilder<StoriesSearchQueryWithV5113, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("fields")
    public StoriesSearchQueryWithV5113 fields(final UserGroupFields... value) {
        return ((AbstractQueryBuilder<StoriesSearchQueryWithV5113, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public StoriesSearchQueryWithV5113 fields(final List<UserGroupFields> value) {
        return ((AbstractQueryBuilder<StoriesSearchQueryWithV5113, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected StoriesSearchQueryWithV5113 getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
