// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.rendering;

public enum ImageType
{
    BINARY {
        @Override
        int toBufferedImageType() {
            return 12;
        }
    }, 
    GRAY {
        @Override
        int toBufferedImageType() {
            return 10;
        }
    }, 
    RGB {
        @Override
        int toBufferedImageType() {
            return 1;
        }
    }, 
    ARGB {
        @Override
        int toBufferedImageType() {
            return 2;
        }
    };
    
    abstract int toBufferedImageType();
}
