// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.video;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.ReportReason;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class VideoReportQuery extends AbstractQueryBuilder<VideoReportQuery, OkResponse>
{
    public VideoReportQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer videoId) {
        super(client, "video.report", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.videoId(videoId);
    }
    
    public VideoReportQuery(final VkApiClient client, final UserActor actor) {
        super(client, "video.report", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public VideoReportQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<VideoReportQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("video_id")
    public VideoReportQuery videoId(final Integer value) {
        return ((AbstractQueryBuilder<VideoReportQuery, R>)this).unsafeParam("video_id", (int)value);
    }
    
    @ApiParam("reason")
    public VideoReportQuery reason(final ReportReason value) {
        return ((AbstractQueryBuilder<VideoReportQuery, R>)this).unsafeParam("reason", (EnumParam)value);
    }
    
    @ApiParam("comment")
    public VideoReportQuery comment(final String value) {
        return ((AbstractQueryBuilder<VideoReportQuery, R>)this).unsafeParam("comment", value);
    }
    
    @ApiParam("search_query")
    public VideoReportQuery searchQuery(final String value) {
        return ((AbstractQueryBuilder<VideoReportQuery, R>)this).unsafeParam("search_query", value);
    }
    
    @Override
    protected VideoReportQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("video_id", "owner_id", "access_token");
    }
}
