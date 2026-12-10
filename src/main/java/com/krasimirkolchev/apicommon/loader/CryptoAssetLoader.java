package com.krasimirkolchev.apicommon.loader;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.krasimirkolchev.apicommon.dto.CryptoAsset;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public class CryptoAssetLoader {
    private final List<CryptoAsset> cryptoAssets;

    public CryptoAssetLoader() {
        ObjectMapper objectMapper = new ObjectMapper();
        try (InputStream input = getClass().getResourceAsStream("/crypto/crypto-assets.json")) {

            if (input == null) {
                throw new IllegalStateException("crypto-assets.json not found");
            }

            this.cryptoAssets = List.copyOf(objectMapper.readValue(
                    input,
                    new TypeReference<List<CryptoAsset>>() {
                    })
            );

        } catch (IOException e) {
            throw new IllegalStateException("Failed to load crypto assets", e);
        }
    }

    public List<CryptoAsset> getAllCryptoAssets() {
        return cryptoAssets;
    }
}
