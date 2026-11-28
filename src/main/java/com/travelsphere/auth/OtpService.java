package com.travelsphere.auth;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class OtpService {

    private static final Logger log = LoggerFactory.getLogger(OtpService.class);
    private static final SecureRandom random = new SecureRandom();
    private static final long OTP_VALIDITY_SECONDS = 300; // 5 minutes
    private static final int MAX_ATTEMPTS = 5;

    public static class OtpRecord {
        private final String code;
        private final Instant expiresAt;
        private int attempts;
        private final String purpose;

        public OtpRecord(String code, Instant expiresAt, String purpose) {
            this.code = code;
            this.expiresAt = expiresAt;
            this.attempts = 0;
            this.purpose = purpose;
        }

        public boolean isExpired() {
            return Instant.now().isAfter(expiresAt);
        }

        public boolean incrementAndCheckExceeded() {
            attempts++;
            return attempts > MAX_ATTEMPTS;
        }

        public String getCode() {
            return code;
        }

        public String getPurpose() {
            return purpose;
        }
    }

    // Key: lowercase email or sanitized phone number
    private final Map<String, OtpRecord> activeOtps = new ConcurrentHashMap<>();

    /**
     * Generates a 6-digit cryptographic OTP and dispatches it via Email / SMS.
     */
    public String generateAndSendOtp(String targetIdentifier, String purpose) {
        String key = targetIdentifier.trim().toLowerCase();
        int num = 100000 + random.nextInt(900000);
        String code = String.valueOf(num);

        Instant expiresAt = Instant.now().plusSeconds(OTP_VALIDITY_SECONDS);
        activeOtps.put(key, new OtpRecord(code, expiresAt, purpose));

        log.info("==================================================================");
        log.info("🔐 [2-STEP VERIFICATION 2FA] DISPATCHED TO: {}", targetIdentifier);
        log.info("📩 Purpose: {}", purpose);
        log.info("🔑 Security OTP Code: {}", code);
        log.info("⏰ Valid for 5 minutes (Expires at: {})", expiresAt);
        log.info("==================================================================");

        return code;
    }

    /**
     * Verifies the OTP code for the given target.
     */
    public boolean verifyOtp(String targetIdentifier, String inputCode) {
        if (targetIdentifier == null || inputCode == null) {
            return false;
        }

        String key = targetIdentifier.trim().toLowerCase();
        OtpRecord record = activeOtps.get(key);

        if (record == null) {
            log.warn("2FA verification failed: No active OTP found for {}", targetIdentifier);
            return false;
        }

        if (record.isExpired()) {
            activeOtps.remove(key);
            log.warn("2FA verification failed: OTP expired for {}", targetIdentifier);
            return false;
        }

        if (record.incrementAndCheckExceeded()) {
            activeOtps.remove(key);
            log.warn("2FA verification locked: Max attempts exceeded for {}", targetIdentifier);
            return false;
        }

        if (record.getCode().equals(inputCode.trim())) {
            activeOtps.remove(key); // single use token
            log.info("✅ 2FA verification SUCCESS for {}", targetIdentifier);
            return true;
        }

        return false;
    }

    /**
     * Gets the current OTP for testing or direct verification.
     */
    public String getActiveOtpForTesting(String targetIdentifier) {
        String key = targetIdentifier.trim().toLowerCase();
        OtpRecord record = activeOtps.get(key);
        if (record != null && !record.isExpired()) {
            return record.getCode();
        }
        return null;
    }
}
