// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.photos;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.ReportCommentReason;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class PhotosReportCommentQuery extends AbstractQueryBuilder<PhotosReportCommentQuery, OkResponse>
{
    public PhotosReportCommentQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer commentId) {
        super(client, "photos.reportComment", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.commentId(commentId);
    }
    
    public PhotosReportCommentQuery(final VkApiClient client, final UserActor actor) {
        super(client, "photos.reportComment", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public PhotosReportCommentQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<PhotosReportCommentQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("comment_id")
    public PhotosReportCommentQuery commentId(final Integer value) {
        return ((AbstractQueryBuilder<PhotosReportCommentQuery, R>)this).unsafeParam("comment_id", (int)value);
    }
    
    @ApiParam("reason")
    public PhotosReportCommentQuery reason(final ReportCommentReason value) {
        return ((AbstractQueryBuilder<PhotosReportCommentQuery, R>)this).unsafeParam("reason", (EnumParam)value);
    }
    
    @Override
    protected PhotosReportCommentQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("owner_id", "comment_id", "access_token");
    }
}
