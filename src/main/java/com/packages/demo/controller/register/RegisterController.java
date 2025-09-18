package com.packages.demo.controller.register;

import com.packages.demo.annotation.MethodInfo;
import com.packages.demo.dto.RegisterDTO;
import com.packages.demo.entity.Identity;
import com.packages.demo.entity.TotpSecretKey;
import com.packages.demo.service.IdentityService;
import com.packages.demo.service.RegisterService;
import com.packages.demo.service.TOTPService;
import dev.samstevens.totp.exceptions.QrGenerationException;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
public class RegisterController {

    private final RegisterService registerService;
    private final IdentityService identityService;
    private final TOTPService totpService;

    @MethodInfo(
            name = "Register funtion",
            action = "Check user exist or not --> Insert DB" +
                    "Send Qr code to trigger TOTP")
    @PostMapping("/register")
    public String register(@RequestBody RegisterDTO request) throws QrGenerationException {
        Identity identity = identityService.convertRegisterToIdentity(request);
        Identity saved = registerService.registerIdentity(identity);
        String keyGen = totpService.generateSecretKey();
        TotpSecretKey totpSecretKey = new TotpSecretKey();
        totpSecretKey.setValue(keyGen);
        totpSecretKey.setIdentityId(saved.getId());
        TotpSecretKey saved1 = totpService.saveSecretKey(totpSecretKey);
        String qrData = totpService.genQrCode(keyGen);

        return qrData;
    }
}
