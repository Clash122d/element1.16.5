// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.newsfeed;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.UserGroupFields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed.responses.GenericResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class NewsfeedGetRecommendedQuery extends AbstractQueryBuilder<NewsfeedGetRecommendedQuery, GenericResponse>
{
    public NewsfeedGetRecommendedQuery(final VkApiClient client, final UserActor actor) {
        super(client, "newsfeed.getRecommended", GenericResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("start_time")
    public NewsfeedGetRecommendedQuery startTime(final Integer value) {
        return ((AbstractQueryBuilder<NewsfeedGetRecommendedQuery, R>)this).unsafeParam("start_time", (int)value);
    }
    
    @ApiParam("end_time")
    public NewsfeedGetRecommendedQuery endTime(final Integer value) {
        return ((AbstractQueryBuilder<NewsfeedGetRecommendedQuery, R>)this).unsafeParam("end_time", (int)value);
    }
    
    @ApiParam("max_photos")
    public NewsfeedGetRecommendedQuery maxPhotos(final Integer value) {
        return ((AbstractQueryBuilder<NewsfeedGetRecommendedQuery, R>)this).unsafeParam("max_photos", (int)value);
    }
    
    @ApiParam("start_from")
    public NewsfeedGetRecommendedQuery startFrom(final String value) {
        return ((AbstractQueryBuilder<NewsfeedGetRecommendedQuery, R>)this).unsafeParam("start_from", value);
    }
    
    @ApiParam("count")
    public NewsfeedGetRecommendedQuery count(final Integer value) {
        return ((AbstractQueryBuilder<NewsfeedGetRecommendedQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("fields")
    public NewsfeedGetRecommendedQuery fields(final UserGroupFields... value) {
        return ((AbstractQueryBuilder<NewsfeedGetRecommendedQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public NewsfeedGetRecommendedQuery fields(final List<UserGroupFields> value) {
        return ((AbstractQueryBuilder<NewsfeedGetRecommendedQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected NewsfeedGetRecommendedQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
