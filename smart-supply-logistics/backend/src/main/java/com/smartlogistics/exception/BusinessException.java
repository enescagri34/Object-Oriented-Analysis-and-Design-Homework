package com.smartlogistics.exception;

/**
 * İş kuralı hatası (Business Exception).
 *
 * Domain katmanında iş kurallarının ihlal edildiği durumlarda fırlatılır.
 * RuntimeException'dan türer, böylece checked exception zorunluluğu olmaz.
 *
 * Örnek kullanım:
 *   throw new BusinessException("Stok miktarı sıfırın altına düşemez.");
 */
public class BusinessException extends RuntimeException {

    public BusinessException(String message) {
        super(message);
    }

    public BusinessException(String message, Throwable cause) {
        super(message, cause);
    }
}
