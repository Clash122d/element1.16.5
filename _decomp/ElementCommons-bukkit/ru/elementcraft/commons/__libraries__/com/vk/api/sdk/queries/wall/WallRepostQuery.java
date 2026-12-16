// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.responses.RepostResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class WallRepostQuery extends AbstractQueryBuilder<WallRepostQuery, RepostResponse>
{
    public WallRepostQuery(final VkApiClient client, final UserActor actor, final String object) {
        super(client, "wall.repost", RepostResponse.class);
        this.accessToken(actor.getAccessToken());
        this.object(object);
    }
    
    public WallRepostQuery(final VkApiClient client, final UserActor actor) {
        super(client, "wall.repost", RepostResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("object")
    public WallRepostQuery object(final String value) {
        return ((AbstractQueryBuilder<WallRepostQuery, R>)this).unsafeParam("object", value);
    }
    
    @ApiParam("message")
    public WallRepostQuery message(final String value) {
        return ((AbstractQueryBuilder<WallRepostQuery, R>)this).unsafeParam("message", value);
    }
    
    @ApiParam("group_id")
    public WallRepostQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<WallRepostQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("mark_as_ads")
    public WallRepostQuery markAsAds(final Boolean value) {
        return ((AbstractQueryBuilder<WallRepostQuery, R>)this).unsafeParam("mark_as_ads", (boolean)value);
    }
    
    @ApiParam("mute_notifications")
    public WallRepostQuery muteNotifications(final Boolean value) {
        return ((AbstractQueryBuilder<WallRepostQuery, R>)this).unsafeParam("mute_notifications", (boolean)value);
    }
    
    @Override
    protected WallRepostQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("object", "access_token");
    }
}
