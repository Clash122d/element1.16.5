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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.responses.SaveOwnerCoverPhotoResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PhotosSaveOwnerCoverPhotoQuery extends AbstractQueryBuilder<PhotosSaveOwnerCoverPhotoQuery, SaveOwnerCoverPhotoResponse>
{
    public PhotosSaveOwnerCoverPhotoQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "photos.saveOwnerCoverPhoto", SaveOwnerCoverPhotoResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    public PhotosSaveOwnerCoverPhotoQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.saveOwnerCoverPhoto", SaveOwnerCoverPhotoResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("crop_x")
    public PhotosSaveOwnerCoverPhotoQuery cropX(final Integer value) {
        return ((AbstractQueryBuilder<PhotosSaveOwnerCoverPhotoQuery, R>)this).unsafeParam("crop_x", (int)value);
    }
    
    @ApiParam("crop_height")
    public PhotosSaveOwnerCoverPhotoQuery cropHeight(final Integer value) {
        return ((AbstractQueryBuilder<PhotosSaveOwnerCoverPhotoQuery, R>)this).unsafeParam("crop_height", (int)value);
    }
    
    @ApiParam("crop_y")
    public PhotosSaveOwnerCoverPhotoQuery cropY(final Integer value) {
        return ((AbstractQueryBuilder<PhotosSaveOwnerCoverPhotoQuery, R>)this).unsafeParam("crop_y", (int)value);
    }
    
    @ApiParam("crop_width")
    public PhotosSaveOwnerCoverPhotoQuery cropWidth(final Integer value) {
        return ((AbstractQueryBuilder<PhotosSaveOwnerCoverPhotoQuery, R>)this).unsafeParam("crop_width", (int)value);
    }
    
    @ApiParam("response_json")
    public PhotosSaveOwnerCoverPhotoQuery responseJson(final String value) {
        return ((AbstractQueryBuilder<PhotosSaveOwnerCoverPhotoQuery, R>)this).unsafeParam("response_json", value);
    }
    
    @ApiParam("hash")
    public PhotosSaveOwnerCoverPhotoQuery hash(final String value) {
        return ((AbstractQueryBuilder<PhotosSaveOwnerCoverPhotoQuery, R>)this).unsafeParam("hash", value);
    }
    
    @ApiParam("photo")
    public PhotosSaveOwnerCoverPhotoQuery photo(final String value) {
        return ((AbstractQueryBuilder<PhotosSaveOwnerCoverPhotoQuery, R>)this).unsafeParam("photo", value);
    }
    
    @ApiParam("is_video_cover")
    public PhotosSaveOwnerCoverPhotoQuery isVideoCover(final Boolean value) {
        return ((AbstractQueryBuilder<PhotosSaveOwnerCoverPhotoQuery, R>)this).unsafeParam("is_video_cover", (boolean)value);
    }
    
    @Override
    protected PhotosSaveOwnerCoverPhotoQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
