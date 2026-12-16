// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.io.Serializable;

public class File implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String file_id;
    private String file_unique_id;
    private Long file_size;
    private String file_path;
    
    public String fileId() {
        return this.file_id;
    }
    
    public String fileUniqueId() {
        return this.file_unique_id;
    }
    
    public Long fileSize() {
        return this.file_size;
    }
    
    public String filePath() {
        return this.file_path;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final File file = (File)o;
        Label_0062: {
            if (this.file_id != null) {
                if (this.file_id.equals(file.file_id)) {
                    break Label_0062;
                }
            }
            else if (file.file_id == null) {
                break Label_0062;
            }
            return false;
        }
        Label_0095: {
            if (this.file_unique_id != null) {
                if (this.file_unique_id.equals(file.file_unique_id)) {
                    break Label_0095;
                }
            }
            else if (file.file_unique_id == null) {
                break Label_0095;
            }
            return false;
        }
        if (this.file_size != null) {
            if (this.file_size.equals(file.file_size)) {
                return (this.file_path != null) ? this.file_path.equals(file.file_path) : (file.file_path == null);
            }
        }
        else if (file.file_size == null) {
            return (this.file_path != null) ? this.file_path.equals(file.file_path) : (file.file_path == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return (this.file_id != null) ? this.file_id.hashCode() : 0;
    }
    
    @Override
    public String toString() {
        return "File{file_id='" + this.file_id + '\'' + ", file_unique_id='" + this.file_unique_id + '\'' + ", file_size=" + this.file_size + ", file_path='" + this.file_path + '\'' + '}';
    }
}
