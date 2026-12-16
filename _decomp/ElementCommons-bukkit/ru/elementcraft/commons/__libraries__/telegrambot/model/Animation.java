// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.io.Serializable;

public class Animation implements Serializable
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
        final Animation animation = (Animation)o;
        Label_0062: {
            if (this.file_id != null) {
                if (this.file_id.equals(animation.file_id)) {
                    break Label_0062;
                }
            }
            else if (animation.file_id == null) {
                break Label_0062;
            }
            return false;
        }
        Label_0095: {
            if (this.file_unique_id != null) {
                if (this.file_unique_id.equals(animation.file_unique_id)) {
                    break Label_0095;
                }
            }
            else if (animation.file_unique_id == null) {
                break Label_0095;
            }
            return false;
        }
        Label_0128: {
            if (this.width != null) {
                if (this.width.equals(animation.width)) {
                    break Label_0128;
                }
            }
            else if (animation.width == null) {
                break Label_0128;
            }
            return false;
        }
        Label_0161: {
            if (this.height != null) {
                if (this.height.equals(animation.height)) {
                    break Label_0161;
                }
            }
            else if (animation.height == null) {
                break Label_0161;
            }
            return false;
        }
        Label_0194: {
            if (this.duration != null) {
                if (this.duration.equals(animation.duration)) {
                    break Label_0194;
                }
            }
            else if (animation.duration == null) {
                break Label_0194;
            }
            return false;
        }
        Label_0227: {
            if (this.thumbnail != null) {
                if (this.thumbnail.equals(animation.thumbnail)) {
                    break Label_0227;
                }
            }
            else if (animation.thumbnail == null) {
                break Label_0227;
            }
            return false;
        }
        Label_0260: {
            if (this.file_name != null) {
                if (this.file_name.equals(animation.file_name)) {
                    break Label_0260;
                }
            }
            else if (animation.file_name == null) {
                break Label_0260;
            }
            return false;
        }
        if (this.mime_type != null) {
            if (this.mime_type.equals(animation.mime_type)) {
                return (this.file_size != null) ? this.file_size.equals(animation.file_size) : (animation.file_size == null);
            }
        }
        else if (animation.mime_type == null) {
            return (this.file_size != null) ? this.file_size.equals(animation.file_size) : (animation.file_size == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return (this.file_id != null) ? this.file_id.hashCode() : 0;
    }
    
    @Override
    public String toString() {
        return "Animation{file_id='" + this.file_id + '\'' + ", file_unique_id='" + this.file_unique_id + '\'' + ", width=" + this.width + ", height=" + this.height + ", duration=" + this.duration + ", thumbnail=" + this.thumbnail + ", file_name='" + this.file_name + '\'' + ", mime_type='" + this.mime_type + '\'' + ", file_size=" + this.file_size + '}';
    }
}
