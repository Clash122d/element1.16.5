// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.jnbt;

public final class IntArrayTag extends Tag
{
    private final int[] value;
    
    public IntArrayTag(final String name, final int[] value) {
        super(name);
        this.value = value;
    }
    
    @Override
    public int[] getValue() {
        return this.value;
    }
    
    @Override
    public String toString() {
        final StringBuilder hex = new StringBuilder();
        for (final int b : this.value) {
            final String hexDigits = Integer.toHexString(b).toUpperCase();
            if (hexDigits.length() == 1) {
                hex.append("0");
            }
            hex.append(hexDigits).append(" ");
        }
        final String name = this.getName();
        String append = "";
        if (name != null && !name.equals("")) {
            append = "(\"" + this.getName() + "\")";
        }
        return "TAG_Int_Array" + append + ": " + hex.toString();
    }
}
