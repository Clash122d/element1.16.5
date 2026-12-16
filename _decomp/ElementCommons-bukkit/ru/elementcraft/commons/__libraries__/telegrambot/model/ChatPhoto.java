// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.io.Serializable;

public class ChatPhoto implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String small_file_id;
    private String small_file_unique_id;
    private String big_file_id;
    private String big_file_unique_id;
    
    public String smallFileId() {
        return this.small_file_id;
    }
    
    public String smallFileUniqueId() {
        return this.small_file_unique_id;
    }
    
    public String bigFileId() {
        return this.big_file_id;
    }
    
    public String bigFileUniqueId() {
        return this.big_file_unique_id;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ChatPhoto chatPhoto = (ChatPhoto)o;
        Label_0062: {
            if (this.small_file_id != null) {
                if (this.small_file_id.equals(chatPhoto.small_file_id)) {
                    break Label_0062;
                }
            }
            else if (chatPhoto.small_file_id == null) {
                break Label_0062;
            }
            return false;
        }
        Label_0095: {
            if (this.small_file_unique_id != null) {
                if (this.small_file_unique_id.equals(chatPhoto.small_file_unique_id)) {
                    break Label_0095;
                }
            }
            else if (chatPhoto.small_file_unique_id == null) {
                break Label_0095;
            }
            return false;
        }
        if (this.big_file_id != null) {
            if (this.big_file_id.equals(chatPhoto.big_file_id)) {
                return (this.big_file_unique_id != null) ? this.big_file_unique_id.equals(chatPhoto.big_file_unique_id) : (chatPhoto.big_file_unique_id == null);
            }
        }
        else if (chatPhoto.big_file_id == null) {
            return (this.big_file_unique_id != null) ? this.big_file_unique_id.equals(chatPhoto.big_file_unique_id) : (chatPhoto.big_file_unique_id == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = (this.small_file_id != null) ? this.small_file_id.hashCode() : 0;
        result = 31 * result + ((this.big_file_id != null) ? this.big_file_id.hashCode() : 0);
        return result;
    }
    
    @Override
    public String toString() {
        return "ChatPhoto{small_file_id='" + this.small_file_id + '\'' + ", small_file_unique_id='" + this.small_file_unique_id + '\'' + ", big_file_id='" + this.big_file_id + '\'' + ", big_file_unique_id='" + this.big_file_unique_id + '\'' + '}';
    }
}
