// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.passport;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.telegrambot.model.File;
import ru.elementcraft.commons.__libraries__.telegrambot.request.BaseRequest;
import ru.elementcraft.commons.__libraries__.telegrambot.request.GetFile;
import ru.elementcraft.commons.__libraries__.telegrambot.response.GetFileResponse;
import ru.elementcraft.commons.__libraries__.telegrambot.TelegramBot;
import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import ru.elementcraft.commons.__libraries__.telegrambot.passport.decrypt.Decrypt;
import java.io.Serializable;

public class EncryptedPassportElement implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Type type;
    private String data;
    private String phone_number;
    private String email;
    private PassportFile[] files;
    private PassportFile front_side;
    private PassportFile reverse_side;
    private PassportFile selfie;
    private PassportFile[] translation;
    private String hash;
    
    public DecryptedData decryptData(final Credentials credentials) throws Exception {
        final Class<? extends DecryptedData> clazz = this.dataClass();
        if (clazz == null || this.data == null) {
            return null;
        }
        final SecureValue secureValue = credentials.secureData().ofType(this.type);
        final DataCredentials dataCredentials = secureValue.data();
        final String dataStr = Decrypt.decryptData(this.data, dataCredentials.dataHash(), dataCredentials.secret());
        return new Gson().fromJson(dataStr, clazz);
    }
    
    public byte[] decryptFile(final PassportFile passportFile, final FileCredentials fileCredentials, final TelegramBot bot) throws Exception {
        final File file = bot.execute((BaseRequest<BaseRequest, GetFileResponse>)new GetFile(passportFile.fileId())).file();
        final byte[] fileData = bot.getFileContent(file);
        return this.decryptFile(fileData, fileCredentials);
    }
    
    public byte[] decryptFile(final PassportFile passportFile, final Credentials credentials, final TelegramBot bot) throws Exception {
        final FileCredentials fileCredentials = this.findFileCredentials(passportFile, credentials);
        if (fileCredentials == null) {
            throw new IllegalArgumentException("Don't have file credentials for " + passportFile);
        }
        return this.decryptFile(passportFile, fileCredentials, bot);
    }
    
    public byte[] decryptFile(final byte[] fileData, final FileCredentials fileCredentials) throws Exception {
        return Decrypt.decryptFile(fileData, fileCredentials.fileHash(), fileCredentials.secret());
    }
    
    private FileCredentials findFileCredentials(final PassportFile passportFile, final Credentials credentials) {
        final SecureValue secureValue = credentials.secureData().ofType(this.type);
        if (passportFile.equals(this.front_side)) {
            return secureValue.frontSide();
        }
        if (passportFile.equals(this.reverse_side)) {
            return secureValue.reverseSide();
        }
        if (passportFile.equals(this.selfie)) {
            return secureValue.selfie();
        }
        if (this.files != null) {
            for (int i = 0; i < this.files.length; ++i) {
                if (passportFile.equals(this.files[i])) {
                    return secureValue.files()[i];
                }
            }
        }
        if (this.translation != null) {
            for (int i = 0; i < this.translation.length; ++i) {
                if (passportFile.equals(this.translation[i])) {
                    return secureValue.translation()[i];
                }
            }
        }
        return null;
    }
    
    private Class<? extends DecryptedData> dataClass() {
        if (Type.personal_details == this.type) {
            return PersonalDetails.class;
        }
        if (Type.passport == this.type) {
            return IdDocumentData.class;
        }
        if (Type.internal_passport == this.type) {
            return IdDocumentData.class;
        }
        if (Type.driver_license == this.type) {
            return IdDocumentData.class;
        }
        if (Type.identity_card == this.type) {
            return IdDocumentData.class;
        }
        if (Type.address == this.type) {
            return ResidentialAddress.class;
        }
        return null;
    }
    
    public Type type() {
        return this.type;
    }
    
    public String data() {
        return this.data;
    }
    
    public String phoneNumber() {
        return this.phone_number;
    }
    
    public String email() {
        return this.email;
    }
    
    public PassportFile[] files() {
        return this.files;
    }
    
    public PassportFile frontSide() {
        return this.front_side;
    }
    
    public PassportFile reverseSide() {
        return this.reverse_side;
    }
    
    public PassportFile selfie() {
        return this.selfie;
    }
    
    public PassportFile[] translation() {
        return this.translation;
    }
    
    public String hash() {
        return this.hash;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final EncryptedPassportElement that = (EncryptedPassportElement)o;
        if (this.type != that.type) {
            return false;
        }
        Label_0075: {
            if (this.data != null) {
                if (this.data.equals(that.data)) {
                    break Label_0075;
                }
            }
            else if (that.data == null) {
                break Label_0075;
            }
            return false;
        }
        Label_0108: {
            if (this.phone_number != null) {
                if (this.phone_number.equals(that.phone_number)) {
                    break Label_0108;
                }
            }
            else if (that.phone_number == null) {
                break Label_0108;
            }
            return false;
        }
        Label_0141: {
            if (this.email != null) {
                if (this.email.equals(that.email)) {
                    break Label_0141;
                }
            }
            else if (that.email == null) {
                break Label_0141;
            }
            return false;
        }
        if (!Arrays.equals(this.files, that.files)) {
            return false;
        }
        Label_0190: {
            if (this.front_side != null) {
                if (this.front_side.equals(that.front_side)) {
                    break Label_0190;
                }
            }
            else if (that.front_side == null) {
                break Label_0190;
            }
            return false;
        }
        Label_0223: {
            if (this.reverse_side != null) {
                if (this.reverse_side.equals(that.reverse_side)) {
                    break Label_0223;
                }
            }
            else if (that.reverse_side == null) {
                break Label_0223;
            }
            return false;
        }
        if (this.selfie != null) {
            if (this.selfie.equals(that.selfie)) {
                return Arrays.equals(this.translation, that.translation) && ((this.hash != null) ? this.hash.equals(that.hash) : (that.hash == null));
            }
        }
        else if (that.selfie == null) {
            return Arrays.equals(this.translation, that.translation) && ((this.hash != null) ? this.hash.equals(that.hash) : (that.hash == null));
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = (this.type != null) ? this.type.hashCode() : 0;
        result = 31 * result + ((this.data != null) ? this.data.hashCode() : 0);
        result = 31 * result + ((this.phone_number != null) ? this.phone_number.hashCode() : 0);
        result = 31 * result + ((this.email != null) ? this.email.hashCode() : 0);
        result = 31 * result + Arrays.hashCode(this.files);
        result = 31 * result + ((this.front_side != null) ? this.front_side.hashCode() : 0);
        result = 31 * result + ((this.reverse_side != null) ? this.reverse_side.hashCode() : 0);
        result = 31 * result + ((this.selfie != null) ? this.selfie.hashCode() : 0);
        result = 31 * result + Arrays.hashCode(this.translation);
        result = 31 * result + ((this.hash != null) ? this.hash.hashCode() : 0);
        return result;
    }
    
    @Override
    public String toString() {
        return "EncryptedPassportElement{type=" + this.type + ", data='" + this.data + '\'' + ", phone_number='" + this.phone_number + '\'' + ", email='" + this.email + '\'' + ", files=" + Arrays.toString(this.files) + ", front_side=" + this.front_side + ", reverse_side=" + this.reverse_side + ", selfie=" + this.selfie + ", translation=" + Arrays.toString(this.translation) + ", hash='" + this.hash + '\'' + '}';
    }
    
    public enum Type
    {
        personal_details, 
        passport, 
        driver_license, 
        identity_card, 
        internal_passport, 
        address, 
        utility_bill, 
        bank_statement, 
        rental_agreement, 
        passport_registration, 
        temporary_registration, 
        phone_number, 
        email;
    }
}
