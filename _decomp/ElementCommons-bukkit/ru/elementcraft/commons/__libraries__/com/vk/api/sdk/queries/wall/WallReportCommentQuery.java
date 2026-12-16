// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.ReportCommentReason;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class WallReportCommentQuery extends AbstractQueryBuilder<WallReportCommentQuery, OkResponse>
{
    public WallReportCommentQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer commentId, final ReportCommentReason reason) {
        super(client, "wall.reportComment", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.commentId(commentId);
        this.reason(reason);
    }
    
    public WallReportCommentQuery(final VkApiClient client, final UserActor actor) {
        super(client, "wall.reportComment", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public WallReportCommentQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<WallReportCommentQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("comment_id")
    public WallReportCommentQuery commentId(final Integer value) {
        return ((AbstractQueryBuilder<WallReportCommentQuery, R>)this).unsafeParam("comment_id", (int)value);
    }
    
    @ApiParam("reason")
    public WallReportCommentQuery reason(final ReportCommentReason value) {
        return ((AbstractQueryBuilder<WallReportCommentQuery, R>)this).unsafeParam("reason", (EnumParam)value);
    }
    
    @Override
    protected WallReportCommentQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("reason", "owner_id", "comment_id", "access_token");
    }
}
