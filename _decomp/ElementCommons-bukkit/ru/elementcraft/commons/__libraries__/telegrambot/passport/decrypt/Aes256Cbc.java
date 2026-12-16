// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.passport.decrypt;

import java.io.IOException;
import java.io.OutputStream;
import java.io.ByteArrayOutputStream;

class Aes256Cbc
{
    private final Cbc cbc;
    private final ByteArrayOutputStream baos;
    
    public Aes256Cbc(final byte[] key, final byte[] iv) {
        this.baos = new ByteArrayOutputStream();
        this.cbc = new Cbc(iv, key, this.baos);
    }
    
    public byte[] decrypt(final byte[] data) throws Exception {
        this.cbc.decrypt(data);
        this.cbc.finishDecryption();
        return this.baos.toByteArray();
    }
    
    static final class Aes256
    {
        private static final int WORD_SIZE = 4;
        private static final int BLOCK_SIZE = 16;
        private static final int KEY_SIZE = 32;
        private static final int ROUNDS = 14;
        private static final int EXPANDED_KEY_SIZE = 240;
        private final byte[] _expandedKey;
        private final byte[] _tmp;
        private final byte[] _sBox;
        private final byte[] _invSBox;
        
        private byte[] substituteWord(final byte[] value) {
            for (int i = 0; i < 4; ++i) {
                value[i] = this._sBox[value[i] & 0xFF];
            }
            return value;
        }
        
        private byte[] rotate(final byte[] value) {
            final byte tmp = value[0];
            for (int i = 1; i < 4; ++i) {
                value[i - 1] = value[i];
            }
            value[3] = tmp;
            return value;
        }
        
        public Aes256(final byte[] key) {
            this._sBox = new byte[] { 99, 124, 119, 123, -14, 107, 111, -59, 48, 1, 103, 43, -2, -41, -85, 118, -54, -126, -55, 125, -6, 89, 71, -16, -83, -44, -94, -81, -100, -92, 114, -64, -73, -3, -109, 38, 54, 63, -9, -52, 52, -91, -27, -15, 113, -40, 49, 21, 4, -57, 35, -61, 24, -106, 5, -102, 7, 18, -128, -30, -21, 39, -78, 117, 9, -125, 44, 26, 27, 110, 90, -96, 82, 59, -42, -77, 41, -29, 47, -124, 83, -47, 0, -19, 32, -4, -79, 91, 106, -53, -66, 57, 74, 76, 88, -49, -48, -17, -86, -5, 67, 77, 51, -123, 69, -7, 2, 127, 80, 60, -97, -88, 81, -93, 64, -113, -110, -99, 56, -11, -68, -74, -38, 33, 16, -1, -13, -46, -51, 12, 19, -20, 95, -105, 68, 23, -60, -89, 126, 61, 100, 93, 25, 115, 96, -127, 79, -36, 34, 42, -112, -120, 70, -18, -72, 20, -34, 94, 11, -37, -32, 50, 58, 10, 73, 6, 36, 92, -62, -45, -84, 98, -111, -107, -28, 121, -25, -56, 55, 109, -115, -43, 78, -87, 108, 86, -12, -22, 101, 122, -82, 8, -70, 120, 37, 46, 28, -90, -76, -58, -24, -35, 116, 31, 75, -67, -117, -118, 112, 62, -75, 102, 72, 3, -10, 14, 97, 53, 87, -71, -122, -63, 29, -98, -31, -8, -104, 17, 105, -39, -114, -108, -101, 30, -121, -23, -50, 85, 40, -33, -116, -95, -119, 13, -65, -26, 66, 104, 65, -103, 45, 15, -80, 84, -69, 22 };
            this._invSBox = new byte[] { 82, 9, 106, -43, 48, 54, -91, 56, -65, 64, -93, -98, -127, -13, -41, -5, 124, -29, 57, -126, -101, 47, -1, -121, 52, -114, 67, 68, -60, -34, -23, -53, 84, 123, -108, 50, -90, -62, 35, 61, -18, 76, -107, 11, 66, -6, -61, 78, 8, 46, -95, 102, 40, -39, 36, -78, 118, 91, -94, 73, 109, -117, -47, 37, 114, -8, -10, 100, -122, 104, -104, 22, -44, -92, 92, -52, 93, 101, -74, -110, 108, 112, 72, 80, -3, -19, -71, -38, 94, 21, 70, 87, -89, -115, -99, -124, -112, -40, -85, 0, -116, -68, -45, 10, -9, -28, 88, 5, -72, -77, 69, 6, -48, 44, 30, -113, -54, 63, 15, 2, -63, -81, -67, 3, 1, 19, -118, 107, 58, -111, 17, 65, 79, 103, -36, -22, -105, -14, -49, -50, -16, -76, -26, 115, -106, -84, 116, 34, -25, -83, 53, -123, -30, -7, 55, -24, 28, 117, -33, 110, 71, -15, 26, 113, 29, 41, -59, -119, 111, -73, 98, 14, -86, 24, -66, 27, -4, 86, 62, 75, -58, -46, 121, 32, -102, -37, -64, -2, 120, -51, 90, -12, 31, -35, -88, 51, -120, 7, -57, 49, -79, 18, 16, 89, 39, -128, -20, 95, 96, 81, 127, -87, 25, -75, 74, 13, 45, -27, 122, -97, -109, -55, -100, -17, -96, -32, 59, 77, -82, 42, -11, -80, -56, -21, -69, 60, -125, 83, -103, 97, 23, 43, 4, 126, -70, 119, -42, 38, -31, 105, 20, 99, 85, 33, 12, 125 };
            this._expandedKey = new byte[240];
            this._tmp = new byte[16];
            System.arraycopy(key, 0, this._expandedKey, 0, 32);
            for (int i = 32; i < 240; i += 4) {
                System.arraycopy(this._expandedKey, i - 4, this._tmp, 0, 4);
                if (i % 32 == 0) {
                    this.substituteWord(this.rotate(this._tmp));
                    final byte[] tmp = this._tmp;
                    final int n = 0;
                    tmp[n] ^= (byte)(1 << i / 32 - 1);
                }
                else if (i % 32 == 16) {
                    this.substituteWord(this._tmp);
                }
                for (int j = 0; j < 4; ++j) {
                    this._expandedKey[i + j] = (byte)(this._expandedKey[i - 32 + j] ^ this._tmp[j]);
                }
            }
        }
        
