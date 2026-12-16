// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.events;

import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonParseException;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions.UnexpectedOneOfSubtypeException;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonDeserializer;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.GsonHolder;
import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.messages.CallbackMessage;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.MarketCommentDelete;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.MarketComment;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.MessageDeny;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.Confirmation;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.UserUnblock;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.UserBlock;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.PollVoteNew;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.GroupOfficersEdit;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.GroupChangePhoto;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.GroupChangeSettings;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.GroupJoin;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.GroupLeave;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.BoardPostDelete;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.BoardPostRestore;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.BoardPostEdit;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.BoardPostNew;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.WallCommentDelete;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.WallReplyRestore;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.WallReplyEdit;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.WallReplyNew;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.WallRepost;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.WallPostNew;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.VideoCommentDelete;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.VideoComment;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.VideoNew;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.AudioNew;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.PhotoCommentDelete;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.PhotoComment;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.PhotoNew;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.MessageEdit;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.MessageAllow;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.MessageReply;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.MessageNew;
import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import org.slf4j.Logger;

public interface CallbackEvent
{
    public static final String OVERRIDING_ERR = "Method of handling event is not overridden";
    public static final Logger LOG = LoggerFactory.getLogger((Class)CallbackEvent.class);
    public static final Gson GSON = new GsonHolder().getGson();
    
    default MessageNew getCallbackEventAsMessageNew() {
        return (MessageNew)this;
    }
    
    default MessageReply getCallbackEventAsMessageReply() {
        return (MessageReply)this;
    }
    
    default MessageAllow getCallbackEventAsMessageAllow() {
        return (MessageAllow)this;
    }
    
    default MessageEdit getCallbackEventAsMessageEdit() {
        return (MessageEdit)this;
    }
    
    default PhotoNew getCallbackEventAsPhotoNew() {
        return (PhotoNew)this;
    }
    
    default PhotoComment getCallbackEventAsPhotoCommentNew() {
        return (PhotoComment)this;
    }
    
    default PhotoComment getCallbackEventAsPhotoCommentEdit() {
        return (PhotoComment)this;
    }
    
    default PhotoComment getCallbackEventAsPhotoCommentRestore() {
        return (PhotoComment)this;
    }
    
    default PhotoCommentDelete getCallbackEventAsPhotoCommentDelete() {
        return (PhotoCommentDelete)this;
    }
    
    default AudioNew getCallbackEventAsAudioNew() {
        return (AudioNew)this;
    }
    
    default VideoNew getCallbackEventAsVideoNew() {
        return (VideoNew)this;
    }
    
    default VideoComment getCallbackEventAsVideoCommentNew() {
        return (VideoComment)this;
    }
    
    default VideoComment getCallbackEventAsVideoCommentEdit() {
        return (VideoComment)this;
    }
    
    default VideoComment getCallbackEventAsVideoCommentRestore() {
        return (VideoComment)this;
    }
    
    default VideoCommentDelete getCallbackEventAsVideoCommentDelete() {
        return (VideoCommentDelete)this;
    }
    
    default WallPostNew getCallbackEventAsWallPostNew() {
        return (WallPostNew)this;
    }
    
    default WallRepost getCallbackEventAsWallRepost() {
        return (WallRepost)this;
    }
    
    default WallReplyNew getCallbackEventAsWallReplyNew() {
        return (WallReplyNew)this;
    }
    
    default WallReplyEdit getCallbackEventAsWallReplyEdit() {
        return (WallReplyEdit)this;
    }
    
    default WallReplyRestore getCallbackEventAsWallReplyRestore() {
        return (WallReplyRestore)this;
    }
    
    default WallCommentDelete getCallbackEventAsWallReplyDelete() {
        return (WallCommentDelete)this;
    }
    
    default BoardPostNew getCallbackEventAsBoardPostNew() {
        return (BoardPostNew)this;
    }
    
    default BoardPostEdit getCallbackEventAsBoardPostEdit() {
        return (BoardPostEdit)this;
    }
    
