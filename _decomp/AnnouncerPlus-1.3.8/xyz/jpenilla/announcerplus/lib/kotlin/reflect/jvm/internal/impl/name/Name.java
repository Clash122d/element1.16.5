// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name;

import org.jetbrains.annotations.NotNull;

public final class Name implements Comparable<Name>
{
    @NotNull
    private final String name;
    private final boolean special;
    
    private Name(@NotNull final String name, final boolean special) {
        if (name == null) {
            $$$reportNull$$$0(0);
        }
        this.name = name;
        this.special = special;
    }
    
    @NotNull
    public String asString() {
        final String name = this.name;
        if (name == null) {
            $$$reportNull$$$0(1);
        }
        return name;
    }
    
    @NotNull
    public String getIdentifier() {
        if (this.special) {
            throw new IllegalStateException("not identifier: " + this);
        }
        final String string = this.asString();
        if (string == null) {
            $$$reportNull$$$0(2);
        }
        return string;
    }
    
    public boolean isSpecial() {
        return this.special;
    }
    
    @Override
    public int compareTo(final Name that) {
        return this.name.compareTo(that.name);
    }
    
    @NotNull
    public static Name identifier(@NotNull final String name) {
        if (name == null) {
            $$$reportNull$$$0(5);
        }
        return new Name(name, false);
    }
    
    public static boolean isValidIdentifier(@NotNull final String name) {
        if (name == null) {
            $$$reportNull$$$0(6);
        }
        if (name.isEmpty() || name.startsWith("<")) {
            return false;
        }
        for (int i = 0; i < name.length(); ++i) {
            final char ch = name.charAt(i);
            if (ch == '.' || ch == '/' || ch == '\\') {
                return false;
            }
        }
        return true;
    }
    
    @NotNull
    public static Name special(@NotNull final String name) {
        if (name == null) {
            $$$reportNull$$$0(8);
        }
        if (!name.startsWith("<")) {
            throw new IllegalArgumentException("special name must start with '<': " + name);
        }
        return new Name(name, true);
    }
    
    @NotNull
    public static Name guessByFirstCharacter(@NotNull final String name) {
        if (name == null) {
            $$$reportNull$$$0(9);
        }
        if (name.startsWith("<")) {
            return special(name);
        }
        return identifier(name);
    }
    
    @Override
    public String toString() {
        return this.name;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Name)) {
            return false;
        }
        final Name name1 = (Name)o;
        return this.special == name1.special && this.name.equals(name1.name);
    }
    
    @Override
    public int hashCode() {
        int result = this.name.hashCode();
        result = 31 * result + (this.special ? 1 : 0);
        return result;
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] args = new Object[switch (n) {
            default -> 3;
            case 1,  2,  3,  4 -> 2;
        }];
        switch (n) {
            default: {
                args[0] = "name";
                break;
            }
            case 1:
            case 2:
            case 3:
            case 4: {
                args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name";
                break;
            }
        }
        switch (n) {
            default: {
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name";
                break;
            }
            case 1: {
                args[1] = "asString";
                break;
            }
            case 2: {
                args[1] = "getIdentifier";
                break;
            }
            case 3:
            case 4: {
                args[1] = "asStringStripSpecialMarkers";
                break;
            }
        }
        switch (n) {
            default: {
                args[2] = "<init>";
                break;
            }
            case 1:
            case 2:
            case 3:
            case 4: {
                break;
            }
            case 5: {
                args[2] = "identifier";
                break;
            }
            case 6: {
                args[2] = "isValidIdentifier";
                break;
            }
            case 7: {
                args[2] = "identifierIfValid";
                break;
            }
            case 8: {
                args[2] = "special";
                break;
            }
            case 9: {
                args[2] = "guessByFirstCharacter";
                break;
            }
        }
        final String format2 = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 1,  2,  3,  4 -> "@NotNull method %s.%s must not return null";
        }, args);
        throw switch (n) {
            default -> new IllegalArgumentException(format2);
            case 1,  2,  3,  4 -> new IllegalStateException(format2);
        };
    }
}
