// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier;

public enum Visibility implements ModifierContributor.ForType, ModifierContributor.ForMethod, ModifierContributor.ForField
{
    PUBLIC(1), 
    PACKAGE_PRIVATE(0), 
    PROTECTED(4), 
    PRIVATE(2);
    
    private final int mask;
    
    private Visibility(final int mask) {
        this.mask = mask;
    }
    
    public int getMask() {
        return this.mask;
    }
    
    public int getRange() {
        return 7;
    }
    
    public boolean isDefault() {
        return this == Visibility.PACKAGE_PRIVATE;
    }
    
    public boolean isPublic() {
        return (this.mask & 0x1) != 0x0;
    }
    
    public boolean isProtected() {
        return (this.mask & 0x4) != 0x0;
    }
    
    public boolean isPackagePrivate() {
        return !this.isPublic() && !this.isPrivate() && !this.isProtected();
    }
    
    public boolean isPrivate() {
        return (this.mask & 0x2) != 0x0;
    }
    
    public Visibility expandTo(final Visibility visibility) {
        switch (visibility) {
            case PUBLIC: {
                return Visibility.PUBLIC;
            }
            case PROTECTED: {
                return (this == Visibility.PUBLIC) ? Visibility.PUBLIC : visibility;
            }
            case PACKAGE_PRIVATE: {
                return (this == Visibility.PRIVATE) ? Visibility.PACKAGE_PRIVATE : this;
            }
            case PRIVATE: {
                return this;
            }
            default: {
                throw new IllegalStateException("Unexpected visibility: " + visibility);
            }
        }
    }
}
