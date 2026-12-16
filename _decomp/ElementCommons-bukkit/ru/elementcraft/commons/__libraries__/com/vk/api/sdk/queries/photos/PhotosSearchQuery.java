// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.responses.SearchResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PhotosSearchQuery extends AbstractQueryBuilder<PhotosSearchQuery, SearchResponse>
{
    public PhotosSearchQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "photos.search", SearchResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public PhotosSearchQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.search", SearchResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("q")
    public PhotosSearchQuery q(final String value) {
        return ((AbstractQueryBuilder<PhotosSearchQuery, R>)this).unsafeParam("q", value);
    }
    
    @ApiParam("lat")
    public PhotosSearchQuery lat(final Number value) {
        return ((AbstractQueryBuilder<PhotosSearchQuery, R>)this).unsafeParam("lat", new Number[] { value });
    }
    
    @ApiParam("long")
    public PhotosSearchQuery lng(final Number value) {
        return ((AbstractQueryBuilder<PhotosSearchQuery, R>)this).unsafeParam("long", new Number[] { value });
    }
    
    @ApiParam("start_time")
    public PhotosSearchQuery startTime(final Number value) {
        return ((AbstractQueryBuilder<PhotosSearchQuery, R>)this).unsafeParam("start_time", new Number[] { value });
    }
    
    @ApiParam("end_time")
    public PhotosSearchQuery endTime(final Number value) {
        return ((AbstractQueryBuilder<PhotosSearchQuery, R>)this).unsafeParam("end_time", new Number[] { value });
    }
    
    @ApiParam("sort")
    public PhotosSearchQuery sort(final Integer value) {
        return ((AbstractQueryBuilder<PhotosSearchQuery, R>)this).unsafeParam("sort", (int)value);
    }
    
    @ApiParam("offset")
    public PhotosSearchQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<PhotosSearchQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public PhotosSearchQuery count(final Integer value) {
        return ((AbstractQueryBuilder<PhotosSearchQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("radius")
    public PhotosSearchQuery radius(final Integer value) {
        return ((AbstractQueryBuilder<PhotosSearchQuery, R>)this).unsafeParam("radius", (int)value);
    }
    
    @Override
    protected PhotosSearchQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
