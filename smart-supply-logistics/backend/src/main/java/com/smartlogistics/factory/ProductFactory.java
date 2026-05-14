package com.smartlogistics.factory;

/**
 * TASARIM DESENİ: Factory Method
 * 
 * Amaç: Nesne yaratma mantığını istemci sınıflardan (Client) soyutlayarak, 
 * hangi ürün tipinin (Basit veya Bileşik) oluşturulacağına dair kararı 
 * alt sınıflara veya uzmanlaşmış fabrikalara devretmektir. 
 * Bu sayede Open/Closed prensibine uyum sağlanır.
 */
public interface ProductFactory {
    Product createProduct(CreateProductRequest request);
}
