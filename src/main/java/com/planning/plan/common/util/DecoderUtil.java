package com.planning.plan.common.util;

import java.util.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DecoderUtil {

    private static final Logger logger = LoggerFactory.getLogger(DecoderUtil.class);

    // Generic decode method
    public static String decode(String encodedValue) {
        try {
            logger.info("Decoding value: {}", encodedValue);
            byte[] decodedBytes = Base64.getDecoder().decode(encodedValue);
            String decodedValue = new String(decodedBytes);
            logger.info("Decoded value: {}", decodedValue);
            return decodedValue;
        } catch (IllegalArgumentException e) {
            logger.error("Invalid encoded value: {}", encodedValue, e);
            throw new RuntimeException("Invalid encoded value: " + encodedValue, e);
        }
    }
}
