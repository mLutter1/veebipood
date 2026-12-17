package ee.magnus.veebipood.controller;

import ee.magnus.veebipood.dto.supplier.BothSupplierProducts;
import ee.magnus.veebipood.dto.supplier.Supplier1Product;
import ee.magnus.veebipood.dto.supplier.Supplier2Product;
import ee.magnus.veebipood.service.SupplierService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class SupplierController {

    private final SupplierService supplierService;

    @GetMapping("supplier1")
    public List<Supplier1Product> getProductsFromSupplier1() {
        return supplierService.getProductFromSupplier1();

    }

    @GetMapping("supplier2")
    public List<Supplier2Product> getProductsFromSupplier2() {
        return supplierService.getProductFromSupplier2();

    }

    @GetMapping("both-suppliers")
    public List<BothSupplierProducts> getProductsFromBothSuppliers() {
        return supplierService.getProductsFromBothSuppliers();
    }

}
