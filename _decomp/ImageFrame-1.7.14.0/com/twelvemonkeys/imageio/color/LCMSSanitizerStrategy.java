// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.color;

import com.twelvemonkeys.lang.Validate;
import java.awt.color.ICC_Profile;

final class LCMSSanitizerStrategy implements ICCProfileSanitizer
{
    @Override
    public void fixProfile(final ICC_Profile icc_Profile) {
        Validate.notNull(icc_Profile, "profile");
    }
    
    @Override
    public boolean validationAltersProfileHeader() {
        return true;
    }
}
