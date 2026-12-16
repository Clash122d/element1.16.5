// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.io.Serializable;

public class PhotoSize implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String file_id;
    private String file_unique_id;
    private Integer width;
    private Integer height;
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
        final PhotoSize photoSize = (PhotoSize)o;
        Label_0062: {
            if (this.file_id != null) {
                if (this.file_id.equals(photoSize.file_id)) {
                    break Label_0062;
                }
            }
            else if (photoSize.file_id == null) {
                break Label_0062;
            }
            return false;
        }
        Label_0095: {
            if (this.file_unique_id != null) {
                if (this.file_unique_id.equals(photoSize.file_unique_id)) {
                    break Label_0095;
                }
            }
            else if (photoSize.file_unique_id == null) {
                break Label_0095;
            }
            return false;
        }
        Label_0128: {
            if (this.width != null) {
                if (this.width.equals(photoSize.width)) {
                    break Label_0128;
                }
            }
            else if (photoSize.width == null) {
                break Label_0128;
            }
            return false;
        }
        if (this.height != null) {
            if (this.height.equals(photoSize.height)) {
                return (this.file_size != null) ? this.file_size.equals(photoSize.file_size) : (photoSize.file_size == null);
            }
        }
        else if (photoSize.height == null) {
            return (this.file_size != null) ? this.file_size.equals(photoSize.file_size) : (photoSize.file_size == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return (this.file_id != null) ? this.file_id.hashCode() : 0;
    }
    
    @Override
    public String toString() {
        return "PhotoSize{file_id='" + this.file_id + '\'' + ", file_unique_id='" + this.file_unique_id + '\'' + ", width=" + this.width + ", height=" + this.height + ", file_size=" + this.file_size + '}';
    }
}
