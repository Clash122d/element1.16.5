// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.newsfeed;

import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.UserGroupFields;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed.NewsfeedItemType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed.responses.GenericResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class NewsfeedGetQuery extends AbstractQueryBuilder<NewsfeedGetQuery, GenericResponse>
{
    public NewsfeedGetQuery(final VkApiClient client, final UserActor actor) {
        super(client, "newsfeed.get", GenericResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("return_banned")
    public NewsfeedGetQuery returnBanned(final Boolean value) {
        return ((AbstractQueryBuilder<NewsfeedGetQuery, R>)this).unsafeParam("return_banned", (boolean)value);
    }
    
    @ApiParam("start_time")
    public NewsfeedGetQuery startTime(final Integer value) {
        return ((AbstractQueryBuilder<NewsfeedGetQuery, R>)this).unsafeParam("start_time", (int)value);
    }
    
    @ApiParam("end_time")
    public NewsfeedGetQuery endTime(final Integer value) {
        return ((AbstractQueryBuilder<NewsfeedGetQuery, R>)this).unsafeParam("end_time", (int)value);
    }
    
    @ApiParam("max_photos")
    public NewsfeedGetQuery maxPhotos(final Integer value) {
        return ((AbstractQueryBuilder<NewsfeedGetQuery, R>)this).unsafeParam("max_photos", (int)value);
    }
    
    @ApiParam("source_ids")
    public NewsfeedGetQuery sourceIds(final String value) {
        return ((AbstractQueryBuilder<NewsfeedGetQuery, R>)this).unsafeParam("source_ids", value);
    }
    
    @ApiParam("start_from")
    public NewsfeedGetQuery startFrom(final String value) {
        return ((AbstractQueryBuilder<NewsfeedGetQuery, R>)this).unsafeParam("start_from", value);
    }
    
    @ApiParam("count")
    public NewsfeedGetQuery count(final Integer value) {
        return ((AbstractQueryBuilder<NewsfeedGetQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("section")
    public NewsfeedGetQuery section(final String value) {
        return ((AbstractQueryBuilder<NewsfeedGetQuery, R>)this).unsafeParam("section", value);
    }
    
    @ApiParam("filters")
    public NewsfeedGetQuery filters(final NewsfeedItemType... value) {
        return ((AbstractQueryBuilder<NewsfeedGetQuery, R>)this).unsafeParam("filters", (EnumParam[])value);
    }
    
    @ApiParam("filters")
    public NewsfeedGetQuery filters(final List<NewsfeedItemType> value) {
        return ((AbstractQueryBuilder<NewsfeedGetQuery, R>)this).unsafeParam("filters", value);
    }
    
    @ApiParam("fields")
    public NewsfeedGetQuery fields(final UserGroupFields... value) {
        return ((AbstractQueryBuilder<NewsfeedGetQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public NewsfeedGetQuery fields(final List<UserGroupFields> value) {
        return ((AbstractQueryBuilder<NewsfeedGetQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected NewsfeedGetQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
