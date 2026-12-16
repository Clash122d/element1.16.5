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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.ReportPostReason;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class WallReportPostQuery extends AbstractQueryBuilder<WallReportPostQuery, OkResponse>
{
    public WallReportPostQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer postId, final ReportPostReason reason) {
        super(client, "wall.reportPost", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.postId(postId);
        this.reason(reason);
    }
    
    public WallReportPostQuery(final VkApiClient client, final UserActor actor) {
        super(client, "wall.reportPost", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public WallReportPostQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<WallReportPostQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("post_id")
    public WallReportPostQuery postId(final Integer value) {
        return ((AbstractQueryBuilder<WallReportPostQuery, R>)this).unsafeParam("post_id", (int)value);
    }
    
    @ApiParam("reason")
    public WallReportPostQuery reason(final ReportPostReason value) {
        return ((AbstractQueryBuilder<WallReportPostQuery, R>)this).unsafeParam("reason", (EnumParam)value);
    }
    
    @Override
    protected WallReportPostQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("post_id", "reason", "owner_id", "access_token");
    }
}
