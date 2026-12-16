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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.GetUploadServerResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PhotosGetOwnerCoverPhotoUploadServerQuery extends AbstractQueryBuilder<PhotosGetOwnerCoverPhotoUploadServerQuery, GetUploadServerResponse>
{
    public PhotosGetOwnerCoverPhotoUploadServerQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "photos.getOwnerCoverPhotoUploadServer", GetUploadServerResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public PhotosGetOwnerCoverPhotoUploadServerQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.getOwnerCoverPhotoUploadServer", GetUploadServerResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public PhotosGetOwnerCoverPhotoUploadServerQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<PhotosGetOwnerCoverPhotoUploadServerQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("crop_x")
    public PhotosGetOwnerCoverPhotoUploadServerQuery cropX(final Integer value) {
        return ((AbstractQueryBuilder<PhotosGetOwnerCoverPhotoUploadServerQuery, R>)this).unsafeParam("crop_x", (int)value);
    }
    
    @ApiParam("crop_y")
    public PhotosGetOwnerCoverPhotoUploadServerQuery cropY(final Integer value) {
        return ((AbstractQueryBuilder<PhotosGetOwnerCoverPhotoUploadServerQuery, R>)this).unsafeParam("crop_y", (int)value);
    }
    
    @ApiParam("crop_x2")
    public PhotosGetOwnerCoverPhotoUploadServerQuery cropX2(final Integer value) {
        return ((AbstractQueryBuilder<PhotosGetOwnerCoverPhotoUploadServerQuery, R>)this).unsafeParam("crop_x2", (int)value);
    }
    
    @ApiParam("crop_y2")
    public PhotosGetOwnerCoverPhotoUploadServerQuery cropY2(final Integer value) {
        return ((AbstractQueryBuilder<PhotosGetOwnerCoverPhotoUploadServerQuery, R>)this).unsafeParam("crop_y2", (int)value);
    }
    
    @ApiParam("is_video_cover")
    public PhotosGetOwnerCoverPhotoUploadServerQuery isVideoCover(final Boolean value) {
        return ((AbstractQueryBuilder<PhotosGetOwnerCoverPhotoUploadServerQuery, R>)this).unsafeParam("is_video_cover", (boolean)value);
    }
    
    @Override
    protected PhotosGetOwnerCoverPhotoUploadServerQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
