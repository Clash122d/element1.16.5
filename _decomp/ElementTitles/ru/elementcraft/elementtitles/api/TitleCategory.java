// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtitles.api;

import lombok.Generated;
import java.util.ArrayList;
import java.util.List;

public class TitleCategory
{
    private final String name;
    private final String skullTexture;
    private final String id;
    private final List<Title> titles;
    
    @Generated
    public TitleCategory(final String name, final String skullTexture, final String id) {
        this.titles = new ArrayList<Title>();
        this.name = name;
        this.skullTexture = skullTexture;
        this.id = id;
    }
    
    @Generated
    public String getName() {
        return this.name;
    }
    
    @Generated
    public String getSkullTexture() {
        return this.skullTexture;
    }
    
    @Generated
    public String getId() {
        return this.id;
    }
    
    @Generated
    public List<Title> getTitles() {
        return this.titles;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof TitleCategory)) {
            return false;
        }
        final TitleCategory other = (TitleCategory)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$name = this.getName();
        final Object other$name = other.getName();
        Label_0065: {
            if (this$name == null) {
                if (other$name == null) {
                    break Label_0065;
                }
            }
            else if (this$name.equals(other$name)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$skullTexture = this.getSkullTexture();
        final Object other$skullTexture = other.getSkullTexture();
        Label_0102: {
            if (this$skullTexture == null) {
                if (other$skullTexture == null) {
                    break Label_0102;
                }
            }
            else if (this$skullTexture.equals(other$skullTexture)) {
                break Label_0102;
            }
            return false;
        }
        final Object this$id = this.getId();
        final Object other$id = other.getId();
        Label_0139: {
            if (this$id == null) {
                if (other$id == null) {
                    break Label_0139;
                }
            }
            else if (this$id.equals(other$id)) {
                break Label_0139;
            }
            return false;
        }
        final Object this$titles = this.getTitles();
        final Object other$titles = other.getTitles();
        if (this$titles == null) {
            if (other$titles == null) {
                return true;
            }
        }
        else if (this$titles.equals(other$titles)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof TitleCategory;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $name = this.getName();
        result = result * 59 + (($name == null) ? 43 : $name.hashCode());
        final Object $skullTexture = this.getSkullTexture();
        result = result * 59 + (($skullTexture == null) ? 43 : $skullTexture.hashCode());
        final Object $id = this.getId();
        result = result * 59 + (($id == null) ? 43 : $id.hashCode());
        final Object $titles = this.getTitles();
        result = result * 59 + (($titles == null) ? 43 : $titles.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "TitleCategory(name=" + this.getName() + ", skullTexture=" + this.getSkullTexture() + ", id=" + this.getId() + ", titles=" + String.valueOf(this.getTitles());
    }
}
