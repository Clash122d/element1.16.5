// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtitles.api;

import lombok.Generated;

public final class Title
{
    private final String number;
    private final String title;
    private final String name;
    private final long price;
    private final String skull;
    private final int rarity;
    private final String permission;
    private final String globalPermission;
    private final TitleCategory category;
    private final boolean shop;
    
    @Generated
    public Title(final String number, final String title, final String name, final long price, final String skull, final int rarity, final String permission, final String globalPermission, final TitleCategory category, final boolean shop) {
        this.number = number;
        this.title = title;
        this.name = name;
        this.price = price;
        this.skull = skull;
        this.rarity = rarity;
        this.permission = permission;
        this.globalPermission = globalPermission;
        this.category = category;
        this.shop = shop;
    }
    
    @Generated
    public String getNumber() {
        return this.number;
    }
    
    @Generated
    public String getTitle() {
        return this.title;
    }
    
    @Generated
    public String getName() {
        return this.name;
    }
    
    @Generated
    public long getPrice() {
        return this.price;
    }
    
    @Generated
    public String getSkull() {
        return this.skull;
    }
    
    @Generated
    public int getRarity() {
        return this.rarity;
    }
    
    @Generated
    public String getPermission() {
        return this.permission;
    }
    
    @Generated
    public String getGlobalPermission() {
        return this.globalPermission;
    }
    
    @Generated
    public TitleCategory getCategory() {
        return this.category;
    }
    
    @Generated
    public boolean isShop() {
        return this.shop;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Title)) {
            return false;
        }
        final Title other = (Title)o;
        if (this.getPrice() != other.getPrice()) {
            return false;
        }
        if (this.getRarity() != other.getRarity()) {
            return false;
        }
        if (this.isShop() != other.isShop()) {
            return false;
        }
        final Object this$number = this.getNumber();
        final Object other$number = other.getNumber();
        Label_0095: {
            if (this$number == null) {
                if (other$number == null) {
                    break Label_0095;
                }
            }
            else if (this$number.equals(other$number)) {
                break Label_0095;
            }
            return false;
        }
        final Object this$title = this.getTitle();
        final Object other$title = other.getTitle();
        Label_0132: {
            if (this$title == null) {
                if (other$title == null) {
                    break Label_0132;
                }
            }
            else if (this$title.equals(other$title)) {
                break Label_0132;
            }
            return false;
        }
        final Object this$name = this.getName();
        final Object other$name = other.getName();
        Label_0169: {
            if (this$name == null) {
                if (other$name == null) {
                    break Label_0169;
                }
            }
            else if (this$name.equals(other$name)) {
                break Label_0169;
            }
            return false;
        }
        final Object this$skull = this.getSkull();
        final Object other$skull = other.getSkull();
        Label_0206: {
            if (this$skull == null) {
                if (other$skull == null) {
                    break Label_0206;
                }
            }
            else if (this$skull.equals(other$skull)) {
                break Label_0206;
            }
            return false;
        }
        final Object this$permission = this.getPermission();
        final Object other$permission = other.getPermission();
        Label_0243: {
            if (this$permission == null) {
                if (other$permission == null) {
                    break Label_0243;
                }
            }
            else if (this$permission.equals(other$permission)) {
                break Label_0243;
            }
            return false;
        }
        final Object this$globalPermission = this.getGlobalPermission();
        final Object other$globalPermission = other.getGlobalPermission();
        Label_0280: {
            if (this$globalPermission == null) {
                if (other$globalPermission == null) {
                    break Label_0280;
                }
            }
            else if (this$globalPermission.equals(other$globalPermission)) {
                break Label_0280;
            }
            return false;
        }
        final Object this$category = this.getCategory();
        final Object other$category = other.getCategory();
        if (this$category == null) {
            if (other$category == null) {
                return true;
            }
        }
        else if (this$category.equals(other$category)) {
            return true;
        }
        return false;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final long $price = this.getPrice();
        result = result * 59 + (int)($price >>> 32 ^ $price);
        result = result * 59 + this.getRarity();
        result = result * 59 + (this.isShop() ? 79 : 97);
        final Object $number = this.getNumber();
        result = result * 59 + (($number == null) ? 43 : $number.hashCode());
        final Object $title = this.getTitle();
        result = result * 59 + (($title == null) ? 43 : $title.hashCode());
        final Object $name = this.getName();
        result = result * 59 + (($name == null) ? 43 : $name.hashCode());
        final Object $skull = this.getSkull();
        result = result * 59 + (($skull == null) ? 43 : $skull.hashCode());
        final Object $permission = this.getPermission();
        result = result * 59 + (($permission == null) ? 43 : $permission.hashCode());
        final Object $globalPermission = this.getGlobalPermission();
        result = result * 59 + (($globalPermission == null) ? 43 : $globalPermission.hashCode());
        final Object $category = this.getCategory();
        result = result * 59 + (($category == null) ? 43 : $category.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "Title(number=" + this.getNumber() + ", title=" + this.getTitle() + ", name=" + this.getName() + ", price=" + this.getPrice() + ", skull=" + this.getSkull() + ", rarity=" + this.getRarity() + ", permission=" + this.getPermission() + ", globalPermission=" + this.getGlobalPermission() + ", category=" + String.valueOf(this.getCategory()) + ", shop=" + this.isShop();
    }
}
