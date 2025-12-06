package com.denuncias.demo.model;

public record EncryptedPayload(String ivBase64, String cipherTextBase64) {}