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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class WallEditAdsStealthQuery extends AbstractQueryBuilder<WallEditAdsStealthQuery, OkResponse>
{
    public WallEditAdsStealthQuery(final VkApiClient client, final UserActor actor, final Integer postId) {
        super(client, "wall.editAdsStealth", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.postId(postId);
    }
    
    public WallEditAdsStealthQuery(final VkApiClient client, final UserActor actor) {
        super(client, "wall.editAdsStealth", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public WallEditAdsStealthQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<WallEditAdsStealthQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("post_id")
    public WallEditAdsStealthQuery postId(final Integer value) {
        return ((AbstractQueryBuilder<WallEditAdsStealthQuery, R>)this).unsafeParam("post_id", (int)value);
    }
    
    @ApiParam("message")
    public WallEditAdsStealthQuery message(final String value) {
        return ((AbstractQueryBuilder<WallEditAdsStealthQuery, R>)this).unsafeParam("message", value);
    }
    
    @ApiParam("signed")
    public WallEditAdsStealthQuery signed(final Boolean value) {
        return ((AbstractQueryBuilder<WallEditAdsStealthQuery, R>)this).unsafeParam("signed", (boolean)value);
    }
    
    @ApiParam("lat")
    public WallEditAdsStealthQuery lat(final Number value) {
        return ((AbstractQueryBuilder<WallEditAdsStealthQuery, R>)this).unsafeParam("lat", new Number[] { value });
    }
    
    @ApiParam("long")
    public WallEditAdsStealthQuery lng(final Number value) {
        return ((AbstractQueryBuilder<WallEditAdsStealthQuery, R>)this).unsafeParam("long", new Number[] { value });
    }
    
    @ApiParam("place_id")
    public WallEditAdsStealthQuery placeId(final Integer value) {
        return ((AbstractQueryBuilder<WallEditAdsStealthQuery, R>)this).unsafeParam("place_id", (int)value);
    }
    
    @ApiParam("link_button")
    public WallEditAdsStealthQuery linkButton(final String value) {
        return ((AbstractQueryBuilder<WallEditAdsStealthQuery, R>)this).unsafeParam("link_button", value);
    }
    
    @ApiParam("link_title")
    public WallEditAdsStealthQuery linkTitle(final String value) {
        return ((AbstractQueryBuilder<WallEditAdsStealthQuery, R>)this).unsafeParam("link_title", value);
    }
    
    @ApiParam("link_image")
    public WallEditAdsStealthQuery linkImage(final String value) {
        return ((AbstractQueryBuilder<WallEditAdsStealthQuery, R>)this).unsafeParam("link_image", value);
    }
    
    @ApiParam("link_video")
    public WallEditAdsStealthQuery linkVideo(final String value) {
        return ((AbstractQueryBuilder<WallEditAdsStealthQuery, R>)this).unsafeParam("link_video", value);
    }
    
    @ApiParam("attachments")
    public WallEditAdsStealthQuery attachments(final String... value) {
        return ((AbstractQueryBuilder<WallEditAdsStealthQuery, R>)this).unsafeParam("attachments", value);
    }
    
    @ApiParam("attachments")
    public WallEditAdsStealthQuery attachments(final List<String> value) {
        return ((AbstractQueryBuilder<WallEditAdsStealthQuery, R>)this).unsafeParam("attachments", value);
    }
    
    @Override
    protected WallEditAdsStealthQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("post_id", "access_token");
    }
}