        private void addRoundKey(final int index) {
            for (int i = 0; i < 16; ++i) {
                this._tmp[i] ^= this._expandedKey[index + i];
            }
        }
        
        private int times2(final int b) {
            int result = b << 1;
            if ((b & 0x80) != 0x0) {
                result ^= 0x1B;
            }
            return result & 0xFF;
        }
        
        private byte mul(final int a, final byte b) {
            int result = 0;
            for (int first = a, current = b & 0xFF; first != 0; first >>= 1, current = this.times2(current)) {
                if ((first & 0x1) != 0x0) {
                    result ^= current;
                }
            }
            return (byte)(result & 0xFF);
        }
        
        private void invShiftRows() {
            byte tmp = this._tmp[13];
            this._tmp[13] = this._tmp[9];
            this._tmp[9] = this._tmp[5];
            this._tmp[5] = this._tmp[1];
            this._tmp[1] = tmp;
            tmp = this._tmp[2];
            this._tmp[2] = this._tmp[10];
            this._tmp[10] = tmp;
            tmp = this._tmp[6];
            this._tmp[6] = this._tmp[14];
            this._tmp[14] = tmp;
            tmp = this._tmp[3];
            this._tmp[3] = this._tmp[7];
            this._tmp[7] = this._tmp[11];
            this._tmp[11] = this._tmp[15];
            this._tmp[15] = tmp;
        }
        
        private void invSubstituteState() {
            for (int i = 0; i < 16; ++i) {
                this._tmp[i] = this._invSBox[this._tmp[i] & 0xFF];
            }
        }
        
