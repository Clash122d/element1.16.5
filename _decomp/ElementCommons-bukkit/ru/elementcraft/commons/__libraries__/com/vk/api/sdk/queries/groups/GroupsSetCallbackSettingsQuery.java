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

public class GroupsSetCallbackSettingsQuery extends AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, OkResponse>
{
    public GroupsSetCallbackSettingsQuery(final VkApiClient client, final GroupActor actor, final Long groupId) {
        super(client, "groups.setCallbackSettings", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.groupId(groupId);
    }
    
    public GroupsSetCallbackSettingsQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "groups.setCallbackSettings", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public GroupsSetCallbackSettingsQuery(final VkApiClient client, final UserActor actor, final Long groupId) {
        super(client, "groups.setCallbackSettings", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
    }
    
    public GroupsSetCallbackSettingsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "groups.setCallbackSettings", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public GroupsSetCallbackSettingsQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("server_id")
    public GroupsSetCallbackSettingsQuery serverId(final Integer value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("server_id", (int)value);
    }
    
    @ApiParam("api_version")
    public GroupsSetCallbackSettingsQuery apiVersion(final String value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("api_version", value);
    }
    
    @ApiParam("message_new")
    public GroupsSetCallbackSettingsQuery messageNew(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("message_new", (boolean)value);
    }
    
    @ApiParam("message_reply")
    public GroupsSetCallbackSettingsQuery messageReply(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("message_reply", (boolean)value);
    }
    
    @ApiParam("message_allow")
    public GroupsSetCallbackSettingsQuery messageAllow(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("message_allow", (boolean)value);
    }
    
    @ApiParam("message_edit")
    public GroupsSetCallbackSettingsQuery messageEdit(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("message_edit", (boolean)value);
    }
    
    @ApiParam("message_deny")
    public GroupsSetCallbackSettingsQuery messageDeny(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("message_deny", (boolean)value);
    }
    
    @ApiParam("message_typing_state")
    public GroupsSetCallbackSettingsQuery messageTypingState(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("message_typing_state", (boolean)value);
    }
    
    @ApiParam("message_read")
    public GroupsSetCallbackSettingsQuery messageRead(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("message_read", (boolean)value);
    }
    
    @ApiParam("photo_new")
    public GroupsSetCallbackSettingsQuery photoNew(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("photo_new", (boolean)value);
    }
    
    @ApiParam("audio_new")
    public GroupsSetCallbackSettingsQuery audioNew(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("audio_new", (boolean)value);
    }
    
    @ApiParam("video_new")
    public GroupsSetCallbackSettingsQuery videoNew(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("video_new", (boolean)value);
    }
    
    @ApiParam("wall_reply_new")
    public GroupsSetCallbackSettingsQuery wallReplyNew(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("wall_reply_new", (boolean)value);
    }
    
    @ApiParam("wall_reply_edit")
    public GroupsSetCallbackSettingsQuery wallReplyEdit(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("wall_reply_edit", (boolean)value);
    }
    
    @ApiParam("wall_reply_delete")
    public GroupsSetCallbackSettingsQuery wallReplyDelete(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("wall_reply_delete", (boolean)value);
    }
    
    @ApiParam("wall_reply_restore")
    public GroupsSetCallbackSettingsQuery wallReplyRestore(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("wall_reply_restore", (boolean)value);
    }
    
    @ApiParam("wall_post_new")
    public GroupsSetCallbackSettingsQuery wallPostNew(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("wall_post_new", (boolean)value);
    }
    
    @ApiParam("wall_repost")
    public GroupsSetCallbackSettingsQuery wallRepost(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("wall_repost", (boolean)value);
    }
    
    @ApiParam("wall_schedule_post_new")
    public GroupsSetCallbackSettingsQuery wallSchedulePostNew(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("wall_schedule_post_new", (boolean)value);
    }
    
    @ApiParam("wall_schedule_post_delete")
    public GroupsSetCallbackSettingsQuery wallSchedulePostDelete(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("wall_schedule_post_delete", (boolean)value);
    }
    
    @ApiParam("board_post_new")
    public GroupsSetCallbackSettingsQuery boardPostNew(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("board_post_new", (boolean)value);
    }
    
    @ApiParam("board_post_edit")
    public GroupsSetCallbackSettingsQuery boardPostEdit(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("board_post_edit", (boolean)value);
    }
    
    @ApiParam("board_post_restore")
    public GroupsSetCallbackSettingsQuery boardPostRestore(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("board_post_restore", (boolean)value);
    }
    
    @ApiParam("board_post_delete")
    public GroupsSetCallbackSettingsQuery boardPostDelete(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("board_post_delete", (boolean)value);
    }
    
    @ApiParam("photo_comment_new")
    public GroupsSetCallbackSettingsQuery photoCommentNew(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("photo_comment_new", (boolean)value);
    }
    
    @ApiParam("photo_comment_edit")
    public GroupsSetCallbackSettingsQuery photoCommentEdit(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("photo_comment_edit", (boolean)value);
    }
    
    @ApiParam("photo_comment_delete")
    public GroupsSetCallbackSettingsQuery photoCommentDelete(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("photo_comment_delete", (boolean)value);
    }
    
    @ApiParam("photo_comment_restore")
    public GroupsSetCallbackSettingsQuery photoCommentRestore(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("photo_comment_restore", (boolean)value);
    }
    
    @ApiParam("video_comment_new")
    public GroupsSetCallbackSettingsQuery videoCommentNew(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("video_comment_new", (boolean)value);
    }
    
    @ApiParam("video_comment_edit")
    public GroupsSetCallbackSettingsQuery videoCommentEdit(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("video_comment_edit", (boolean)value);
    }
    
    @ApiParam("video_comment_delete")
    public GroupsSetCallbackSettingsQuery videoCommentDelete(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("video_comment_delete", (boolean)value);
    }
    
    @ApiParam("video_comment_restore")
    public GroupsSetCallbackSettingsQuery videoCommentRestore(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("video_comment_restore", (boolean)value);
    }
    
    @ApiParam("market_comment_new")
    public GroupsSetCallbackSettingsQuery marketCommentNew(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("market_comment_new", (boolean)value);
    }
    
    @ApiParam("market_comment_edit")
    public GroupsSetCallbackSettingsQuery marketCommentEdit(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("market_comment_edit", (boolean)value);
    }
    
    @ApiParam("market_comment_delete")
    public GroupsSetCallbackSettingsQuery marketCommentDelete(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("market_comment_delete", (boolean)value);
    }
    
    @ApiParam("market_comment_restore")
    public GroupsSetCallbackSettingsQuery marketCommentRestore(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("market_comment_restore", (boolean)value);
    }
    
    @ApiParam("market_order_new")
    public GroupsSetCallbackSettingsQuery marketOrderNew(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("market_order_new", (boolean)value);
    }
    
    @ApiParam("market_order_edit")
    public GroupsSetCallbackSettingsQuery marketOrderEdit(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("market_order_edit", (boolean)value);
    }
    
    @ApiParam("poll_vote_new")
    public GroupsSetCallbackSettingsQuery pollVoteNew(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("poll_vote_new", (boolean)value);
    }
    
    @ApiParam("group_join")
    public GroupsSetCallbackSettingsQuery groupJoin(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("group_join", (boolean)value);
    }
    
    @ApiParam("group_leave")
    public GroupsSetCallbackSettingsQuery groupLeave(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("group_leave", (boolean)value);
    }
    
    @ApiParam("group_change_settings")
    public GroupsSetCallbackSettingsQuery groupChangeSettings(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("group_change_settings", (boolean)value);
    }
    
    @ApiParam("group_change_photo")
    public GroupsSetCallbackSettingsQuery groupChangePhoto(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("group_change_photo", (boolean)value);
    }
    
    @ApiParam("group_officers_edit")
    public GroupsSetCallbackSettingsQuery groupOfficersEdit(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("group_officers_edit", (boolean)value);
    }
    
    @ApiParam("user_block")
    public GroupsSetCallbackSettingsQuery userBlock(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("user_block", (boolean)value);
    }
    
    @ApiParam("user_unblock")
    public GroupsSetCallbackSettingsQuery userUnblock(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("user_unblock", (boolean)value);
    }
    
    @ApiParam("lead_forms_new")
    public GroupsSetCallbackSettingsQuery leadFormsNew(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("lead_forms_new", (boolean)value);
    }
    
    @ApiParam("like_add")
    public GroupsSetCallbackSettingsQuery likeAdd(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("like_add", (boolean)value);
    }
    
    @ApiParam("like_remove")
    public GroupsSetCallbackSettingsQuery likeRemove(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("like_remove", (boolean)value);
    }
    
    @ApiParam("message_event")
    public GroupsSetCallbackSettingsQuery messageEvent(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("message_event", (boolean)value);
    }
    
    @ApiParam("message_reaction_event")
    public GroupsSetCallbackSettingsQuery messageReactionEvent(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("message_reaction_event", (boolean)value);
    }
    
    @ApiParam("donut_subscription_create")
    public GroupsSetCallbackSettingsQuery donutSubscriptionCreate(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("donut_subscription_create", (boolean)value);
    }
    
    @ApiParam("donut_subscription_prolonged")
    public GroupsSetCallbackSettingsQuery donutSubscriptionProlonged(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("donut_subscription_prolonged", (boolean)value);
    }
    
    @ApiParam("donut_subscription_cancelled")
    public GroupsSetCallbackSettingsQuery donutSubscriptionCancelled(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("donut_subscription_cancelled", (boolean)value);
    }
    
    @ApiParam("donut_subscription_price_changed")
    public GroupsSetCallbackSettingsQuery donutSubscriptionPriceChanged(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("donut_subscription_price_changed", (boolean)value);
    }
    
    @ApiParam("donut_subscription_expired")
    public GroupsSetCallbackSettingsQuery donutSubscriptionExpired(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("donut_subscription_expired", (boolean)value);
    }
    
    @ApiParam("donut_money_withdraw")
    public GroupsSetCallbackSettingsQuery donutMoneyWithdraw(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("donut_money_withdraw", (boolean)value);
    }
    
    @ApiParam("donut_money_withdraw_error")
    public GroupsSetCallbackSettingsQuery donutMoneyWithdrawError(final Boolean value) {
        return ((AbstractQueryBuilder<GroupsSetCallbackSettingsQuery, R>)this).unsafeParam("donut_money_withdraw_error", (boolean)value);
    }
    
    @Override
    protected GroupsSetCallbackSettingsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "access_token");
    }
}
