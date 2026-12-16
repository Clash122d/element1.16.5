// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.events;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.Confirmation;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.UserUnblock;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.UserBlock;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.PollVoteNew;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.GroupOfficersEdit;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.GroupChangePhoto;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.GroupChangeSettings;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.GroupJoin;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.GroupLeave;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.MarketCommentDelete;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.MarketComment;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.BoardPostDelete;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.board.TopicComment;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.WallCommentDelete;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.WallComment;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.Wallpost;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.VideoCommentDelete;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.VideoComment;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.video.Video;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.audio.Audio;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.PhotoCommentDelete;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.PhotoComment;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.photos.Photo;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.MessageEdit;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.MessageDeny;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.MessageAllow;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.MessageReply;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.MessageNew;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;

public enum Events
{
    @SerializedName("message_new")
    MESSAGE_NEW((Type)MessageNew.class), 
    @SerializedName("message_reply")
    MESSAGE_REPLY((Type)MessageReply.class), 
    @SerializedName("message_allow")
    MESSAGE_ALLOW((Type)MessageAllow.class), 
    @SerializedName("message_deny")
    MESSAGE_DENY((Type)MessageDeny.class), 
    @SerializedName("message_edit")
    MESSAGE_EDIT((Type)MessageEdit.class), 
    @SerializedName("photo_new")
    PHOTO_NEW((Type)Photo.class), 
    @SerializedName("photo_comment_new")
    PHOTO_COMMENT_NEW((Type)PhotoComment.class), 
    @SerializedName("photo_comment_edit")
    PHOTO_COMMENT_EDIT((Type)PhotoComment.class), 
    @SerializedName("photo_comment_restore")
    PHOTO_COMMENT_RESTORE((Type)PhotoComment.class), 
    @SerializedName("photo_comment_delete")
    PHOTO_COMMENT_DELETE((Type)PhotoCommentDelete.class), 
    @SerializedName("audio_new")
    AUDIO_NEW((Type)Audio.class), 
    @SerializedName("video_new")
    VIDEO_NEW((Type)Video.class), 
    @SerializedName("video_comment_new")
    VIDEO_COMMENT_NEW((Type)VideoComment.class), 
    @SerializedName("video_comment_edit")
    VIDEO_COMMENT_EDIT((Type)VideoComment.class), 
    @SerializedName("video_comment_restore")
    VIDEO_COMMENT_RESTORE((Type)VideoComment.class), 
    @SerializedName("video_comment_delete")
    VIDEO_COMMENT_DELETE((Type)VideoCommentDelete.class), 
    @SerializedName("wall_post_new")
    WALL_POST_NEW((Type)Wallpost.class), 
    @SerializedName("wall_repost")
    WALL_REPOST((Type)Wallpost.class), 
    @SerializedName("wall_reply_new")
    WALL_REPLY_NEW((Type)WallComment.class), 
    @SerializedName("wall_reply_edit")
    WALL_REPLY_EDIT((Type)WallComment.class), 
    @SerializedName("wall_reply_restore")
    WALL_REPLY_RESTORE((Type)WallComment.class), 
    @SerializedName("wall_reply_delete")
    WALL_REPLY_DELETE((Type)WallCommentDelete.class), 
    @SerializedName("board_post_new")
    BOARD_POST_NEW((Type)TopicComment.class), 
    @SerializedName("board_post_edit")
    BOARD_POST_EDIT((Type)TopicComment.class), 
    @SerializedName("board_post_restore")
    BOARD_POST_RESTORE((Type)TopicComment.class), 
    @SerializedName("board_post_delete")
    BOARD_POST_DELETE((Type)BoardPostDelete.class), 
    @SerializedName("market_comment_new")
    MARKET_COMMENT_NEW((Type)MarketComment.class), 
    @SerializedName("market_comment_edit")
    MARKET_COMMENT_EDIT((Type)MarketComment.class), 
    @SerializedName("market_comment_restore")
    MARKET_COMMENT_RESTORE((Type)MarketComment.class), 
    @SerializedName("market_comment_delete")
    MARKET_COMMENT_DELETE((Type)MarketCommentDelete.class), 
    @SerializedName("group_leave")
    GROUP_LEAVE((Type)GroupLeave.class), 
    @SerializedName("group_join")
    GROUP_JOIN((Type)GroupJoin.class), 
    @SerializedName("group_change_settings")
    GROUP_CHANGE_SETTINGS((Type)GroupChangeSettings.class), 
    @SerializedName("group_change_photo")
    GROUP_CHANGE_PHOTO((Type)GroupChangePhoto.class), 
    @SerializedName("group_officers_edit")
    GROUP_OFFICERS_EDIT((Type)GroupOfficersEdit.class), 
    @SerializedName("poll_vote_new")
    POLL_VOTE_NEW((Type)PollVoteNew.class), 
    @SerializedName("user_block")
    USER_BLOCK((Type)UserBlock.class), 
    @SerializedName("user_unblock")
    USER_UNBLOCK((Type)UserUnblock.class), 
    @SerializedName("confirmation")
    CONFIRMATION((Type)Confirmation.class);
    
    private final Type type;
    
    private Events(final Type type) {
        this.type = type;
    }
    
    public Type getType() {
        return this.type;
    }
}
