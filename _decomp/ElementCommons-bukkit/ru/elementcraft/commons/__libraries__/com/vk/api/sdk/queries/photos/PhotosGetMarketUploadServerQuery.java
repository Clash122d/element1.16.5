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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.responses.GetMarketUploadServerResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PhotosGetMarketUploadServerQuery extends AbstractQueryBuilder<PhotosGetMarketUploadServerQuery, GetMarketUploadServerResponse>
{
    public PhotosGetMarketUploadServerQuery(final VkApiClient client, final UserActor actor, final Long groupId) {
        super(client, "photos.getMarketUploadServer", GetMarketUploadServerResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
    }
    
    public PhotosGetMarketUploadServerQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.getMarketUploadServer", GetMarketUploadServerResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public PhotosGetMarketUploadServerQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<PhotosGetMarketUploadServerQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("main_photo")
    public PhotosGetMarketUploadServerQuery mainPhoto(final Boolean value) {
        return ((AbstractQueryBuilder<PhotosGetMarketUploadServerQuery, R>)this).unsafeParam("main_photo", (boolean)value);
    }
    
    @ApiParam("crop_x")
    public PhotosGetMarketUploadServerQuery cropX(final Integer value) {
        return ((AbstractQueryBuilder<PhotosGetMarketUploadServerQuery, R>)this).unsafeParam("crop_x", (int)value);
    }
    
    @ApiParam("crop_y")
    public PhotosGetMarketUploadServerQuery cropY(final Integer value) {
        return ((AbstractQueryBuilder<PhotosGetMarketUploadServerQuery, R>)this).unsafeParam("crop_y", (int)value);
    }
    
    @ApiParam("crop_width")
    public PhotosGetMarketUploadServerQuery cropWidth(final Integer value) {
        return ((AbstractQueryBuilder<PhotosGetMarketUploadServerQuery, R>)this).unsafeParam("crop_width", (int)value);
    }
    
    @Override
    protected PhotosGetMarketUploadServerQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "access_token");
    }
}
