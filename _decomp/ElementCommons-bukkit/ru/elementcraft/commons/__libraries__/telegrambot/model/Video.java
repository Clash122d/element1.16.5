// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Objects;
import java.io.Serializable;

public class Video implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String file_id;
    private String file_unique_id;
    private Integer width;
    private Integer height;
    private Integer duration;
    private PhotoSize thumbnail;
    private String file_name;
    private String mime_type;
    private Long file_size;
    
    public String fileId() {
        return this.file_id;
    }
    
    public String fileUniqueId() {
        return this.file_unique_id;
    }
    
    public Integer width() {
        return this.width;
    }
    
    public Integer height() {
        return this.height;
    }
    
    public Integer duration() {
        return this.duration;
    }
    
    public PhotoSize thumbnail() {
        return this.thumbnail;
    }
    
    @Deprecated
    public PhotoSize thumb() {
        return this.thumbnail();
    }
    
    public String fileName() {
        return this.file_name;
    }
    
    public String mimeType() {
        return this.mime_type;
    }
    
    public Long fileSize() {
        return this.file_size;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Video video = (Video)o;
        return Objects.equals(this.file_id, video.file_id) && Objects.equals(this.file_unique_id, video.file_unique_id) && Objects.equals(this.width, video.width) && Objects.equals(this.height, video.height) && Objects.equals(this.duration, video.duration) && Objects.equals(this.thumbnail, video.thumbnail) && Objects.equals(this.file_name, video.file_name) && Objects.equals(this.mime_type, video.mime_type) && Objects.equals(this.file_size, video.file_size);
    }
    
    @Override
    public int hashCode() {
        return (this.file_id != null) ? this.file_id.hashCode() : 0;
    }
    
    @Override
    public String toString() {
        return "Video{file_id='" + this.file_id + '\'' + ", file_unique_id='" + this.file_unique_id + '\'' + ", width=" + this.width + ", height=" + this.height + ", duration=" + this.duration + ", thumbnail=" + this.thumbnail + ", file_name='" + this.file_name + '\'' + ", mime_type='" + this.mime_type + '\'' + ", file_size=" + this.file_size + '}';
    }
}