        private void invMixColumn(final int index) {
            final int s0 = this.mul(14, this._tmp[index]) ^ this.mul(11, this._tmp[index + 1]) ^ this.mul(13, this._tmp[index + 2]) ^ this.mul(9, this._tmp[index + 3]);
            final int s2 = this.mul(9, this._tmp[index]) ^ this.mul(14, this._tmp[index + 1]) ^ this.mul(11, this._tmp[index + 2]) ^ this.mul(13, this._tmp[index + 3]);
            final int s3 = this.mul(13, this._tmp[index]) ^ this.mul(9, this._tmp[index + 1]) ^ this.mul(14, this._tmp[index + 2]) ^ this.mul(11, this._tmp[index + 3]);
            final int s4 = this.mul(11, this._tmp[index]) ^ this.mul(13, this._tmp[index + 1]) ^ this.mul(9, this._tmp[index + 2]) ^ this.mul(14, this._tmp[index + 3]);
            this._tmp[index] = (byte)(s0 & 0xFF);
            this._tmp[index + 1] = (byte)(s2 & 0xFF);
            this._tmp[index + 2] = (byte)(s3 & 0xFF);
            this._tmp[index + 3] = (byte)(s4 & 0xFF);
        }
        
        private void invMixColumns() {
            this.invMixColumn(0);
            this.invMixColumn(4);
            this.invMixColumn(8);
            this.invMixColumn(12);
        }
        
        public void decrypt(final byte[] inBlock, final int inIndex, final byte[] outBlock, final int outIndex) {
            System.arraycopy(inBlock, inIndex, this._tmp, 0, 16);
            this.addRoundKey(224);
            for (int round = 13; round > 0; --round) {
                this.invShiftRows();
                this.invSubstituteState();
                this.addRoundKey(round * 16);
                this.invMixColumns();
            }
            this.invShiftRows();
            this.invSubstituteState();
            this.addRoundKey(0);
            System.arraycopy(this._tmp, 0, outBlock, outIndex, 16);
        }
    }
    
    static class Cbc
    {
        private static final int BLOCK_SIZE = 16;
        private final Aes256 _cipher;
        private final byte[] _current;
        private byte[] _buffer;
        private final byte[] _tmp;
        private byte[] _outBuffer;
        private boolean _outBufferUsed;
        private final byte[] _overflow;
        private int _overflowUsed;
        private final OutputStream _output;
        
        public Cbc(final byte[] iv, final byte[] key, final OutputStream output) {
            this._buffer = null;
            this._outBuffer = null;
            this._outBufferUsed = false;
            this._cipher = new Aes256(key);
            System.arraycopy(iv, 0, this._current = new byte[16], 0, 16);
            this._tmp = new byte[16];
            this._buffer = new byte[16];
            this._outBuffer = new byte[16];
            this._outBufferUsed = false;
            this._overflow = new byte[16];
            this._overflowUsed = 0;
            this._output = output;
        }
        
        private void decryptBlock(final byte[] inBuffer) {
            System.arraycopy(inBuffer, 0, this._buffer, 0, 16);
            this._cipher.decrypt(this._buffer, 0, this._tmp, 0);
            for (int i = 0; i < 16; ++i) {
                final byte[] tmp = this._tmp;
                final int n = i;
                tmp[n] ^= this._current[i];
                this._current[i] = this._buffer[i];
                this._outBuffer[i] = this._tmp[i];
            }
        }
        
        public void decrypt(final byte[] data) throws IOException {
            if (data != null) {
                this.decrypt(data, data.length);
            }
        }
        
        public void decrypt(final byte[] data, final int length) throws IOException {
            if (data == null || length <= 0) {
                return;
            }
            for (int i = 0; i < length; ++i) {
                this._overflow[this._overflowUsed++] = data[i];
                if (this._overflowUsed == 16) {
                    if (this._outBufferUsed) {
                        this._output.write(this._outBuffer);
                    }
                    this.decryptBlock(this._overflow);
                    this._outBufferUsed = true;
                    this._overflowUsed = 0;
                }
            }
        }
        
        public void finishDecryption() throws DecryptException, IOException {
            if (this._overflowUsed != 0) {}
            if (!this._outBufferUsed) {
                return;
            }
            final int pad = this._outBuffer[15] & 0xFF;
            if (pad <= 0 || pad > 16) {}
            this._output.write(this._outBuffer, 0, 16);
            this._output.close();
        }
    }
    
    private static final class DecryptException extends Exception
    {
        private static final long serialVersionUID = -935882404526228391L;
    }
}
