package com.smartlogistics.domain.shipping.adapter;

import com.smartlogistics.domain.shipping.CargoCompanyType;
import com.smartlogistics.exception.BusinessException;
import org.springframework.stereotype.Component;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Component
public class CargoAdapterProvider {

    private final Map<CargoCompanyType, CargoAdapter> adapters;

    public CargoAdapterProvider(List<CargoAdapter> adapterList) {
        adapters = new EnumMap<>(CargoCompanyType.class);
        for (CargoAdapter adapter : adapterList) {
            adapters.put(adapter.getSupportedCompany(), adapter);
        }
    }

    public CargoAdapter getAdapter(CargoCompanyType type) {
        if (type == null) {
            throw new BusinessException("Kargo firması tipi boş olamaz.");
        }
        CargoAdapter adapter = adapters.get(type);
        if (adapter == null) {
            throw new BusinessException("Desteklenmeyen kargo firması: " + type);
        }
        return adapter;
    }
}
