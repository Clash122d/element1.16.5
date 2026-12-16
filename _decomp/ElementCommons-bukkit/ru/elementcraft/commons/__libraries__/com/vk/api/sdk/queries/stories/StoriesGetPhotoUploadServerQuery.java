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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories.responses.GetPhotoUploadServerResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class StoriesGetPhotoUploadServerQuery extends AbstractQueryBuilder<StoriesGetPhotoUploadServerQuery, GetPhotoUploadServerResponse>
{
    public StoriesGetPhotoUploadServerQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "stories.getPhotoUploadServer", GetPhotoUploadServerResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public StoriesGetPhotoUploadServerQuery(final VkApiClient client, final UserActor actor) {
        super(client, "stories.getPhotoUploadServer", GetPhotoUploadServerResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("add_to_news")
    public StoriesGetPhotoUploadServerQuery addToNews(final Boolean value) {
        return ((AbstractQueryBuilder<StoriesGetPhotoUploadServerQuery, R>)this).unsafeParam("add_to_news", (boolean)value);
    }
    
    @ApiParam("reply_to_story")
    public StoriesGetPhotoUploadServerQuery replyToStory(final String value) {
        return ((AbstractQueryBuilder<StoriesGetPhotoUploadServerQuery, R>)this).unsafeParam("reply_to_story", value);
    }
    
    @ApiParam("link_text")
    public StoriesGetPhotoUploadServerQuery linkText(final UploadLinkText value) {
        return ((AbstractQueryBuilder<StoriesGetPhotoUploadServerQuery, R>)this).unsafeParam("link_text", (EnumParam)value);
    }
    
    @ApiParam("link_url")
    public StoriesGetPhotoUploadServerQuery linkUrl(final String value) {
        return ((AbstractQueryBuilder<StoriesGetPhotoUploadServerQuery, R>)this).unsafeParam("link_url", value);
    }
    
    @ApiParam("group_id")
    public StoriesGetPhotoUploadServerQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<StoriesGetPhotoUploadServerQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("clickable_stickers")
    public StoriesGetPhotoUploadServerQuery clickableStickers(final String value) {
        return ((AbstractQueryBuilder<StoriesGetPhotoUploadServerQuery, R>)this).unsafeParam("clickable_stickers", value);
    }
    
    @ApiParam("user_ids")
    public StoriesGetPhotoUploadServerQuery userIds(final Long... value) {
        return ((AbstractQueryBuilder<StoriesGetPhotoUploadServerQuery, R>)this).unsafeParam("user_ids", value);
    }
    
    @ApiParam("user_ids")
    public StoriesGetPhotoUploadServerQuery userIds(final List<Long> value) {
        return ((AbstractQueryBuilder<StoriesGetPhotoUploadServerQuery, R>)this).unsafeParam("user_ids", value);
    }
    
    @Override
    protected StoriesGetPhotoUploadServerQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
