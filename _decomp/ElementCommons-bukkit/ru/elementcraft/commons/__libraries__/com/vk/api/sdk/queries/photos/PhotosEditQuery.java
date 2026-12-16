// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PhotosEditQuery extends AbstractQueryBuilder<PhotosEditQuery, OkResponse>
{
    public PhotosEditQuery(final VkApiClient client, final UserActor actor, final Integer photoId) {
        super(client, "photos.edit", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.photoId(photoId);
    }
    
    public PhotosEditQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.edit", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public PhotosEditQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<PhotosEditQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("photo_id")
    public PhotosEditQuery photoId(final Integer value) {
        return ((AbstractQueryBuilder<PhotosEditQuery, R>)this).unsafeParam("photo_id", (int)value);
    }
    
    @ApiParam("caption")
    public PhotosEditQuery caption(final String value) {
        return ((AbstractQueryBuilder<PhotosEditQuery, R>)this).unsafeParam("caption", value);
    }
    
    @ApiParam("latitude")
    public PhotosEditQuery latitude(final Number value) {
        return ((AbstractQueryBuilder<PhotosEditQuery, R>)this).unsafeParam("latitude", new Number[] { value });
    }
    
    @ApiParam("longitude")
    public PhotosEditQuery longitude(final Number value) {
        return ((AbstractQueryBuilder<PhotosEditQuery, R>)this).unsafeParam("longitude", new Number[] { value });
    }
    
    @ApiParam("place_str")
    public PhotosEditQuery placeStr(final String value) {
        return ((AbstractQueryBuilder<PhotosEditQuery, R>)this).unsafeParam("place_str", value);
    }
    
    @ApiParam("foursquare_id")
    public PhotosEditQuery foursquareId(final String value) {
        return ((AbstractQueryBuilder<PhotosEditQuery, R>)this).unsafeParam("foursquare_id", value);
    }
    
    @ApiParam("delete_place")
    public PhotosEditQuery deletePlace(final Boolean value) {
        return ((AbstractQueryBuilder<PhotosEditQuery, R>)this).unsafeParam("delete_place", (boolean)value);
    }
    
    @Override
    protected PhotosEditQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("photo_id", "access_token");
    }
}
