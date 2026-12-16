// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.Serializable;

public class InlineQueryResultVideo extends InlineQueryResult<InlineQueryResultVideo> implements Serializable
{
    private static final long serialVersionUID = 0L;
    public static final String MIME_TEXT_HTML = "text/html";
    public static final String MIME_VIDEO_MP4 = "video/mp4";
    private String video_url;
    private String mime_type;
    private String thumbnail_url;
    private String title;
    private String caption;
    private String parse_mode;
    private Integer video_width;
    private Integer video_height;
    private Integer video_duration;
    private String description;
    
    public InlineQueryResultVideo(final String id, final String videoUrl, final String mimeType, final String messageText, final String thumbUrl, final String title) {
        this(id, videoUrl, mimeType, new InputTextMessageContent(messageText), thumbUrl, title);
    }
    
    public InlineQueryResultVideo(final String id, final String videoUrl, final String mimeType, final InputMessageContent inputMessageContent, final String thumbnailUrl, final String title) {
        super("video", id);
        this.video_url = videoUrl;
        this.mime_type = mimeType;
        this.thumbnail_url = thumbnailUrl;
        this.title = title;
        this.inputMessageContent(inputMessageContent);
    }
    
    public InlineQueryResultVideo caption(final String caption) {
        this.caption = caption;
        return this;
    }
    
    public InlineQueryResultVideo parseMode(final ParseMode parseMode) {
        this.parse_mode = parseMode.name();
        return this;
    }
    
    public InlineQueryResultVideo videoWidth(final Integer videoWidth) {
        this.video_width = videoWidth;
        return this;
    }
    
    public InlineQueryResultVideo videoHeight(final Integer videoHeight) {
        this.video_height = videoHeight;
        return this;
    }
    
    public InlineQueryResultVideo videoDuration(final Integer videoDuration) {
        this.video_duration = videoDuration;
        return this;
    }
    
    public InlineQueryResultVideo description(final String description) {
        this.description = description;
        return this;
    }
}
