// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.io.Serializable;

public class Voice implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String file_id;
    private String file_unique_id;
    private Integer duration;
    private String mime_type;
    private Long file_size;
    
    public String fileId() {
        return this.file_id;
    }
    
    public String fileUniqueId() {
        return this.file_unique_id;
    }
    
    public Integer duration() {
        return this.duration;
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
        final Voice voice = (Voice)o;
        Label_0062: {
            if (this.file_id != null) {
                if (this.file_id.equals(voice.file_id)) {
                    break Label_0062;
                }
            }
            else if (voice.file_id == null) {
                break Label_0062;
            }
            return false;
        }
        Label_0095: {
            if (this.file_unique_id != null) {
                if (this.file_unique_id.equals(voice.file_unique_id)) {
                    break Label_0095;
                }
            }
            else if (voice.file_unique_id == null) {
                break Label_0095;
            }
            return false;
        }
        Label_0128: {
            if (this.duration != null) {
                if (this.duration.equals(voice.duration)) {
                    break Label_0128;
                }
            }
            else if (voice.duration == null) {
                break Label_0128;
            }
            return false;
        }
        if (this.mime_type != null) {
            if (this.mime_type.equals(voice.mime_type)) {
                return (this.file_size != null) ? this.file_size.equals(voice.file_size) : (voice.file_size == null);
            }
        }
        else if (voice.mime_type == null) {
            return (this.file_size != null) ? this.file_size.equals(voice.file_size) : (voice.file_size == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return (this.file_id != null) ? this.file_id.hashCode() : 0;
    }
    
    @Override
    public String toString() {
        return "Voice{file_id='" + this.file_id + '\'' + ", file_unique_id='" + this.file_unique_id + '\'' + ", duration=" + this.duration + ", mime_type='" + this.mime_type + '\'' + ", file_size=" + this.file_size + '}';
    }
}
