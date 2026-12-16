// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.codec;

import java.sql.SQLException;
import java.io.IOException;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.Context;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket.Writer;
import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.plugin.Codec;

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
