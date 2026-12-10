package com.krasimirkolchev.apicommon.config;

import com.krasimirkolchev.apicommon.loader.CryptoAssetLoader;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
public class CryptoAssetConfig {

    @Bean
    public CryptoAssetLoader cryptoAssetLoader() {
        return new CryptoAssetLoader();
    }
}
