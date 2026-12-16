// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.ReportCommentReason;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class VideoReportCommentQuery extends AbstractQueryBuilder<VideoReportCommentQuery, OkResponse>
{
    public VideoReportCommentQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer commentId) {
        super(client, "video.reportComment", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.commentId(commentId);
    }
    
    public VideoReportCommentQuery(final VkApiClient client, final UserActor actor) {
        super(client, "video.reportComment", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public VideoReportCommentQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<VideoReportCommentQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("comment_id")
    public VideoReportCommentQuery commentId(final Integer value) {
        return ((AbstractQueryBuilder<VideoReportCommentQuery, R>)this).unsafeParam("comment_id", (int)value);
    }
    
    @ApiParam("reason")
    public VideoReportCommentQuery reason(final ReportCommentReason value) {
        return ((AbstractQueryBuilder<VideoReportCommentQuery, R>)this).unsafeParam("reason", (EnumParam)value);
    }
    
    @Override
    protected VideoReportCommentQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("owner_id", "comment_id", "access_token");
    }
}
