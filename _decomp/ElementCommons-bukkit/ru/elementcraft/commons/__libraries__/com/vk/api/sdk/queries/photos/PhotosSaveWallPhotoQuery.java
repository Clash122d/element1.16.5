// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos;

import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.responses.SaveWallPhotoResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PhotosSaveWallPhotoQuery extends AbstractQueryBuilder<PhotosSaveWallPhotoQuery, List<SaveWallPhotoResponse>>
{
    public PhotosSaveWallPhotoQuery(final VkApiClient client, final UserActor actor, final String photo) {
        super(client, "photos.saveWallPhoto", Utils.buildParametrizedType(List.class, SaveWallPhotoResponse.class));
        this.accessToken(actor.getAccessToken());
        this.photo(photo);
    }
    
    public PhotosSaveWallPhotoQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.saveWallPhoto", Utils.buildParametrizedType(List.class, SaveWallPhotoResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_id")
    public PhotosSaveWallPhotoQuery userId(final Long value) {
        return ((AbstractQueryBuilder<PhotosSaveWallPhotoQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("group_id")
    public PhotosSaveWallPhotoQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<PhotosSaveWallPhotoQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("photo")
    public PhotosSaveWallPhotoQuery photo(final String value) {
        return ((AbstractQueryBuilder<PhotosSaveWallPhotoQuery, R>)this).unsafeParam("photo", value);
    }
    
    @ApiParam("server")
    public PhotosSaveWallPhotoQuery server(final Integer value) {
        return ((AbstractQueryBuilder<PhotosSaveWallPhotoQuery, R>)this).unsafeParam("server", (int)value);
    }
    
    @ApiParam("hash")
    public PhotosSaveWallPhotoQuery hash(final String value) {
        return ((AbstractQueryBuilder<PhotosSaveWallPhotoQuery, R>)this).unsafeParam("hash", value);
    }
    
    @ApiParam("latitude")
    public PhotosSaveWallPhotoQuery latitude(final Number value) {
        return ((AbstractQueryBuilder<PhotosSaveWallPhotoQuery, R>)this).unsafeParam("latitude", new Number[] { value });
    }
    
    @ApiParam("longitude")
    public PhotosSaveWallPhotoQuery longitude(final Number value) {
        return ((AbstractQueryBuilder<PhotosSaveWallPhotoQuery, R>)this).unsafeParam("longitude", new Number[] { value });
    }
    
    @ApiParam("caption")
    public PhotosSaveWallPhotoQuery caption(final String value) {
        return ((AbstractQueryBuilder<PhotosSaveWallPhotoQuery, R>)this).unsafeParam("caption", value);
    }
    
    @Override
    protected PhotosSaveWallPhotoQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("photo", "access_token");
    }
}
