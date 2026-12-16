// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.responses.PostResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class WallPostQuery extends AbstractQueryBuilder<WallPostQuery, PostResponse>
{
    public WallPostQuery(final VkApiClient client, final UserActor actor) {
        super(client, "wall.post", PostResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public WallPostQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<WallPostQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("friends_only")
    public WallPostQuery friendsOnly(final Boolean value) {
        return ((AbstractQueryBuilder<WallPostQuery, R>)this).unsafeParam("friends_only", (boolean)value);
    }
    
    @ApiParam("from_group")
    public WallPostQuery fromGroup(final Boolean value) {
        return ((AbstractQueryBuilder<WallPostQuery, R>)this).unsafeParam("from_group", (boolean)value);
    }
    
    @ApiParam("message")
    public WallPostQuery message(final String value) {
        return ((AbstractQueryBuilder<WallPostQuery, R>)this).unsafeParam("message", value);
    }
    
    @ApiParam("services")
    public WallPostQuery services(final String value) {
        return ((AbstractQueryBuilder<WallPostQuery, R>)this).unsafeParam("services", value);
    }
    
    @ApiParam("signed")
    public WallPostQuery signed(final Boolean value) {
        return ((AbstractQueryBuilder<WallPostQuery, R>)this).unsafeParam("signed", (boolean)value);
    }
    
    @ApiParam("publish_date")
    public WallPostQuery publishDate(final Integer value) {
        return ((AbstractQueryBuilder<WallPostQuery, R>)this).unsafeParam("publish_date", (int)value);
    }
    
    @ApiParam("lat")
    public WallPostQuery lat(final Number value) {
        return ((AbstractQueryBuilder<WallPostQuery, R>)this).unsafeParam("lat", new Number[] { value });
    }
    
    @ApiParam("long")
    public WallPostQuery lng(final Number value) {
        return ((AbstractQueryBuilder<WallPostQuery, R>)this).unsafeParam("long", new Number[] { value });
    }
    
    @ApiParam("place_id")
    public WallPostQuery placeId(final Integer value) {
        return ((AbstractQueryBuilder<WallPostQuery, R>)this).unsafeParam("place_id", (int)value);
    }
    
    @ApiParam("post_id")
    public WallPostQuery postId(final Integer value) {
        return ((AbstractQueryBuilder<WallPostQuery, R>)this).unsafeParam("post_id", (int)value);
    }
    
    @ApiParam("guid")
    public WallPostQuery guid(final String value) {
        return ((AbstractQueryBuilder<WallPostQuery, R>)this).unsafeParam("guid", value);
    }
    
    @ApiParam("mark_as_ads")
    public WallPostQuery markAsAds(final Boolean value) {
        return ((AbstractQueryBuilder<WallPostQuery, R>)this).unsafeParam("mark_as_ads", (boolean)value);
    }
    
    @ApiParam("link_title")
    public WallPostQuery linkTitle(final String value) {
        return ((AbstractQueryBuilder<WallPostQuery, R>)this).unsafeParam("link_title", value);
    }
    
    @ApiParam("link_photo_id")
    public WallPostQuery linkPhotoId(final String value) {
        return ((AbstractQueryBuilder<WallPostQuery, R>)this).unsafeParam("link_photo_id", value);
    }
    
    @ApiParam("close_comments")
    public WallPostQuery closeComments(final Boolean value) {
        return ((AbstractQueryBuilder<WallPostQuery, R>)this).unsafeParam("close_comments", (boolean)value);
    }
    
    @ApiParam("donut_paid_duration")
    public WallPostQuery donutPaidDuration(final Integer value) {
        return ((AbstractQueryBuilder<WallPostQuery, R>)this).unsafeParam("donut_paid_duration", (int)value);
    }
    
    @ApiParam("mute_notifications")
    public WallPostQuery muteNotifications(final Boolean value) {
        return ((AbstractQueryBuilder<WallPostQuery, R>)this).unsafeParam("mute_notifications", (boolean)value);
    }
    
    @ApiParam("copyright")
    public WallPostQuery copyright(final String value) {
        return ((AbstractQueryBuilder<WallPostQuery, R>)this).unsafeParam("copyright", value);
    }
    
    @ApiParam("attachments")
    public WallPostQuery attachments(final String... value) {
        return ((AbstractQueryBuilder<WallPostQuery, R>)this).unsafeParam("attachments", value);
    }
    
    @ApiParam("attachments")
    public WallPostQuery attachments(final List<String> value) {
        return ((AbstractQueryBuilder<WallPostQuery, R>)this).unsafeParam("attachments", value);
    }
    
    @Override
    protected WallPostQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
