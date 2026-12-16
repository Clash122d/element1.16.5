// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.util.io;

import java.io.IOException;
import java.io.OutputStream;
import java.io.FilterOutputStream;

public class RunLengthEncodeOutputStream extends FilterOutputStream implements Finalizable
{
    private static final int MAX_SEQUENCE_COUNT = 127;
    private static final int END_OF_DATA = 128;
    private static final int BYTE_MAX = 256;
    private static final int NOT_IDENTIFY_SEQUENCE = 0;
    private static final int START_SEQUENCE = 1;
    private static final int IN_SEQUENCE = 2;
    private static final int NOT_IN_SEQUENCE = 3;
    private int runCount;
    private int isSequence;
    private byte[] runBuffer;
    
    public RunLengthEncodeOutputStream(final OutputStream out) {
        super(out);
        this.isSequence = 0;
        this.runBuffer = new byte[128];
    }
    
    public void write(final byte b) throws IOException {
        this.runBuffer[this.runCount] = b;
        Label_0583: {
            switch (this.runCount) {
                case 0: {
                    this.runCount = 0;
                    this.isSequence = 0;
                    ++this.runCount;
                    break;
                }
                case 1: {
                    if (this.runBuffer[this.runCount] != this.runBuffer[this.runCount - 1]) {
                        this.isSequence = 3;
                    }
                    ++this.runCount;
                    break;
                }
                case 2: {
                    if (this.runBuffer[this.runCount] != this.runBuffer[this.runCount - 1]) {
                        this.isSequence = 3;
                    }
                    else if (this.isSequence == 3) {
                        this.isSequence = 1;
                    }
                    else {
                        this.isSequence = 2;
                    }
                    ++this.runCount;
                    break;
                }
                case 127: {
                    if (this.isSequence == 2) {
                        this.out.write(130);
                        this.out.write(this.runBuffer[this.runCount - 1]);
                        this.runBuffer[0] = this.runBuffer[this.runCount];
                        this.runCount = 1;
                    }
                    else {
                        this.out.write(127);
                        this.out.write(this.runBuffer, 0, this.runCount + 1);
                        this.runCount = 0;
                    }
                    this.isSequence = 0;
                    break;
                }
                default: {
                    switch (this.isSequence) {
                        case 3: {
                            if (this.runBuffer[this.runCount] == this.runBuffer[this.runCount - 1]) {
                                this.isSequence = 1;
                            }
                            ++this.runCount;
                            break Label_0583;
                        }
                        case 1: {
                            if (this.runBuffer[this.runCount] == this.runBuffer[this.runCount - 1]) {
                                this.out.write(this.runCount - 3);
                                this.out.write(this.runBuffer, 0, this.runCount - 2);
                                this.runBuffer[0] = this.runBuffer[this.runCount];
                                this.runBuffer[1] = this.runBuffer[this.runCount];
                                this.runBuffer[2] = this.runBuffer[this.runCount];
                                this.runCount = 3;
                                this.isSequence = 2;
                                break Label_0583;
                            }
                            this.isSequence = 3;
                            ++this.runCount;
                            break Label_0583;
                        }
                        default: {
                            if (this.runBuffer[this.runCount] != this.runBuffer[this.runCount - 1]) {
                                this.out.write(256 - (this.runCount - 1));
                                this.out.write(this.runBuffer[this.runCount - 1]);
                                this.runBuffer[0] = this.runBuffer[this.runCount];
                                this.runCount = 1;
                                this.isSequence = 0;
                                break Label_0583;
                            }
                            ++this.runCount;
                            break Label_0583;
                        }
                    }
                    break;
                }
            }
        }
    }
    
    @Override
    public void write(final byte[] b) throws IOException {
        for (final byte aB : b) {
            this.write(aB);
        }
    }
    
    @Override
    public void write(final byte[] b, final int off, final int len) throws IOException {
        for (int i = 0; i < len; ++i) {
            this.write(b[off + i]);
        }
    }
    
    @Override
    public void finalizeStream() throws IOException {
        switch (this.isSequence) {
            case 2: {
                this.out.write(256 - (this.runCount - 1));
                this.out.write(this.runBuffer[this.runCount - 1]);
                break;
            }
            default: {
                this.out.write(this.runCount - 1);
                this.out.write(this.runBuffer, 0, this.runCount);
                break;
            }
        }
        this.out.write(128);
        this.flush();
        if (this.out instanceof Finalizable) {
            ((Finalizable)this.out).finalizeStream();
        }
    }
    
    @Override
    public void close() throws IOException {
        this.finalizeStream();
        super.close();
    }
}
