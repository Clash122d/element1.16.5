// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.groups;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class GroupsSetLongPollSettingsQuery extends AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, OkResponse>
{
    public GroupsSetLongPollSettingsQuery(final VkApiClient client, final GroupActor actor, final Long groupId) {
        super(client, "groups.setLongPollSettings", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.groupId(groupId);
    }
    
    public GroupsSetLongPollSettingsQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "groups.setLongPollSettings", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public GroupsSetLongPollSettingsQuery(final VkApiClient client, final UserActor actor, final Long groupId) {
        super(client, "groups.setLongPollSettings", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
    }
    
    public GroupsSetLongPollSettingsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.setLongPollSettings", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public GroupsSetLongPollSettingsQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("enabled")
    public GroupsSetLongPollSettingsQuery enabled(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("enabled", (boolean)value);
    }
    
    @ApiParam("api_version")
    public GroupsSetLongPollSettingsQuery apiVersion(final String value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("api_version", value);
    }
    
    @ApiParam("message_new")
    public GroupsSetLongPollSettingsQuery messageNew(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("message_new", (boolean)value);
    }
    
    @ApiParam("message_reply")
    public GroupsSetLongPollSettingsQuery messageReply(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("message_reply", (boolean)value);
    }
    
    @ApiParam("message_allow")
    public GroupsSetLongPollSettingsQuery messageAllow(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("message_allow", (boolean)value);
    }
    
    @ApiParam("message_deny")
    public GroupsSetLongPollSettingsQuery messageDeny(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("message_deny", (boolean)value);
    }
    
    @ApiParam("message_edit")
    public GroupsSetLongPollSettingsQuery messageEdit(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("message_edit", (boolean)value);
    }
    
    @ApiParam("message_typing_state")
    public GroupsSetLongPollSettingsQuery messageTypingState(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("message_typing_state", (boolean)value);
    }
    
    @ApiParam("message_read")
    public GroupsSetLongPollSettingsQuery messageRead(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("message_read", (boolean)value);
    }
    
    @ApiParam("photo_new")
    public GroupsSetLongPollSettingsQuery photoNew(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("photo_new", (boolean)value);
    }
    
    @ApiParam("audio_new")
    public GroupsSetLongPollSettingsQuery audioNew(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("audio_new", (boolean)value);
    }
    
    @ApiParam("video_new")
    public GroupsSetLongPollSettingsQuery videoNew(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("video_new", (boolean)value);
    }
    
    @ApiParam("wall_reply_new")
    public GroupsSetLongPollSettingsQuery wallReplyNew(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("wall_reply_new", (boolean)value);
    }
    
    @ApiParam("wall_reply_edit")
    public GroupsSetLongPollSettingsQuery wallReplyEdit(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("wall_reply_edit", (boolean)value);
    }
    
    @ApiParam("wall_reply_delete")
    public GroupsSetLongPollSettingsQuery wallReplyDelete(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("wall_reply_delete", (boolean)value);
    }
    
    @ApiParam("wall_reply_restore")
    public GroupsSetLongPollSettingsQuery wallReplyRestore(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("wall_reply_restore", (boolean)value);
    }
    
    @ApiParam("wall_post_new")
    public GroupsSetLongPollSettingsQuery wallPostNew(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("wall_post_new", (boolean)value);
    }
    
    @ApiParam("wall_repost")
    public GroupsSetLongPollSettingsQuery wallRepost(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("wall_repost", (boolean)value);
    }
    
    @ApiParam("board_post_new")
    public GroupsSetLongPollSettingsQuery boardPostNew(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("board_post_new", (boolean)value);
    }
    
    @ApiParam("board_post_edit")
    public GroupsSetLongPollSettingsQuery boardPostEdit(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("board_post_edit", (boolean)value);
    }
    
    @ApiParam("board_post_restore")
    public GroupsSetLongPollSettingsQuery boardPostRestore(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("board_post_restore", (boolean)value);
    }
    
    @ApiParam("board_post_delete")
    public GroupsSetLongPollSettingsQuery boardPostDelete(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("board_post_delete", (boolean)value);
    }
    
    @ApiParam("photo_comment_new")
    public GroupsSetLongPollSettingsQuery photoCommentNew(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("photo_comment_new", (boolean)value);
    }
    
    @ApiParam("photo_comment_edit")
    public GroupsSetLongPollSettingsQuery photoCommentEdit(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("photo_comment_edit", (boolean)value);
    }
    
    @ApiParam("photo_comment_delete")
    public GroupsSetLongPollSettingsQuery photoCommentDelete(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("photo_comment_delete", (boolean)value);
    }
    
    @ApiParam("photo_comment_restore")
    public GroupsSetLongPollSettingsQuery photoCommentRestore(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("photo_comment_restore", (boolean)value);
    }
    
    @ApiParam("video_comment_new")
    public GroupsSetLongPollSettingsQuery videoCommentNew(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("video_comment_new", (boolean)value);
    }
    
    @ApiParam("video_comment_edit")
    public GroupsSetLongPollSettingsQuery videoCommentEdit(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("video_comment_edit", (boolean)value);
    }
    
    @ApiParam("video_comment_delete")
    public GroupsSetLongPollSettingsQuery videoCommentDelete(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("video_comment_delete", (boolean)value);
    }
    
    @ApiParam("video_comment_restore")
    public GroupsSetLongPollSettingsQuery videoCommentRestore(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("video_comment_restore", (boolean)value);
    }
    
    @ApiParam("market_comment_new")
    public GroupsSetLongPollSettingsQuery marketCommentNew(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("market_comment_new", (boolean)value);
    }
    
    @ApiParam("market_comment_edit")
    public GroupsSetLongPollSettingsQuery marketCommentEdit(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("market_comment_edit", (boolean)value);
    }
    
    @ApiParam("market_comment_delete")
    public GroupsSetLongPollSettingsQuery marketCommentDelete(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("market_comment_delete", (boolean)value);
    }
    
    @ApiParam("market_comment_restore")
    public GroupsSetLongPollSettingsQuery marketCommentRestore(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("market_comment_restore", (boolean)value);
    }
    
    @ApiParam("poll_vote_new")
    public GroupsSetLongPollSettingsQuery pollVoteNew(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("poll_vote_new", (boolean)value);
    }
    
    @ApiParam("group_join")
    public GroupsSetLongPollSettingsQuery groupJoin(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("group_join", (boolean)value);
    }
    
    @ApiParam("group_leave")
    public GroupsSetLongPollSettingsQuery groupLeave(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("group_leave", (boolean)value);
    }
    
    @ApiParam("group_change_settings")
    public GroupsSetLongPollSettingsQuery groupChangeSettings(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("group_change_settings", (boolean)value);
    }
    
    @ApiParam("group_change_photo")
    public GroupsSetLongPollSettingsQuery groupChangePhoto(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("group_change_photo", (boolean)value);
    }
    
    @ApiParam("group_officers_edit")
    public GroupsSetLongPollSettingsQuery groupOfficersEdit(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("group_officers_edit", (boolean)value);
    }
    
    @ApiParam("user_block")
    public GroupsSetLongPollSettingsQuery userBlock(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("user_block", (boolean)value);
    }
    
    @ApiParam("user_unblock")
    public GroupsSetLongPollSettingsQuery userUnblock(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("user_unblock", (boolean)value);
    }
    
    @ApiParam("like_add")
    public GroupsSetLongPollSettingsQuery likeAdd(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("like_add", (boolean)value);
    }
    
    @ApiParam("like_remove")
    public GroupsSetLongPollSettingsQuery likeRemove(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("like_remove", (boolean)value);
    }
    
    @ApiParam("message_event")
    public GroupsSetLongPollSettingsQuery messageEvent(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("message_event", (boolean)value);
    }
    
    @ApiParam("message_reaction_event")
    public GroupsSetLongPollSettingsQuery messageReactionEvent(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("message_reaction_event", (boolean)value);
    }
    
    @ApiParam("donut_subscription_create")
    public GroupsSetLongPollSettingsQuery donutSubscriptionCreate(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("donut_subscription_create", (boolean)value);
    }
    
    @ApiParam("donut_subscription_prolonged")
    public GroupsSetLongPollSettingsQuery donutSubscriptionProlonged(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("donut_subscription_prolonged", (boolean)value);
    }
    
    @ApiParam("donut_subscription_cancelled")
    public GroupsSetLongPollSettingsQuery donutSubscriptionCancelled(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("donut_subscription_cancelled", (boolean)value);
    }
    
    @ApiParam("donut_subscription_price_changed")
    public GroupsSetLongPollSettingsQuery donutSubscriptionPriceChanged(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("donut_subscription_price_changed", (boolean)value);
    }
    
    @ApiParam("donut_subscription_expired")
    public GroupsSetLongPollSettingsQuery donutSubscriptionExpired(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("donut_subscription_expired", (boolean)value);
    }
    
    @ApiParam("donut_money_withdraw")
    public GroupsSetLongPollSettingsQuery donutMoneyWithdraw(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("donut_money_withdraw", (boolean)value);
    }
    
    @ApiParam("donut_money_withdraw_error")
    public GroupsSetLongPollSettingsQuery donutMoneyWithdrawError(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetLongPollSettingsQuery, R>)this).unsafeParam("donut_money_withdraw_error", (boolean)value);
    }
    
    @Override
    protected GroupsSetLongPollSettingsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "access_token");
    }
}
