// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.io.Serializable;

public class VideoNote implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String file_id;
    private String file_unique_id;
    private Integer length;
    private Integer duration;
    private PhotoSize thumbnail;
    private Long file_size;
    
    public String fileId() {
        return this.file_id;
    }
    
    public String fileUniqueId() {
        return this.file_unique_id;
    }
    
    public Integer length() {
        return this.length;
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
        final VideoNote videoNote = (VideoNote)o;
        Label_0062: {
            if (this.file_id != null) {
                if (this.file_id.equals(videoNote.file_id)) {
                    break Label_0062;
                }
            }
            else if (videoNote.file_id == null) {
                break Label_0062;
            }
            return false;
        }
        Label_0095: {
            if (this.file_unique_id != null) {
                if (this.file_unique_id.equals(videoNote.file_unique_id)) {
                    break Label_0095;
                }
            }
            else if (videoNote.file_unique_id == null) {
                break Label_0095;
            }
            return false;
        }
        Label_0128: {
            if (this.length != null) {
                if (this.length.equals(videoNote.length)) {
                    break Label_0128;
                }
            }
            else if (videoNote.length == null) {
                break Label_0128;
            }
            return false;
        }
        Label_0161: {
            if (this.duration != null) {
                if (this.duration.equals(videoNote.duration)) {
                    break Label_0161;
                }
            }
            else if (videoNote.duration == null) {
                break Label_0161;
            }
            return false;
        }
        if (this.thumbnail != null) {
            if (this.thumbnail.equals(videoNote.thumbnail)) {
                return (this.file_size != null) ? this.file_size.equals(videoNote.file_size) : (videoNote.file_size == null);
            }
        }
        else if (videoNote.thumbnail == null) {
            return (this.file_size != null) ? this.file_size.equals(videoNote.file_size) : (videoNote.file_size == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return (this.file_id != null) ? this.file_id.hashCode() : 0;
    }
    
    @Override
    public String toString() {
        return "VideoNote{file_id='" + this.file_id + '\'' + ", file_unique_id='" + this.file_unique_id + '\'' + ", length=" + this.length + ", duration=" + this.duration + ", thumbnail=" + this.thumbnail + ", file_size=" + this.file_size + '}';
    }
}
