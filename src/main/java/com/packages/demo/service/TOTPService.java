package com.packages.demo.service;

import com.packages.demo.entity.TotpSecretKey;
import com.packages.demo.repository.TotpRepository;
import dev.samstevens.totp.code.CodeVerifier;
import dev.samstevens.totp.code.HashingAlgorithm;
import dev.samstevens.totp.exceptions.QrGenerationException;
import dev.samstevens.totp.qr.QrData;
import dev.samstevens.totp.qr.QrGenerator;
import dev.samstevens.totp.util.Utils;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import dev.samstevens.totp.secret.SecretGenerator;

@Service
@AllArgsConstructor
public class TOTPService {
    private final SecretGenerator secretGenerator;
    private final QrGenerator qrGenerator;
    private final CodeVerifier codeVerifier;
    private final TotpRepository totpRepository;

    public String generateSecretKey() {
        return secretGenerator.generate();  // 32 byte secret key
    }

    public TotpSecretKey saveSecretKey(TotpSecretKey secretKey) {
        return totpRepository.saveSecretKey(secretKey);
    }

    public Boolean verifyTOTP(String code, String secret) {
        return codeVerifier.isValidCode(secret, code);
    }

    public String genQrCode(String secret) throws QrGenerationException {
        QrData qrData = new QrData.Builder()
                .label("Qr code")
                .secret(secret)
                .issuer("AppPTD")
                .digits(6)
                .period(30)
                .algorithm(HashingAlgorithm.SHA1)
                .build();
        return Utils.getDataUriForImage(qrGenerator.generate(qrData), qrGenerator.getImageMimeType());
    }

    public TotpSecretKey findSecretKeyByUsername(String username) {
        return totpRepository.findSecretKeyKeyByUsername(username)
                .orElseThrow(() -> new RuntimeException("No found secret key"));
    }
}
