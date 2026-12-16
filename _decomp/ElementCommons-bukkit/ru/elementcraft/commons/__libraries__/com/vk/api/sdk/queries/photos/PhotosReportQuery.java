// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.ReportReason;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PhotosReportQuery extends AbstractQueryBuilder<PhotosReportQuery, OkResponse>
{
    public PhotosReportQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer photoId) {
        super(client, "photos.report", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.photoId(photoId);
    }
    
    public PhotosReportQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.report", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public PhotosReportQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<PhotosReportQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("photo_id")
    public PhotosReportQuery photoId(final Integer value) {
        return ((AbstractQueryBuilder<PhotosReportQuery, R>)this).unsafeParam("photo_id", (int)value);
    }
    
    @ApiParam("reason")
    public PhotosReportQuery reason(final ReportReason value) {
        return ((AbstractQueryBuilder<PhotosReportQuery, R>)this).unsafeParam("reason", (EnumParam)value);
    }
    
    @Override
    protected PhotosReportQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("photo_id", "owner_id", "access_token");
    }
}