    default BoardPostRestore getCallbackEventAsBoardPostRestore() {
        return (BoardPostRestore)this;
    }
    
    default BoardPostDelete getCallbackEventAsBoardPostDelete() {
        return (BoardPostDelete)this;
    }
    
    default GroupLeave getCallbackEventAsGroupLeave() {
        return (GroupLeave)this;
    }
    
    default GroupJoin getCallbackEventAsGroupJoin() {
        return (GroupJoin)this;
    }
    
    default GroupChangeSettings getCallbackEventAsGroupChangeSettings() {
        return (GroupChangeSettings)this;
    }
    
    default GroupChangePhoto getCallbackEventAsGroupChangePhoto() {
        return (GroupChangePhoto)this;
    }
    
    default GroupOfficersEdit getCallbackEventAsGroupOfficersEdit() {
        return (GroupOfficersEdit)this;
    }
    
    default PollVoteNew getCallbackEventAsPollVoteNew() {
        return (PollVoteNew)this;
    }
    
    default UserBlock getCallbackEventAsUserBlock() {
        return (UserBlock)this;
    }
    
    default UserUnblock getCallbackEventAsUserUnblock() {
        return (UserUnblock)this;
    }
    
    default Confirmation getCallbackEventAsConfirmation() {
        return (Confirmation)this;
    }
    
