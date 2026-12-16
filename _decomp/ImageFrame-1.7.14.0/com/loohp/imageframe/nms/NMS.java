// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.nms;

import java.lang.reflect.InvocationTargetException;
import com.loohp.imageframe.ImageFrame;

public class NMS
{
    private static NMSWrapper instance;
    
    public static synchronized NMSWrapper getInstance() {
        if (NMS.instance != null) {
            return NMS.instance;
        }
        try {
            final Class<NMSWrapper> nmsImplClass = (Class<NMSWrapper>)Class.forName("com.loohp.imageframe.nms." + ImageFrame.version.name());
            return NMS.instance = nmsImplClass.getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
        }
        catch (final InstantiationException | IllegalAccessException | InvocationTargetException | NoSuchMethodException | ClassNotFoundException e) {
            if (ImageFrame.version.isSupported()) {
                throw new RuntimeException("Missing NMSWrapper implementation for version " + ImageFrame.version.name(), e);
            }
            throw new RuntimeException("No NMSWrapper implementation for UNSUPPORTED version " + ImageFrame.version.name(), e);
        }
    }
}
