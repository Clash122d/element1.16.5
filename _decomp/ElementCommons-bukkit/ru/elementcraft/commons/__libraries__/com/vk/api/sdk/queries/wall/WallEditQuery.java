// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.EditTopicId;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.responses.EditResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class WallEditQuery extends AbstractQueryBuilder<WallEditQuery, EditResponse>
{
    public WallEditQuery(final VkApiClient client, final UserActor actor, final Integer postId) {
        super(client, "wall.edit", EditResponse.class);
        this.accessToken(actor.getAccessToken());
        this.postId(postId);
    }
    
    public WallEditQuery(final VkApiClient client, final UserActor actor) {
        super(client, "wall.edit", EditResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public WallEditQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<WallEditQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("post_id")
    public WallEditQuery postId(final Integer value) {
        return ((AbstractQueryBuilder<WallEditQuery, R>)this).unsafeParam("post_id", (int)value);
    }
    
    @ApiParam("friends_only")
    public WallEditQuery friendsOnly(final Boolean value) {
        return ((AbstractQueryBuilder<WallEditQuery, R>)this).unsafeParam("friends_only", (boolean)value);
    }
    
    @ApiParam("message")
    public WallEditQuery message(final String value) {
        return ((AbstractQueryBuilder<WallEditQuery, R>)this).unsafeParam("message", value);
    }
    
    @ApiParam("services")
    public WallEditQuery services(final String value) {
        return ((AbstractQueryBuilder<WallEditQuery, R>)this).unsafeParam("services", value);
    }
    
    @ApiParam("signed")
    public WallEditQuery signed(final Boolean value) {
        return ((AbstractQueryBuilder<WallEditQuery, R>)this).unsafeParam("signed", (boolean)value);
    }
    
    @ApiParam("publish_date")
    public WallEditQuery publishDate(final Integer value) {
        return ((AbstractQueryBuilder<WallEditQuery, R>)this).unsafeParam("publish_date", (int)value);
    }
    
    @ApiParam("lat")
    public WallEditQuery lat(final Number value) {
        return ((AbstractQueryBuilder<WallEditQuery, R>)this).unsafeParam("lat", new Number[] { value });
    }
    
    @ApiParam("long")
    public WallEditQuery lng(final Number value) {
        return ((AbstractQueryBuilder<WallEditQuery, R>)this).unsafeParam("long", new Number[] { value });
    }
    
    @ApiParam("place_id")
    public WallEditQuery placeId(final Integer value) {
        return ((AbstractQueryBuilder<WallEditQuery, R>)this).unsafeParam("place_id", (int)value);
    }
    
    @ApiParam("mark_as_ads")
    public WallEditQuery markAsAds(final Boolean value) {
        return ((AbstractQueryBuilder<WallEditQuery, R>)this).unsafeParam("mark_as_ads", (boolean)value);
    }
    
    @ApiParam("close_comments")
    public WallEditQuery closeComments(final Boolean value) {
        return ((AbstractQueryBuilder<WallEditQuery, R>)this).unsafeParam("close_comments", (boolean)value);
    }
    
    @ApiParam("donut_paid_duration")
    public WallEditQuery donutPaidDuration(final Integer value) {
        return ((AbstractQueryBuilder<WallEditQuery, R>)this).unsafeParam("donut_paid_duration", (int)value);
    }
    
    @ApiParam("poster_bkg_id")
    public WallEditQuery posterBkgId(final Integer value) {
        return ((AbstractQueryBuilder<WallEditQuery, R>)this).unsafeParam("poster_bkg_id", (int)value);
    }
    
    @ApiParam("poster_bkg_owner_id")
    public WallEditQuery posterBkgOwnerId(final Long value) {
        return ((AbstractQueryBuilder<WallEditQuery, R>)this).unsafeParam("poster_bkg_owner_id", value);
    }
    
    @ApiParam("poster_bkg_access_hash")
    public WallEditQuery posterBkgAccessHash(final String value) {
        return ((AbstractQueryBuilder<WallEditQuery, R>)this).unsafeParam("poster_bkg_access_hash", value);
    }
    
    @ApiParam("copyright")
    public WallEditQuery copyright(final String value) {
        return ((AbstractQueryBuilder<WallEditQuery, R>)this).unsafeParam("copyright", value);
    }
    
    @ApiParam("topic_id")
    public WallEditQuery topicId(final EditTopicId value) {
        return ((AbstractQueryBuilder<WallEditQuery, R>)this).unsafeParam("topic_id", (EnumParam)value);
    }
    
    @ApiParam("attachments")
    public WallEditQuery attachments(final String... value) {
        return ((AbstractQueryBuilder<WallEditQuery, R>)this).unsafeParam("attachments", value);
    }
    
    @ApiParam("attachments")
    public WallEditQuery attachments(final List<String> value) {
        return ((AbstractQueryBuilder<WallEditQuery, R>)this).unsafeParam("attachments", value);
    }
    
    @Override
    protected WallEditQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("post_id", "access_token");
    }
}