    default void messageNew(final Integer groupId, final MessageNew message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void messageReply(final Integer groupId, final MessageReply message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void messageEdit(final Integer groupId, final MessageEdit message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void messageAllow(final Integer groupId, final MessageAllow message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void messageDeny(final Integer groupId, final MessageDeny message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void photoNew(final Integer groupId, final PhotoNew message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void photoCommentNew(final Integer groupId, final PhotoComment message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void photoCommentEdit(final Integer groupId, final PhotoComment message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void photoCommentRestore(final Integer groupId, final PhotoComment message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void photoCommentDelete(final Integer groupId, final PhotoCommentDelete message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void audioNew(final Integer groupId, final AudioNew message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void videoNew(final Integer groupId, final VideoNew message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void videoCommentNew(final Integer groupId, final VideoComment message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void videoCommentEdit(final Integer groupId, final VideoComment message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void videoCommentRestore(final Integer groupId, final VideoComment message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void videoCommentDelete(final Integer groupId, final VideoCommentDelete message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void wallPostNew(final Integer groupId, final WallPostNew message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void wallRepost(final Integer groupId, final WallRepost message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void wallReplyNew(final Integer groupId, final WallReplyNew object) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void wallReplyEdit(final Integer groupId, final WallReplyEdit message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void wallReplyRestore(final Integer groupId, final WallReplyRestore message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void wallReplyDelete(final Integer groupId, final WallCommentDelete message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void boardPostNew(final Integer groupId, final BoardPostNew message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void boardPostEdit(final Integer groupId, final BoardPostEdit message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void boardPostRestore(final Integer groupId, final BoardPostRestore message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void boardPostDelete(final Integer groupId, final BoardPostDelete message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void marketCommentNew(final Integer groupId, final MarketComment message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void marketCommentEdit(final Integer groupId, final MarketComment message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void marketCommentRestore(final Integer groupId, final MarketComment message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void marketCommentDelete(final Integer groupId, final MarketCommentDelete message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void groupLeave(final Integer groupId, final GroupLeave message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void groupJoin(final Integer groupId, final GroupJoin message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void groupChangeSettings(final Integer groupId, final GroupChangeSettings message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void groupChangePhoto(final Integer groupId, final GroupChangePhoto message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void groupOfficersEdit(final Integer groupId, final GroupOfficersEdit message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void pollVoteNew(final Integer groupId, final PollVoteNew message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void userBlock(final Integer groupId, final UserBlock message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default void userUnblock(final Integer groupId, final UserUnblock message) {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
    }
    
    default String confirmation() {
        CallbackEvent.LOG.error("Method of handling event is not overridden");
        return null;
    }
    
    default String parse(final CallbackMessage message) {
        System.out.println("Received callback message type: " + message.getType());
        System.out.println("Received callback message: " + message.getObject());
        String objectToDeserialize = message.getObject().toString();
        switch (message.getType()) {
            case MESSAGE_NEW:
            case MESSAGE_DENY:
            case MESSAGE_REPLY:
            case MESSAGE_EDIT:
            case MESSAGE_ALLOW: {
                objectToDeserialize = "{ \"object\": " + objectToDeserialize + "}";
                break;
            }
        }
        final CallbackEvent event = CallbackEvent.GSON.fromJson(objectToDeserialize, message.getType().getType());
        System.out.println("Deserialized event object: " + event.toString());
        switch (message.getType()) {
            case CONFIRMATION: {
                this.confirmation();
                return "OK";
            }
            case MESSAGE_NEW: {
                this.messageNew(message.getGroupId(), (MessageNew)event);
                return "OK";
            }
            case MESSAGE_REPLY: {
                this.messageReply(message.getGroupId(), (MessageReply)event);
                return "OK";
            }
            case MESSAGE_EDIT: {
                this.messageEdit(message.getGroupId(), (MessageEdit)event);
                return "OK";
            }
            case MESSAGE_ALLOW: {
                this.messageAllow(message.getGroupId(), (MessageAllow)event);
                return "OK";
            }
            case MESSAGE_DENY: {
                this.messageDeny(message.getGroupId(), (MessageDeny)event);
                return "OK";
            }
            case PHOTO_NEW: {
                this.photoNew(message.getGroupId(), (PhotoNew)event);
                return "OK";
            }
            case PHOTO_COMMENT_NEW: {
                this.photoCommentNew(message.getGroupId(), (PhotoComment)event);
                return "OK";
            }
            case PHOTO_COMMENT_EDIT: {
                this.photoCommentEdit(message.getGroupId(), (PhotoComment)event);
                return "OK";
            }
            case PHOTO_COMMENT_RESTORE: {
                this.photoCommentRestore(message.getGroupId(), (PhotoComment)event);
                return "OK";
            }
            case PHOTO_COMMENT_DELETE: {
                this.photoCommentDelete(message.getGroupId(), (PhotoCommentDelete)event);
                return "OK";
            }
            case AUDIO_NEW: {
                this.audioNew(message.getGroupId(), (AudioNew)event);
                return "OK";
            }
            case VIDEO_NEW: {
                this.videoNew(message.getGroupId(), (VideoNew)event);
                return "OK";
            }
            case VIDEO_COMMENT_NEW: {
                this.videoCommentNew(message.getGroupId(), (VideoComment)event);
                return "OK";
            }
            case VIDEO_COMMENT_EDIT: {
                this.videoCommentEdit(message.getGroupId(), (VideoComment)event);
                return "OK";
            }
            case VIDEO_COMMENT_RESTORE: {
                this.videoCommentRestore(message.getGroupId(), (VideoComment)event);
                return "OK";
            }
            case VIDEO_COMMENT_DELETE: {
                this.videoCommentDelete(message.getGroupId(), (VideoCommentDelete)event);
                return "OK";
            }
            case WALL_POST_NEW: {
                this.wallPostNew(message.getGroupId(), (WallPostNew)event);
                return "OK";
            }
            case WALL_REPOST: {
                this.wallRepost(message.getGroupId(), (WallRepost)event);
                return "OK";
            }
            case WALL_REPLY_NEW: {
                this.wallReplyNew(message.getGroupId(), (WallReplyNew)event);
                return "OK";
            }
            case WALL_REPLY_EDIT: {
                this.wallReplyEdit(message.getGroupId(), (WallReplyEdit)event);
                return "OK";
            }
            case WALL_REPLY_RESTORE: {
                this.wallReplyRestore(message.getGroupId(), (WallReplyRestore)event);
                return "OK";
            }
            case WALL_REPLY_DELETE: {
                this.wallReplyDelete(message.getGroupId(), (WallCommentDelete)event);
                return "OK";
            }
            case BOARD_POST_NEW: {
                this.boardPostNew(message.getGroupId(), (BoardPostNew)event);
                return "OK";
            }
            case BOARD_POST_EDIT: {
                this.boardPostEdit(message.getGroupId(), (BoardPostEdit)event);
                return "OK";
            }
            case BOARD_POST_RESTORE: {
                this.boardPostRestore(message.getGroupId(), (BoardPostRestore)event);
                return "OK";
            }
            case BOARD_POST_DELETE: {
                this.boardPostDelete(message.getGroupId(), (BoardPostDelete)event);
                return "OK";
            }
            case MARKET_COMMENT_NEW: {
                this.marketCommentNew(message.getGroupId(), (MarketComment)event);
                return "OK";
            }
            case MARKET_COMMENT_EDIT: {
                this.marketCommentEdit(message.getGroupId(), (MarketComment)event);
                return "OK";
            }
            case MARKET_COMMENT_RESTORE: {
                this.marketCommentRestore(message.getGroupId(), (MarketComment)event);
                return "OK";
            }
            case MARKET_COMMENT_DELETE: {
                this.marketCommentDelete(message.getGroupId(), (MarketCommentDelete)event);
                return "OK";
            }
            case GROUP_LEAVE: {
                this.groupLeave(message.getGroupId(), (GroupLeave)event);
                return "OK";
            }
            case GROUP_JOIN: {
                this.groupJoin(message.getGroupId(), (GroupJoin)event);
                return "OK";
            }
            case GROUP_CHANGE_SETTINGS: {
                this.groupChangeSettings(message.getGroupId(), (GroupChangeSettings)event);
                return "OK";
            }
            case GROUP_CHANGE_PHOTO: {
                this.groupChangePhoto(message.getGroupId(), (GroupChangePhoto)event);
                return "OK";
            }
            case GROUP_OFFICERS_EDIT: {
                this.groupOfficersEdit(message.getGroupId(), (GroupOfficersEdit)event);
                return "OK";
            }
            case USER_BLOCK: {
                this.userBlock(message.getGroupId(), (UserBlock)event);
                return "OK";
            }
            case USER_UNBLOCK: {
                this.userUnblock(message.getGroupId(), (UserUnblock)event);
                return "OK";
            }
            case POLL_VOTE_NEW: {
                this.pollVoteNew(message.getGroupId(), (PollVoteNew)event);
                return "OK";
            }
            default: {
                CallbackEvent.LOG.error("Unexpected callback event type received");
                return null;
            }
        }
    }
    
    public static class Deserializer implements JsonDeserializer<CallbackEvent>
    {
        private static final String discriminatorField = "type";
        private static final Map<String, Class<? extends CallbackEvent>> subtypes;
        
        @Override
        public CallbackEvent deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
            final JsonObject data = json.getAsJsonObject();
            final String resultSubtypeValue = data.get("type").getAsString();
            if (Deserializer.subtypes.containsKey(resultSubtypeValue)) {
                return context.deserialize(data, Deserializer.subtypes.get(resultSubtypeValue));
            }
            throw new JsonParseException("There is no discriminator field in JSON-object", new UnexpectedOneOfSubtypeException(resultSubtypeValue, Deserializer.class, Deserializer.subtypes.keySet()));
        }
        
        static {
            subtypes = new HashMap<String, Class<? extends CallbackEvent>>() {
                {
                    ((HashMap<String, Class<MessageNew>>)this).put("message_new", MessageNew.class);
                    ((HashMap<String, Class<MessageReply>>)this).put("message_reply", MessageReply.class);
                    ((HashMap<String, Class<MessageAllow>>)this).put("message_allow", MessageAllow.class);
                    ((HashMap<String, Class<MessageDeny>>)this).put("message_deny", MessageDeny.class);
                    ((HashMap<String, Class<MessageEdit>>)this).put("message_edit", MessageEdit.class);
                    ((HashMap<String, Class<PhotoNew>>)this).put("photo_new", PhotoNew.class);
                    ((HashMap<String, Class<PhotoComment>>)this).put("photo_comment_new", PhotoComment.class);
                    ((HashMap<String, Class<PhotoComment>>)this).put("photo_comment_edit", PhotoComment.class);
                    ((HashMap<String, Class<PhotoComment>>)this).put("photo_comment_restore", PhotoComment.class);
                    ((HashMap<String, Class<PhotoCommentDelete>>)this).put("photo_comment_delete", PhotoCommentDelete.class);
                    ((HashMap<String, Class<AudioNew>>)this).put("audio_new", AudioNew.class);
                    ((HashMap<String, Class<VideoNew>>)this).put("video_new", VideoNew.class);
                    ((HashMap<String, Class<VideoComment>>)this).put("video_comment_new", VideoComment.class);
                    ((HashMap<String, Class<VideoComment>>)this).put("video_comment_edit", VideoComment.class);
                    ((HashMap<String, Class<VideoComment>>)this).put("video_comment_restore", VideoComment.class);
                    ((HashMap<String, Class<VideoCommentDelete>>)this).put("video_comment_delete", VideoCommentDelete.class);
                    ((HashMap<String, Class<WallPostNew>>)this).put("wall_post_new", WallPostNew.class);
                    ((HashMap<String, Class<WallRepost>>)this).put("wall_repost", WallRepost.class);
                    ((HashMap<String, Class<WallReplyNew>>)this).put("wall_reply_new", WallReplyNew.class);
                    ((HashMap<String, Class<WallReplyEdit>>)this).put("wall_reply_edit", WallReplyEdit.class);
                    ((HashMap<String, Class<WallReplyRestore>>)this).put("wall_reply_restore", WallReplyRestore.class);
                    ((HashMap<String, Class<WallCommentDelete>>)this).put("wall_reply_delete", WallCommentDelete.class);
                    ((HashMap<String, Class<BoardPostNew>>)this).put("board_post_new", BoardPostNew.class);
                    ((HashMap<String, Class<BoardPostEdit>>)this).put("board_post_edit", BoardPostEdit.class);
                    ((HashMap<String, Class<BoardPostRestore>>)this).put("board_post_restore", BoardPostRestore.class);
                    ((HashMap<String, Class<BoardPostDelete>>)this).put("board_post_delete", BoardPostDelete.class);
                    ((HashMap<String, Class<MarketComment>>)this).put("market_comment_new", MarketComment.class);
                    ((HashMap<String, Class<MarketComment>>)this).put("market_comment_edit", MarketComment.class);
                    ((HashMap<String, Class<MarketComment>>)this).put("market_comment_restore", MarketComment.class);
                    ((HashMap<String, Class<MarketCommentDelete>>)this).put("market_comment_delete", MarketCommentDelete.class);
                    ((HashMap<String, Class<GroupLeave>>)this).put("group_leave", GroupLeave.class);
                    ((HashMap<String, Class<GroupJoin>>)this).put("group_join", GroupJoin.class);
                    ((HashMap<String, Class<GroupChangeSettings>>)this).put("group_change_settings", GroupChangeSettings.class);
                    ((HashMap<String, Class<GroupChangePhoto>>)this).put("group_change_photo", GroupChangePhoto.class);
                    ((HashMap<String, Class<GroupOfficersEdit>>)this).put("group_officers_edit", GroupOfficersEdit.class);
                    ((HashMap<String, Class<PollVoteNew>>)this).put("poll_vote_new", PollVoteNew.class);
                    ((HashMap<String, Class<UserBlock>>)this).put("user_block", UserBlock.class);
                    ((HashMap<String, Class<UserUnblock>>)this).put("user_unblock", UserUnblock.class);
                    ((HashMap<String, Class<Confirmation>>)this).put("confirmation", Confirmation.class);
                }
            };
        }
    }
}
