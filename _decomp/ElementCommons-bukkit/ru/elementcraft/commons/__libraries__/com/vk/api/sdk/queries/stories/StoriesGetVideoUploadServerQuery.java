// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.stories;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories.UploadLinkText;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories.responses.GetVideoUploadServerResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class StoriesGetVideoUploadServerQuery extends AbstractQueryBuilder<StoriesGetVideoUploadServerQuery, GetVideoUploadServerResponse>
{
    public StoriesGetVideoUploadServerQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "stories.getVideoUploadServer", GetVideoUploadServerResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public StoriesGetVideoUploadServerQuery(final VkApiClient client, final UserActor actor) {
        super(client, "stories.getVideoUploadServer", GetVideoUploadServerResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("add_to_news")
    public StoriesGetVideoUploadServerQuery addToNews(final Boolean value) {
        return ((AbstractQueryBuilder<StoriesGetVideoUploadServerQuery, R>)this).unsafeParam("add_to_news", (boolean)value);
    }
    
    @ApiParam("reply_to_story")
    public StoriesGetVideoUploadServerQuery replyToStory(final String value) {
        return ((AbstractQueryBuilder<StoriesGetVideoUploadServerQuery, R>)this).unsafeParam("reply_to_story", value);
    }
    
    @ApiParam("link_text")
    public StoriesGetVideoUploadServerQuery linkText(final UploadLinkText value) {
        return ((AbstractQueryBuilder<StoriesGetVideoUploadServerQuery, R>)this).unsafeParam("link_text", (EnumParam)value);
    }
    
    @ApiParam("link_url")
    public StoriesGetVideoUploadServerQuery linkUrl(final String value) {
        return ((AbstractQueryBuilder<StoriesGetVideoUploadServerQuery, R>)this).unsafeParam("link_url", value);
    }
    
    @ApiParam("group_id")
    public StoriesGetVideoUploadServerQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<StoriesGetVideoUploadServerQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("clickable_stickers")
    public StoriesGetVideoUploadServerQuery clickableStickers(final String value) {
        return ((AbstractQueryBuilder<StoriesGetVideoUploadServerQuery, R>)this).unsafeParam("clickable_stickers", value);
    }
    
    @ApiParam("user_ids")
    public StoriesGetVideoUploadServerQuery userIds(final Long... value) {
        return ((AbstractQueryBuilder<StoriesGetVideoUploadServerQuery, R>)this).unsafeParam("user_ids", value);
    }
    
    @ApiParam("user_ids")
    public StoriesGetVideoUploadServerQuery userIds(final List<Long> value) {
        return ((AbstractQueryBuilder<StoriesGetVideoUploadServerQuery, R>)this).unsafeParam("user_ids", value);
    }
    
    @Override
    protected StoriesGetVideoUploadServerQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
