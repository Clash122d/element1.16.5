// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.bungee.c;

import eu.nononitas.plhidepro.bungee.PlHideProBungee;
import java.util.logging.Logger;
import eu.nononitas.plhidepro.b;

public class c implements b
{
    private final Logger b;
    
    public c() {
        this.b = PlHideProBungee.f().getLogger();
    }
    
    @Override
    public void a(final String str) {
        if (c.a.c()) {
            c.a.a(str);
            this.b.info("[DEBUG] " + str);
        }
    }
    
    @Override
    public void b(final String msg) {
        this.b.info(msg);
    }
    
    @Override
    public void c(final String msg) {
        this.b.warning(msg);
    }
    
    @Override
    public void d(final String msg) {
        this.b.severe(msg);
    }
}
