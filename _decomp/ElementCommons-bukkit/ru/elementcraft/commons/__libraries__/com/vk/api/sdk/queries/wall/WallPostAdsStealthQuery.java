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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.responses.PostAdsStealthResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class WallPostAdsStealthQuery extends AbstractQueryBuilder<WallPostAdsStealthQuery, PostAdsStealthResponse>
{
    public WallPostAdsStealthQuery(final VkApiClient client, final UserActor actor, final Long ownerId) {
        super(client, "wall.postAdsStealth", PostAdsStealthResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
    }
    
    public WallPostAdsStealthQuery(final VkApiClient client, final UserActor actor) {
        super(client, "wall.postAdsStealth", PostAdsStealthResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public WallPostAdsStealthQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<WallPostAdsStealthQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("message")
    public WallPostAdsStealthQuery message(final String value) {
        return ((AbstractQueryBuilder<WallPostAdsStealthQuery, R>)this).unsafeParam("message", value);
    }
    
    @ApiParam("signed")
    public WallPostAdsStealthQuery signed(final Boolean value) {
        return ((AbstractQueryBuilder<WallPostAdsStealthQuery, R>)this).unsafeParam("signed", (boolean)value);
    }
    
    @ApiParam("lat")
    public WallPostAdsStealthQuery lat(final Number value) {
        return ((AbstractQueryBuilder<WallPostAdsStealthQuery, R>)this).unsafeParam("lat", new Number[] { value });
    }
    
    @ApiParam("long")
    public WallPostAdsStealthQuery lng(final Number value) {
        return ((AbstractQueryBuilder<WallPostAdsStealthQuery, R>)this).unsafeParam("long", new Number[] { value });
    }
    
    @ApiParam("place_id")
    public WallPostAdsStealthQuery placeId(final Integer value) {
        return ((AbstractQueryBuilder<WallPostAdsStealthQuery, R>)this).unsafeParam("place_id", (int)value);
    }
    
    @ApiParam("guid")
    public WallPostAdsStealthQuery guid(final String value) {
        return ((AbstractQueryBuilder<WallPostAdsStealthQuery, R>)this).unsafeParam("guid", value);
    }
    
    @ApiParam("link_button")
    public WallPostAdsStealthQuery linkButton(final String value) {
        return ((AbstractQueryBuilder<WallPostAdsStealthQuery, R>)this).unsafeParam("link_button", value);
    }
    
    @ApiParam("link_title")
    public WallPostAdsStealthQuery linkTitle(final String value) {
        return ((AbstractQueryBuilder<WallPostAdsStealthQuery, R>)this).unsafeParam("link_title", value);
    }
    
    @ApiParam("link_image")
    public WallPostAdsStealthQuery linkImage(final String value) {
        return ((AbstractQueryBuilder<WallPostAdsStealthQuery, R>)this).unsafeParam("link_image", value);
    }
    
    @ApiParam("link_video")
    public WallPostAdsStealthQuery linkVideo(final String value) {
        return ((AbstractQueryBuilder<WallPostAdsStealthQuery, R>)this).unsafeParam("link_video", value);
    }
    
    @ApiParam("attachments")
    public WallPostAdsStealthQuery attachments(final String... value) {
        return ((AbstractQueryBuilder<WallPostAdsStealthQuery, R>)this).unsafeParam("attachments", value);
    }
    
    @ApiParam("attachments")
    public WallPostAdsStealthQuery attachments(final List<String> value) {
        return ((AbstractQueryBuilder<WallPostAdsStealthQuery, R>)this).unsafeParam("attachments", value);
    }
    
    @Override
    protected WallPostAdsStealthQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("owner_id", "access_token");
    }
}
