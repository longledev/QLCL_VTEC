package com.felix.service;

import java.util.List;
import com.felix.domain.Supplier;

public interface SupplierService extends GenericService<Supplier> {

    public List<Supplier> find(String keyword);

    public List<Supplier> find(String code, String name);

    public Supplier findByCode(String supplierCode);
}
