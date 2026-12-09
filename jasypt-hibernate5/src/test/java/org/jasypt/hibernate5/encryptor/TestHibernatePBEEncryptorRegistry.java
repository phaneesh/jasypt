package org.jasypt.hibernate5.encryptor;

import junit.framework.TestCase;
import org.jasypt.encryption.pbe.StandardPBEBigDecimalEncryptor;
import org.jasypt.encryption.pbe.StandardPBEBigIntegerEncryptor;
import org.jasypt.encryption.pbe.StandardPBEByteEncryptor;
import org.jasypt.encryption.pbe.StandardPBEStringEncryptor;
import org.jboss.logging.MDC;

public class TestHibernatePBEEncryptorRegistry extends TestCase {

    public void testTenantScopedStringEncryptorRegistrationAndLookup() {
        final HibernatePBEEncryptorRegistry registry = HibernatePBEEncryptorRegistry.getInstance();
        final String tenantId = unique("string-tenant");
        final String registeredName = unique("string-name");
        final StandardPBEStringEncryptor encryptor = new StandardPBEStringEncryptor();

        try {
            registry.registerPBEStringEncryptor(tenantId, registeredName, encryptor);

            MDC.put(HibernatePBEEncryptorRegistry.TENANT_ID, tenantId);
            assertSame(encryptor, registry.getPBEStringEncryptor(registeredName));

            MDC.remove(HibernatePBEEncryptorRegistry.TENANT_ID);
            assertNull(registry.getPBEStringEncryptor(registeredName));

            MDC.put(HibernatePBEEncryptorRegistry.TENANT_ID, tenantId);
            registry.unregisterHibernatePBEStringEncryptor(tenantId, registeredName);
            assertNull(registry.getPBEStringEncryptor(registeredName));
        } finally {
            MDC.remove(HibernatePBEEncryptorRegistry.TENANT_ID);
            registry.unregisterHibernatePBEStringEncryptor(tenantId, registeredName);
        }
    }

    public void testTenantScopedBigIntegerEncryptorRegistrationAndLookup() {
        final HibernatePBEEncryptorRegistry registry = HibernatePBEEncryptorRegistry.getInstance();
        final String tenantId = unique("bigint-tenant");
        final String registeredName = unique("bigint-name");
        final StandardPBEBigIntegerEncryptor encryptor = new StandardPBEBigIntegerEncryptor();

        try {
            registry.registerPBEBigIntegerEncryptor(tenantId, registeredName, encryptor);

            MDC.put(HibernatePBEEncryptorRegistry.TENANT_ID, tenantId);
            assertSame(encryptor, registry.getPBEBigIntegerEncryptor(registeredName));

            MDC.remove(HibernatePBEEncryptorRegistry.TENANT_ID);
            assertNull(registry.getPBEBigIntegerEncryptor(registeredName));

            MDC.put(HibernatePBEEncryptorRegistry.TENANT_ID, tenantId);
            registry.unregisterHibernatePBEBigIntegerEncryptor(tenantId, registeredName);
            assertNull(registry.getPBEBigIntegerEncryptor(registeredName));
        } finally {
            MDC.remove(HibernatePBEEncryptorRegistry.TENANT_ID);
            registry.unregisterHibernatePBEBigIntegerEncryptor(tenantId, registeredName);
        }
    }

    public void testTenantScopedBigDecimalEncryptorRegistrationAndLookup() {
        final HibernatePBEEncryptorRegistry registry = HibernatePBEEncryptorRegistry.getInstance();
        final String tenantId = unique("bigdec-tenant");
        final String registeredName = unique("bigdec-name");
        final StandardPBEBigDecimalEncryptor encryptor = new StandardPBEBigDecimalEncryptor();

        try {
            registry.registerPBEBigDecimalEncryptor(tenantId, registeredName, encryptor);

            MDC.put(HibernatePBEEncryptorRegistry.TENANT_ID, tenantId);
            assertSame(encryptor, registry.getPBEBigDecimalEncryptor(registeredName));

            MDC.remove(HibernatePBEEncryptorRegistry.TENANT_ID);
            assertNull(registry.getPBEBigDecimalEncryptor(registeredName));

            MDC.put(HibernatePBEEncryptorRegistry.TENANT_ID, tenantId);
            registry.unregisterHibernatePBEBigDecimalEncryptor(tenantId, registeredName);
            assertNull(registry.getPBEBigDecimalEncryptor(registeredName));
        } finally {
            MDC.remove(HibernatePBEEncryptorRegistry.TENANT_ID);
            registry.unregisterHibernatePBEBigDecimalEncryptor(tenantId, registeredName);
        }
    }

    public void testTenantScopedByteEncryptorRegistrationAndLookup() {
        final HibernatePBEEncryptorRegistry registry = HibernatePBEEncryptorRegistry.getInstance();
        final String tenantId = unique("byte-tenant");
        final String registeredName = unique("byte-name");
        final StandardPBEByteEncryptor encryptor = new StandardPBEByteEncryptor();

        try {
            registry.registerPBEByteEncryptor(tenantId, registeredName, encryptor);

            MDC.put(HibernatePBEEncryptorRegistry.TENANT_ID, tenantId);
            assertSame(encryptor, registry.getPBEByteEncryptor(registeredName));

            MDC.remove(HibernatePBEEncryptorRegistry.TENANT_ID);
            assertNull(registry.getPBEByteEncryptor(registeredName));

            MDC.put(HibernatePBEEncryptorRegistry.TENANT_ID, tenantId);
            registry.unregisterHibernatePBEByteEncryptor(tenantId, registeredName);
            assertNull(registry.getPBEByteEncryptor(registeredName));
        } finally {
            MDC.remove(HibernatePBEEncryptorRegistry.TENANT_ID);
            registry.unregisterHibernatePBEByteEncryptor(tenantId, registeredName);
        }
    }

    private static String unique(final String prefix) {
        return prefix + "-" + System.nanoTime();
    }
}
