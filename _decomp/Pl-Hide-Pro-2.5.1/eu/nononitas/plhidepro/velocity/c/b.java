// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.velocity.c;

import eu.nononitas.plhidepro.velocity.PlHideProVelocity;
import org.slf4j.Logger;

public class b implements eu.nononitas.plhidepro.b
{
    private final Logger b;
    
    public b() {
        this.b = PlHideProVelocity.c();
    }
    
    @Override
    public void a(final String str) {
        if (eu.nononitas.plhidepro.velocity.c.b.a.c()) {
            eu.nononitas.plhidepro.velocity.c.b.a.a(str);
            this.b.info("[DEBUG] " + str);
        }
    }
    
    @Override
    public void b(final String s) {
        this.b.info(s);
    }
    
    @Override
    public void c(final String s) {
        this.b.warn(s);
    }
    
    @Override
    public void d(final String s) {
        this.b.error(s);
    }
}
