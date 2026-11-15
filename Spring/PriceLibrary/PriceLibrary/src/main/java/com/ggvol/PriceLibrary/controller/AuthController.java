package com.ggvol.PriceLibrary.controller;

import com.ggvol.PriceLibrary.Object.AuthDTO;
import com.ggvol.PriceLibrary.Object.Responce;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    @PostMapping
    public Responce auth(@RequestBody AuthDTO authDTO) {
        if (authDTO.password() == "TestAdminEntry") { return new Responce(true, "You are authorized"); }
        else return new Responce(false, "Password incorrect");
    }
}
