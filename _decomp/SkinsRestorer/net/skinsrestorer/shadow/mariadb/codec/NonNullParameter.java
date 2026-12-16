// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.codec;

import java.sql.SQLException;
import java.io.IOException;
import java.util.Calendar;
import net.skinsrestorer.shadow.mariadb.client.Context;
import net.skinsrestorer.shadow.mariadb.client.socket.Writer;
import net.skinsrestorer.shadow.mariadb.plugin.Codec;

public class NonNullParameter<T> extends Parameter<T>
{
    public NonNullParameter(final Codec<T> codec, final T value) {
        super(codec, value);
    }
    
    @Override
    public void encodeText(final Writer encoder, final Context context) throws IOException, SQLException {
        this.codec.encodeText(encoder, context, this.value, null, this.length);
    }
    
    @Override
    public boolean isNull() {
        return false;
    }
}
